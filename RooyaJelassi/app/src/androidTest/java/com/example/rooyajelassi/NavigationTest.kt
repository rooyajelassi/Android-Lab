package com.example.rooyajelassi

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import org.junit.Rule
import org.junit.Test

class NavigationTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun app_startsAtMainMenu_afterSplash() {
        composeRule.waitUntil(timeoutMillis = 4000) {
            composeRule.onAllNodesWithText("Tunisia Heritage Quest").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithText("Tunisia Heritage Quest").assertExists()
    }
}