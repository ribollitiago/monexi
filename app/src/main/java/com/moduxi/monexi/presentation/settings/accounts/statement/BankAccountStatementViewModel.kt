package com.moduxi.monexi.presentation.settings.accounts.statement

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moduxi.monexi.domain.repository.AccountRepository
import com.moduxi.monexi.domain.repository.TransactionRepository
import com.moduxi.monexi.domain.usecase.CalculateAccountBalanceUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import com.moduxi.monexi.di.viewmodel.SavedStateViewModelFactory

class BankAccountStatementViewModel @AssistedInject constructor(
    private val accountRepository: AccountRepository,
    private val transactionRepository: TransactionRepository,
    @Assisted savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val accountId: String = savedStateHandle.get<String>("accountId") ?: ""
    private val calculateBalanceUseCase = CalculateAccountBalanceUseCase()

    val uiState = combine(
        accountRepository.allAccounts,
        transactionRepository.getTransactionsByAccount(accountId)
    ) { accounts, transactions ->
        val account = accounts.firstOrNull { it.id == accountId }
        val balance = if (account != null) calculateBalanceUseCase(account, transactions, CalculateAccountBalanceUseCase.endOfToday()) else 0.0

        BankAccountStatementUiState(
            account = account,
            currentBalance = balance,
            transactions = transactions,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = BankAccountStatementUiState()
    )


    @AssistedFactory
    interface Factory : SavedStateViewModelFactory {
        override fun create(handle: SavedStateHandle): BankAccountStatementViewModel
    }

}
