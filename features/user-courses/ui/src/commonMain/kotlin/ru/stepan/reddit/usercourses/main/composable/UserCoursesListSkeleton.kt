package ru.stepan.reddit.usercourses.main.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import ru.stepan.reddit.uikit.components.HorizontalSpacer
import ru.stepan.reddit.uikit.components.VerticalSpacer
import ru.stepan.reddit.uikit.dimens

@Composable
fun UserCoursesListSkeleton(modifier: Modifier = Modifier, itemsCount: Int = 20) {
    LazyColumn(modifier, userScrollEnabled = false) {
        items(itemsCount) {
            Column {
                CourseItemSkeleton(Modifier.fillMaxWidth())
                if (it != itemsCount - 1) {
                    HorizontalDivider(Modifier.fillMaxWidth())
                }
            }
        }
    }
}

@Composable
fun CourseItemSkeleton(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .padding(vertical = MaterialTheme.dimens.paddings.xl)
            .height(IntrinsicSize.Max),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(Modifier.weight(1f)) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .size(MaterialTheme.dimens.sizes.imageSmall)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            )

            HorizontalSpacer(MaterialTheme.dimens.paddings.lg)

            Column {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.7f)
                        .height(20.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                )

                VerticalSpacer(8.dp)

                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.45f)
                        .height(16.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                )

                VerticalSpacer(MaterialTheme.dimens.paddings.sm)

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.height(IntrinsicSize.Max)
                ) {
                    Box(
                        modifier = Modifier
                            .size(18.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                    )

                    HorizontalSpacer(4.dp)

                    Box(
                        modifier = Modifier
                            .width(56.dp)
                            .height(16.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                    )
                }

                VerticalSpacer(MaterialTheme.dimens.paddings.sm)

                Box(
                    modifier = Modifier
                        .width(120.dp)
                        .height(36.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxHeight()
                .padding(end = MaterialTheme.dimens.paddings.xs),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .align(Alignment.End)
                    .size(MaterialTheme.dimens.sizes.iconMedium)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            )
        }
    }
}