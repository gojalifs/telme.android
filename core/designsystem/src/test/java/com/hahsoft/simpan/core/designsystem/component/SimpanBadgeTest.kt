package com.hahsoft.simpan.core.designsystem.component

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.hahsoft.simpan.core.designsystem.component.badge.SimpanBadge
import com.hahsoft.simpan.core.designsystem.component.badge.SimpanBadgeTone
import com.hahsoft.simpan.core.designsystem.component.badge.SimpanDotBadge
import com.hahsoft.simpan.core.designsystem.component.badge.SimpanNumericBadge
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(AndroidJUnit4::class)
@Config(sdk = [35])
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class SimpanBadgeTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun statusBadgeDisplaysText() {
        composeTestRule.setContent {
            SimpanTheme {
                SimpanBadge(
                    text = "Saved to Gallery",
                    tone = SimpanBadgeTone.Success,
                )
            }
        }

        composeTestRule.onNodeWithText("Saved to Gallery").assertIsDisplayed()
    }

    @Test
    fun numericBadgeCapsAboveMaxCount() {
        composeTestRule.setContent {
            SimpanTheme {
                SimpanNumericBadge(count = 120)
            }
        }

        composeTestRule.onNodeWithText("99+").assertIsDisplayed()
    }

    @Test
    fun dotBadgeExposesContentDescription() {
        composeTestRule.setContent {
            SimpanTheme {
                SimpanDotBadge(contentDescription = "Terhubung")
            }
        }

        composeTestRule.onNodeWithContentDescription("Terhubung").assertIsDisplayed()
    }
}
