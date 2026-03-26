package ru.stepan.reddit.courses.api.datasources

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import ru.stepan.reddit.core.common.result.coroutinesRunCatching
import ru.stepan.reddit.core.data.network.listParameters
import ru.stepan.reddit.courses.api.dtos.GetUsersResponse

class UsersKtorDataSource(
    private val httpClient: HttpClient
) {
    suspend fun getUsers(ids: List<Long>): Result<GetUsersResponse> {
        return coroutinesRunCatching {
            httpClient.get("users") {
                listParameters("ids[]", ids)
            }.body<GetUsersResponse>()
        }
    }
}