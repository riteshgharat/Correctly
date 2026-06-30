package com.example.correctly

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun ThreadsLogo(
    modifier: Modifier = Modifier,
    sizeDp: Dp = 80.dp,
    strokeColor: Color = MaterialTheme.colorScheme.onBackground
) {
    Canvas(
        modifier = modifier.size(sizeDp)
    ) {
        val w = size.width
        val h = size.height
        val s = minOf(w, h)
        val strokeWidth = s * 0.07f

        val path = Path().apply {
            // Start at the center-ish of the inner loop
            moveTo(0.55f * s, 0.45f * s)
            
            // Loop down, left, and up to close inner loop (the 'o' part of '@')
            cubicTo(0.55f * s, 0.56f * s, 0.42f * s, 0.56f * s, 0.42f * s, 0.48f * s)
            cubicTo(0.42f * s, 0.40f * s, 0.52f * s, 0.40f * s, 0.55f * s, 0.45f * s)
            
            // Sweep outward to the bottom right
            cubicTo(0.58f * s, 0.50f * s, 0.60f * s, 0.62f * s, 0.52f * s, 0.66f * s)
            
            // Loop under the bottom and up the left side (outer layer)
            cubicTo(0.42f * s, 0.70f * s, 0.32f * s, 0.62f * s, 0.32f * s, 0.48f * s)
            
            // Sweep over the top
            cubicTo(0.32f * s, 0.30f * s, 0.44f * s, 0.24f * s, 0.54f * s, 0.24f * s)
            
            // Go down the right side (outer boundary)
            cubicTo(0.68f * s, 0.24f * s, 0.72f * s, 0.38f * s, 0.72f * s, 0.50f * s)
            
            // Loop back under to form the bottom hook/tail
            cubicTo(0.72f * s, 0.66f * s, 0.58f * s, 0.74f * s, 0.44f * s, 0.74f * s)
            cubicTo(0.34f * s, 0.74f * s, 0.26f * s, 0.68f * s, 0.22f * s, 0.62f * s)
        }

        drawPath(
            path = path,
            color = strokeColor,
            style = Stroke(
                width = strokeWidth,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )
    }
}
