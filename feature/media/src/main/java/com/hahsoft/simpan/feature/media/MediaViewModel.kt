package com.hahsoft.simpan.feature.media

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hahsoft.simpan.core.domain.media.MediaItem
import com.hahsoft.simpan.core.domain.media.ObserveMediaUseCase
import com.hahsoft.simpan.core.domain.media.RefreshMediaUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class MediaUiState(
    val items: List<MediaItem> = emptyList(),
    val isRefreshing: Boolean = false,
)

class MediaViewModel(
    observeMedia: ObserveMediaUseCase,
    private val refreshMedia: RefreshMediaUseCase,
) : ViewModel() {
    private val isRefreshing = MutableStateFlow(false)

    val uiState: StateFlow<MediaUiState> =
        combine(observeMedia(), isRefreshing) { items, refreshing ->
            MediaUiState(items = items, isRefreshing = refreshing)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = MediaUiState(),
        )

    fun onRefresh() {
        viewModelScope.launch {
            isRefreshing.value = true
            try {
                refreshMedia()
            } finally {
                isRefreshing.value = false
            }
        }
    }
}
