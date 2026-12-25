package com.hahsoft.simpan.core.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [ChatMessageEntity::class, MediaItemEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class SimpanDatabase : RoomDatabase() {
    abstract fun chatDao(): ChatDao

    abstract fun mediaDao(): MediaDao

    companion object {
        fun create(context: Context): SimpanDatabase =
            Room
                .databaseBuilder(context, SimpanDatabase::class.java, "simpan.db")
                .build()
    }
}
