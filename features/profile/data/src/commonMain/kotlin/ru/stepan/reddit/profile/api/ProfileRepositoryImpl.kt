package ru.stepan.reddit.profile.api

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import ru.stepan.reddit.core.common.result.coroutinesRunCatching
import ru.stepan.reddit.profile.api.dtos.GetStepicsResponse
import ru.stepan.reddit.profile.api.mappers.toDomain
import ru.stepan.reddit.profile.api.models.Profile

class ProfileRepositoryImpl(
    private val httpClient: HttpClient
) : ProfileRepository {
    override suspend fun getProfile(): Result<Profile> {
        return coroutinesRunCatching {
            httpClient.get("stepics/1")
                .body<GetStepicsResponse>()
                .users
                .first()
                .toDomain()
        }
    }
}