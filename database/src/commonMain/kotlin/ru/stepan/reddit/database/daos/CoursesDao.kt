package ru.stepan.reddit.database.daos

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import ru.stepan.reddit.database.entities.CourseEntity
import ru.stepan.reddit.database.entities.UserEntity

@Dao
interface CoursesDao {
    @Query("SELECT * FROM courses WHERE id in (:ids)")
    suspend fun getCoursesByIds(ids: List<Long>): List<CourseEntity>

    @Query("SELECT * FROM courses")
    suspend fun getAllCourses(): List<CourseEntity>

    @Upsert
    suspend fun upsert(courses: List<CourseEntity>)

    @Query("DELETE FROM users")
    suspend fun clearAll()

    @Transaction
    suspend fun clearAndUpsert(courses: List<CourseEntity>) {
        clearAll()
        upsert(courses)
    }
}