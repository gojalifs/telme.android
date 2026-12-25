package com.hahsoft.simpan.core.data.media

import com.hahsoft.simpan.core.data.db.MediaDao
import com.hahsoft.simpan.core.data.db.MediaItemEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class RoomMediaRepositoryFastPathTest {
    @Test
    fun refreshWithSynchronousDaoCompletesWithoutSuspension() =
        runTest {
            val dao = SynchronousMediaDao()
            val repository = RoomMediaRepository(dao)

            repository.refresh()

            assertEquals(1, dao.countCalls)
        }

    private class SynchronousMediaDao : MediaDao {
        var countCalls = 0

        override fun observeAll(): Flow<List<MediaItemEntity>> = flowOf(emptyList())

        override suspend fun count(): Long {
            countCalls++
            return 1L
        }

        override suspend fun insertAll(items: List<MediaItemEntity>) = Unit
    }
}
