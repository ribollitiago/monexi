package com.moduxi.monexi.di

import android.content.Context
import androidx.lifecycle.ViewModelProvider
import com.moduxi.monexi.data.local.MonexiDatabase
import com.moduxi.monexi.data.repository.local.OnboardingPrefs
import com.moduxi.monexi.data.repository.local.PrivacyManager
import com.moduxi.monexi.data.repository.local.ThemeManager
import com.moduxi.monexi.data.repository.room.RoomAccountRepository
import com.moduxi.monexi.data.repository.room.RoomCategoryRepository
import com.moduxi.monexi.data.repository.room.RoomCreditCardRepository
import com.moduxi.monexi.data.repository.room.RoomPaymentMethodRepository
import com.moduxi.monexi.data.repository.room.RoomRecurringTransactionRepository
import com.moduxi.monexi.data.repository.room.RoomTransactionRepository
import com.moduxi.monexi.data.sync.RemoteStore
import com.moduxi.monexi.data.sync.SyncManager
import com.moduxi.monexi.data.sync.SyncOutbox
import com.moduxi.monexi.di.module.DatabaseModule
import com.moduxi.monexi.di.module.FirebaseModule
import com.moduxi.monexi.di.module.NetworkModule
import com.moduxi.monexi.di.module.RepositoryModule
import com.moduxi.monexi.di.module.ViewModelModule
import com.moduxi.monexi.domain.repository.AuthRepository
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [DatabaseModule::class, RepositoryModule::class, FirebaseModule::class, NetworkModule::class, ViewModelModule::class])
interface AppComponent {

    @Component.Factory
    interface Factory{
        fun create(@BindsInstance context: Context): AppComponent
    }

    val themeManager: ThemeManager
    val onboardingPrefs: OnboardingPrefs
    val privacyManager: PrivacyManager
    val database: MonexiDatabase
    val authRepository: AuthRepository
    val syncOutbox: SyncOutbox
    val syncManager: SyncManager
    val remoteStore: RemoteStore
    val roomCategoryRepository: RoomCategoryRepository
    val roomPaymentMethodRepository: RoomPaymentMethodRepository
    val roomAccountRepository: RoomAccountRepository
    val roomCreditCardRepository: RoomCreditCardRepository
    val roomTransactionRepository: RoomTransactionRepository
    val roomRecurringTransactionRepository: RoomRecurringTransactionRepository
    val viewModelFactory: ViewModelProvider.Factory
}