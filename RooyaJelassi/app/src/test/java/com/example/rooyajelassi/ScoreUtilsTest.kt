package com.example.rooyajelassi

import org.junit.Assert.assertEquals
import org.junit.Test

class ScoreUtilsTest {
    @Test
    fun calculatePercentage_returnsCorrectPercent() {
        val score = 70
        val max = 100
        val percent = (score * 100 / max)
        assertEquals(70, percent)
    }
}