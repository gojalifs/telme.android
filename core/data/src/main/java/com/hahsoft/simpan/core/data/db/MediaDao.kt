package com.hahsoft.simpan.core.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MediaDao {
    @Query("SELECT * FROM media_items ORDER BY id ASC")
    fun observeAll(): Flow<List<MediaItemEntity>>

    @Query("SELECT COUNT(*) FROM media_items")
    suspend fun count(): Long

    @Insert
    suspend fun insertAll(items: List<MediaItemEntity>)
}
