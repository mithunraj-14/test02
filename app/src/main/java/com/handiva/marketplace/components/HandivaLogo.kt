package com.handiva.marketplace.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.handiva.marketplace.theme.CreamBackground
import com.handiva.marketplace.theme.DarkBrown
import com.handiva.marketplace.theme.MutedGold
import com.handiva.marketplace.theme.TerracottaOrange

@Composable
fun HandivaEmblem(
    size: Dp = 56.dp,
    ringColor: Color = MutedGold,
    petalColor: Color = TerracottaOrange,
    vesselColor: Color = CreamBackground,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f
        val cy = h / 2f

        // Outer heritage ring
        drawCircle(
            color = ringColor,
            radius = w * 0.46f,
            center = Offset(cx, cy),
            style = Stroke(width = w * 0.04f)
        )

        // Inner dotted mandala accents
        drawCircle(
            color = petalColor.copy(alpha = 0.22f),
            radius = w * 0.39f,
            center = Offset(cx, cy)
        )

        // Center lotus / flame petal
        val centerPetal = Path().apply {
            moveTo(cx, h * 0.19f)
            cubicTo(cx + w * 0.11f, h * 0.33f, cx + w * 0.10f, h * 0.45f, cx, h * 0.52f)
            cubicTo(cx - w * 0.10f, h * 0.45f, cx - w * 0.11f, h * 0.33f, cx, h * 0.19f)
            close()
        }
        drawPath(centerPetal, color = petalColor)

        // Left petal
        val leftPetal = Path().apply {
            moveTo(w * 0.24f, h * 0.32f)
            cubicTo(w * 0.36f, h * 0.34f, w * 0.43f, h * 0.42f, w * 0.42f, h * 0.52f)
            cubicTo(w * 0.32f, h * 0.49f, w * 0.26f, h * 0.41f, w * 0.24f, h * 0.32f)
            close()
        }
        drawPath(leftPetal, color = ringColor)

        // Right petal
        val rightPetal = Path().apply {
            moveTo(w * 0.76f, h * 0.32f)
            cubicTo(w * 0.64f, h * 0.34f, w * 0.57f, h * 0.42f, w * 0.58f, h * 0.52f)
            cubicTo(w * 0.68f, h * 0.49f, w * 0.74f, h * 0.41f, w * 0.76f, h * 0.32f)
            close()
        }
        drawPath(rightPetal, color = ringColor)

        // Earthen diya / artisan vessel
        val vessel = Path().apply {
            moveTo(w * 0.24f, h * 0.57f)
            cubicTo(w * 0.28f, h * 0.73f, w * 0.39f, h * 0.80f, cx, h * 0.80f)
            cubicTo(w * 0.61f, h * 0.80f, w * 0.72f, h * 0.73f, w * 0.76f, h * 0.57f)
            lineTo(w * 0.64f, h * 0.57f)
            cubicTo(w * 0.60f, h * 0.65f, w * 0.55f, h * 0.68f, cx, h * 0.68f)
            cubicTo(w * 0.45f, h * 0.68f, w * 0.40f, h * 0.65f, w * 0.36f, h * 0.57f)
            close()
        }
        drawPath(vessel, color = vesselColor)
    }
}

@Composable
fun HandivaBrandHeader(
    modifier: Modifier = Modifier,
    titleColor: Color = DarkBrown,
    subtitleColor: Color = TerracottaOrange,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        HandivaEmblem(
            size = 40.dp,
            ringColor = MutedGold,
            petalColor = TerracottaOrange,
            vesselColor = DarkBrown,
        )
        Spacer(modifier = Modifier.width(10.dp))
        Column(verticalArrangement = Arrangement.Center) {
            Text(
                text = "HANDIVA",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.2.sp,
                ),
                color = titleColor,
            )
            Text(
                text = "Regional Heritage Marketplace",
                style = MaterialTheme.typography.labelMedium,
                color = subtitleColor,
            )
        }
    }
}
