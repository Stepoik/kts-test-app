package ru.stepan.reddit.courses.api

import ru.stepan.reddit.courses.api.datasources.UsersKtorDataSource
import ru.stepan.reddit.courses.api.mappers.toDomain
import ru.stepan.reddit.courses.api.mappers.toEntity
import ru.stepan.reddit.courses.api.models.User
import ru.stepan.reddit.database.daos.UsersDao

class UserRepositoryImpl(
    private val ktorDataSource: UsersKtorDataSource,
    private val usersDao: UsersDao
) : UserRepository {
    override suspend fun getUsers(ids: List<Long>, saveToCache: Boolean): Result<List<User>> {
        val usersResult = ktorDataSource.getUsers(ids)
        return usersResult.fold(
            onSuccess = { response ->
                val users = response.users

                if (saveToCache) {
                    val entities = users.map { it.toEntity() }
                    usersDao.clearAndUpsert(entities)
                }

                Result.success(users.map { it.toDomain() })
            },
            onFailure = { error ->

                val cached = usersDao.getUsersByIds(ids)

                if (cached.isNotEmpty()) {
                    Result.success(cached.map { it.toDomain() })
                } else {
                    Result.failure(error)
                }
            }
        )
    }
}