package com.moduxi.monexi.presentation.settings.accounts.edit

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moduxi.monexi.domain.model.account.Account
import com.moduxi.monexi.domain.model.account.AccountType
import com.moduxi.monexi.domain.repository.AccountRepository
import com.moduxi.monexi.domain.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import com.moduxi.monexi.di.viewmodel.SavedStateViewModelFactory

class EditBankAccountViewModel @AssistedInject constructor(
    private val accountRepository: AccountRepository,
    private val authRepository: AuthRepository,
    @Assisted savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow(EditBankAccountUiState())
    val uiState: StateFlow<EditBankAccountUiState> = _uiState.asStateFlow()

    init {
        val accountId: String? = savedStateHandle.get<String>("id")
        if (!accountId.isNullOrEmpty()) {
            loadAccount(accountId)
        }
    }

    fun onNameChange(name: String) {
        _uiState.value = _uiState.value.copy(
            accountName = name,
            error = null
        )
    }

    fun onInitialBalanceChange(value: String) {
        _uiState.value = _uiState.value.copy(
            balanceDigits = value.filter { it.isDigit() }.take(12),
            error = null
        )
    }

    fun onColorChange(colorHex: String) {
        _uiState.value = _uiState.value.copy(
            selectedColorHex = colorHex,
            error = null
        )
    }

    fun onIconChange(iconName: String) {
        _uiState.value = _uiState.value.copy(
            selectedIconName = iconName,
            error = null
        )
    }

    fun onTypeChange(type: AccountType) {
        _uiState.value = _uiState.value.copy(
            selectedType = type,
            error = null
        )
    }

    fun loadAccount(id: String) {
        viewModelScope.launch {
            val account = accountRepository.getAccountById(id)
            account?.let {
                _uiState.value = _uiState.value.copy(
                    editingBankAccount = it,
                    accountName = it.name,
                    balanceDigits = (it.initialBalance * 100).toLong().toString(),
                    selectedColorHex = it.colorHex,
                    selectedIconName = it.iconName,
                    selectedType = it.type
                )
            }
        }
    }

    fun saveAccount(onSaved: () -> Unit) {
        val state = _uiState.value
        val name = state.accountName.trim()
        val initialBalance = (state.balanceDigits.toLongOrNull() ?: 0L) / 100.0

        if (name.isBlank()) {
            _uiState.value = state.copy(error = "Informe o nome da conta")
            return
        }

        viewModelScope.launch {
            val currentUserId = authRepository.currentUser?.uid ?: ""
            val editingAccount = state.editingBankAccount

            if (editingAccount == null) {
                accountRepository.addAccount(
                    Account(
                        id = "0",
                        userId = currentUserId,
                        name = name,
                        initialBalance = initialBalance,
                        colorHex = state.selectedColorHex,
                        iconName = state.selectedIconName,
                        type = state.selectedType,
                        isArchived = false
                    )
                )
            } else {
                accountRepository.updateAccount(
                    editingAccount.copy(
                        name = name,
                        initialBalance = initialBalance,
                        colorHex = state.selectedColorHex,
                        iconName = state.selectedIconName,
                        type = state.selectedType
                    )
                )
            }
            onSaved()
        }
    }

    fun deleteAccount(onDeleted: () -> Unit) {
        val account = _uiState.value.editingBankAccount ?: return
        viewModelScope.launch {
            accountRepository.deleteAccount(account)
            onDeleted()
        }
    }


    @AssistedFactory
    interface Factory : SavedStateViewModelFactory {
        override fun create(handle: SavedStateHandle): EditBankAccountViewModel
    }

}
