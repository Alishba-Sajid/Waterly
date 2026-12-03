package com.example.waterly.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path

@Composable
fun WaterBackground(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.fillMaxSize()) {

        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color(0xFFF8FCFF),
                    Color(0xFFEAF6FF),
                    Color(0xFFDCEFFF)
                )
            )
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
            wave1,
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color(0xFFB9E1FF).copy(alpha = 0.65f),
                    Color(0xFF8CCFFF).copy(alpha = 0.8f)
                )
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
            wave2,
            color = Color(0xFF73BFFF).copy(alpha = 0.35f)
        )
    }
}
