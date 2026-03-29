package ru.stepan.reddit.usercourses.api

import org.koin.dsl.module
import ru.stepan.reddit.core.data.CoreQualifiers

val userCoursesDataModule = module {
    factory<ProgressesRepository> { ProgressRepositoryImpl(get(CoreQualifiers.AUTHORIZED_KTOR_CLIENT)) }
    factory<UserCoursesRepository> { UserCoursesRepositoryImpl(get(CoreQualifiers.AUTHORIZED_KTOR_CLIENT)) }
}