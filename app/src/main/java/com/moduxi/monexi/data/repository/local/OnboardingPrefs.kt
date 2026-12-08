package com.moduxi.monexi.data.repository.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton
import com.moduxi.monexi.domain.repository.OnboardingRepository

private val Context.onboardingDataStore by preferencesDataStore(name = "onboarding_prefs")

@Singleton
class OnboardingPrefs @Inject constructor(private val context: Context) : OnboardingRepository {
    private fun key(uid: String) = booleanPreferencesKey("onboarding_pending_$uid")

    override fun isPending(uid: String): Flow<Boolean> = context.onboardingDataStore.data.map { preferences ->
        preferences[key(uid)] ?: false
    }

    override suspend fun setPending(uid: String, value: Boolean) {
        context.onboardingDataStore.edit { preferences ->
            preferences[key(uid)] = value
        }
    }
}
