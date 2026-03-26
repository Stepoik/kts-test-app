package ru.stepan.reddit.courses.api

import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.bind
import org.koin.dsl.module
import ru.stepan.reddit.core.data.CoreQualifiers
import ru.stepan.reddit.courses.api.datasources.CoursesKtorDataSource
import ru.stepan.reddit.courses.api.datasources.ReviewKtorDataSource
import ru.stepan.reddit.courses.api.datasources.UsersKtorDataSource

val coursesDataModule = module {
    factory { CoursesKtorDataSource(get(CoreQualifiers.AUTHORIZED_KTOR_CLIENT)) }
    factory { ReviewKtorDataSource(get(CoreQualifiers.AUTHORIZED_KTOR_CLIENT)) }
    factory { UsersKtorDataSource(get(CoreQualifiers.AUTHORIZED_KTOR_CLIENT)) }

    factoryOf(::CoursesRepositoryImpl) bind CoursesRepository::class
    factoryOf(::ReviewRepositoryImpl) bind ReviewRepository::class
    factoryOf(::UserRepositoryImpl) bind UserRepository::class
}