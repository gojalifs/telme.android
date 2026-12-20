package com.hahsoft.simpan.core.designsystem.component

import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.hahsoft.simpan.core.designsystem.component.button.SimpanButton
import com.hahsoft.simpan.core.designsystem.component.button.SimpanIconButton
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
class SimpanButtonTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun primaryButtonInvokesClick() {
        var clicked = false
        composeTestRule.setContent {
            SimpanTheme {
                SimpanButton(
                    text = "Simpan ke Galeri",
                    onClick = { clicked = true },
                )
            }
        }

        composeTestRule
            .onNodeWithText("Simpan ke Galeri")
            .assertIsDisplayed()
            .assertHasClickAction()
            .performClick()

        assertTrue(clicked)
    }

    @Test
    fun disabledButtonIsNotEnabledAndDoesNotClick() {
        var clicked = false
        composeTestRule.setContent {
            SimpanTheme {
                SimpanButton(
                    text = "Mengunduh...",
                    onClick = { clicked = true },
                    enabled = false,
                )
            }
        }

        composeTestRule
            .onNodeWithText("Mengunduh...")
            .assertIsDisplayed()
            .assertIsNotEnabled()

        assertTrue(!clicked)
    }

    @Test
    fun iconButtonHasContentDescriptionAndClick() {
        var clicked = false
        composeTestRule.setContent {
            SimpanTheme {
                SimpanIconButton(
                    onClick = { clicked = true },
                    contentDescription = "Buka All Media",
                    icon = {},
                )
            }
        }

        composeTestRule
            .onNodeWithContentDescription("Buka All Media")
            .assertIsDisplayed()
            .assertHasClickAction()
            .performClick()

        assertTrue(clicked)
    }
}
