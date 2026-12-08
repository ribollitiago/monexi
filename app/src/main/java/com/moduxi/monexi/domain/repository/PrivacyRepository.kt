package com.moduxi.monexi.domain.repository

import kotlinx.coroutines.flow.Flow

/** Preferências de privacidade: ocultar saldo e exigir biometria. */
interface PrivacyRepository {
    val isBalanceVisible: Flow<Boolean>
    val isBiometricEnabled: Flow<Boolean>
    suspend fun setBalanceVisible(visible: Boolean)
    suspend fun setBiometricEnabled(enabled: Boolean)
}
