package ru.stepan.reddit.usercourses.domain

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import ru.stepan.reddit.courses.api.CoursesRepository
import ru.stepan.reddit.courses.api.UserRepository
import ru.stepan.reddit.courses.api.models.Course
import ru.stepan.reddit.courses.api.models.User
import ru.stepan.reddit.usercourses.api.ProgressesRepository
import ru.stepan.reddit.usercourses.api.UserCoursesRepository
import ru.stepan.reddit.usercourses.api.models.CourseProgress
import ru.stepan.reddit.usercourses.api.models.FullUserCourse
import ru.stepan.reddit.usercourses.api.models.FullUserCoursePage
import ru.stepan.reddit.usercourses.api.models.UserCoursesPage

class GetFullUserCoursesUseCase(
    private val userCoursesRepository: UserCoursesRepository,
    private val coursesRepository: CoursesRepository,
    private val progressRepository: ProgressesRepository,
    private val userRepository: UserRepository
) {
    suspend fun execute(page: Int): Result<FullUserCoursePage> = withContext(Dispatchers.Default) {
        val userCourses = userCoursesRepository.getCourses(page)
            .getOrElse { return@withContext Result.failure(it) }

        val coursesIds = userCourses.courses.map { it.course }
        val courses = coursesRepository.getCoursesByIds(coursesIds)
            .getOrElse { return@withContext Result.failure(it) }

        coroutineScope {
            val progressesJob = async {
                val progressesIds = courses.mapNotNull { it.progress }
                progressRepository.getProgresses(progressesIds)
            }

            val usersJob = async {
                val usersIds = courses.map { it.owner }
                userRepository.getUsers(usersIds, saveToCache = false)
            }
            val progresses = progressesJob.await()
                .getOrElse { return@coroutineScope Result.failure(it) }
            val users = usersJob.await()
                .getOrElse { return@coroutineScope Result.failure(it) }
            combine(userCourses, courses, progresses, users)
        }
    }

    private fun combine(
        userCourses: UserCoursesPage,
        courses: List<Course>,
        progresses: List<CourseProgress>,
        users: List<User>
    ): Result<FullUserCoursePage> {
        return runCatching {
            val coursesMap = courses.associateBy { it.id }
            val progressesMap = progresses.associateBy { it.id }
            val usersMap = users.associateBy { it.id }
            val fullCourses = userCourses.courses.map {
                val course = coursesMap[it.course]!!
                val progress = progressesMap[course.progress]
                val author = usersMap[course.owner]!!
                FullUserCourse(userCourse = it, course = course, progress = progress, author = author)
            }
            FullUserCoursePage(courses = fullCourses, nextPage = userCourses.nextPage)
        }
    }
}