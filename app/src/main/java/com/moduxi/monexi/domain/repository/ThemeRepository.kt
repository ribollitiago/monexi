package com.moduxi.monexi.domain.repository

import kotlinx.coroutines.flow.Flow

/** Preferência de tema (claro/escuro) do app. */
interface ThemeRepository {
    val isDarkMode: Flow<Boolean>
    suspend fun setDarkMode(isDark: Boolean)
}
