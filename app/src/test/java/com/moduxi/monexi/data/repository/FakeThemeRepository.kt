package com.moduxi.monexi.data.repository

import com.moduxi.monexi.domain.repository.ThemeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class FakeThemeRepository(initialDark: Boolean = false) : ThemeRepository {
    private val state = MutableStateFlow(initialDark)

    override val isDarkMode: Flow<Boolean> = state

    override suspend fun setDarkMode(isDark: Boolean) {
        state.value = isDark
    }
}
