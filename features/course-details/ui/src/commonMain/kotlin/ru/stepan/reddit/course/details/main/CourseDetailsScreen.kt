package ru.stepan.reddit.course.details.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import de.charlex.compose.htmltext.material.HtmlText
import org.jetbrains.compose.resources.stringResource
import ru.stepan.reddit.uikit.components.VerticalSpacer
import ru.stepan.reddit.uikit.dimens
import ru.stepan.reddit.uikit.icons.Check
import ru.stepan.reddit.uikit.icons.Icons
import testapp.features.course_details.ui.generated.resources.Res
import testapp.features.course_details.ui.generated.resources.about_course
import testapp.features.course_details.ui.generated.resources.acquired_skills
import testapp.features.course_details.ui.generated.resources.error
import testapp.features.course_details.ui.generated.resources.reload

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun CourseDetailsScreen(component: CourseDetailsComponent) {
    val state = component.state.collectAsStateWithLifecycle().value

    Scaffold { innerPadding ->
        if (state.isLoading) {
            Box(
                modifier = Modifier.padding(innerPadding).fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                LoadingIndicator()
            }
        } else if (state.course != null) {
            CourseInfo(
                course = state.course,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding.calculateBottomPadding())
            )
        } else if (state.error != null) {
            ErrorInfo(
                onReload = component::onRefresh,
                modifier = Modifier.padding(innerPadding).fillMaxSize()
            )
        }
    }
}

@Composable
private fun ErrorInfo(onReload: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            MaterialTheme.dimens.paddings.md,
            alignment = Alignment.CenterVertically
        )
    ) {
        Text(
            stringResource(Res.string.error),
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center
        )
        Button(onClick = onReload) {
            Text(stringResource(Res.string.reload))
        }
    }
}

@Composable
private fun CourseInfo(course: FullCourseVO, modifier: Modifier = Modifier) {
    Column(modifier.verticalScroll(rememberScrollState())) {
        SummaryBlock(course, modifier = Modifier.fillMaxWidth())
        VerticalSpacer(MaterialTheme.dimens.paddings.xl)
        AcquiredSkillsBlock(course.acquiredSkills)
        VerticalSpacer(MaterialTheme.dimens.paddings.xxxl)
        AboutBlock(course.description)
    }
}

@Composable
private fun SummaryBlock(course: FullCourseVO, modifier: Modifier = Modifier) {
    Column(
        modifier.background(MaterialTheme.colorScheme.primaryFixed)
            .statusBarsPadding()
            .padding(
                top = MaterialTheme.dimens.paddings.xxxxl,
                bottom = MaterialTheme.dimens.paddings.xxxxl
            )
            .padding(horizontal = MaterialTheme.dimens.paddings.xl)
    ) {
        val textColor = MaterialTheme.colorScheme.onPrimaryFixed
        Text(course.title, style = MaterialTheme.typography.titleLarge, color = textColor)
        VerticalSpacer(MaterialTheme.dimens.paddings.lg)
        Text(course.summary, style = MaterialTheme.typography.bodyLarge, color = textColor)
    }
}

@Composable
private fun AcquiredSkillsBlock(acquiredSkills: List<String>, modifier: Modifier = Modifier) {
    Column(modifier.padding(horizontal = MaterialTheme.dimens.paddings.xl)) {
        Text(
            stringResource(Res.string.acquired_skills),
            style = MaterialTheme.typography.titleLarge
        )
        acquiredSkills.forEach {
            Row {
                Icon(
                    Icons.Check,
                    contentDescription = it,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(MaterialTheme.dimens.sizes.iconMedium)
                )
                Text(it, color = MaterialTheme.colorScheme.onBackground)
            }
        }
    }
}

@Composable
private fun AboutBlock(description: String, modifier: Modifier = Modifier) {
    Column(modifier.padding(horizontal = MaterialTheme.dimens.paddings.xl)) {
        Text(stringResource(Res.string.about_course), style = MaterialTheme.typography.titleLarge)
        VerticalSpacer(MaterialTheme.dimens.paddings.lg)
        HtmlText(text = description)
    }
}