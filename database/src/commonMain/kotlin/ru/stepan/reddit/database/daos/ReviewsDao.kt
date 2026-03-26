package ru.stepan.reddit.database.daos

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import ru.stepan.reddit.database.entities.ReviewEntity

@Dao
interface ReviewsDao {
    @Query("SELECT * FROM reviews WHERE id in (:ids)")
    suspend fun getReviewsByIds(ids: List<Long>): List<ReviewEntity>

    @Upsert
    suspend fun upsert(reviews: List<ReviewEntity>)

    @Query("DELETE FROM reviews")
    suspend fun clearAll()

    @Transaction
    suspend fun clearAndUpsert(reviews: List<ReviewEntity>) {
        clearAll()
        upsert(reviews)
    }
}