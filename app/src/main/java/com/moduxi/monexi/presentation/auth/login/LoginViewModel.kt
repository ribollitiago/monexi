package com.moduxi.monexi.presentation.auth.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moduxi.monexi.domain.repository.AuthRepository
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.moduxi.monexi.domain.repository.SyncRepository

class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val syncRepository: SyncRepository
) : ViewModel() {

    var uiState by mutableStateOf(LoginUiState())
        private set

    fun onEmailChange(newEmail: String) {
        uiState = uiState.copy(email = newEmail)
    }

    fun onPasswordChange(newPassword: String){
        uiState = uiState.copy(password = newPassword)
    }

    fun onLoginClick() {
        if (uiState.email.isBlank() || uiState.password.isBlank()){
            uiState = uiState.copy(errorMessage = "Preencha todos os campos.")
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = null)

            val result = authRepository.login(uiState.email, uiState.password)

            result.onSuccess {
                // Sincronização completa e em ordem (inclui recorrências e a conta padrão)
                syncRepository.syncAll(force = true)

                uiState = uiState.copy(
                    isLoading = false,
                    isSuccess = true
                )
            }.onFailure { exception ->
                uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = exception.localizedMessage ?: "Falha ao realizar login. Verifique suas credenciais."
                )
            }
        }
    }

    fun clearError() {
        uiState = uiState.copy(errorMessage = null)
    }
}
