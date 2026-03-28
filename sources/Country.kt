package io.fluidsonic.country


/**
 * An ISO 3166-1 country with alpha-2, alpha-3, and numeric codes.
 *
 * Use [forCode] or [forCodeOrNull] to obtain instances.
 * The complete set of countries is available via [all].
 */
public class Country private constructor(
	public val code: CountryCode,
	private val alpha3Code: String,
	public val numericCode: Int,
) {

	public fun code(format: CountryCode.Format): String =
		when (format) {
			CountryCode.Format.iso3166_alpha2 -> code.toString()
			CountryCode.Format.iso3166_alpha3 -> alpha3Code
		}


	override fun toString(): String =
		code.toString()


	override fun equals(other: Any?): Boolean =
		this === other || (other is Country && code == other.code)


	override fun hashCode(): Int =
		code.hashCode()


	public companion object {

		// https://www.iso.org/obp/ui/
		public val all: Set<Country> = linkedSetOf(
			make(code = "AD", alpha3Code = "AND", numericCode = 20),
			make(code = "AE", alpha3Code = "ARE", numericCode = 784),
			make(code = "AF", alpha3Code = "AFG", numericCode = 4),
			make(code = "AG", alpha3Code = "ATG", numericCode = 28),
			make(code = "AI", alpha3Code = "AIA", numericCode = 660),
			make(code = "AL", alpha3Code = "ALB", numericCode = 8),
			make(code = "AM", alpha3Code = "ARM", numericCode = 51),
			make(code = "AO", alpha3Code = "AGO", numericCode = 24),
			make(code = "AQ", alpha3Code = "ATA", numericCode = 10),
			make(code = "AR", alpha3Code = "ARG", numericCode = 32),
			make(code = "AS", alpha3Code = "ASM", numericCode = 16),
			make(code = "AT", alpha3Code = "AUT", numericCode = 40),
			make(code = "AU", alpha3Code = "AUS", numericCode = 36),
			make(code = "AW", alpha3Code = "ABW", numericCode = 533),
			make(code = "AX", alpha3Code = "ALA", numericCode = 248),
			make(code = "AZ", alpha3Code = "AZE", numericCode = 31),
			make(code = "BA", alpha3Code = "BIH", numericCode = 70),
			make(code = "BB", alpha3Code = "BRB", numericCode = 52),
			make(code = "BD", alpha3Code = "BGD", numericCode = 50),
			make(code = "BE", alpha3Code = "BEL", numericCode = 56),
			make(code = "BF", alpha3Code = "BFA", numericCode = 854),
			make(code = "BG", alpha3Code = "BGR", numericCode = 100),
			make(code = "BH", alpha3Code = "BHR", numericCode = 48),
			make(code = "BI", alpha3Code = "BDI", numericCode = 108),
			make(code = "BJ", alpha3Code = "BEN", numericCode = 204),
			make(code = "BL", alpha3Code = "BLM", numericCode = 652),
			make(code = "BM", alpha3Code = "BMU", numericCode = 60),
			make(code = "BN", alpha3Code = "BRN", numericCode = 96),
			make(code = "BO", alpha3Code = "BOL", numericCode = 68),
			make(code = "BQ", alpha3Code = "BES", numericCode = 535),
			make(code = "BR", alpha3Code = "BRA", numericCode = 76),
			make(code = "BS", alpha3Code = "BHS", numericCode = 44),
			make(code = "BT", alpha3Code = "BTN", numericCode = 64),
			make(code = "BV", alpha3Code = "BVT", numericCode = 74),
			make(code = "BW", alpha3Code = "BWA", numericCode = 72),
			make(code = "BY", alpha3Code = "BLR", numericCode = 112),
			make(code = "BZ", alpha3Code = "BLZ", numericCode = 84),
			make(code = "CA", alpha3Code = "CAN", numericCode = 124),
			make(code = "CC", alpha3Code = "CCK", numericCode = 166),
			make(code = "CD", alpha3Code = "COD", numericCode = 180),
			make(code = "CF", alpha3Code = "CAF", numericCode = 140),
			make(code = "CG", alpha3Code = "COG", numericCode = 178),
			make(code = "CH", alpha3Code = "CHE", numericCode = 756),
			make(code = "CI", alpha3Code = "CIV", numericCode = 384),
			make(code = "CK", alpha3Code = "COK", numericCode = 184),
			make(code = "CL", alpha3Code = "CHL", numericCode = 152),
			make(code = "CM", alpha3Code = "CMR", numericCode = 120),
			make(code = "CN", alpha3Code = "CHN", numericCode = 156),
			make(code = "CO", alpha3Code = "COL", numericCode = 170),
			make(code = "CR", alpha3Code = "CRI", numericCode = 188),
			make(code = "CU", alpha3Code = "CUB", numericCode = 192),
			make(code = "CV", alpha3Code = "CPV", numericCode = 132),
			make(code = "CW", alpha3Code = "CUW", numericCode = 531),
			make(code = "CX", alpha3Code = "CXR", numericCode = 162),
			make(code = "CY", alpha3Code = "CYP", numericCode = 196),
			make(code = "CZ", alpha3Code = "CZE", numericCode = 203),
			make(code = "DE", alpha3Code = "DEU", numericCode = 276),
			make(code = "DJ", alpha3Code = "DJI", numericCode = 262),
			make(code = "DK", alpha3Code = "DNK", numericCode = 208),
			make(code = "DM", alpha3Code = "DMA", numericCode = 212),
			make(code = "DO", alpha3Code = "DOM", numericCode = 214),
			make(code = "DZ", alpha3Code = "DZA", numericCode = 12),
			make(code = "EC", alpha3Code = "ECU", numericCode = 218),
			make(code = "EE", alpha3Code = "EST", numericCode = 233),
			make(code = "EG", alpha3Code = "EGY", numericCode = 818),
			make(code = "EH", alpha3Code = "ESH", numericCode = 732),
			make(code = "ER", alpha3Code = "ERI", numericCode = 232),
			make(code = "ES", alpha3Code = "ESP", numericCode = 724),
			make(code = "ET", alpha3Code = "ETH", numericCode = 231),
			make(code = "FI", alpha3Code = "FIN", numericCode = 246),
			make(code = "FJ", alpha3Code = "FJI", numericCode = 242),
			make(code = "FK", alpha3Code = "FLK", numericCode = 238),
			make(code = "FM", alpha3Code = "FSM", numericCode = 583),
			make(code = "FO", alpha3Code = "FRO", numericCode = 234),
			make(code = "FR", alpha3Code = "FRA", numericCode = 250),
			make(code = "GA", alpha3Code = "GAB", numericCode = 266),
			make(code = "GB", alpha3Code = "GBR", numericCode = 826),
			make(code = "GD", alpha3Code = "GRD", numericCode = 308),
			make(code = "GE", alpha3Code = "GEO", numericCode = 268),
			make(code = "GF", alpha3Code = "GUF", numericCode = 254),
			make(code = "GG", alpha3Code = "GGY", numericCode = 831),
			make(code = "GH", alpha3Code = "GHA", numericCode = 288),
			make(code = "GI", alpha3Code = "GIB", numericCode = 292),
			make(code = "GL", alpha3Code = "GRL", numericCode = 304),
			make(code = "GM", alpha3Code = "GMB", numericCode = 270),
			make(code = "GN", alpha3Code = "GIN", numericCode = 324),
			make(code = "GP", alpha3Code = "GLP", numericCode = 312),
			make(code = "GQ", alpha3Code = "GNQ", numericCode = 226),
			make(code = "GR", alpha3Code = "GRC", numericCode = 300),
			make(code = "GS", alpha3Code = "SGS", numericCode = 239),
			make(code = "GT", alpha3Code = "GTM", numericCode = 320),
			make(code = "GU", alpha3Code = "GUM", numericCode = 316),
			make(code = "GW", alpha3Code = "GNB", numericCode = 624),
			make(code = "GY", alpha3Code = "GUY", numericCode = 328),
			make(code = "HK", alpha3Code = "HKG", numericCode = 344),
			make(code = "HM", alpha3Code = "HMD", numericCode = 334),
			make(code = "HN", alpha3Code = "HND", numericCode = 340),
			make(code = "HR", alpha3Code = "HRV", numericCode = 191),
			make(code = "HT", alpha3Code = "HTI", numericCode = 332),
			make(code = "HU", alpha3Code = "HUN", numericCode = 348),
			make(code = "ID", alpha3Code = "IDN", numericCode = 360),
			make(code = "IE", alpha3Code = "IRL", numericCode = 372),
			make(code = "IL", alpha3Code = "ISR", numericCode = 376),
			make(code = "IM", alpha3Code = "IMN", numericCode = 833),
			make(code = "IN", alpha3Code = "IND", numericCode = 356),
			make(code = "IO", alpha3Code = "IOT", numericCode = 86),
			make(code = "IQ", alpha3Code = "IRQ", numericCode = 368),
			make(code = "IR", alpha3Code = "IRN", numericCode = 364),
			make(code = "IS", alpha3Code = "ISL", numericCode = 352),
			make(code = "IT", alpha3Code = "ITA", numericCode = 380),
			make(code = "JE", alpha3Code = "JEY", numericCode = 832),
			make(code = "JM", alpha3Code = "JAM", numericCode = 388),
			make(code = "JO", alpha3Code = "JOR", numericCode = 400),
			make(code = "JP", alpha3Code = "JPN", numericCode = 392),
			make(code = "KE", alpha3Code = "KEN", numericCode = 404),
			make(code = "KG", alpha3Code = "KGZ", numericCode = 417),
			make(code = "KH", alpha3Code = "KHM", numericCode = 116),
			make(code = "KI", alpha3Code = "KIR", numericCode = 296),
			make(code = "KM", alpha3Code = "COM", numericCode = 174),
			make(code = "KN", alpha3Code = "KNA", numericCode = 659),
			make(code = "KP", alpha3Code = "PRK", numericCode = 408),
			make(code = "KR", alpha3Code = "KOR", numericCode = 410),
			make(code = "KW", alpha3Code = "KWT", numericCode = 414),
			make(code = "KY", alpha3Code = "CYM", numericCode = 136),
			make(code = "KZ", alpha3Code = "KAZ", numericCode = 398),
			make(code = "LA", alpha3Code = "LAO", numericCode = 418),
			make(code = "LB", alpha3Code = "LBN", numericCode = 422),
			make(code = "LC", alpha3Code = "LCA", numericCode = 662),
			make(code = "LI", alpha3Code = "LIE", numericCode = 438),
			make(code = "LK", alpha3Code = "LKA", numericCode = 144),
			make(code = "LR", alpha3Code = "LBR", numericCode = 430),
			make(code = "LS", alpha3Code = "LSO", numericCode = 426),
			make(code = "LT", alpha3Code = "LTU", numericCode = 440),
			make(code = "LU", alpha3Code = "LUX", numericCode = 442),
			make(code = "LV", alpha3Code = "LVA", numericCode = 428),
			make(code = "LY", alpha3Code = "LBY", numericCode = 434),
			make(code = "MA", alpha3Code = "MAR", numericCode = 504),
			make(code = "MC", alpha3Code = "MCO", numericCode = 492),
			make(code = "MD", alpha3Code = "MDA", numericCode = 498),
			make(code = "ME", alpha3Code = "MNE", numericCode = 499),
			make(code = "MF", alpha3Code = "MAF", numericCode = 663),
			make(code = "MG", alpha3Code = "MDG", numericCode = 450),
			make(code = "MH", alpha3Code = "MHL", numericCode = 584),
			make(code = "MK", alpha3Code = "MKD", numericCode = 807),
			make(code = "ML", alpha3Code = "MLI", numericCode = 466),
			make(code = "MM", alpha3Code = "MMR", numericCode = 104),
			make(code = "MN", alpha3Code = "MNG", numericCode = 496),
			make(code = "MO", alpha3Code = "MAC", numericCode = 446),
			make(code = "MP", alpha3Code = "MNP", numericCode = 580),
			make(code = "MQ", alpha3Code = "MTQ", numericCode = 474),
			make(code = "MR", alpha3Code = "MRT", numericCode = 478),
			make(code = "MS", alpha3Code = "MSR", numericCode = 500),
			make(code = "MT", alpha3Code = "MLT", numericCode = 470),
			make(code = "MU", alpha3Code = "MUS", numericCode = 480),
			make(code = "MV", alpha3Code = "MDV", numericCode = 462),
			make(code = "MW", alpha3Code = "MWI", numericCode = 454),
			make(code = "MX", alpha3Code = "MEX", numericCode = 484),
			make(code = "MY", alpha3Code = "MYS", numericCode = 458),
			make(code = "MZ", alpha3Code = "MOZ", numericCode = 508),
			make(code = "NA", alpha3Code = "NAM", numericCode = 516),
			make(code = "NC", alpha3Code = "NCL", numericCode = 540),
			make(code = "NE", alpha3Code = "NER", numericCode = 562),
			make(code = "NF", alpha3Code = "NFK", numericCode = 574),
			make(code = "NG", alpha3Code = "NGA", numericCode = 566),
			make(code = "NI", alpha3Code = "NIC", numericCode = 558),
			make(code = "NL", alpha3Code = "NLD", numericCode = 528),
			make(code = "NO", alpha3Code = "NOR", numericCode = 578),
			make(code = "NP", alpha3Code = "NPL", numericCode = 524),
			make(code = "NR", alpha3Code = "NRU", numericCode = 520),
			make(code = "NU", alpha3Code = "NIU", numericCode = 570),
			make(code = "NZ", alpha3Code = "NZL", numericCode = 554),
			make(code = "OM", alpha3Code = "OMN", numericCode = 512),
			make(code = "PA", alpha3Code = "PAN", numericCode = 591),
			make(code = "PE", alpha3Code = "PER", numericCode = 604),
			make(code = "PF", alpha3Code = "PYF", numericCode = 258),
			make(code = "PG", alpha3Code = "PNG", numericCode = 598),
			make(code = "PH", alpha3Code = "PHL", numericCode = 608),
			make(code = "PK", alpha3Code = "PAK", numericCode = 586),
			make(code = "PL", alpha3Code = "POL", numericCode = 616),
			make(code = "PM", alpha3Code = "SPM", numericCode = 666),
			make(code = "PN", alpha3Code = "PCN", numericCode = 612),
			make(code = "PR", alpha3Code = "PRI", numericCode = 630),
			make(code = "PS", alpha3Code = "PSE", numericCode = 275),
			make(code = "PT", alpha3Code = "PRT", numericCode = 620),
			make(code = "PW", alpha3Code = "PLW", numericCode = 585),
			make(code = "PY", alpha3Code = "PRY", numericCode = 600),
			make(code = "QA", alpha3Code = "QAT", numericCode = 634),
			make(code = "RE", alpha3Code = "REU", numericCode = 638),
			make(code = "RO", alpha3Code = "ROU", numericCode = 642),
			make(code = "RS", alpha3Code = "SRB", numericCode = 688),
			make(code = "RU", alpha3Code = "RUS", numericCode = 643),
			make(code = "RW", alpha3Code = "RWA", numericCode = 646),
			make(code = "SA", alpha3Code = "SAU", numericCode = 682),
			make(code = "SB", alpha3Code = "SLB", numericCode = 90),
			make(code = "SC", alpha3Code = "SYC", numericCode = 690),
			make(code = "SD", alpha3Code = "SDN", numericCode = 729),
			make(code = "SE", alpha3Code = "SWE", numericCode = 752),
			make(code = "SG", alpha3Code = "SGP", numericCode = 702),
			make(code = "SH", alpha3Code = "SHN", numericCode = 654),
			make(code = "SI", alpha3Code = "SVN", numericCode = 705),
			make(code = "SJ", alpha3Code = "SJM", numericCode = 744),
			make(code = "SK", alpha3Code = "SVK", numericCode = 703),
			make(code = "SL", alpha3Code = "SLE", numericCode = 694),
			make(code = "SM", alpha3Code = "SMR", numericCode = 674),
			make(code = "SN", alpha3Code = "SEN", numericCode = 686),
			make(code = "SO", alpha3Code = "SOM", numericCode = 706),
			make(code = "SR", alpha3Code = "SUR", numericCode = 740),
			make(code = "SS", alpha3Code = "SSD", numericCode = 728),
			make(code = "ST", alpha3Code = "STP", numericCode = 678),
			make(code = "SV", alpha3Code = "SLV", numericCode = 222),
			make(code = "SX", alpha3Code = "SXM", numericCode = 534),
			make(code = "SY", alpha3Code = "SYR", numericCode = 760),
			make(code = "SZ", alpha3Code = "SWZ", numericCode = 748),
			make(code = "TC", alpha3Code = "TCA", numericCode = 796),
			make(code = "TD", alpha3Code = "TCD", numericCode = 148),
			make(code = "TF", alpha3Code = "ATF", numericCode = 260),
			make(code = "TG", alpha3Code = "TGO", numericCode = 768),
			make(code = "TH", alpha3Code = "THA", numericCode = 764),
			make(code = "TJ", alpha3Code = "TJK", numericCode = 762),
			make(code = "TK", alpha3Code = "TKL", numericCode = 772),
			make(code = "TL", alpha3Code = "TLS", numericCode = 626),
			make(code = "TM", alpha3Code = "TKM", numericCode = 795),
			make(code = "TN", alpha3Code = "TUN", numericCode = 788),
			make(code = "TO", alpha3Code = "TON", numericCode = 776),
			make(code = "TR", alpha3Code = "TUR", numericCode = 792),
			make(code = "TT", alpha3Code = "TTO", numericCode = 780),
			make(code = "TV", alpha3Code = "TUV", numericCode = 798),
			make(code = "TW", alpha3Code = "TWN", numericCode = 158),
			make(code = "TZ", alpha3Code = "TZA", numericCode = 834),
			make(code = "UA", alpha3Code = "UKR", numericCode = 804),
			make(code = "UG", alpha3Code = "UGA", numericCode = 800),
			make(code = "UM", alpha3Code = "UMI", numericCode = 581),
			make(code = "US", alpha3Code = "USA", numericCode = 840),
			make(code = "UY", alpha3Code = "URY", numericCode = 858),
			make(code = "UZ", alpha3Code = "UZB", numericCode = 860),
			make(code = "VA", alpha3Code = "VAT", numericCode = 336),
			make(code = "VC", alpha3Code = "VCT", numericCode = 670),
			make(code = "VE", alpha3Code = "VEN", numericCode = 862),
			make(code = "VG", alpha3Code = "VGB", numericCode = 92),
			make(code = "VI", alpha3Code = "VIR", numericCode = 850),
			make(code = "VN", alpha3Code = "VNM", numericCode = 704),
			make(code = "VU", alpha3Code = "VUT", numericCode = 548),
			make(code = "WF", alpha3Code = "WLF", numericCode = 876),
			make(code = "WS", alpha3Code = "WSM", numericCode = 882),
			make(code = "YE", alpha3Code = "YEM", numericCode = 887),
			make(code = "YT", alpha3Code = "MYT", numericCode = 175),
			make(code = "ZA", alpha3Code = "ZAF", numericCode = 710),
			make(code = "ZM", alpha3Code = "ZMB", numericCode = 894),
			make(code = "ZW", alpha3Code = "ZWE", numericCode = 716),
		)


		private val allByCode: Map<CountryCode, Country> = all.associateByTo(linkedMapOf()) { it.code }


		private fun make(code: String, alpha3Code: String, numericCode: Int): Country =
			Country(
				code = CountryCode(code),
				alpha3Code = alpha3Code,
				numericCode = numericCode
			)


		public fun forCode(code: CountryCode): Country =
			requireNotNull(forCodeOrNull(code)) { "Invalid ISO 3166-1 alpha-2 country code: $code" }


		public fun forCodeOrNull(code: CountryCode): Country? =
			allByCode[code]


		public fun forCode(code: String): Country =
			requireNotNull(forCodeOrNull(CountryCode.parse(code))) { "Invalid ISO 3166-1 alpha-2 country code: $code" }


		public fun forCodeOrNull(code: String): Country? =
			CountryCode.parseOrNull(code)?.let(::forCodeOrNull)
	}
}
