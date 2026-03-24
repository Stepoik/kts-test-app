package ru.stepan.reddit.uikit.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun StepikCircleProgress(progress: Float, modifier: Modifier = Modifier) {
    val color = MaterialTheme.colorScheme.primary
    Canvas(modifier.aspectRatio(1f)) {
        drawCircle(color, style = Stroke(width = 1.dp.toPx()))
        drawArc(
            color,
            startAngle = -90f,
            sweepAngle = progress * 360,
            useCenter = true,
            style = Fill
        )
    }
}