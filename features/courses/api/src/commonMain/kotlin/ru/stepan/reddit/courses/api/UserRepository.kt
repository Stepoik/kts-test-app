package ru.stepan.reddit.courses.api

import ru.stepan.reddit.courses.api.models.User

interface UserRepository {
    suspend fun getUsers(ids: List<Long>, saveToCache: Boolean): Result<List<User>>
}