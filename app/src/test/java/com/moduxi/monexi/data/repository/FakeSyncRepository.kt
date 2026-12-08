package com.moduxi.monexi.data.repository

import com.moduxi.monexi.domain.repository.SyncRepository

class FakeSyncRepository : SyncRepository {
    val syncAllCalls = mutableListOf<Boolean>()

    override suspend fun syncAll(force: Boolean): Boolean {
        syncAllCalls += force
        return true
    }
}
