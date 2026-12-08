package com.moduxi.monexi.data.repository.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton
import com.moduxi.monexi.domain.repository.ThemeRepository

private val Context.dataStore by preferencesDataStore(name = "settings")

@Singleton
class ThemeManager @Inject constructor(private val context: Context) : ThemeRepository {
    private val IS_DARK_MODE = booleanPreferencesKey("is_dark_mode")

    override val isDarkMode: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[IS_DARK_MODE] ?: false
    }

    override suspend fun setDarkMode(isDark: Boolean) {
        context.dataStore.edit {
            preferences -> preferences[IS_DARK_MODE] = isDark
        }
    }
}