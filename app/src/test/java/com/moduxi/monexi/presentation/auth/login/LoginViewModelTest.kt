package com.moduxi.monexi.presentation.auth.login

import com.moduxi.monexi.MainDispatcherRule
import com.moduxi.monexi.data.repository.FakeAuthRepository
import com.moduxi.monexi.data.repository.FakeSyncRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class LoginViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var authRepository: FakeAuthRepository
    private lateinit var syncRepository: FakeSyncRepository
    private lateinit var viewModel: LoginViewModel

    @Before
    fun setUp() {
        authRepository = FakeAuthRepository()
        syncRepository = FakeSyncRepository()
        // Injeção pelo construtor: o teste entrega os fakes no lugar das implementações reais
        viewModel = LoginViewModel(authRepository, syncRepository)
    }

    @Test
    fun `alterar email e senha atualiza o estado`() {
        viewModel.onEmailChange("tiago@email.com")
        viewModel.onPasswordChange("123456")

        assertEquals("tiago@email.com", viewModel.uiState.email)
        assertEquals("123456", viewModel.uiState.password)
    }

    @Test
    fun `campos vazios mostram erro e nao chamam o login`() {
        viewModel.onLoginClick()

        assertEquals("Preencha todos os campos.", viewModel.uiState.errorMessage)
        assertTrue(authRepository.loginCalls.isEmpty())
        assertFalse(viewModel.uiState.isSuccess)
    }

    @Test
    fun `senha vazia tambem mostra erro`() {
        viewModel.onEmailChange("tiago@email.com")

        viewModel.onLoginClick()

        assertEquals("Preencha todos os campos.", viewModel.uiState.errorMessage)
        assertTrue(authRepository.loginCalls.isEmpty())
    }

    @Test
    fun `login com sucesso sincroniza com force e marca sucesso`() {
        viewModel.onEmailChange("tiago@email.com")
        viewModel.onPasswordChange("123456")

        viewModel.onLoginClick()

        assertEquals(listOf("tiago@email.com" to "123456"), authRepository.loginCalls)
        assertEquals(listOf(true), syncRepository.syncAllCalls)
        assertTrue(viewModel.uiState.isSuccess)
        assertFalse(viewModel.uiState.isLoading)
        assertNull(viewModel.uiState.errorMessage)
    }

    @Test
    fun `login com falha mostra a mensagem e nao sincroniza`() {
        authRepository.loginResult = Result.failure(Exception("Senha incorreta"))
        viewModel.onEmailChange("tiago@email.com")
        viewModel.onPasswordChange("errada")

        viewModel.onLoginClick()

        assertEquals("Senha incorreta", viewModel.uiState.errorMessage)
        assertFalse(viewModel.uiState.isSuccess)
        assertFalse(viewModel.uiState.isLoading)
        assertTrue(syncRepository.syncAllCalls.isEmpty())
    }

    @Test
    fun `falha sem mensagem usa o texto padrao`() {
        authRepository.loginResult = Result.failure(Exception())
        viewModel.onEmailChange("tiago@email.com")
        viewModel.onPasswordChange("errada")

        viewModel.onLoginClick()

        assertEquals(
            "Falha ao realizar login. Verifique suas credenciais.",
            viewModel.uiState.errorMessage
        )
    }

    @Test
    fun `clearError remove a mensagem de erro`() {
        viewModel.onLoginClick()
        assertEquals("Preencha todos os campos.", viewModel.uiState.errorMessage)

        viewModel.clearError()

        assertNull(viewModel.uiState.errorMessage)
    }
}
