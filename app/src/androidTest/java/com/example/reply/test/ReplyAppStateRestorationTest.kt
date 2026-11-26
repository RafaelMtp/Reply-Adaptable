package com.example.reply.test

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ReplyAppStateRestorationTest : ReplyTestBase() {
    @Test @TestCompactWidth
    fun compactSelectionIsRestored() = verifyRestoration(WindowWidthSizeClass.Compact)

    @Test @TestExpandedWidth
    fun expandedSelectionIsRestored() = verifyRestoration(WindowWidthSizeClass.Expanded)

    @Test @TestExpandedWidth
    fun resizeKeepsSelection() = verifyResizeKeepsSelection()
}
