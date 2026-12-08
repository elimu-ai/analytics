package ai.elimu.analytics.db.converter

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class IntListConverterTest {

    private val converter = IntListConverter()

    @Test
    fun fromList() {
        assertEquals("1,2,3", converter.fromList(listOf(1, 2, 3)))
    }

    @Test
    fun fromList_null() {
        assertNull(converter.fromList(null))
    }

    @Test
    fun fromString() {
        assertEquals(listOf(1, 2, 3), converter.fromString("1,2,3"))
    }

    @Test
    fun fromString_empty() {
        assertEquals(emptyList<Int>(), converter.fromString(""))
    }

    @Test
    fun fromString_null() {
        assertNull(converter.fromString(null))
    }
}
