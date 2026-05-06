package com.example.rooyajelassi.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rooyajelassi.data.Difficulty
import com.example.rooyajelassi.data.IslamicHeritageData
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.math.min

class GameViewModel : ViewModel() {

    private var questionPool = emptyList<com.example.rooyajelassi.data.MonumentQuestion>()
    private var currentIndex = 0
    private var timerJob: Job? = null

    private val POINTS_PER_CORRECT = 10
    private val QUESTION_TIME = 15
    private val FEEDBACK_DELAY_MS = 2000L

    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    fun startGame(difficulty: Difficulty) {
        val filtered = IslamicHeritageData.questions.filter { it.difficulty == difficulty }
        questionPool = filtered.shuffled()
        val total = min(15, questionPool.size)
        if (total == 0) return

        currentIndex = 0
        _uiState.value = GameUiState(
            currentQuestion = questionPool[currentIndex],
            currentQuestionCount = 1,
            totalQuestions = total,
            score = 0,
            isGameOver = false,
            isAnswerWrong = false,
            selectedAnswerIndex = null,
            selectedDifficulty = difficulty,
            timeLeft = QUESTION_TIME,
            showAnswerFeedback = false,
            isAnswerCorrect = false
        )
        startTimer()
    }

    fun selectAnswer(selectedIndex: Int) {
        _uiState.update { it.copy(selectedAnswerIndex = selectedIndex) }
    }

    fun submitAnswer() {
        val selected = _uiState.value.selectedAnswerIndex ?: return
        checkUserAnswer(selected)
    }

    private fun checkUserAnswer(selectedIndex: Int) {
        val currentQuestion = questionPool[currentIndex]
        timerJob?.cancel()

        if (selectedIndex == currentQuestion.correctAnswerIndex) {
            val updatedScore = _uiState.value.score + POINTS_PER_CORRECT
            _uiState.update {
                it.copy(
                    score = updatedScore,
                    showAnswerFeedback = true,
                    isAnswerCorrect = true,
                    isAnswerWrong = false
                )
            }
        } else {
            _uiState.update {
                it.copy(
                    isAnswerWrong = true,
                    showAnswerFeedback = true,
                    isAnswerCorrect = false
                )
            }
        }

        viewModelScope.launch {
            delay(FEEDBACK_DELAY_MS)
            updateGameState(_uiState.value.score)
        }
    }

    fun skipQuestion() {
        updateGameState(_uiState.value.score)
    }

    private fun updateGameState(updatedScore: Int) {
        timerJob?.cancel()

        val maxQuestions = min(15, questionPool.size)
        val isLastQuestion = currentIndex == maxQuestions - 1

        if (isLastQuestion) {
            _uiState.update {
                it.copy(
                    score = updatedScore,
                    isGameOver = true,
                    isAnswerWrong = false,
                    showAnswerFeedback = false
                )
            }
        } else {
            currentIndex++
            _uiState.update {
                it.copy(
                    currentQuestion = questionPool[currentIndex],
                    currentQuestionCount = it.currentQuestionCount + 1,
                    score = updatedScore,
                    isAnswerWrong = false,
                    selectedAnswerIndex = null,
                    timeLeft = QUESTION_TIME,
                    showAnswerFeedback = false,
                    isAnswerCorrect = false
                )
            }
            startTimer()
        }
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            for (time in QUESTION_TIME downTo 1) {
                _uiState.update { it.copy(timeLeft = time) }
                delay(1000)
            }
            skipQuestion()
        }
    }
}