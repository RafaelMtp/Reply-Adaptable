package com.example.reply.test

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import com.example.reply.R
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28], qualifiers = "w400dp-h850dp-mdpi")
class ReplyCompactTest : ReplyTestBase() {
    @Test fun navigation() = verifyNavigation(WindowWidthSizeClass.Compact, R.string.navigation_bottom)
    @Test fun restoresSelection() = verifyRestoration(WindowWidthSizeClass.Compact)
    @Test fun backReturnsToList() = verifyCompactBack()
}

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28], qualifiers = "w700dp-h900dp-mdpi")
class ReplyMediumTest : ReplyTestBase() {
    @Test fun navigation() = verifyNavigation(WindowWidthSizeClass.Medium, R.string.navigation_rail)
}

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28], qualifiers = "w1000dp-h900dp-mdpi")
class ReplyExpandedTest : ReplyTestBase() {
    @Test fun navigationAndPanels() = verifyNavigation(WindowWidthSizeClass.Expanded, R.string.navigation_drawer)
    @Test fun restoresSelection() = verifyRestoration(WindowWidthSizeClass.Expanded)
    @Test fun resizeKeepsSelection() = verifyResizeKeepsSelection()
}
