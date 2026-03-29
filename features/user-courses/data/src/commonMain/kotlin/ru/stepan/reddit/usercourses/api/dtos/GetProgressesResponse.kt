package ru.stepan.reddit.usercourses.api.dtos

import kotlinx.serialization.Serializable

@Serializable
data class GetProgressesResponse(
    val progresses: List<ProgressDto>
)
