package ru.stepan.reddit.usercourses.main.composable

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.stringResource
import ru.stepan.reddit.uikit.dimens
import ru.stepan.reddit.usercourses.main.UserCourseVO
import ru.stepan.reddit.usercourses.main.UserCoursesAction
import ru.stepan.reddit.usercourses.main.UserCoursesComponent
import ru.stepan.reddit.usercourses.main.UserCoursesError
import ru.stepan.reddit.usercourses.main.UserCoursesState
import testapp.features.user_courses.ui.generated.resources.Res
import testapp.features.user_courses.ui.generated.resources.active_courses
import testapp.features.user_courses.ui.generated.resources.empty_courses
import testapp.features.user_courses.ui.generated.resources.network_error
import testapp.features.user_courses.ui.generated.resources.unknown_error

@Composable
fun UserCoursesScreen(component: UserCoursesComponent) {
    val state = component.state.collectAsStateWithLifecycle().value
    UserCoursesScreen(state, component::sendAction)
}

@Composable
private fun UserCoursesScreen(state: UserCoursesState, onAction: (UserCoursesAction) -> Unit) {
    Scaffold { innerPadding ->
        PullToRefreshBox(
            isRefreshing = state.isRefreshing,
            onRefresh = { onAction(UserCoursesAction.Refresh()) },
            modifier = Modifier.padding(innerPadding)
                .padding(horizontal = MaterialTheme.dimens.paddings.md)
        ) {
            Column {
                Text(
                    stringResource(Res.string.active_courses),
                    style = MaterialTheme.typography.titleLarge
                )
                UserCoursesList(
                    courses = state.courses,
                    error = state.error,
                    onPinClicked = { onAction(UserCoursesAction.PinClicked(it)) },
                    onLoadNext = { onAction(UserCoursesAction.LoadNext()) },
                    isLoading = state.isLoading || state.isRefreshing
                )
            }
        }
    }
}

private const val LOAD_NEXT_THRESHOLD = 5

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun UserCoursesList(
    courses: List<UserCourseVO>,
    error: UserCoursesError?,
    onPinClicked: (Long) -> Unit,
    onLoadNext: () -> Unit,
    isLoading: Boolean
) {
    if (isLoading && courses.isEmpty()) {
        UserCoursesListSkeleton(Modifier.fillMaxSize())
    } else if (error != null && courses.isEmpty()) {
        ErrorInfo(error, modifier = Modifier.fillMaxSize())
    } else if (courses.isEmpty()) {
        EmptyCoursesInfo(Modifier.fillMaxSize())
    } else {
        val lazyState = rememberLazyListState()
        LaunchedEffect(Unit) {
            snapshotFlow {
                val lastVisibleItem = (lazyState.layoutInfo.visibleItemsInfo.size + lazyState.firstVisibleItemIndex)
                courses.size - lastVisibleItem
            }.collect {
                if (it <= LOAD_NEXT_THRESHOLD) {
                    onLoadNext()
                }
            }
        }
        LazyColumn(state = lazyState, modifier = Modifier.fillMaxHeight()) {
            items(courses, key = { it.id }) {
                Column {
                    UserCourseItem(
                        it,
                        onPinClicked = { onPinClicked(it.id) },
                        modifier = Modifier.fillMaxWidth()
                    )

                    if (it != courses.lastOrNull()) {
                        HorizontalDivider(Modifier.fillMaxWidth())
                    }
                }
            }

            if (isLoading) {
                item {
                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        LoadingIndicator()
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyCoursesInfo(modifier: Modifier = Modifier) {
    Box(
        modifier.verticalScroll(rememberScrollState()),
        contentAlignment = Alignment.Center
    ) {
        Text(
            stringResource(Res.string.empty_courses),
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun ErrorInfo(error: UserCoursesError, modifier: Modifier = Modifier) {
    Box(
        modifier.verticalScroll(rememberScrollState()),
        contentAlignment = Alignment.Center
    ) {
        Text(
            error.toText(),
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun UserCoursesError.toText(): String {
    return when (this) {
        UserCoursesError.NETWORK -> stringResource(Res.string.network_error)
        UserCoursesError.UNKNOWN -> stringResource(Res.string.unknown_error)
    }
}