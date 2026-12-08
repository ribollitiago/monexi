package com.moduxi.monexi.presentation.auth.register

import com.moduxi.monexi.MainDispatcherRule
import com.moduxi.monexi.data.repository.FakeAccountRepository
import com.moduxi.monexi.data.repository.FakeAuthRepository
import com.moduxi.monexi.data.repository.FakeOnboardingRepository
import com.moduxi.monexi.data.repository.FakeTransactionRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class RegisterViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var authRepository: FakeAuthRepository
    private lateinit var transactionRepository: FakeTransactionRepository
    private lateinit var accountRepository: FakeAccountRepository
    private lateinit var onboardingRepository: FakeOnboardingRepository
    private lateinit var viewModel: RegisterViewModel

    @Before
    fun setUp() {
        authRepository = FakeAuthRepository()
        transactionRepository = FakeTransactionRepository()
        accountRepository = FakeAccountRepository()
        onboardingRepository = FakeOnboardingRepository()
        viewModel = RegisterViewModel(
            authRepository,
            transactionRepository,
            accountRepository,
            onboardingRepository
        )
    }

    private fun fillForm(
        name: String = "Tiago",
        email: String = "tiago@email.com",
        password: String = "123456",
        confirm: String = "123456"
    ) {
        viewModel.onNameChange(name)
        viewModel.onEmailChange(email)
        viewModel.onPasswordChange(password)
        viewModel.onPasswordConfirmChange(confirm)
    }

    @Test
    fun `campos vazios mostram erro e nao cadastram`() {
        viewModel.onRegisterClick()

        assertEquals("Preencha todos os campos.", viewModel.uiState.errorMessage)
        assertTrue(authRepository.signUpCalls.isEmpty())
    }

    @Test
    fun `faltando o nome mostra erro`() {
        fillForm(name = "")

        viewModel.onRegisterClick()

        assertEquals("Preencha todos os campos.", viewModel.uiState.errorMessage)
        assertTrue(authRepository.signUpCalls.isEmpty())
    }

    @Test
    fun `senhas diferentes mostram erro e nao cadastram`() {
        fillForm(password = "123456", confirm = "654321")

        viewModel.onRegisterClick()

        assertEquals("As senhas não coincidem.", viewModel.uiState.errorMessage)
        assertTrue(authRepository.signUpCalls.isEmpty())
        assertFalse(viewModel.uiState.isSuccess)
    }

    @Test
    fun `cadastro com sucesso cria conta padrao e sincroniza`() = runTest {
        fillForm()

        viewModel.onRegisterClick()

        assertEquals(listOf("tiago@email.com" to "123456"), authRepository.signUpCalls)
        assertEquals(listOf("Carteira"), accountRepository.accounts.first().map { it.name })
        assertEquals(1, transactionRepository.syncFromRemoteCalls)
        assertTrue(viewModel.uiState.isSuccess)
        assertFalse(viewModel.uiState.isLoading)
        assertNull(viewModel.uiState.errorMessage)
    }

    @Test
    fun `cadastro sem usuario logado nao marca onboarding pendente`() {
        // FakeAuthRepository.currentUser = null, entao nao ha uid para gravar
        fillForm()

        viewModel.onRegisterClick()

        assertTrue(onboardingRepository.pending.isEmpty())
    }

    @Test
    fun `falha no cadastro mostra a mensagem e nao cria nada`() = runTest {
        authRepository.signUpResult = Result.failure(Exception("E-mail já cadastrado"))
        fillForm()

        viewModel.onRegisterClick()

        assertEquals("E-mail já cadastrado", viewModel.uiState.errorMessage)
        assertFalse(viewModel.uiState.isSuccess)
        assertFalse(viewModel.uiState.isLoading)
        assertTrue(accountRepository.accounts.first().isEmpty())
        assertEquals(0, transactionRepository.syncFromRemoteCalls)
    }

    @Test
    fun `falha sem mensagem usa o texto padrao`() {
        authRepository.signUpResult = Result.failure(Exception())
        fillForm()

        viewModel.onRegisterClick()

        assertEquals("Falha ao realizar registro.", viewModel.uiState.errorMessage)
    }

    @Test
    fun `clearError remove a mensagem de erro`() {
        viewModel.onRegisterClick()

        viewModel.clearError()

        assertNull(viewModel.uiState.errorMessage)
    }
}
