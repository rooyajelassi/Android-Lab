package com.example.rooyajelassi

import com.example.rooyajelassi.data.Difficulty
import com.example.rooyajelassi.ui.GameViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class GameViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun startGame_setsFirstQuestion() = runTest {
        val viewModel = GameViewModel()
        viewModel.startGame(Difficulty.EASY)

        val state = viewModel.uiState.value
        assertNotNull(state.currentQuestion)
    }
}