package com.hahsoft.simpan.core.domain.media

data class MediaItem(
    val id: Long,
    val title: String,
    val source: String,
    val duration: String,
    val sizeLabel: String,
)
