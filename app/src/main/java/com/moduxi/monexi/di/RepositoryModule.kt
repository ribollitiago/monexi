package com.moduxi.monexi.di

import com.moduxi.monexi.data.repository.FirebaseAuthRepository
import com.moduxi.monexi.domain.repository.AuthRepository
import dagger.Binds
import dagger.Module

@Module
abstract class RepositoryModule {

    @Binds
    abstract fun bindAuthRepository(impl: FirebaseAuthRepository): AuthRepository
}