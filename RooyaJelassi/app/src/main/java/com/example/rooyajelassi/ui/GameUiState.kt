package com.example.rooyajelassi.ui

import com.example.rooyajelassi.data.Difficulty
import com.example.rooyajelassi.data.MonumentQuestion

data class GameUiState(
    val currentQuestion: MonumentQuestion? = null,
    val currentQuestionCount: Int = 1,
    val totalQuestions: Int = 0,
    val score: Int = 0,
    val isGameOver: Boolean = false,
    val isAnswerWrong: Boolean = false,
    val selectedAnswerIndex: Int? = null,
    val selectedDifficulty: Difficulty = Difficulty.EASY,
    val timeLeft: Int = 15,
    val showAnswerFeedback: Boolean = false,
    val isAnswerCorrect: Boolean = false
)