package com.hahsoft.simpan.core.designsystem.screenshot

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.github.takahirom.roborazzi.captureRoboImage
import com.hahsoft.simpan.core.designsystem.catalog.ComponentCatalog
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(AndroidJUnit4::class)
@Config(sdk = [35], qualifiers = "w411dp-h1200dp-xhdpi")
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class ComponentCatalogScreenshotTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun catalogLight() {
        composeTestRule.setContent {
            SimpanTheme(darkTheme = false) {
                ComponentCatalog()
            }
        }

        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/catalog_light.png")
    }

    @Test
    fun catalogDark() {
        composeTestRule.setContent {
            SimpanTheme(darkTheme = true) {
                ComponentCatalog()
            }
        }

        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/catalog_dark.png")
    }

    @Test
    fun catalogRtl() {
        composeTestRule.setContent {
            SimpanTheme(darkTheme = false) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    ComponentCatalog()
                }
            }
        }

        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/catalog_rtl.png")
    }

    @Test
    fun catalogFontScale() {
        composeTestRule.setContent {
            SimpanTheme(darkTheme = false) {
                val density = LocalDensity.current
                CompositionLocalProvider(
                    LocalDensity provides
                        Density(
                            density = density.density,
                            fontScale = 1.3f,
                        ),
                ) {
                    ComponentCatalog()
                }
            }
        }

        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/catalog_font_scale.png")
    }
}
