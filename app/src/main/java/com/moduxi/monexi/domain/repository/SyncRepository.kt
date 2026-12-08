package com.moduxi.monexi.domain.repository

/**
 * Contrato da sincronização com a nuvem. Os ViewModels dependem desta interface
 * (e não do SyncManager concreto), o que permite trocá-la por um fake nos testes.
 */
interface SyncRepository {
    /** @return true se o download da nuvem foi concluído. */
    suspend fun syncAll(force: Boolean = false): Boolean
}
