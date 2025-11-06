package com.example.usertestapplication.presenter

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.usertestapplication.data.RepositoryModule
import com.example.usertestapplication.di.TestAppModule.provideFakeUserRepository
import com.example.usertestapplication.presenter.ui.ListActivity
import com.example.usertestapplication.presenter.viewmodel.UserViewModel
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.UninstallModules
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
@UninstallModules(RepositoryModule::class)
class ListActivityTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<ListActivity>()

    @Before
    fun setup() {
        hiltRule.inject()
    }

    @Test
    fun givenSuccessfulDataLoad_whenActivityLaunches_thenUserListIsDisplayed() {
        val viewmodel = UserViewModel(provideFakeUserRepository())
        viewmodel.getData()
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithText("Alice").fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onNodeWithText("Alice").assertIsDisplayed()
        composeTestRule.onNodeWithText("Bob").assertIsDisplayed()

        composeTestRule.onAllNodesWithText(
            "View Details",
            useUnmergedTree = true
        )[0].assertIsDisplayed()
    }
}
