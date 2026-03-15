package ru.stepan.reddit.database

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import ru.stepan.reddit.database.daos.CoursesDao
import ru.stepan.reddit.database.daos.ReviewsDao
import ru.stepan.reddit.database.daos.UsersDao
import ru.stepan.reddit.database.entities.CourseEntity
import ru.stepan.reddit.database.entities.ReviewEntity
import ru.stepan.reddit.database.entities.UserEntity

@Database(entities = [CourseEntity::class, ReviewEntity::class, UserEntity::class], version = 1)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun getCoursesDao(): CoursesDao
    abstract fun getUsersDao(): UsersDao
    abstract fun getReviewsDao(): ReviewsDao
}

@Suppress("KotlinNoActualForExpect")
expect object AppDatabaseConstructor : RoomDatabaseConstructor<AppDatabase> {
    override fun initialize(): AppDatabase
}