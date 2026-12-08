
package com.example.waterly.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path

@Composable
fun WaterBackground(
    modifier: Modifier = Modifier
) {
    val backgroundColor = MaterialTheme.colorScheme.background
    val primaryColor = MaterialTheme.colorScheme.primary
    val secondaryColor = MaterialTheme.colorScheme.secondary
    val tertiaryColor = MaterialTheme.colorScheme.tertiary

    val waveColors = listOf(
        tertiaryColor.copy(alpha = 0.30f),
        primaryColor.copy(alpha = 0.45f)
    )

    Canvas(
        modifier = modifier.fillMaxSize()
    ) {
        drawRect(
            color = backgroundColor
        )

        val wave1 = Path().apply {
            moveTo(0f, size.height * 0.78f)

            cubicTo(
                size.width * 0.3f, size.height * 0.68f,
                size.width * 0.65f, size.height * 0.90f,
                size.width, size.height * 0.75f
            )

            lineTo(size.width, size.height)
            lineTo(0f, size.height)
            close()
        }

        drawPath(
            path = wave1,
            brush = Brush.verticalGradient(
                colors = waveColors
            )
        )

        val wave2 = Path().apply {
            moveTo(0f, size.height * 0.87f)

            cubicTo(
                size.width * 0.35f, size.height * 0.76f,
                size.width * 0.7f, size.height * 0.96f,
                size.width, size.height * 0.84f
            )

            lineTo(size.width, size.height)
            lineTo(0f, size.height)
            close()
        }

        drawPath(
            path = wave2,
            color = secondaryColor.copy(alpha = 0.25f)
        )
    }
}
