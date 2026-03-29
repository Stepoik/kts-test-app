package ru.stepan.reddit.uikit.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Icons.Pin: ImageVector
    get() {
        if (_Pin != null) {
            return _Pin!!
        }
        _Pin = ImageVector.Builder(
            name = "Pin",
            defaultWidth = 18.dp,
            defaultHeight = 18.dp,
            viewportWidth = 18f,
            viewportHeight = 18f
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(14.486f, 10.429f)
                lineToRelative(-4.88f, 0.013f)
                lineToRelative(-0.005f, 6.282f)
                curveToRelative(0f, 0.526f, -0.261f, 0.96f, -0.58f, 0.96f)
                curveToRelative(-0.316f, 0f, -0.577f, -0.43f, -0.576f, -0.957f)
                lineToRelative(0.005f, -6.282f)
                lineToRelative(-4.88f, 0.012f)
                arcToRelative(5.508f, 5.508f, 0f, isMoreThanHalf = false, isPositiveArc = true, 2.27f, -3.78f)
                lineToRelative(0.004f, -4.48f)
                lineToRelative(-0.902f, 0.002f)
                lineToRelative(0.002f, -1.983f)
                lineToRelative(8.185f, -0.02f)
                lineToRelative(-0.002f, 1.982f)
                lineToRelative(-0.902f, 0.002f)
                lineToRelative(-0.004f, 4.48f)
                arcToRelative(5.457f, 5.457f, 0f, isMoreThanHalf = false, isPositiveArc = true, 2.265f, 3.769f)
                close()
                moveTo(7f, 2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1f)
                verticalLineTo(2f)
                horizontalLineTo(7f)
                close()
            }
        }.build()

        return _Pin!!
    }

@Suppress("ObjectPropertyName")
private var _Pin: ImageVector? = null
