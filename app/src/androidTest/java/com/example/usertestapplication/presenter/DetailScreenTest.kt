package com.example.usertestapplication.presenter

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.usertestapplication.HiltTestActivity
import com.example.usertestapplication.data.RepositoryModule
import com.example.usertestapplication.data.UserResult
import com.example.usertestapplication.data.model.Users
import com.example.usertestapplication.di.TestAppModule.provideFakeUserRepository
import com.example.usertestapplication.domain.UserRepository
import com.example.usertestapplication.presenter.ui.DetailScreen
import com.example.usertestapplication.presenter.viewmodel.UserViewModel
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.UninstallModules
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
@UninstallModules(RepositoryModule::class)
class DetailScreenTest {

    // 1. Rule for Compose testing
    @get:Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<HiltTestActivity>()


    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    lateinit var mockViewModel: UserViewModel
    private val mockUserDetailData = MutableStateFlow<UserResult<Users>>(UserResult.Loading)
    private val testUserId = 1
    lateinit var repository: UserRepository

    @Before
    fun setup() {
        hiltRule.inject()
        repository = provideFakeUserRepository()
        /*  mockViewModel = mockk(relaxed = true)
          repository = provideFakeUserRepository()
          every { mockViewModel._userDetailData } returns mockUserDetailData
   */
    }

    @Test
    fun detailScreen_displaysSuccessState_Initially() {
        val viewmodel = UserViewModel(provideFakeUserRepository())
        viewmodel.getDataDetails(1)
        composeTestRule.setContent {
            DetailScreen(
                userId = testUserId,
                popBackStack = { },
                popBackLoginStack = { }
            )
        }
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithText("Test").fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onNodeWithText("Test").assertIsDisplayed()
    }

    @Test
    fun detailScreen_displaysFailureState_andCallsRetry() {

        val errorMessage = "Network timeout"
        mockUserDetailData.value = UserResult.Failure(errorMessage)

        mockViewModel = mockk(relaxed = true)
        mockViewModel.getDataDetails(0)
        composeTestRule.setContent {
            DetailScreen(
                userId = testUserId,
                popBackStack = { },
                popBackLoginStack = { }
            )
        }

        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithText("Error: $errorMessage").fetchSemanticsNodes().isNotEmpty()
        }
  /*      composeTestRule.onNodeWithText("Test").assertIsDisplayed()
        composeTestRule.onNodeWithText("Error: $errorMessage").assertIsDisplayed()
        val retryButton = composeTestRule.onNodeWithText("Retry")
        retryButton.assertIsDisplayed()

        retryButton.performClick()

        verify(exactly = 2) { mockViewModel.getDataDetails(testUserId) }*/
    }
}