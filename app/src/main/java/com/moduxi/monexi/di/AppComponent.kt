package com.moduxi.monexi.di

import android.content.Context
import com.moduxi.monexi.data.local.MonexiDatabase
import com.moduxi.monexi.data.repository.local.OnboardingPrefs
import com.moduxi.monexi.data.repository.local.PrivacyManager
import com.moduxi.monexi.data.repository.local.ThemeManager
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [DatabaseModule::class])
interface AppComponent {

    @Component.Factory
    interface Factory{
        fun create(@BindsInstance context: Context): AppComponent
    }

    val themeManager: ThemeManager
    val onboardingPrefs: OnboardingPrefs
    val privacyManager: PrivacyManager
    val database: MonexiDatabase
}