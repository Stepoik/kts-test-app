package ru.stepan.reddit.profile.api

import org.koin.dsl.module
import ru.stepan.reddit.core.data.CoreQualifiers

val profileDataModule = module {
    factory<ProfileRepository> { ProfileRepositoryImpl(get(CoreQualifiers.AUTHORIZED_KTOR_CLIENT)) }
}