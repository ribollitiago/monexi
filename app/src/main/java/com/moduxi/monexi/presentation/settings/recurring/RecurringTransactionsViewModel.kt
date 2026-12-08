package com.moduxi.monexi.presentation.settings.recurring

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moduxi.monexi.domain.model.recurring.RecurringTransaction
import com.moduxi.monexi.domain.repository.RecurringTransactionRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

class RecurringTransactionsViewModel @Inject constructor(
    private val recurringTransactionRepository: RecurringTransactionRepository
) : ViewModel() {

    val uiState: StateFlow<RecurringTransactionsUiState> = recurringTransactionRepository.activeRecurringTransactions
        .map { list ->
            RecurringTransactionsUiState(
                recurringTransactions = list,
                isLoading = false
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = RecurringTransactionsUiState()
        )

    fun deleteRecurringTransaction(recurringTransaction: RecurringTransaction, deletePastHistory: Boolean) {
        viewModelScope.launch {
            recurringTransactionRepository.deleteRecurringTransaction(recurringTransaction, deletePastHistory)
        }
    }

}
