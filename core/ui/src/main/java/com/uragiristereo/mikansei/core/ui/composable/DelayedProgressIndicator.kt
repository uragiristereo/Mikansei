package com.uragiristereo.mikansei.core.ui.composable

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun DelayedProgressIndicator(
    modifier: Modifier = Modifier,
    delayMillis: Long = 300L,
) {
    var isVisible by remember { mutableStateOf(false) }

    val alpha by animateFloatAsState(
        targetValue = when {
            isVisible -> 1f
            else -> 0f
        },
        label = "DelayedProgressIndicatorAlpha",
    )

    LaunchedEffect(key1 = Unit) {
        delay(delayMillis.milliseconds)
        isVisible = true
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier,
    ) {
        CircularProgressIndicator(
            modifier = Modifier.graphicsLayer {
                this.alpha = alpha
            },
        )
    }
}
