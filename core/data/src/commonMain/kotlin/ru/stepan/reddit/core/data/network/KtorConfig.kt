package ru.stepan.reddit.core.data.network

import io.github.aakira.napier.Napier
import io.ktor.client.HttpClientConfig
import io.ktor.client.engine.HttpClientEngineConfig
import io.ktor.client.engine.HttpClientEngineFactory
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpResponseValidator
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import ru.stepan.reddit.core.api.NetworkError

internal expect class HttpEngineFactory() {
    fun createEngine(): HttpClientEngineFactory<HttpClientEngineConfig>
}

internal object KtorConfiguration {
    const val CONNECTION_TIMEOUT = 15000L
    const val REQUEST_TIMEOUT = 30000L
    const val DEFAULT_URL = "https://stepik.org/api/"
}

internal val KtorJson = Json {
    isLenient = true
    ignoreUnknownKeys = true
}

@Suppress("MagicNumber")
internal val CLIENT_ERROR_STATUSES = 400..499
@Suppress("MagicNumber")
internal val SERVER_ERROR_STATUSES = 500..599

fun <T : HttpClientEngineConfig> HttpClientConfig<T>.commonConfig() {
    defaultRequest {
        url(KtorConfiguration.DEFAULT_URL)
    }
    install(ContentNegotiation) {
        json(KtorJson)
    }
    HttpResponseValidator {
        validateResponse { response ->
            val statusCode = response.status
            if (statusCode.value in CLIENT_ERROR_STATUSES) {
                throw NetworkError("Client error ${statusCode.value}")
            }
            if (statusCode.value in SERVER_ERROR_STATUSES) {
                throw NetworkError("Server error ${statusCode.value}")
            }
        }

        handleResponseExceptionWithRequest { exception, _ ->
            Napier.e(tag = "HTTP CLIENT", message = "HTTP Exception: $exception")
            throw NetworkError(exception.message.orEmpty())
        }
    }

    defaultRequest {
        contentType(ContentType.Application.Json)
    }

    install(HttpTimeout) {
        connectTimeoutMillis = KtorConfiguration.CONNECTION_TIMEOUT
        requestTimeoutMillis = KtorConfiguration.REQUEST_TIMEOUT
    }
}