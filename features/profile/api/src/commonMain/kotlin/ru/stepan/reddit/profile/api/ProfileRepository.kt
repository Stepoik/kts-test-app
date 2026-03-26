package ru.stepan.reddit.profile.api

import ru.stepan.reddit.profile.api.models.Profile

interface ProfileRepository {
    suspend fun getProfile(): Result<Profile>
}