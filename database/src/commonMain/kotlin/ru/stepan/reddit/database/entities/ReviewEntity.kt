package ru.stepan.reddit.database.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reviews")
data class ReviewEntity(
    @PrimaryKey(autoGenerate = false)
    val id: Long,
    @ColumnInfo("average")
    val average: Double,
    @ColumnInfo("count")
    val count: Int
)
