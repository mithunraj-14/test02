package com.handiva.marketplace.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.handiva.marketplace.R
import com.handiva.marketplace.components.HandivaEmblem
import com.handiva.marketplace.theme.CreamBackground
import com.handiva.marketplace.theme.DeepTerracotta
import com.handiva.marketplace.theme.EspressoInk
import com.handiva.marketplace.theme.MutedGold
import com.handiva.marketplace.theme.SoftGold
import com.handiva.marketplace.theme.TerracottaOrange
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val logoScale = remember { Animatable(0.75f) }
    val contentAlpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        launch {
            logoScale.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing),
            )
        }
        launch {
            contentAlpha.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 900),
            )
        }
        delay(2200L)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable { onFinished() },
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(id = R.drawable.bg_heritage_craft),
            contentDescription = "Indian Heritage Handicrafts",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            EspressoInk.copy(alpha = 0.78f),
                            DeepTerracotta.copy(alpha = 0.80f),
                            EspressoInk.copy(alpha = 0.94f),
                        )
                    )
                )
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .padding(32.dp)
                .alpha(contentAlpha.value)
                .scale(logoScale.value),
        ) {
            HandivaEmblem(
                size = 112.dp,
                ringColor = MutedGold,
                petalColor = TerracottaOrange,
                vesselColor = CreamBackground,
            )
            Spacer(modifier = Modifier.height(22.dp))
            Text(
                text = "HANDIVA",
                style = MaterialTheme.typography.displayLarge.copy(
                    letterSpacing = 6.sp,
                    fontWeight = FontWeight.Bold,
                ),
                color = CreamBackground,
            )
            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(
                modifier = Modifier.width(110.dp),
                thickness = 1.5.dp,
                color = MutedGold,
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Discover, Learn, Explore, Preserve",
                style = MaterialTheme.typography.titleMedium.copy(
                    letterSpacing = 0.8.sp,
                ),
                color = SoftGold,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(28.dp))
            Surface(
                shape = RoundedCornerShape(50),
                color = CreamBackground.copy(alpha = 0.14f),
            ) {
                Text(
                    text = "Regional Handicraft Marketplace of India",
                    style = MaterialTheme.typography.labelMedium,
                    color = CreamBackground.copy(alpha = 0.9f),
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 7.dp),
                )
            }
        }
    }
}
