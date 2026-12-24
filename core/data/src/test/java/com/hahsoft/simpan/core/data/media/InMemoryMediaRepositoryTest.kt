package com.hahsoft.simpan.core.data.media

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class InMemoryMediaRepositoryTest {
    @Test
    fun initialItemsAreSeeded() =
        runTest {
            val items = InMemoryMediaRepository().items.first()
            assertEquals(3, items.size)
            assertEquals("TikTok Clip", items.first().title)
        }

    @Test
    fun refreshKeepsSeededItems() =
        runTest {
            val repository = InMemoryMediaRepository()
            val before = repository.items.first()

            repository.refresh()

            assertEquals(before, repository.items.first())
        }
}
