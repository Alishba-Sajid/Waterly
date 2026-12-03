
package com.example.waterly.presentation.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.waterly.ui.theme.*

@Composable
fun WaterProgress(
    consumedWater: Int,
    dailyGoal: Int,
    modifier: Modifier = Modifier
) {

    val progress = if (dailyGoal > 0) {
        (consumedWater.toFloat() / dailyGoal).coerceIn(0f, 1f)
    } else {
        0f
    }

    // Smooth progress animation
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(durationMillis = 1000),
        label = "Water Progress"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(300.dp),
        contentAlignment = Alignment.Center
    ) {

        // Circular Progress Ring
        Canvas(
            modifier = Modifier.size(250.dp)
        ) {

            val strokeWidth = 20.dp.toPx()

            // Background glow
            drawCircle(
                color = PrimaryBlue.copy(alpha = 0.06f),
                radius = size.minDimension / 2
            )

            // Background track
            drawArc(
                color = LightBlue.copy(alpha = 0.65f),
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(
                    width = strokeWidth,
                    cap = StrokeCap.Round
                )
            )

            // Gradient progress
            drawArc(
                brush = Brush.sweepGradient(
                    colors = listOf(
                        Color(0xFF65C5FF),
                        Color(0xFF1685EF),
                        Color(0xFF38A8F5),
                        Color(0xFF65C5FF)
                    )
                ),
                startAngle = -90f,
                sweepAngle = 360f * animatedProgress,
                useCenter = false,
                style = Stroke(
                    width = strokeWidth,
                    cap = StrokeCap.Round
                )
            )
        }

        // Center Content
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "💧",
                fontSize = 34.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "$consumedWater",
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Text(
                text = "of $dailyGoal ml",
                fontSize = 17.sp,
                color = TextSecondary
            )

            Spacer(modifier = Modifier.height(12.dp))

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = LightBlue.copy(alpha = 0.5f)
            ) {
                Text(
                    text = "${(progress * 100).toInt()}%",
                    modifier = Modifier.padding(
                        horizontal = 24.dp,
                        vertical = 7.dp
                    ),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue
                )
            }
        }
    }
}
