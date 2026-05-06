package com.example.rooyajelassi.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class MonumentQuestion(
    val id: Int,
    @StringRes val questionText: Int,
    @DrawableRes val imageRes: Int,
    val options: List<Int>,
    val correctAnswerIndex: Int,
    val difficulty: Difficulty = Difficulty .EASY,
    val category: String = "Islamic Heritage",
    @StringRes val keyFact: Int
)

enum class Difficulty { EASY, MEDIUM, HARD }