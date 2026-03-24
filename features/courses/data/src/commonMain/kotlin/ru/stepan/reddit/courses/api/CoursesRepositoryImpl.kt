package ru.stepan.reddit.courses.api

import ru.stepan.reddit.core.data.network.models.nextPage
import ru.stepan.reddit.courses.api.datasources.CoursesKtorDataSource
import ru.stepan.reddit.courses.api.mappers.toDomain
import ru.stepan.reddit.courses.api.mappers.toEntity
import ru.stepan.reddit.courses.api.models.Course
import ru.stepan.reddit.courses.api.models.CoursePage
import ru.stepan.reddit.database.daos.CoursesDao

class CoursesRepositoryImpl(
    private val ktorDataSource: CoursesKtorDataSource,
    private val coursesDao: CoursesDao
) : CoursesRepository {
    override suspend fun getRecommendations(page: Int, saveToCache: Boolean): Result<CoursePage> {
        val recommendationsResult = ktorDataSource.getRecommendations(page)
        return recommendationsResult.fold(
            onSuccess = { response ->
                getCoursesByIds(
                    ids = response.courses.flatMap { it.courses },
                    saveToCache = saveToCache
                ).map {
                    CoursePage(courses = it, nextPage = response.meta.nextPage)
                }
            },
            onFailure = {
                val coursesFromCache = coursesDao.getAllCourses()
                if (coursesFromCache.isEmpty()) {
                    return Result.failure(it)
                }
                val domainCourses = coursesFromCache.map { it.toDomain() }
                return Result.success(CoursePage(domainCourses, nextPage = null))
            }
        )
    }

    override suspend fun findCourses(
        query: String,
        page: Int
    ): Result<CoursePage> {
        return ktorDataSource.findCourses(query = query, page = page).fold(
            onSuccess = { response ->
                getCoursesByIds(
                    ids = response.searchResults.map { it.course },
                    saveToCache = false
                ).map {
                    CoursePage(courses = it, nextPage = response.meta.nextPage)
                }
            },
            onFailure = {
                return Result.failure(it)
            }
        )
    }

    override suspend fun getCourseById(id: Long): Result<Course> {
        return runCatching {
            getCoursesByIds(ids = listOf(id), saveToCache = false).getOrThrow().first()
        }
    }

    override suspend fun getCoursesByIds(ids: List<Long>): Result<List<Course>> {
        return getCoursesByIds(ids = ids, saveToCache = false)
    }

    private suspend fun getCoursesByIds(
        ids: List<Long>,
        saveToCache: Boolean
    ): Result<List<Course>> {
        val coursesResult = ktorDataSource.getCoursesByIds(ids)
        return coursesResult.fold(
            onSuccess = { response ->
                if (saveToCache) {
                    val entities = response.courses.map { it.toEntity() }
                    coursesDao.clearAndUpsert(entities.reversed())
                }
                Result.success(response.courses.map { it.toDomain() })
            },
            onFailure = { error ->
                val cached = coursesDao.getCoursesByIds(ids)

                if (cached.isNotEmpty()) {
                    Result.success(cached.map { it.toDomain() })
                } else {
                    Result.failure(error)
                }
            }
        )
    }
}