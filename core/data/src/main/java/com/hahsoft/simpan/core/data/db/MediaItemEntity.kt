package com.hahsoft.simpan.core.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "media_items")
data class MediaItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val source: String,
    val duration: String,
    val sizeLabel: String,
)
