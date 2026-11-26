package com.example.reply.test

import androidx.activity.ComponentActivity
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasAnyAncestor
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.StateRestorationTester
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import com.example.reply.R
import com.example.reply.data.local.LocalEmailsDataProvider
import com.example.reply.ui.ReplyApp
import com.example.reply.ui.theme.ReplyTheme
import org.junit.Rule

abstract class ReplyTestBase {
    @get:Rule val composeRule = createAndroidComposeRule<ComponentActivity>()
    private val email = LocalEmailsDataProvider.allEmails[2]

    fun verifyNavigation(window: WindowWidthSizeClass, navigationId: Int) {
        composeRule.setContent { ReplyTheme { ReplyApp(windowSize = window) } }
        composeRule.onNodeWithTag(composeRule.activity.getString(navigationId)).assertIsDisplayed()
        if (window == WindowWidthSizeClass.Expanded) {
            composeRule.onNodeWithTag("email_list").assertIsDisplayed()
            composeRule.onNodeWithTag(composeRule.activity.getString(R.string.details_screen)).assertIsDisplayed()
            composeRule.onNodeWithContentDescription(composeRule.activity.getString(R.string.navigation_back)).assertDoesNotExist()
        }
    }

    fun verifyRestoration(window: WindowWidthSizeClass) {
        val restoration = StateRestorationTester(composeRule)
        restoration.setContent { ReplyTheme { ReplyApp(windowSize = window) } }
        selectThirdEmail()
        assertSelectedEmail()
        restoration.emulateSavedInstanceStateRestore()
        assertSelectedEmail()
    }

    fun verifyCompactBack() {
        composeRule.setContent { ReplyTheme { ReplyApp(windowSize = WindowWidthSizeClass.Compact) } }
        selectThirdEmail()
        composeRule.onNodeWithContentDescription(composeRule.activity.getString(R.string.navigation_back)).performClick()
        composeRule.onNodeWithTag("email_list").assertIsDisplayed()
        composeRule.onNodeWithTag(composeRule.activity.getString(R.string.details_screen)).assertDoesNotExist()
    }

    fun verifyResizeKeepsSelection() {
        val window = mutableStateOf(WindowWidthSizeClass.Expanded)
        composeRule.setContent { ReplyTheme { ReplyApp(windowSize = window.value) } }
        selectThirdEmail()
        composeRule.runOnIdle { window.value = WindowWidthSizeClass.Compact }
        assertSelectedEmail()
        composeRule.onNodeWithContentDescription(composeRule.activity.getString(R.string.navigation_back)).assertIsDisplayed()
        composeRule.runOnIdle { window.value = WindowWidthSizeClass.Expanded }
        assertSelectedEmail()
        composeRule.onNodeWithTag("email_list").assertIsDisplayed()
    }

    private fun selectThirdEmail() {
        composeRule.onNodeWithTag("email_list").performScrollToNode(hasTestTag("email_${email.id}"))
        composeRule.onNodeWithTag("email_${email.id}").performClick()
    }

    private fun assertSelectedEmail() {
        val details = composeRule.activity.getString(R.string.details_screen)
        val body = composeRule.activity.getString(email.body)
        composeRule.onNode(hasText(body) and hasAnyAncestor(hasTestTag(details)), useUnmergedTree = true).assertExists()
    }
}
