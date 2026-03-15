package ru.stepan.reddit.profile.api.dtos

import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    @SerialName("id")
    val id: Long,
    @SerialName("full_name")
    val fullName: String,
    @SerialName("avatar")
    val avatar: String,
    @SerialName("knowledge")
    val knowledge: Long,
    @SerialName("reputation")
    val reputation: Long,
    @SerialName("join_date")
    val joinDate: Instant,
    @SerialName("followers_count")
    val followersCount: Long
)
