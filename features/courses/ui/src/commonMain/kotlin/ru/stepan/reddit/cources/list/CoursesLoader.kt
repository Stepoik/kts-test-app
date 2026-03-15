package ru.stepan.reddit.cources.list

import ru.stepan.reddit.courses.api.models.CoursePage

typealias LoaderBody = suspend (Int) -> Result<CoursePage>

abstract class CoursesLoader(
    val saveToCache: Boolean = false
) {
    abstract suspend fun getCourses(page: Int): Result<CoursePage>
}

fun CoursesLoader(saveToCache: Boolean = false, body: LoaderBody): CoursesLoader {
    return object : CoursesLoader(saveToCache) {
        override suspend fun getCourses(page: Int): Result<CoursePage> {
            return body(page)
        }
    }
}

