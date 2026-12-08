package com.moduxi.monexi.data.repository.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton
import com.moduxi.monexi.domain.repository.PrivacyRepository

private val Context.privacyDataStore by preferencesDataStore(name = "privacy_prefs")

@Singleton
class PrivacyManager @Inject constructor(private val context: Context) : PrivacyRepository {

    private val IS_BALANCE_VISIBLE = booleanPreferencesKey("is_balance_visible")
    private val IS_BIOMETRIC_ENABLED = booleanPreferencesKey("is_biometric_enabled")

    override val isBalanceVisible: Flow<Boolean> = context.privacyDataStore.data.map { preferences ->
        preferences[IS_BALANCE_VISIBLE] ?: true
    }

    override val isBiometricEnabled: Flow<Boolean> = context.privacyDataStore.data.map { preferences ->
        preferences[IS_BIOMETRIC_ENABLED] ?: false
    }

    override suspend fun setBalanceVisible(visible: Boolean) {
        context.privacyDataStore.edit { preferences ->
            preferences[IS_BALANCE_VISIBLE] = visible
        }
    }

    override suspend fun setBiometricEnabled(enabled: Boolean) {
        context.privacyDataStore.edit { preferences ->
            preferences[IS_BIOMETRIC_ENABLED] = enabled
        }
    }
}
