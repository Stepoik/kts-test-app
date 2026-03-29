package ru.stepan.reddit.usercourses.api.dtos

import kotlinx.serialization.Serializable

@Serializable
data class ProgressDto(
    val id: String,
    val cost: Int,
    val score: Float,
)
