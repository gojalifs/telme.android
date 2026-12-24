package com.hahsoft.simpan.feature.chat

import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(AndroidJUnit4::class)
@Config(sdk = [35])
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class ChatScreenTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun rendersMessagesAndTopBarActions() {
        var backClicked = false
        var settingsClicked = false
        composeTestRule.setContent {
            SimpanTheme {
                ChatScreen(
                    messages =
                        listOf(
                            ChatMessageUi(1L, "Halo dari bot", "09:41", false),
                            ChatMessageUi(2L, "Tautan video", "09:42", true),
                        ),
                    input = "",
                    onInputChange = {},
                    onSend = {},
                    onBack = { backClicked = true },
                    onOpenSettings = { settingsClicked = true },
                )
            }
        }

        composeTestRule.onNodeWithText("Halo dari bot").assertIsDisplayed()
        composeTestRule.onNodeWithText("Tautan video").assertIsDisplayed()
        composeTestRule
            .onNodeWithContentDescription("Kembali")
            .assertIsDisplayed()
            .assertHasClickAction()
            .performClick()
        composeTestRule
            .onNodeWithContentDescription("Pengaturan")
            .assertIsDisplayed()
            .assertHasClickAction()
            .performClick()

        assertTrue(backClicked)
        assertTrue(settingsClicked)
    }

    @Test
    fun sendButtonIsDisabledForBlankInput() {
        var sendClicked = false
        composeTestRule.setContent {
            SimpanTheme {
                ChatScreen(
                    messages = emptyList(),
                    input = "   ",
                    onInputChange = {},
                    onSend = { sendClicked = true },
                    onBack = {},
                    onOpenSettings = {},
                )
            }
        }

        composeTestRule.onNodeWithContentDescription("Kirim pesan").assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription("Kirim pesan").performClick()
        assertTrue(!sendClicked)
    }
}
