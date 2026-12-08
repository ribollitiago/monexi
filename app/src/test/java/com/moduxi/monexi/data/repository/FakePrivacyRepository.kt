package com.moduxi.monexi.data.repository

import com.moduxi.monexi.domain.repository.PrivacyRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class FakePrivacyRepository(
    balanceVisible: Boolean = true,
    biometricEnabled: Boolean = false
) : PrivacyRepository {
    private val balance = MutableStateFlow(balanceVisible)
    private val biometric = MutableStateFlow(biometricEnabled)

    override val isBalanceVisible: Flow<Boolean> = balance
    override val isBiometricEnabled: Flow<Boolean> = biometric

    override suspend fun setBalanceVisible(visible: Boolean) {
        balance.value = visible
    }

    override suspend fun setBiometricEnabled(enabled: Boolean) {
        biometric.value = enabled
    }
}
