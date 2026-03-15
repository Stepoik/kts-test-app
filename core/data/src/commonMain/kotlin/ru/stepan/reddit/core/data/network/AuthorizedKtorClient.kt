package ru.stepan.reddit.core.data.network

import dev.lokksmith.client.Client
import dev.lokksmith.client.usecase.refreshOrReset
import io.ktor.client.HttpClient
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import kotlinx.datetime.Clock

internal fun authorizedKtorClient(clientFactory: StepikOAuthClientFactory): HttpClient {
    return HttpClient(HttpEngineFactory().createEngine()) {
        commonConfig()

        install(Auth) {
            reAuthorizeOnResponse {
                val client = clientFactory.getOrCreate()
                val tokens = client.tokens.value ?: return@reAuthorizeOnResponse true
                client.isExpired(tokens.accessToken)
            }

            bearer {
                loadTokens {
                    val client = clientFactory.getOrCreate()
                    val tokens = client.tokens.value ?: return@loadTokens null
                    if (Clock.System.now().epochSeconds > (tokens.accessToken.expiresAt ?: 0)) return@loadTokens null
                    tokens.toBearer()
                }

                refreshTokens {
                    runCatching {
                        val client = clientFactory.getOrCreate()
                        client.refreshOrReset()
                        val tokens = client.tokens.value ?: return@refreshTokens null
                        tokens.toBearer()
                    }.getOrNull()
                }
            }
        }
    }
}

private fun Client.Tokens.toBearer(): BearerTokens {
    return BearerTokens(accessToken = accessToken.token, refreshToken = refreshToken?.token)
}