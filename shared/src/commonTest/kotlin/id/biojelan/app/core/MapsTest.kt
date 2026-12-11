package id.biojelan.app.core

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class MapsTest {
    @Test
    fun usesCoordinatesWhenProvided() {
        val url = googleMapsDirectionsUrl(-6.2, 106.8, "Jl. Sudirman")
        assertEquals(
            "https://www.google.com/maps/dir/?api=1&destination=-6.2,106.8&travelmode=driving",
            url,
        )
    }

    @Test
    fun encodesSpecialCharactersInFallbackAddress() {
        val url = googleMapsDirectionsUrl(0.0, 0.0, "Jl. Sudirman No. 5 & 6 #A")
        assertTrue(url.startsWith("https://www.google.com/maps/dir/?api=1&destination="))
        assertTrue(url.endsWith("&travelmode=driving"))
        assertFalse(url.contains(" & "))
        assertFalse(url.contains("#A"))
        assertTrue(url.contains("%26"))
        assertTrue(url.contains("%23"))
    }
}
