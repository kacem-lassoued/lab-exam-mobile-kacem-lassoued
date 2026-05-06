package com.example.projetmobilekacemlassoued

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class QuizNavigationTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun testNavigationFlow() {
        // Wait for Splash screen to navigate to Main Menu (2 seconds delay)
        composeTestRule.waitUntil(5000) {
            composeTestRule.onAllNodesWithText("START QUIZ").fetchSemanticsNodes().isNotEmpty()
        }

        // Click Start Quiz
        composeTestRule.onNodeWithText("START QUIZ").performClick()

        // Check if on Category Selection
        composeTestRule.onNodeWithText("Select Category").assertIsDisplayed()
        composeTestRule.onNodeWithText("Roman Landmarks").performClick()

        // Check if on Difficulty Selection
        composeTestRule.onNodeWithText("Choose Difficulty").assertIsDisplayed()
        composeTestRule.onNodeWithText("Easy").performClick()

        // Check if Quiz starts
        composeTestRule.onNodeWithText("Question 1/10").assertIsDisplayed()
    }
}
