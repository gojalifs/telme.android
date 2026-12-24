package com.hahsoft.simpan.feature.settings

import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme
import com.hahsoft.simpan.core.domain.settings.VideoQuality
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(AndroidJUnit4::class)
@Config(sdk = [35])
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class SettingsScreenTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun rendersSettingsAndInvokesCallbacks() {
        var backClicked = false
        var mediaClicked = false
        var selectedQuality: VideoQuality? = null
        composeTestRule.setContent {
            SimpanTheme {
                SettingsScreen(
                    state = SettingsUiState(),
                    onAutoSaveChange = {},
                    onVideoQualityChange = { selectedQuality = it },
                    onDarkThemeChange = {},
                    onOpenMedia = { mediaClicked = true },
                    onBack = { backClicked = true },
                )
            }
        }

        composeTestRule.onNodeWithText("Pengaturan").assertIsDisplayed()
        composeTestRule.onNodeWithText("Simpan otomatis").assertIsDisplayed()
        composeTestRule.onNodeWithText("Kualitas video").assertIsDisplayed()
        composeTestRule.onNodeWithText("Tema gelap").assertIsDisplayed()
        composeTestRule.onNodeWithText("720p").assertHasClickAction().performClick()
        composeTestRule
            .onNodeWithText("Buka Media")
            .performScrollTo()
            .assertHasClickAction()
            .performClick()
        composeTestRule.onNodeWithContentDescription("Kembali").assertHasClickAction().performClick()

        assertEquals(VideoQuality.Quality720p, selectedQuality)
        assertTrue(mediaClicked)
        assertTrue(backClicked)
    }
}
