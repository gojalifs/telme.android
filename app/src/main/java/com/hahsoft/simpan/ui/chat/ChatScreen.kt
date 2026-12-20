package com.hahsoft.simpan.ui.chat

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.outlined.Link
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import com.hahsoft.simpan.core.designsystem.component.badge.SimpanDotBadge
import com.hahsoft.simpan.core.designsystem.component.button.SimpanIconButton
import com.hahsoft.simpan.core.designsystem.component.input.SimpanTextField
import com.hahsoft.simpan.core.designsystem.component.input.SimpanTextFieldVariant
import com.hahsoft.simpan.core.designsystem.component.text.SimpanText
import com.hahsoft.simpan.core.designsystem.component.text.SimpanTextStyle
import com.hahsoft.simpan.core.designsystem.primitive.GlassLevel
import com.hahsoft.simpan.core.designsystem.primitive.GlassSurface
import com.hahsoft.simpan.core.designsystem.primitive.GradientCanvas
import com.hahsoft.simpan.core.designsystem.primitive.hairlineBorder
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme
import java.time.LocalTime
import java.time.format.DateTimeFormatter

data class ChatMessage(
    val id: Long,
    val text: String,
    val timestamp: String,
    val isOutgoing: Boolean,
)

private val SampleMessages =
    listOf(
        ChatMessage(
            id = 1L,
            text = "Halo! Tempel tautan TikTok, X, atau Instagram di bawah ya.",
            timestamp = "09:41",
            isOutgoing = false,
        ),
        ChatMessage(
            id = 2L,
            text = "https://www.tiktok.com/@simpan/video/123",
            timestamp = "09:42",
            isOutgoing = true,
        ),
        ChatMessage(
            id = 3L,
            text = "Tautan diterima. Video 1080p sedang disiapkan.",
            timestamp = "09:42",
            isOutgoing = false,
        ),
        ChatMessage(
            id = 4L,
            text = "Siap, simpan otomatis ke galeri ya.",
            timestamp = "09:43",
            isOutgoing = true,
        ),
    )

private val TimeFormatter = DateTimeFormatter.ofPattern("HH:mm")

@Composable
fun ChatRoute(modifier: Modifier = Modifier) {
    var input by rememberSaveable { mutableStateOf("") }
    var messages by remember { mutableStateOf(SampleMessages) }

    ChatScreen(
        messages = messages,
        input = input,
        onInputChange = { input = it },
        onSend = {
            val text = input.trim()
            if (text.isNotEmpty()) {
                messages = messages +
                    ChatMessage(
                        id = (messages.maxOfOrNull { it.id } ?: 0L) + 1L,
                        text = text,
                        timestamp = LocalTime.now().format(TimeFormatter),
                        isOutgoing = true,
                    )
                input = ""
            }
        },
        onBack = {},
        modifier = modifier,
    )
}

@Composable
fun ChatScreen(
    messages: List<ChatMessage>,
    input: String,
    onInputChange: (String) -> Unit,
    onSend: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    GradientCanvas(modifier = modifier.fillMaxSize()) {
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .imePadding(),
        ) {
            ChatTopBar(onBack = onBack)
            LazyColumn(
                modifier =
                    Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                contentPadding =
                    PaddingValues(
                        start = SimpanTheme.spacing.pageMargin,
                        end = SimpanTheme.spacing.pageMargin,
                        top = SimpanTheme.spacing.lg,
                        bottom = SimpanTheme.spacing.lg,
                    ),
                verticalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.sm),
            ) {
                items(messages, key = { it.id }) { message ->
                    ChatBubble(message = message)
                }
            }
            ChatInputBar(
                value = input,
                onValueChange = onInputChange,
                onSend = onSend,
            )
        }
    }
}

@Composable
private fun ChatTopBar(onBack: () -> Unit) {
    val colors = SimpanTheme.colors
    val spacing = SimpanTheme.spacing

    GlassSurface(
        modifier = Modifier.fillMaxWidth(),
        level = GlassLevel.Floating,
        shape =
            RoundedCornerShape(
                bottomStart = SimpanTheme.shapes.xl,
                bottomEnd = SimpanTheme.shapes.xl,
            ),
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = spacing.pageMargin, vertical = spacing.sm),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(spacing.md),
        ) {
            SimpanIconButton(
                onClick = onBack,
                contentDescription = "Kembali",
                icon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = null,
                    )
                },
            )
            Box(
                modifier =
                    Modifier
                        .size(SimpanTheme.sizes.iconButton)
                        .clip(CircleShape)
                        .background(colors.primaryContainer),
                contentAlignment = Alignment.Center,
            ) {
                SimpanText(
                    text = "T",
                    style = SimpanTextStyle.TitleMedium,
                    color = colors.onPrimaryContainer,
                )
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(spacing.gutterXs),
            ) {
                SimpanText(
                    text = "Telme",
                    style = SimpanTextStyle.TitleMedium,
                    color = colors.onSurface,
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(spacing.gutterXs),
                ) {
                    SimpanDotBadge(
                        color = colors.primary,
                        contentDescription = "Aktif",
                    )
                    SimpanText(
                        text = "Aktif sekarang",
                        style = SimpanTextStyle.LabelSmall,
                        color = colors.onSurfaceVariant,
                    )
                }
            }
            SimpanIconButton(
                onClick = {},
                contentDescription = "Cari pesan",
                icon = {
                    Icon(
                        imageVector = Icons.Outlined.Search,
                        contentDescription = null,
                    )
                },
            )
        }
    }
}

@Composable
private fun ChatBubble(
    message: ChatMessage,
    modifier: Modifier = Modifier,
) {
    val colors = SimpanTheme.colors
    val spacing = SimpanTheme.spacing
    val shapes = SimpanTheme.shapes
    val containerColor =
        if (message.isOutgoing) {
            colors.outgoingBubble
        } else {
            colors.incomingBubble
        }
    val contentColor =
        if (message.isOutgoing) {
            colors.onOutgoingBubble
        } else {
            colors.onIncomingBubble
        }
    val shape =
        RoundedCornerShape(
            topStart = shapes.xl,
            topEnd = shapes.xl,
            bottomStart = if (message.isOutgoing) shapes.sm else shapes.xl,
            bottomEnd = if (message.isOutgoing) shapes.xl else shapes.sm,
        )

    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = if (message.isOutgoing) Alignment.CenterEnd else Alignment.CenterStart,
    ) {
        Column(
            modifier =
                Modifier
                    .widthIn(max = SimpanTheme.sizes.bubbleMaxWidth)
                    .clip(shape)
                    .background(containerColor)
                    .hairlineBorder(
                        color = colors.outline.copy(alpha = SimpanTheme.glass.borderAlpha),
                        shape = shape,
                    ).padding(horizontal = spacing.md, vertical = spacing.sm),
            verticalArrangement = Arrangement.spacedBy(spacing.gutterXs),
        ) {
            SimpanText(
                text = message.text,
                style = SimpanTextStyle.BodyLarge,
                color = contentColor,
            )
            SimpanText(
                text = message.timestamp,
                style = SimpanTextStyle.MonoSmall,
                color = contentColor,
                modifier =
                    Modifier.align(
                        if (message.isOutgoing) Alignment.End else Alignment.Start,
                    ),
            )
        }
    }
}

@Composable
private fun ChatInputBar(
    value: String,
    onValueChange: (String) -> Unit,
    onSend: () -> Unit,
) {
    val spacing = SimpanTheme.spacing

    GlassSurface(
        modifier = Modifier.fillMaxWidth(),
        level = GlassLevel.Floating,
        shape =
            RoundedCornerShape(
                topStart = SimpanTheme.shapes.xl,
                topEnd = SimpanTheme.shapes.xl,
            ),
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = spacing.pageMargin, vertical = spacing.sm),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.spacedBy(spacing.sm),
        ) {
            SimpanTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.weight(1f),
                placeholder = "Tulis pesan...",
                variant = SimpanTextFieldVariant.Pill,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Link,
                        contentDescription = null,
                    )
                },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(onSend = { onSend() }),
            )
            SimpanIconButton(
                onClick = onSend,
                contentDescription = "Kirim pesan",
                enabled = value.isNotBlank(),
                icon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.Send,
                        contentDescription = null,
                    )
                },
            )
        }
    }
}

@Preview(name = "Chat Light", showBackground = true)
@Composable
private fun ChatScreenLightPreview() {
    SimpanTheme(darkTheme = false) {
        ChatScreen(
            messages = SampleMessages,
            input = "",
            onInputChange = {},
            onSend = {},
            onBack = {},
        )
    }
}

@Preview(
    name = "Chat Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun ChatScreenDarkPreview() {
    SimpanTheme(darkTheme = true) {
        ChatScreen(
            messages = SampleMessages,
            input = "",
            onInputChange = {},
            onSend = {},
            onBack = {},
        )
    }
}
