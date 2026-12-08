package com.moduxi.monexi.presentation.settings.credit.archived

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moduxi.monexi.domain.model.creditcard.CreditCard
import com.moduxi.monexi.domain.repository.CreditCardRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

class ArchivedCreditCardViewModel @Inject constructor(
    private val creditCardRepository: CreditCardRepository
) : ViewModel() {

    val uiState: StateFlow<ArchivedCreditCardUiState> = creditCardRepository.archivedCreditCards
        .map { creditCards ->
            ArchivedCreditCardUiState(
                creditCardsArchived = creditCards
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ArchivedCreditCardUiState()
        )

    fun unarchiveCreditCard(creditCard: CreditCard) {
        viewModelScope.launch {
            creditCardRepository.updateCreditCard(creditCard.copy(isArchived = false))
        }
    }

}
