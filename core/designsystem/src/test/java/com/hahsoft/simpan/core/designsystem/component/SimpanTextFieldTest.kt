package com.hahsoft.simpan.core.designsystem.component

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.hahsoft.simpan.core.designsystem.component.input.SimpanTextField
import com.hahsoft.simpan.core.designsystem.component.input.SimpanTextFieldVariant
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(AndroidJUnit4::class)
@Config(sdk = [35])
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class SimpanTextFieldTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun textFieldDisplaysLabelAndHint() {
        composeTestRule.setContent {
            SimpanTheme {
                SimpanTextField(
                    value = "",
                    onValueChange = {},
                    label = "Tautan Media",
                    hint = "Mendukung link langsung.",
                    variant = SimpanTextFieldVariant.Url,
                )
            }
        }

        composeTestRule.onNodeWithText("Tautan Media").assertIsDisplayed()
        composeTestRule.onNodeWithText("Mendukung link langsung.").assertIsDisplayed()
    }

    @Test
    fun textFieldAcceptsInput() {
        var value by mutableStateOf("")
        composeTestRule.setContent {
            SimpanTheme {
                SimpanTextField(
                    value = value,
                    onValueChange = { value = it },
                    label = "Tautan Media",
                    placeholder = "Tempel tautan",
                )
            }
        }

        composeTestRule.onNode(hasSetTextAction()).performTextInput("https://tiktok.com/@simpan")
        composeTestRule.onNodeWithText("https://tiktok.com/@simpan").assertIsDisplayed()
    }
}
