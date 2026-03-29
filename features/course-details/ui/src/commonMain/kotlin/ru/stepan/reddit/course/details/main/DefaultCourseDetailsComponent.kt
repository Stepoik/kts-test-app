package ru.stepan.reddit.course.details.main

import com.arkivanov.decompose.ComponentContext
import io.github.aakira.napier.Napier
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.parameter.parametersOf
import ru.stepan.reddit.core.ui.decompose.BaseScreenComponent
import ru.stepan.reddit.courses.api.CoursesRepository

class DefaultCourseDetailsComponent(
    componentContext: ComponentContext,
    private val coursesRepository: CoursesRepository,
    private val courseId: Long,
) : CourseDetailsComponent,
    BaseScreenComponent<CourseDetailsState, Unit>(
        componentContext,
        CourseDetailsState(),
        CourseDetailsState.serializer()
    ) {

    init {
        onLoadCourse()
    }

    override fun onRefresh() {
        onLoadCourse()
    }

    private fun onLoadCourse() {
        if (state.value.isLoading) return

        updateState { it.copy(isLoading = true, error = null, course = null) }
        componentScope.launch {
            coursesRepository.getCourseById(courseId)
                .onSuccess { course ->
                    updateState {
                        it.copy(
                            isLoading = false,
                            course = course.toFullCourseVO()
                        )
                    }
                }
                .onFailure {
                    Napier.e(it.message.orEmpty(), it)
                    updateState {
                        it.copy(error = Unit, isLoading = false)
                    }
                }
        }
    }

    override fun onSaveState(state: CourseDetailsState): CourseDetailsState {
        return state.copy(isLoading = false)
    }

    class Factory : CourseDetailsComponent.Factory, KoinComponent {
        override fun create(
            componentContext: ComponentContext,
            courseId: Long
        ): CourseDetailsComponent {
            return getKoin().get { parametersOf(componentContext, courseId) }
        }
    }
}