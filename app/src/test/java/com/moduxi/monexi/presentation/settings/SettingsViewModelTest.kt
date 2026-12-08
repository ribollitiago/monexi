package com.moduxi.monexi.presentation.settings

import com.moduxi.monexi.MainDispatcherRule
import com.moduxi.monexi.data.repository.FakeAuthRepository
import com.moduxi.monexi.data.repository.FakePrivacyRepository
import com.moduxi.monexi.data.repository.FakeThemeRepository
import com.moduxi.monexi.data.repository.FakeTransactionRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class SettingsViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var themeRepository: FakeThemeRepository
    private lateinit var privacyRepository: FakePrivacyRepository
    private lateinit var authRepository: FakeAuthRepository
    private lateinit var transactionRepository: FakeTransactionRepository

    @Before
    fun setUp() {
        themeRepository = FakeThemeRepository()
        privacyRepository = FakePrivacyRepository()
        authRepository = FakeAuthRepository()
        transactionRepository = FakeTransactionRepository()
    }

    private fun createViewModel() = SettingsViewModel(
        themeRepository,
        privacyRepository,
        authRepository,
        transactionRepository
    )

    @Test
    fun `estado inicial usa tema claro e biometria desligada`() {
        val viewModel = createViewModel()

        assertFalse(viewModel.uiState.value.isDarkTheme)
        assertFalse(viewModel.uiState.value.isBiometricEnabled)
        assertNull(viewModel.uiState.value.userEmail)
    }

    @Test
    fun `estado reflete as preferencias ja salvas`() {
        themeRepository = FakeThemeRepository(initialDark = true)
        privacyRepository = FakePrivacyRepository(biometricEnabled = true)

        val viewModel = createViewModel()

        assertTrue(viewModel.uiState.value.isDarkTheme)
        assertTrue(viewModel.uiState.value.isBiometricEnabled)
    }

    @Test
    fun `toggleTheme liga e desliga o tema escuro`() {
        val viewModel = createViewModel()

        viewModel.toggleTheme(true)
        assertTrue(viewModel.uiState.value.isDarkTheme)

        viewModel.toggleTheme(false)
        assertFalse(viewModel.uiState.value.isDarkTheme)
    }

    @Test
    fun `toggleBiometric liga e desliga a biometria`() {
        val viewModel = createViewModel()

        viewModel.toggleBiometric(true)
        assertTrue(viewModel.uiState.value.isBiometricEnabled)

        viewModel.toggleBiometric(false)
        assertFalse(viewModel.uiState.value.isBiometricEnabled)
    }

    @Test
    fun `trocar o tema nao altera a biometria`() {
        val viewModel = createViewModel()

        viewModel.toggleTheme(true)

        assertTrue(viewModel.uiState.value.isDarkTheme)
        assertFalse(viewModel.uiState.value.isBiometricEnabled)
    }

    @Test
    fun `logout limpa os dados locais antes de sair e avisa o chamador`() {
        var clearCallsWhenSignedOut = -1
        authRepository.onSignOut = { clearCallsWhenSignedOut = transactionRepository.clearLocalDataCalls }
        var loggedOut = false
        val viewModel = createViewModel()

        viewModel.logout { loggedOut = true }

        assertEquals(1, transactionRepository.clearLocalDataCalls)
        assertEquals(1, authRepository.signOutCalls)
        // os dados locais ja tinham sido limpos quando o signOut aconteceu
        assertEquals(1, clearCallsWhenSignedOut)
        assertTrue(loggedOut)
    }
}
