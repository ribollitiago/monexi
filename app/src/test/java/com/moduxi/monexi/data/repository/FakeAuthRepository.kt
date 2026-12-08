package com.moduxi.monexi.data.repository

import com.google.firebase.auth.FirebaseUser
import com.moduxi.monexi.domain.repository.AuthRepository

class FakeAuthRepository(
    override val currentUser: FirebaseUser? = null
) : AuthRepository {

    // Configuráveis pelo teste: o que cada operação devolve e com quais dados foi chamada
    var loginResult: Result<Unit> = Result.success(Unit)
    val loginCalls = mutableListOf<Pair<String, String>>()

    var signUpResult: Result<Unit> = Result.success(Unit)
    val signUpCalls = mutableListOf<Pair<String, String>>()

    var sendPasswordResetResult: Result<Unit> = Result.success(Unit)
    val passwordResetCalls = mutableListOf<String>()

    override suspend fun login(email: String, password: String): Result<Unit> {
        loginCalls += email to password
        return loginResult
    }

    override suspend fun signUp(email: String, password: String): Result<Unit> {
        signUpCalls += email to password
        return signUpResult
    }

    override suspend fun sendPasswordResetEmail(email: String): Result<Unit> {
        passwordResetCalls += email
        return sendPasswordResetResult
    }

    var signOutCalls = 0
        private set
    var onSignOut: () -> Unit = {}

    override fun signOut() {
        signOutCalls++
        onSignOut()
    }
}
