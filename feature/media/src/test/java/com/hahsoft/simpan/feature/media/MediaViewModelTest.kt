package com.hahsoft.simpan.feature.media
import com.hahsoft.simpan.core.domain.media.MediaItem
import com.hahsoft.simpan.core.domain.media.MediaRepository
import com.hahsoft.simpan.core.domain.media.ObserveMediaUseCase
import com.hahsoft.simpan.core.domain.media.RefreshMediaUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MediaViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = FakeMediaRepository()

    private fun createViewModel() =
        MediaViewModel(
            observeMedia = ObserveMediaUseCase(repository),
            refreshMedia = RefreshMediaUseCase(repository),
        )

    @Test
    fun reflectsItemsFromRepository() =
        runTest {
            val viewModel = createViewModel()
            advanceUntilIdle()

            assertEquals(repository.items.first(), viewModel.uiState.value.items)
            assertFalse(viewModel.uiState.value.isRefreshing)
        }

    @Test
    fun onRefreshResetsRefreshingFlag() =
        runTest {
            val viewModel = createViewModel()
            advanceUntilIdle()

            viewModel.onRefresh()
            advanceUntilIdle()

            assertEquals(1, repository.refreshCount)
            assertFalse(viewModel.uiState.value.isRefreshing)
        }

    private class FakeMediaRepository : MediaRepository {
        private val _items =
            MutableStateFlow(
                listOf(MediaItem(1L, "TikTok Clip", "TikTok", "00:24", "14.2 MB")),
            )
        override val items: Flow<List<MediaItem>> = _items.asStateFlow()
        var refreshCount = 0

        override suspend fun refresh() {
            refreshCount++
        }
    }
}
