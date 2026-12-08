package com.moduxi.monexi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject
import com.moduxi.monexi.domain.repository.ThemeRepository

class MainViewModel @Inject constructor(private val themeManager: ThemeRepository) : ViewModel() {
    val isDarkMode = themeManager.isDarkMode.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

}
