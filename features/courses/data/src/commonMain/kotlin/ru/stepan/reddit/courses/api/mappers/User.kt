package ru.stepan.reddit.courses.api.mappers

import ru.stepan.reddit.courses.api.dtos.UserDto
import ru.stepan.reddit.courses.api.models.User
import ru.stepan.reddit.database.entities.UserEntity

fun UserDto.toDomain(): User {
    return User(
        id = id,
        fullName = fullName
    )
}

fun UserDto.toEntity(): UserEntity {
    return UserEntity(
        id = id,
        fullName = fullName
    )
}

fun UserEntity.toDomain(): User {
    return User(
        id = id,
        fullName = fullName
    )
}