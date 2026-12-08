package com.moduxi.monexi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moduxi.monexi.data.repository.local.ThemeManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

class MainViewModel @Inject constructor(private val themeManager: ThemeManager) : ViewModel() {
    val isDarkMode = themeManager.isDarkMode.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

}
