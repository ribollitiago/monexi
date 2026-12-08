package com.moduxi.monexi.data.repository

import com.moduxi.monexi.domain.repository.OnboardingRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class FakeOnboardingRepository : OnboardingRepository {
    val pending = mutableMapOf<String, Boolean>()

    override fun isPending(uid: String): Flow<Boolean> = flowOf(pending[uid] ?: false)

    override suspend fun setPending(uid: String, value: Boolean) {
        pending[uid] = value
    }
}
