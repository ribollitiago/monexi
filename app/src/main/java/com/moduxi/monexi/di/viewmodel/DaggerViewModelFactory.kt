package com.moduxi.monexi.di.viewmodel

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModelProvider
import com.moduxi.monexi.MonexiApplication

@Composable
fun daggerViewModelFactory(): ViewModelProvider.Factory =
    (LocalContext.current.applicationContext as MonexiApplication)
        .appComponent.viewModelFactory