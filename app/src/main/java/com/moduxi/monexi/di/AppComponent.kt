package com.moduxi.monexi.di

import android.content.Context
import com.moduxi.monexi.data.local.MonexiDatabase
import com.moduxi.monexi.data.repository.local.OnboardingPrefs
import com.moduxi.monexi.data.repository.local.PrivacyManager
import com.moduxi.monexi.data.repository.local.ThemeManager
import com.moduxi.monexi.data.sync.RemoteStore
import com.moduxi.monexi.data.sync.SyncOutbox
import com.moduxi.monexi.domain.repository.AuthRepository
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [DatabaseModule::class, RepositoryModule::class, FirebaseModule::class])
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
    val remoteStore: RemoteStore
}