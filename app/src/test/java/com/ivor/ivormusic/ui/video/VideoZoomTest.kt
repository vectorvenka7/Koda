package com.ivor.ivormusic.ui.video

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.IntSize
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class VideoZoomTest {
    @Test
    fun sliderClampsToTenAndFiveHundredPercent() {
        val zoom = VideoZoomState()

        zoom.updateScale(0.01f)
        assertEquals(10, zoom.percent)

        zoom.updateScale(8f)
        assertEquals(500, zoom.percent)
    }

    @Test
    fun belowOneHundredPercentKeepsFrameCentred() {
        val zoom = VideoZoomState()
        zoom.size = IntSize(1000, 600)

        zoom.updateScale(0.1f)

        assertEquals(10, zoom.percent)
        assertEquals(Offset.Zero, zoom.offset)
        assertTrue(zoom.isZoomed)
    }

    @Test
    fun zoomAboveOneHundredPercentKeepsPanInsideFrameBounds() {
        val zoom = VideoZoomState()
        zoom.size = IntSize(1000, 600)
        zoom.updateScale(5f)
        zoom.transform(
            centroid = Offset(500f, 300f),
            pan = Offset(900f, -900f),
            zoom = 1f
        )

        assertEquals(500, zoom.percent)
        assertEquals(2000f, zoom.offset.x, 0.01f)
        assertEquals(-1200f, zoom.offset.y, 0.01f)
    }

    @Test
    fun resetReturnsToOneHundredPercent() {
        val zoom = VideoZoomState()
        zoom.updateScale(0.25f)

        zoom.reset()

        assertEquals(100, zoom.percent)
        assertEquals(Offset.Zero, zoom.offset)
        assertTrue(!zoom.isZoomed)
    }
}
