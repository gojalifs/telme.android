package com.hahsoft.simpan.core.domain.settings

enum class VideoQuality {
    Quality720p,
    Quality1080p,
}

data class Settings(
    val autoSave: Boolean = true,
    val videoQuality: VideoQuality = VideoQuality.Quality1080p,
    val darkTheme: Boolean = false,
)
