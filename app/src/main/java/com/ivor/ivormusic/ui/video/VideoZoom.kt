package com.ivor.ivormusic.ui.video

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer

/**
 * Centre-anchored zoom for the fullscreen video: 0.1x (10%) to 5.0x (500%).
 *
 * The video stays centred at every zoom level. Applied as a transform on the
 * PlayerView, without changing its aspect-ratio or effect configuration.
 */
class VideoZoomState(
    private val minScale: Float = 0.1f,
    private val maxScale: Float = 5f,
) {
    var scale by mutableFloatStateOf(1f)
        private set
    var offset by mutableStateOf(Offset.Zero)
        private set

    val isZoomed: Boolean get() = scale < 0.999f || scale > 1.001f
    val percent: Int get() = Math.round(scale * 100f)

    fun reset() {
        scale = 1f
        offset = Offset.Zero
    }

    /** Apply a pinch scale around the video centre, without finger-following pan. */
    fun transform(zoom: Float) {
        scale = (scale * zoom).coerceIn(minScale, maxScale)
        offset = Offset.Zero
    }
}

@Composable
fun rememberVideoZoomState(): VideoZoomState = remember { VideoZoomState() }

/** Put on the video view, after clipToBounds(), so zoomed video cannot spill over neighbours. */
fun Modifier.videoZoomLayer(state: VideoZoomState): Modifier = graphicsLayer {
    scaleX = state.scale
    scaleY = state.scale
    translationX = state.offset.x
    translationY = state.offset.y
}
