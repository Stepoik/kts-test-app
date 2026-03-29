package ru.stepan.reddit.usercourses.api

import ru.stepan.reddit.usercourses.api.models.CourseProgress

interface ProgressesRepository {
    suspend fun getProgresses(ids: List<String>): Result<List<CourseProgress>>
}