package ru.stepan.reddit.usercourses.main.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import org.jetbrains.compose.resources.stringResource
import ru.stepan.reddit.uikit.RedditTheme
import ru.stepan.reddit.uikit.components.HorizontalSpacer
import ru.stepan.reddit.uikit.components.StepikCircleProgress
import ru.stepan.reddit.uikit.components.VerticalSpacer
import ru.stepan.reddit.uikit.dimens
import ru.stepan.reddit.uikit.icons.Icons
import ru.stepan.reddit.uikit.icons.Pin
import ru.stepan.reddit.uikit.icons.Unpin
import ru.stepan.reddit.usercourses.main.UserCourseVO
import testapp.features.user_courses.ui.generated.resources.Res
import testapp.features.user_courses.ui.generated.resources.closed_by_authors
import testapp.features.user_courses.ui.generated.resources.`continue`
import kotlin.time.Clock

@Composable
fun UserCourseItem(course: UserCourseVO, onPinClicked: () -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier.padding(vertical = MaterialTheme.dimens.paddings.xl).height(IntrinsicSize.Max),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(Modifier.weight(1f)) {
            AsyncImage(
                course.cover,
                contentDescription = course.title,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .size(MaterialTheme.dimens.sizes.imageSmall)
            )
            HorizontalSpacer(MaterialTheme.dimens.paddings.lg)
            CourseInfo(course)
        }

        CourseActions(
            isPinned = course.isPinned,
            onPinClicked = onPinClicked,
            modifier = Modifier.fillMaxHeight()
                .padding(end = MaterialTheme.dimens.paddings.xs)
        )
    }
}

@Composable
private fun CourseInfo(course: UserCourseVO) {
    Column {
        Text(course.title, style = MaterialTheme.typography.titleMedium)
        Text(course.author, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
        VerticalSpacer(MaterialTheme.dimens.paddings.sm)
        Row(Modifier.height(IntrinsicSize.Max)) {
            StepikCircleProgress(course.progress, modifier = Modifier.fillMaxHeight())
            HorizontalSpacer(4.dp)
            Text(
                course.progressString,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
            )
        }

        VerticalSpacer(MaterialTheme.dimens.paddings.sm)
        if (course.isEnabled) {
            OutlinedButton(onClick = {}, shape = RoundedCornerShape(8.dp)) {
                Text(
                    stringResource(Res.string.`continue`),
                    color = MaterialTheme.colorScheme.primary
                )
            }
        } else {
            Text(
                stringResource(Res.string.closed_by_authors),
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

@Composable
private fun CourseActions(
    isPinned: Boolean,
    onPinClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier, verticalArrangement = Arrangement.SpaceBetween) {
        val pinIcon = if (isPinned) Icons.Unpin else Icons.Pin
        Icon(
            pinIcon,
            contentDescription = null,
            modifier = Modifier
                .size(MaterialTheme.dimens.sizes.iconMedium)
                .align(Alignment.End)
                .clickable(onClick = onPinClicked)
        )
    }
}

@Composable
@Preview
private fun UserCourseItemPreview() {
    val vo = UserCourseVO(
        id = 0,
        title = "C# NoobCoders",
        author = "Крис Рэкфилд",
        isPinned = false,
        isArchived = false,
        progressString = "50/100",
        progress = 0.5f,
        cover = "",
        isEnabled = true,
        userCourseId = 1,
        isFavorite = false,
        canBeReviewed = true,
        lastViewed = Clock.System.now()
    )
    RedditTheme {
        UserCourseItem(
            vo,
            onPinClicked = {},
            modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.background)
        )
    }
}