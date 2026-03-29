package ru.stepan.reddit.uikit.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Icons.Unpin: ImageVector
    get() {
        if (_Unpin != null) {
            return _Unpin!!
        }
        _Unpin = ImageVector.Builder(
            name = "Unpin",
            defaultWidth = 18.dp,
            defaultHeight = 18.dp,
            viewportWidth = 18f,
            viewportHeight = 18f
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(7f, 4.879f)
                lineTo(5.843f, 3.72f)
                lineTo(5.843f, 2.196f)
                lineToRelative(-0.901f, 0.003f)
                lineToRelative(0.002f, -1.983f)
                lineToRelative(8.185f, -0.02f)
                lineToRelative(-0.002f, 1.982f)
                lineToRelative(-0.902f, 0.002f)
                lineToRelative(-0.004f, 4.48f)
                arcToRelative(5.457f, 5.457f, 0f, isMoreThanHalf = false, isPositiveArc = true, 2.265f, 3.769f)
                lineToRelative(-1.93f, 0.005f)
                lineTo(8f, 5.88f)
                lineTo(8f, 2f)
                lineTo(7f, 2f)
                verticalLineToRelative(2.879f)
                close()
                moveTo(9.604f, 11.726f)
                lineToRelative(-0.003f, 4.998f)
                curveToRelative(0f, 0.526f, -0.261f, 0.96f, -0.58f, 0.96f)
                curveToRelative(-0.316f, 0f, -0.577f, -0.43f, -0.576f, -0.957f)
                lineToRelative(0.005f, -6.156f)
                lineToRelative(1.154f, 1.155f)
                close()
                moveTo(8.324f, 10.446f)
                lineToRelative(-4.754f, 0.011f)
                curveToRelative(0.158f, -1.24f, 0.73f, -2.35f, 1.574f, -3.192f)
                lineToRelative(3.18f, 3.18f)
                close()
                moveTo(2.12f, 1.413f)
                lineTo(15.646f, 14.94f)
                lineToRelative(-0.707f, 0.707f)
                lineTo(1.414f, 2.121f)
                lineToRelative(0.707f, -0.707f)
                close()
            }
        }.build()

        return _Unpin!!
    }

@Suppress("ObjectPropertyName")
private var _Unpin: ImageVector? = null
