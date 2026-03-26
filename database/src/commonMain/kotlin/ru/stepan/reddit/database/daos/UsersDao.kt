package ru.stepan.reddit.database.daos

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import ru.stepan.reddit.database.entities.UserEntity

@Dao
interface UsersDao {
    @Query("SELECT * FROM users WHERE id in (:ids)")
    suspend fun getUsersByIds(ids: List<Long>): List<UserEntity>

    @Upsert
    suspend fun upsert(users: List<UserEntity>)

    @Query("DELETE FROM users")
    suspend fun clearAll()

    @Transaction
    suspend fun clearAndUpsert(users: List<UserEntity>) {
        clearAll()
        upsert(users)
    }
}