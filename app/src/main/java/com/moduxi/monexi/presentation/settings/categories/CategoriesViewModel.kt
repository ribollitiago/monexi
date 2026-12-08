package com.moduxi.monexi.presentation.settings.categories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moduxi.monexi.domain.model.transaction.TransactionType
import com.moduxi.monexi.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

class CategoriesViewModel @Inject constructor(
    private val categoryRepository: CategoryRepository
) : ViewModel() {

    private val selectedTypeState = MutableStateFlow(TransactionType.EXPENSE)

    val uiState = combine(
        categoryRepository.categories,
        selectedTypeState
    ) { categories, selectedType ->
        CategoriesUiState(
            categories = categories,
            selectedType = selectedType
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = CategoriesUiState()
    )

    fun onTypeChange(type: TransactionType) {
        selectedTypeState.value = type
    }

}
