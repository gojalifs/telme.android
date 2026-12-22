package com.hahsoft.simpan.feature.chat

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data class ChatRoute(
    val conversationId: String? = null,
) : NavKey
