package com.moduxi.monexi.domain.repository

import kotlinx.coroutines.flow.Flow

/** Guarda se o onboarding de um usuário ainda está pendente. */
interface OnboardingRepository {
    fun isPending(uid: String): Flow<Boolean>
    suspend fun setPending(uid: String, value: Boolean)
}
