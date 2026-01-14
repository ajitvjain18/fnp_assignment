package com.ajitjain.fnp.view

import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
class WaveBottomShape(
    private val curveRadius: Float,
    private val cornerRadius: Float
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val path = Path().apply {
            val rect = Rect(0f, 0f, size.width, size.height)

            moveTo(cornerRadius, 0f)

            lineTo(size.width - cornerRadius, 0f)
            quadraticBezierTo(size.width, 0f, size.width, cornerRadius)

            lineTo(size.width, size.height - cornerRadius)
            quadraticBezierTo(size.width, size.height, size.width - cornerRadius, size.height)

            val midX = size.width / 2
            val curveWidth = curveRadius * 2f

            lineTo(midX + curveWidth, size.height)

            cubicTo(
                x1 = midX + curveRadius, y1 = size.height,
                x2 = midX + curveRadius, y2 = size.height - curveRadius,
                x3 = midX, y3 = size.height - curveRadius
            )
            cubicTo(
                x1 = midX - curveRadius, y1 = size.height - curveRadius,
                x2 = midX - curveRadius, y2 = size.height,
                x3 = midX - curveWidth, y3 = size.height
            )

            lineTo(cornerRadius, size.height)
            quadraticBezierTo(0f, size.height, 0f, size.height - cornerRadius)
            lineTo(0f, cornerRadius)
            quadraticBezierTo(0f, 0f, cornerRadius, 0f)

            close()
        }
        return Outline.Generic(path)
    }
}