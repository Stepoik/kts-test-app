package ru.stepan.reddit.profile.api.dtos

import kotlinx.serialization.Serializable

@Serializable
data class GetStepicsResponse(
    val users: List<UserDto>
)
