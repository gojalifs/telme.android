package com.hahsoft.simpan.core.designsystem.component

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.hahsoft.simpan.core.designsystem.component.text.SimpanText
import com.hahsoft.simpan.core.designsystem.component.text.SimpanTextStyle
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(AndroidJUnit4::class)
@Config(sdk = [35])
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class SimpanTextTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun textDisplaysWithRequestedStyle() {
        composeTestRule.setContent {
            SimpanTheme {
                SimpanText(
                    text = "simpan!",
                    style = SimpanTextStyle.DisplayMedium,
                )
            }
        }

        composeTestRule.onNodeWithText("simpan!").assertIsDisplayed()
    }
}
