package com.moduxi.monexi.presentation.settings.categories.archived

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moduxi.monexi.domain.model.category.Category
import com.moduxi.monexi.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

class ArchivedCategoriesViewModel @Inject constructor(
    private val categoryRepository: CategoryRepository
) : ViewModel() {

    val uiState: StateFlow<ArchivedCategoriesUiState> = categoryRepository.archivedCategories
        .map { categories ->
            ArchivedCategoriesUiState(
                categoriesArchived = categories
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ArchivedCategoriesUiState()
        )

    fun unarchivedClick(category: Category) {
        viewModelScope.launch {
            categoryRepository.updateCategory(category.copy(isArchived = false))
        }
    }

}
