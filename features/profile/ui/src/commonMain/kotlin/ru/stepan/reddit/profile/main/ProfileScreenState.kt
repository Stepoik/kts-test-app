package ru.stepan.reddit.profile.main

import kotlinx.serialization.Serializable

@Serializable
sealed class ProfileScreenState {
    @Serializable
    class Idle : ProfileScreenState()

    @Serializable
    class Loading : ProfileScreenState()

    @Serializable
    data class Loaded(
        val fullName: String,
        val followersCount: Long,
        val avatar: String,
        val knowledge: Long,
        val reputation: Long,
        val joinDate: String
    ) : ProfileScreenState()

    @Serializable
    class Error : ProfileScreenState()
}