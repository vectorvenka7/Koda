package com.ivor.ivormusic.ui.video

import androidx.compose.ui.geometry.Offset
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

        zoom.updateScale(0.1f)

        assertEquals(10, zoom.percent)
        assertEquals(Offset.Zero, zoom.offset)
        assertTrue(zoom.isZoomed)
    }

    @Test
    fun pinchZoomStaysCentredRegardlessOfFingerPositionAndPan() {
        val zoom = VideoZoomState()
        zoom.updateScale(5f)
        zoom.transform(zoom = 5f)

        assertEquals(500, zoom.percent)
        assertEquals(Offset.Zero, zoom.offset)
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
