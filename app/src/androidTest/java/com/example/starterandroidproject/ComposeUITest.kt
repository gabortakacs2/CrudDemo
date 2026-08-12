package com.example.starterandroidproject

import com.example.starterandroidproject.ui.Greeting
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.assertIsDisplayed
import org.junit.Rule
import org.junit.Test

class ComposeUITest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testGreetingIsDisplayed() {
        composeTestRule.setContent {
            Greeting(name = "Test")
        }

        composeTestRule.onNodeWithText("Hello Test!").assertIsDisplayed()
    }
}
