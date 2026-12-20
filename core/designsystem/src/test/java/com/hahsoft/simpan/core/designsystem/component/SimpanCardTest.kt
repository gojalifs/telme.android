package com.hahsoft.simpan.core.designsystem.component

import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.hahsoft.simpan.core.designsystem.component.card.SimpanCard
import com.hahsoft.simpan.core.designsystem.component.card.SimpanInteractiveCard
import com.hahsoft.simpan.core.designsystem.component.text.SimpanText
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
class SimpanCardTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun elevatedCardDisplaysContent() {
        composeTestRule.setContent {
            SimpanTheme {
                SimpanCard {
                    SimpanText(text = "Video Siap Disimpan")
                }
            }
        }

        composeTestRule.onNodeWithText("Video Siap Disimpan").assertIsDisplayed()
    }

    @Test
    fun interactiveCardInvokesClick() {
        var clicked = false
        composeTestRule.setContent {
            SimpanTheme {
                SimpanInteractiveCard(
                    title = "TikTok Clip",
                    meta = "00:24",
                    onClick = { clicked = true },
                )
            }
        }

        composeTestRule
            .onNodeWithText("TikTok Clip")
            .assertIsDisplayed()
            .assertHasClickAction()
            .performClick()

        assertTrue(clicked)
    }

    @Test
    fun disabledInteractiveCardIsNotEnabled() {
        composeTestRule.setContent {
            SimpanTheme {
                SimpanInteractiveCard(
                    title = "Disabled Clip",
                    meta = "00:10",
                    onClick = {},
                    enabled = false,
                )
            }
        }

        composeTestRule
            .onNodeWithText("Disabled Clip")
            .assertIsDisplayed()
            .assertIsNotEnabled()
    }
}
