package ru.stepan.reddit.profile.api.models

import kotlinx.datetime.LocalDateTime

data class Profile(
    val id: Long,
    val fullName: String,
    val avatar: String,
    val knowledge: Long,
    val reputation: Long,
    val joinDate: LocalDateTime,
    val followersCount: Long
)
