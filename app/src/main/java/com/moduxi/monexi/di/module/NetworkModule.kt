package com.moduxi.monexi.di.module

import dagger.Module
import dagger.Provides
import javax.inject.Named

@Module
object NetworkModule {

    @Provides
    @Named("apiBaseUrl")
    fun provideApiBaseUrl(): String = "https://apifinance.moduxi.com"
}
