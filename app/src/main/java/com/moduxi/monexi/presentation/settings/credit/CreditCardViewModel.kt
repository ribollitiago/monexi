package com.moduxi.monexi.presentation.settings.credit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moduxi.monexi.domain.repository.CreditCardRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

class CreditCardViewModel @Inject constructor(
    private val creditCardRepository: CreditCardRepository
): ViewModel() {

    val uiState: StateFlow<CreditCardUiState> = creditCardRepository.creditCards
        .map { creditCards ->
            CreditCardUiState(
                creditCards = creditCards
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = CreditCardUiState()
        )

}
