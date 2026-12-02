package lacar.junilu.common

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

@DisplayName("Tests for units() extension function")
class NumberUnitsTest {

    @ParameterizedTest
    @CsvSource(useHeadersInDisplayName = true, textBlock =
        """
        singular,    plural,  expectedSingular,   expectedPlural
        inch,        inches,    1 inch,             2 inches
        elk,         elk,       1 elk,              2 elk
        mouse,       mice,      1 mouse,            2 mice
        moose,       moose,     1 moose,            2 moose"""
    )
    fun `display correct singular and plural forms`(singular: String, plural: String, expectedSingular: String, expectedPlural: String) {
        assertEquals(expectedSingular, 1.units(singular, plural))
        assertEquals(expectedPlural, 2.units(singular, plural))
    }

    @Test
    fun `append 's' to singular form by default`() {
        assertEquals("1 sec", 1.units("sec"))
        assertEquals("2 secs", 2.units("sec"))
    }

    @Test
    fun `'+' to append suffix to singular form`() {
        assertEquals("1 inch", 1.units("inch", "+es"))
        assertEquals("2 inches", 2.units("inch", "+es"))
    }

    @Test
    fun `'-' to drop last letter of singular form then append suffix`() {
        assertEquals("1 berry", 1.units("berry", "-ies"))
        assertEquals("2 berries", 2.units("berry", "-ies"))
    }

    @Test
    fun `asterix to use singular form`() {
        assertEquals("1 elk", 1.units("elk", "*"))
        assertEquals("2 elk", 2.units("elk", "*"))
    }
}