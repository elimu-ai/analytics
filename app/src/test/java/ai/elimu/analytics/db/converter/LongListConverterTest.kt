package ai.elimu.analytics.db.converter

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LongListConverterTest {

    private val converter = LongListConverter()

    @Test
    fun fromList() {
        assertEquals("22,26,19", converter.fromList(listOf(22L, 26L, 19L)))
    }

    @Test
    fun fromList_null() {
        assertNull(converter.fromList(null))
    }

    @Test
    fun fromString() {
        assertEquals(listOf(22L, 26L, 19L), converter.fromString("22,26,19"))
    }

    @Test
    fun fromString_null() {
        assertNull(converter.fromString(null))
    }
}
