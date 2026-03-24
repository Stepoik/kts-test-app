package ru.stepan.reddit.usercourses.main

import com.arkivanov.decompose.ComponentContext
import ru.stepan.reddit.core.ui.decompose.mvi.MVIScreenComponent

interface UserCoursesComponent : MVIScreenComponent<UserCoursesState, Unit, UserCoursesAction> {
    interface Factory {
        fun create(componentContext: ComponentContext): UserCoursesComponent
    }
}