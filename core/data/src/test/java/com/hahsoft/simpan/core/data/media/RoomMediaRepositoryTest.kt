package com.hahsoft.simpan.core.data.media

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.hahsoft.simpan.core.data.db.SimpanDatabase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

@RunWith(AndroidJUnit4::class)
@Config(sdk = [35])
class RoomMediaRepositoryTest {
    private lateinit var database: SimpanDatabase

    @Before
    fun setUp() {
        database =
            Room
                .inMemoryDatabaseBuilder(
                    ApplicationProvider.getApplicationContext(),
                    SimpanDatabase::class.java,
                ).allowMainThreadQueries()
                .build()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun firstCollectionSeedsMediaItems() =
        runTest {
            val items = RoomMediaRepository(database.mediaDao()).items.first()

            assertEquals(3, items.size)
            assertEquals("TikTok Clip", items.first().title)
            assertEquals("14.2 MB", items.first().sizeLabel)
        }

    @Test
    fun refreshSeedsWhenEmpty() =
        runTest {
            val repository = RoomMediaRepository(database.mediaDao())

            repository.refresh()

            assertEquals(3, repository.items.first().size)
        }

    @Test
    fun refreshDoesNotDuplicateExistingItems() =
        runTest {
            val repository = RoomMediaRepository(database.mediaDao())
            assertEquals(3, repository.items.first().size)

            repository.refresh()

            assertEquals(3, repository.items.first().size)
        }
}
