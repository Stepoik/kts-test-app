package ru.stepan.reddit.database

import org.koin.core.module.Module
import org.koin.dsl.module

internal expect val platformModule: Module

val databaseModule = module {
    includes(platformModule)

    single { getRoomDatabase(get()) }
    factory { get<AppDatabase>().getCoursesDao() }
    factory { get<AppDatabase>().getReviewsDao() }
    factory { get<AppDatabase>().getUsersDao() }
}