package com.moduxi.monexi.di.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel

/**
 * Base das factories assistidas: o Dagger injeta as dependências e o
 * SavedStateHandle chega em tempo de execução, quando a tela é aberta.
 */
interface SavedStateViewModelFactory {
    fun create(handle: SavedStateHandle): ViewModel
}
