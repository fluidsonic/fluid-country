package tests

import io.fluidsonic.country.*
import kotlin.test.*


class CountryTests {

	@Test
	fun testEqualsAndHashCode() {
		assertEquals(expected = Country.forCode("US"), actual = Country.forCode("us"))
		assertEquals(expected = Country.forCode("US").hashCode(), actual = Country.forCode("us").hashCode())
	}


	@Test
	fun testForCode() {
		assertEquals(expected = "US", actual = Country.forCode(CountryCode.parse("US")).code.toString())
		assertNull(Country.forCodeOrNull(CountryCode.parse("aa")))

		assertEquals(
			expected = "Invalid ISO 3166-1 alpha-2 country code: AA",
			actual = assertFails { Country.forCode(CountryCode.parse("AA")) }.message
		)
	}


	@Test
	fun testForCodeString() {
		assertEquals(expected = "US", actual = Country.forCode("US").code.toString())
		assertEquals(expected = "US", actual = Country.forCode("us").code.toString())
		assertNull(Country.forCodeOrNull("aa"))
		assertNull(Country.forCodeOrNull("a1"))

		assertEquals(
			expected = "Invalid ISO 3166-1 alpha-2 country code: aa",
			actual = assertFails { Country.forCode("aa") }.message
		)
		assertEquals(
			expected = "Invalid ISO 3166-1 alpha-2 country code format: a1",
			actual = assertFails { Country.forCode("a1") }.message
		)
	}


	@Test
	fun testProperties() {
		val usCode = CountryCode.parse("US")
		val us = Country.forCode(usCode)

		assertEquals(expected = usCode, actual = us.code)
		assertEquals(expected = "US", actual = us.code(CountryCode.Format.iso3166_alpha2))
		assertEquals(expected = "USA", actual = us.code(CountryCode.Format.iso3166_alpha3))
		assertEquals(expected = 840, actual = us.numericCode)
	}


	@Test
	fun testToString() {
		assertEquals(expected = "US", actual = Country.forCode("us").toString())
	}


	@Test
	fun testAllCountries_count() {
		assertEquals(expected = 249, actual = Country.all.size)
	}


	@Test
	fun testAllCountries_uniqueAlpha2Codes() {
		val alpha2Codes = Country.all.map { it.code.toString() }
		assertEquals(expected = alpha2Codes.size, actual = alpha2Codes.toSet().size)
	}


	@Test
	fun testAllCountries_uniqueAlpha3Codes() {
		val alpha3Codes = Country.all.map { it.code(CountryCode.Format.iso3166_alpha3) }
		assertEquals(expected = alpha3Codes.size, actual = alpha3Codes.toSet().size)
	}


	@Test
	fun testAllCountries_uniqueNumericCodes() {
		val numericCodes = Country.all.map { it.numericCode }
		assertEquals(expected = numericCodes.size, actual = numericCodes.toSet().size)
	}


	@Test
	fun testCountries_spotChecks() {
		checkCountry(alpha2 = "US", alpha3 = "USA", numericCode = 840)
		checkCountry(alpha2 = "DE", alpha3 = "DEU", numericCode = 276)
		checkCountry(alpha2 = "JP", alpha3 = "JPN", numericCode = 392)
		checkCountry(alpha2 = "BR", alpha3 = "BRA", numericCode = 76)
		checkCountry(alpha2 = "AU", alpha3 = "AUS", numericCode = 36)
		checkCountry(alpha2 = "ZA", alpha3 = "ZAF", numericCode = 710)
		checkCountry(alpha2 = "IN", alpha3 = "IND", numericCode = 356)
		checkCountry(alpha2 = "FR", alpha3 = "FRA", numericCode = 250)
		checkCountry(alpha2 = "CN", alpha3 = "CHN", numericCode = 156)
		checkCountry(alpha2 = "GB", alpha3 = "GBR", numericCode = 826)
	}


	private fun checkCountry(alpha2: String, alpha3: String, numericCode: Int) {
		val country = Country.forCode(alpha2)
		assertEquals(expected = alpha2, actual = country.code.toString())
		assertEquals(expected = alpha3, actual = country.code(CountryCode.Format.iso3166_alpha3))
		assertEquals(expected = numericCode, actual = country.numericCode)
	}
}
