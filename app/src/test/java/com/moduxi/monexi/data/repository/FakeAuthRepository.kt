package com.moduxi.monexi.data.repository

import com.google.firebase.auth.FirebaseUser
import com.moduxi.monexi.domain.repository.AuthRepository

class FakeAuthRepository(
    override val currentUser: FirebaseUser? = null
) : AuthRepository {
    // Configuráveis pelo teste: o que o login devolve e com quais dados foi chamado
    var loginResult: Result<Unit> = Result.success(Unit)
    val loginCalls = mutableListOf<Pair<String, String>>()

    override suspend fun login(email: String, password: String): Result<Unit> {
        loginCalls += email to password
        return loginResult
    }
    override suspend fun signUp(email: String, password: String): Result<Unit> = Result.success(Unit)
    override suspend fun sendPasswordResetEmail(email: String): Result<Unit> = Result.success(Unit)
    override fun signOut() {}
}
