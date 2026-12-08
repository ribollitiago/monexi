package com.moduxi.monexi

import com.moduxi.monexi.data.repository.FakeThemeRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MainViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `isDarkMode comeca nulo enquanto ninguem observa`() {
        val viewModel = MainViewModel(FakeThemeRepository(initialDark = true))

        assertNull(viewModel.isDarkMode.value)
    }

    @Test
    fun `isDarkMode passa a refletir o tema quando observado`() = runTest {
        val theme = FakeThemeRepository(initialDark = true)
        val viewModel = MainViewModel(theme)

        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) {
            viewModel.isDarkMode.collect { }
        }
        assertEquals(true, viewModel.isDarkMode.value)

        theme.setDarkMode(false)
        assertEquals(false, viewModel.isDarkMode.value)
    }
}
