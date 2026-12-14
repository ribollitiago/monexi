package com.moduxi.monexi.di.module

import com.moduxi.monexi.data.repository.FirebaseAuthRepository
import com.moduxi.monexi.data.repository.room.RoomAccountRepository
import com.moduxi.monexi.data.repository.room.RoomCategoryRepository
import com.moduxi.monexi.data.repository.room.RoomCreditCardRepository
import com.moduxi.monexi.data.repository.room.RoomPaymentMethodRepository
import com.moduxi.monexi.data.repository.room.RoomRecurringTransactionRepository
import com.moduxi.monexi.data.repository.room.RoomTransactionRepository
import com.moduxi.monexi.domain.repository.AccountRepository
import com.moduxi.monexi.domain.repository.AuthRepository
import com.moduxi.monexi.domain.repository.CategoryRepository
import com.moduxi.monexi.domain.repository.CreditCardRepository
import com.moduxi.monexi.domain.repository.PaymentMethodRepository
import com.moduxi.monexi.domain.repository.RecurringTransactionRepository
import com.moduxi.monexi.domain.repository.TransactionRepository
import dagger.Binds
import dagger.Module
import com.moduxi.monexi.data.sync.SyncManager
import com.moduxi.monexi.domain.repository.SyncRepository
import com.moduxi.monexi.data.repository.local.OnboardingPrefs
import com.moduxi.monexi.domain.repository.OnboardingRepository
import com.moduxi.monexi.data.repository.local.ThemeManager
import com.moduxi.monexi.data.repository.local.PrivacyManager
import com.moduxi.monexi.domain.repository.ThemeRepository
import com.moduxi.monexi.domain.repository.PrivacyRepository

@Module
abstract class RepositoryModule {

    @Binds
    abstract fun bindAuthRepository(impl: FirebaseAuthRepository): AuthRepository
    @Binds abstract fun bindCategoryRepository(impl: RoomCategoryRepository): CategoryRepository
    @Binds abstract fun bindPaymentMethodRepository(impl: RoomPaymentMethodRepository): PaymentMethodRepository
    @Binds abstract fun bindAccountRepository(impl: RoomAccountRepository): AccountRepository
    @Binds abstract fun bindCreditCardRepository(impl: RoomCreditCardRepository): CreditCardRepository
    @Binds abstract fun bindTransactionRepository(impl: RoomTransactionRepository): TransactionRepository
    @Binds abstract fun bindRecurringTransactionRepository(impl: RoomRecurringTransactionRepository): RecurringTransactionRepository

    @Binds
    abstract fun bindSyncRepository(impl: SyncManager): SyncRepository

    @Binds
    abstract fun bindOnboardingRepository(impl: OnboardingPrefs): OnboardingRepository

    @Binds
    abstract fun bindThemeRepository(impl: ThemeManager): ThemeRepository

    @Binds
    abstract fun bindPrivacyRepository(impl: PrivacyManager): PrivacyRepository
}
