package com.hahsoft.simpan

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SimpanAppNavigationTest {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun navigatesFromChatToSettingsAndMediaAndBack() {
        composeTestRule.onNodeWithText("Telme").assertIsDisplayed()

        composeTestRule.onNodeWithContentDescription("Pengaturan").performClick()
        composeTestRule.onNodeWithText("Pengaturan").assertIsDisplayed()

        composeTestRule.onNodeWithText("Buka Media").performClick()
        composeTestRule.onNodeWithText("Media").assertIsDisplayed()

        composeTestRule.onNodeWithContentDescription("Kembali").performClick()
        composeTestRule.onNodeWithText("Pengaturan").assertIsDisplayed()

        composeTestRule.onNodeWithContentDescription("Kembali").performClick()
        composeTestRule.onNodeWithText("Telme").assertIsDisplayed()
    }

    @Test
    fun sendsChatMessageFromInput() {
        composeTestRule.onNode(hasSetTextAction()).performTextInput("Pesan dari androidTest")
        composeTestRule.onNodeWithContentDescription("Kirim pesan").performClick()

        composeTestRule.onNodeWithText("Pesan dari androidTest").assertIsDisplayed()
    }
}
