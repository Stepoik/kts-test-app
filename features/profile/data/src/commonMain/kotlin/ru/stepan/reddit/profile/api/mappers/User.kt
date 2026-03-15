package ru.stepan.reddit.profile.api.mappers

import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import ru.stepan.reddit.profile.api.dtos.UserDto
import ru.stepan.reddit.profile.api.models.Profile

fun UserDto.toDomain(): Profile {
    return Profile(
        id = id,
        fullName = fullName,
        avatar = avatar,
        knowledge = knowledge,
        reputation = reputation,
        joinDate = joinDate.toLocalDateTime(TimeZone.currentSystemDefault()),
        followersCount = followersCount
    )
}