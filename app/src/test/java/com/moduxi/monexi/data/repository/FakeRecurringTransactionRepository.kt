package com.moduxi.monexi.data.repository

import com.moduxi.monexi.domain.model.recurring.RecurringTransaction
import com.moduxi.monexi.domain.repository.RecurringTransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeRecurringTransactionRepository(
    initialRecurring: List<RecurringTransaction> = emptyList()
) : RecurringTransactionRepository {

    private val state = MutableStateFlow(initialRecurring)

    override val activeRecurringTransactions: Flow<List<RecurringTransaction>> =
        state.map { list -> list.filter { it.isActive } }

    override val allRecurringTransactions: Flow<List<RecurringTransaction>> = state

    override suspend fun addRecurringTransaction(recurringTransaction: RecurringTransaction) {
        state.value += recurringTransaction
    }

    override suspend fun updateRecurringTransaction(recurringTransaction: RecurringTransaction) {
        state.value = state.value.map { if (it.id == recurringTransaction.id) recurringTransaction else it }
    }

    override suspend fun deleteRecurringTransaction(
        recurringTransaction: RecurringTransaction,
        deletePastHistory: Boolean
    ) {
        state.value = state.value.filter { it.id != recurringTransaction.id }
    }

    override suspend fun getRecurringTransactionById(id: String): RecurringTransaction? =
        state.value.firstOrNull { it.id == id }

    override suspend fun syncFromRemote(): Result<Unit> = Result.success(Unit)
}
