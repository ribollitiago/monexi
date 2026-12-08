package com.moduxi.monexi.presentation.auth.forgotpassword

import com.moduxi.monexi.MainDispatcherRule
import com.moduxi.monexi.data.repository.FakeAuthRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class ForgotPasswordViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var authRepository: FakeAuthRepository
    private lateinit var viewModel: ForgotPasswordViewModel

    @Before
    fun setUp() {
        authRepository = FakeAuthRepository()
        viewModel = ForgotPasswordViewModel(authRepository)
    }

    @Test
    fun `email vazio mostra erro e nao envia`() {
        viewModel.onSendResetClick()

        assertEquals("Informe o e-mail cadastrado.", viewModel.uiState.errorMessage)
        assertTrue(authRepository.passwordResetCalls.isEmpty())
        assertFalse(viewModel.uiState.isSuccess)
    }

    @Test
    fun `email so com espacos tambem e tratado como vazio`() {
        viewModel.onEmailChange("   ")

        viewModel.onSendResetClick()

        assertEquals("Informe o e-mail cadastrado.", viewModel.uiState.errorMessage)
        assertTrue(authRepository.passwordResetCalls.isEmpty())
    }

    @Test
    fun `envio com sucesso usa o email sem espacos e marca sucesso`() {
        viewModel.onEmailChange("  tiago@email.com ")

        viewModel.onSendResetClick()

        assertEquals(listOf("tiago@email.com"), authRepository.passwordResetCalls)
        assertTrue(viewModel.uiState.isSuccess)
        assertFalse(viewModel.uiState.isLoading)
        assertNull(viewModel.uiState.errorMessage)
    }

    @Test
    fun `falha mostra a mensagem do erro`() {
        authRepository.sendPasswordResetResult = Result.failure(Exception("Usuário não encontrado"))
        viewModel.onEmailChange("tiago@email.com")

        viewModel.onSendResetClick()

        assertEquals("Usuário não encontrado", viewModel.uiState.errorMessage)
        assertFalse(viewModel.uiState.isSuccess)
        assertFalse(viewModel.uiState.isLoading)
    }

    @Test
    fun `falha sem mensagem usa o texto padrao`() {
        authRepository.sendPasswordResetResult = Result.failure(Exception())
        viewModel.onEmailChange("tiago@email.com")

        viewModel.onSendResetClick()

        assertEquals(
            "Erro ao enviar e-mail de redefinição. Verifique o e-mail informado.",
            viewModel.uiState.errorMessage
        )
    }

    @Test
    fun `digitar o email limpa o erro anterior`() {
        viewModel.onSendResetClick()
        assertEquals("Informe o e-mail cadastrado.", viewModel.uiState.errorMessage)

        viewModel.onEmailChange("t")

        assertNull(viewModel.uiState.errorMessage)
        assertEquals("t", viewModel.uiState.email)
    }

    @Test
    fun `clearError remove a mensagem de erro`() {
        viewModel.onSendResetClick()

        viewModel.clearError()

        assertNull(viewModel.uiState.errorMessage)
    }
}
