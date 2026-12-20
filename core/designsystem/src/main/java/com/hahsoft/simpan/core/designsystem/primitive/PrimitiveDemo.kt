package com.hahsoft.simpan.core.designsystem.primitive

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme

@Composable
fun PrimitiveDemo(modifier: Modifier = Modifier) {
    GradientCanvas(modifier = modifier) {
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .safeDrawingPadding()
                    .padding(SimpanTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.lg),
        ) {
            Text(
                text = "Liquid Glass — v1",
                style = SimpanTheme.typography.headlineLarge,
                color = SimpanTheme.colors.onBackground,
            )

            GlassSurface(
                level = GlassLevel.Subtle,
                shape = RoundedCornerShape(SimpanTheme.shapes.lg),
            ) {
                Column(
                    modifier = Modifier.padding(SimpanTheme.spacing.lg),
                    verticalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.gutterXs),
                ) {
                    Text(
                        text = "Subtle glass",
                        style = SimpanTheme.typography.titleMedium,
                        color = SimpanTheme.colors.onSurface,
                    )
                    Text(
                        text = "Translucent surface + hairline border, tanpa blur.",
                        style = SimpanTheme.typography.bodyMedium,
                        color = SimpanTheme.colors.onSurfaceVariant,
                    )
                }
            }

            GlassSurface(
                level = GlassLevel.Floating,
                shape = RoundedCornerShape(SimpanTheme.shapes.twoXl),
            ) {
                Row(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .padding(SimpanTheme.spacing.lg),
                    horizontalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.md),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier =
                            Modifier
                                .size(SimpanTheme.spacing.section)
                                .clip(CircleShape)
                                .background(SimpanTheme.colors.primary),
                    )
                    Column(
                        verticalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.gutterXs),
                    ) {
                        Text(
                            text = "Floating glass",
                            style = SimpanTheme.typography.titleMedium,
                            color = SimpanTheme.colors.onSurface,
                        )
                        Text(
                            text = "Elevasi + scrim ringan untuk elemen mengambang.",
                            style = SimpanTheme.typography.bodyMedium,
                            color = SimpanTheme.colors.onSurfaceVariant,
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "Gradient canvas: ice blue → soft lavender",
                style = SimpanTheme.typography.monoSmall,
                color = SimpanTheme.colors.onSurfaceVariant,
            )
        }
    }
}

@Preview(name = "Primitive Light", showBackground = true)
@Composable
private fun PrimitiveDemoLightPreview() {
    SimpanTheme(darkTheme = false) {
        PrimitiveDemo()
    }
}

@Preview(
    name = "Primitive Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun PrimitiveDemoDarkPreview() {
    SimpanTheme(darkTheme = true) {
        PrimitiveDemo()
    }
}
