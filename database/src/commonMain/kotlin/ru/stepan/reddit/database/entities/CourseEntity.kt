package ru.stepan.reddit.database.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "courses")
data class CourseEntity(
    @PrimaryKey(autoGenerate = false)
    val id: Long,
    @ColumnInfo(name = "title")
    val title: String,
    @ColumnInfo(name = "summary")
    val summary: String,
    @ColumnInfo(name = "description")
    val description: String,
    @ColumnInfo(name = "acquired_skills")
    val acquiredSkills: String,
    @ColumnInfo("cover")
    val cover: String,
    @ColumnInfo("owner")
    val owner: Long,
    @ColumnInfo("authors")
    val authors: String, // Специально сделал не как отдельную таблицу связи Course-User, не уверен что нужна
    @ColumnInfo("review_id")
    val reviewId: Long,
    @ColumnInfo("is_in_wishlist")
    val isInWishlist: Boolean,
    @ColumnInfo("display_price")
    val displayPrice: String,
    @ColumnInfo("display_discount_price")
    val displayDiscountPrice: String?,
    @ColumnInfo("learners_count")
    val learnersCount: Int,
    @ColumnInfo("time_to_complete_seconds")
    val timeToCompleteSeconds: Long?,
    @ColumnInfo("with_certificate")
    val withCertificate: Boolean,
    @ColumnInfo("progress")
    val progress: String?,
    @ColumnInfo("is_enabled")
    val isEnabled: Boolean
)