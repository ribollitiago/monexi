package com.moduxi.monexi.presentation.home

import com.moduxi.monexi.MainDispatcherRule
import com.moduxi.monexi.data.repository.FakeAccountRepository
import com.moduxi.monexi.data.repository.FakeCategoryRepository
import com.moduxi.monexi.data.repository.FakeCreditCardRepository
import com.moduxi.monexi.data.repository.FakePaymentMethodRepository
import com.moduxi.monexi.data.repository.FakePrivacyRepository
import com.moduxi.monexi.data.repository.FakeRecurringTransactionRepository
import com.moduxi.monexi.data.repository.FakeSyncRepository
import com.moduxi.monexi.data.repository.FakeTransactionRepository
import com.moduxi.monexi.domain.model.account.Account
import com.moduxi.monexi.domain.model.category.Category
import com.moduxi.monexi.domain.model.creditcard.CreditCard
import com.moduxi.monexi.domain.model.payment.PaymentMethod
import com.moduxi.monexi.domain.model.transaction.Transaction
import com.moduxi.monexi.domain.model.transaction.TransactionType
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val category = Category(id = "c1", name = "Teste", type = TransactionType.EXPENSE)
    private val paymentMethod = PaymentMethod(id = "p1", name = "Pix")

    private lateinit var syncRepository: FakeSyncRepository
    private lateinit var privacyRepository: FakePrivacyRepository

    @Before
    fun setUp() {
        syncRepository = FakeSyncRepository()
        privacyRepository = FakePrivacyRepository()
    }

    private fun transaction(
        id: String,
        amount: Double,
        type: TransactionType,
        accountId: String,
        date: Long = System.currentTimeMillis()
    ) = Transaction(
        id = id,
        title = "Lançamento $id",
        amount = amount,
        type = type,
        category = category,
        paymentMethod = paymentMethod,
        date = date,
        accountId = accountId
    )

    private fun createViewModel(
        accounts: List<Account> = emptyList(),
        transactions: List<Transaction> = emptyList(),
        creditCards: List<CreditCard> = emptyList()
    ) = HomeViewModel(
        transactionRepository = FakeTransactionRepository(transactions),
        accountRepository = FakeAccountRepository(accounts),
        creditCardRepository = FakeCreditCardRepository(creditCards),
        recurringTransactionRepository = FakeRecurringTransactionRepository(),
        categoryRepository = FakeCategoryRepository(listOf(category)),
        paymentMethodRepository = FakePaymentMethodRepository(listOf(paymentMethod)),
        syncRepository = syncRepository,
        privacyManager = privacyRepository
    )

    // O uiState só é calculado enquanto alguém o observa (WhileSubscribed)
    private fun TestScope.observe(viewModel: HomeViewModel) {
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) {
            viewModel.uiState.collect { }
        }
    }

    @Test
    fun `ao abrir sincroniza uma vez`() {
        createViewModel()

        assertEquals(listOf(false), syncRepository.syncAllCalls)
    }

    @Test
    fun `syncTransactions sincroniza de novo`() {
        val viewModel = createViewModel()

        viewModel.syncTransactions()

        assertEquals(listOf(false, false), syncRepository.syncAllCalls)
    }

    @Test
    fun `sem dados o estado fica zerado e mostra o mes atual`() = runTest {
        val viewModel = createViewModel()
        observe(viewModel)

        val state = viewModel.uiState.value
        assertEquals(0.0, state.netWorth, 0.001)
        assertEquals(0.0, state.totalIncome, 0.001)
        assertEquals(0.0, state.totalExpense, 0.001)
        assertTrue(state.accounts.isEmpty())
        assertTrue(state.transactions.isEmpty())
        assertTrue(state.selectedMonthName.isNotBlank())
        assertTrue(state.isBalanceVisible)
    }

    @Test
    fun `patrimonio soma os saldos e separa contas fora do total`() = runTest {
        val accounts = listOf(
            Account(id = "a1", name = "Banco", initialBalance = 100.0),
            Account(id = "a2", name = "Vale", initialBalance = 50.0, excludeFromTotal = true)
        )
        val transactions = listOf(
            transaction("t1", 200.0, TransactionType.INCOME, "a1"),
            transaction("t2", 50.0, TransactionType.EXPENSE, "a1")
        )
        val viewModel = createViewModel(accounts, transactions)
        observe(viewModel)

        val state = viewModel.uiState.value
        assertEquals(250.0, state.netWorth, 0.001)        // 100 + 200 - 50
        assertEquals(50.0, state.benefitsTotal, 0.001)    // conta "Vale" fica de fora do total
        assertEquals(250.0, state.projectedNetWorth, 0.001) // sem recorrentes, previsto = atual
        assertEquals(2, state.accounts.size)
    }

    @Test
    fun `receita e despesa do mes somam os lancamentos do mes`() = runTest {
        val accounts = listOf(Account(id = "a1", name = "Banco"))
        val transactions = listOf(
            transaction("t1", 300.0, TransactionType.INCOME, "a1"),
            transaction("t2", 40.0, TransactionType.EXPENSE, "a1"),
            transaction("t3", 60.0, TransactionType.EXPENSE, "a1")
        )
        val viewModel = createViewModel(accounts, transactions)
        observe(viewModel)

        val state = viewModel.uiState.value
        assertEquals(300.0, state.totalIncome, 0.001)
        assertEquals(100.0, state.totalExpense, 0.001)
        assertEquals(3, state.transactions.size)
    }

    @Test
    fun `navegar de mes filtra os lancamentos mas nao muda o patrimonio`() = runTest {
        val accounts = listOf(Account(id = "a1", name = "Banco", initialBalance = 10.0))
        val transactions = listOf(transaction("t1", 90.0, TransactionType.INCOME, "a1"))
        val viewModel = createViewModel(accounts, transactions)
        observe(viewModel)
        val currentMonthName = viewModel.uiState.value.selectedMonthName

        viewModel.previousMonth()

        val previous = viewModel.uiState.value
        assertNotEquals(currentMonthName, previous.selectedMonthName)
        assertTrue(previous.transactions.isEmpty())
        assertEquals(0.0, previous.totalIncome, 0.001)
        assertEquals(100.0, previous.netWorth, 0.001)

        viewModel.nextMonth()

        val back = viewModel.uiState.value
        assertEquals(currentMonthName, back.selectedMonthName)
        assertEquals(1, back.transactions.size)
        assertEquals(90.0, back.totalIncome, 0.001)
    }

    @Test
    fun `mostra apenas cartoes ativos`() = runTest {
        val cards = listOf(
            CreditCard(id = "k1", name = "Ativo"),
            CreditCard(id = "k2", name = "Arquivado", isArchived = true)
        )
        val viewModel = createViewModel(creditCards = cards)
        observe(viewModel)

        assertEquals(listOf("Ativo"), viewModel.uiState.value.creditCards.map { it.name })
    }

    @Test
    fun `saldo oculto na preferencia aparece oculto no estado`() = runTest {
        privacyRepository = FakePrivacyRepository(balanceVisible = false)
        val viewModel = createViewModel()
        observe(viewModel)

        assertFalse(viewModel.uiState.value.isBalanceVisible)
    }

    @Test
    fun `toggleBalanceVisibility alterna e grava a preferencia`() = runTest {
        val viewModel = createViewModel()
        observe(viewModel)
        assertTrue(viewModel.uiState.value.isBalanceVisible)

        viewModel.toggleBalanceVisibility()
        assertFalse(viewModel.uiState.value.isBalanceVisible)

        viewModel.toggleBalanceVisibility()
        assertTrue(viewModel.uiState.value.isBalanceVisible)
    }
}
