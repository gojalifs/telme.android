package com.hahsoft.simpan.feature.media

import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme
import com.hahsoft.simpan.core.domain.media.MediaItem
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(AndroidJUnit4::class)
@Config(sdk = [35])
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class MediaScreenTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun rendersItemsAndInvokesTopBarActions() {
        var refreshClicked = false
        var backClicked = false
        composeTestRule.setContent {
            SimpanTheme {
                MediaScreen(
                    state =
                        MediaUiState(
                            items = listOf(MediaItem(1L, "TikTok Clip", "TikTok", "00:24", "14.2 MB")),
                        ),
                    onRefresh = { refreshClicked = true },
                    onBack = { backClicked = true },
                )
            }
        }

        composeTestRule.onNodeWithText("Media").assertIsDisplayed()
        composeTestRule.onNodeWithText("TikTok Clip").assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription("Muat ulang media").assertHasClickAction().performClick()
        composeTestRule.onNodeWithContentDescription("Kembali").assertHasClickAction().performClick()

        assertTrue(refreshClicked)
        assertTrue(backClicked)
    }

    @Test
    fun rendersEmptyState() {
        composeTestRule.setContent {
            SimpanTheme {
                MediaScreen(
                    state = MediaUiState(),
                    onRefresh = {},
                    onBack = {},
                )
            }
        }

        composeTestRule.onNodeWithText("Belum ada media tersimpan").assertIsDisplayed()
    }
}
