package com.moduxi.monexi.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moduxi.monexi.domain.repository.AuthRepository
import com.moduxi.monexi.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.moduxi.monexi.domain.repository.PrivacyRepository
import com.moduxi.monexi.domain.repository.ThemeRepository

class SettingsViewModel @Inject constructor(
    private val themeManager: ThemeRepository,
    private val privacyManager: PrivacyRepository,
    private val authRepository: AuthRepository,
    private val transactionRepository: TransactionRepository
) : ViewModel() {

    val uiState = combine(
        themeManager.isDarkMode,
        privacyManager.isBiometricEnabled
    ) { isDark, isBiometric ->
        SettingsUiState(
            isDarkTheme = isDark,
            isBiometricEnabled = isBiometric,
            userEmail = authRepository.currentUser?.email
        )
    }.stateIn(viewModelScope, SharingStarted.Eagerly, SettingsUiState())

    fun toggleTheme(isDark: Boolean) {
        viewModelScope.launch {
            themeManager.setDarkMode(isDark)
        }
    }

    fun toggleBiometric(enabled: Boolean) {
        viewModelScope.launch {
            privacyManager.setBiometricEnabled(enabled)
        }
    }

    fun logout(onLogoutSuccess: () -> Unit) {
        viewModelScope.launch {
            transactionRepository.clearLocalData()
            authRepository.signOut()
            onLogoutSuccess()
        }
    }

}
