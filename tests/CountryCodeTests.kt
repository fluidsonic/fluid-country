package tests

import io.fluidsonic.country.*
import kotlin.test.*
import kotlinx.serialization.*
import kotlinx.serialization.json.*


class CountryCodeTests {

	@Test
	fun testEqualsAndHashCode() {
		assertEquals(expected = CountryCode.parse("US"), actual = CountryCode.parse("us"))
		assertEquals(expected = CountryCode.parse("US").hashCode(), actual = CountryCode.parse("us").hashCode())
	}


	@Test
	fun testIsValid() {
		assertTrue(CountryCode.parse("us").isValid())
		assertFalse(CountryCode.parse("aa").isValid())
	}


	@Test
	fun testParseAndToString() {
		assertEquals(expected = "US", actual = CountryCode.parse("US").toString())
		assertEquals(expected = "AA", actual = CountryCode.parse("aa").toString())

		assertEquals(
			expected = "Invalid ISO 3166-1 alpha-2 country code format: ab1",
			actual = assertFails { CountryCode.parse("ab1") }.message
		)
	}


	@Test
	fun testParseOrNull_returnsNullForInvalidFormats() {
		assertNull(CountryCode.parseOrNull(""))
		assertNull(CountryCode.parseOrNull("A"))
		assertNull(CountryCode.parseOrNull("ABC"))
		assertNull(CountryCode.parseOrNull("12"))
		assertNull(CountryCode.parseOrNull("A1"))
		assertNull(CountryCode.parseOrNull("@#"))
	}


	@Test
	fun testParse_throwsForInvalidFormats() {
		val emptyError = assertFails { CountryCode.parse("") }
		assertTrue(emptyError.message!!.contains("Invalid ISO 3166-1 alpha-2 country code format: "))

		val abcError = assertFails { CountryCode.parse("ABC") }
		assertTrue(abcError.message!!.contains("Invalid ISO 3166-1 alpha-2 country code format: ABC"))
	}


	@Test
	fun testSerialization() {
		val code = CountryCode.parse("US")

		val encoded = Json.encodeToString(code)
		assertEquals(expected = "\"US\"", actual = encoded)

		val decoded = Json.decodeFromString<CountryCode>("\"US\"")
		assertEquals(expected = CountryCode.parse("US"), actual = decoded)

		val roundTripped = Json.decodeFromString<CountryCode>(Json.encodeToString(code))
		assertEquals(expected = code, actual = roundTripped)

		assertFails { Json.decodeFromString<CountryCode>("\"123\"") }
	}
}
