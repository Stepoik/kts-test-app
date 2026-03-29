package ru.stepan.reddit.usercourses

import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.bind
import org.koin.dsl.module
import ru.stepan.reddit.usercourses.domain.GetFullUserCoursesUseCase
import ru.stepan.reddit.usercourses.entry.DefaultUserCoursesEntryComponent
import ru.stepan.reddit.usercourses.entry.UserCoursesEntryComponent
import ru.stepan.reddit.usercourses.main.DefaultUserCoursesComponent
import ru.stepan.reddit.usercourses.main.UserCoursesComponent

val userCoursesUiModule = module {
    factoryOf(::DefaultUserCoursesComponent) bind UserCoursesComponent::class
    factoryOf(::DefaultUserCoursesEntryComponent) bind UserCoursesEntryComponent::class

    factory<UserCoursesComponent.Factory> { DefaultUserCoursesComponent.Factory() }
    factory<UserCoursesEntryComponent.Factory> { DefaultUserCoursesEntryComponent.Factory() }

    factoryOf(::GetFullUserCoursesUseCase)
}