package com.example.usertestapplication

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.runAndroidComposeUiTest
import androidx.compose.ui.test.runComposeUiTest
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import androidx.test.ext.junit.runners.AndroidJUnit4
import dagger.hilt.android.HiltAndroidApp



@RunWith(AndroidJUnit4::class)
class LoginComposeTest {

    @get:Rule
    val composeTestRule = createComposeRule()


    @Test
    fun loginScreen_initialState_displaysFieldsAndButton()  {
        composeTestRule.setContent {
           // LoginCompose(modifier = Modifier)
        }

       composeTestRule.onNodeWithText("Name").assertIsDisplayed()
        composeTestRule.onNodeWithText("password").assertIsDisplayed()
        composeTestRule.onNodeWithText("Login Click").assertIsDisplayed()
    }

    @Test
    fun myButtonTest() {
        val button = hasText("Login Click") and hasClickAction()
        composeTestRule.setContent {
            // Your composable under test
           // LoginCompose(modifier = Modifier)
        }

        // Find the button and perform a click
       composeTestRule.onNode(button).performClick()

        // Assert that a specific change occurred (e.g., text updated)
    //     composeTestRule.onNodeWithText("Login Click!").assertIsDisplayed()
    }
}
