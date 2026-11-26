package com.example.reply.test

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.reply.R
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ReplyAppTest : ReplyTestBase() {
    @Test @TestCompactWidth
    fun compactNavigation() = verifyNavigation(WindowWidthSizeClass.Compact, R.string.navigation_bottom)

    @Test @TestMediumWidth
    fun mediumNavigation() = verifyNavigation(WindowWidthSizeClass.Medium, R.string.navigation_rail)

    @Test @TestExpandedWidth
    fun expandedNavigationAndPanels() = verifyNavigation(WindowWidthSizeClass.Expanded, R.string.navigation_drawer)

    @Test @TestCompactWidth
    fun compactBackReturnsToList() = verifyCompactBack()
}
