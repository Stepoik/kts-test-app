package ru.stepan.reddit.courses.api

import org.koin.dsl.module
import ru.stepan.reddit.core.data.CoreQualifiers

val coursesDataModule = module {
    factory<CoursesRepository> { CoursesRepositoryImpl(get(CoreQualifiers.AUTHORIZED_KTOR_CLIENT)) }
    factory<ReviewRepository> { ReviewRepositoryImpl(get(CoreQualifiers.AUTHORIZED_KTOR_CLIENT)) }
    factory<UserRepository> { UserRepositoryImpl(get(CoreQualifiers.AUTHORIZED_KTOR_CLIENT)) }
}