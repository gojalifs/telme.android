package com.hahsoft.simpan.core.domain.media

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MediaUseCasesTest {
    @Test
    fun observeMediaReturnsRepositoryFlow() =
        runTest {
            val items = listOf(MediaItem(1L, "Clip", "TikTok", "00:10", "1 MB"))
            val useCase = ObserveMediaUseCase(FakeMediaRepository(items))

            assertEquals(items, useCase().first())
        }

    @Test
    fun refreshMediaDelegatesToRepository() =
        runTest {
            val repository = FakeMediaRepository(emptyList())

            RefreshMediaUseCase(repository)()

            assertTrue(repository.refreshed)
        }

    private class FakeMediaRepository(
        initial: List<MediaItem>,
    ) : MediaRepository {
        override val items = flowOf(initial)
        var refreshed = false

        override suspend fun refresh() {
            refreshed = true
        }
    }
}
