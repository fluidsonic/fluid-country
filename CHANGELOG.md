# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/).

## [0.14.0] - 2026-03-28

### Changed

- Migrated to fluid-gradle 3.0.0 (Kotlin 2.3, Gradle 9.4.1, JDK 21+).
- Updated kotlinx-serialization from 1.5.1 to 1.10.0.
- `CountryCode` is now a value class.
- Improved test coverage with structural validation, multi-country checks, and serialization roundtrip tests.
- `Country` now implements `equals()` and `hashCode()` based on country code.
- `Country.all` now has deterministic alphabetical iteration order.

### Removed

- Removed Darwin targets (iOS, macOS, tvOS, watchOS).

### Fixed

- Fixed internal naming inconsistency (`iso3116` to `iso3166`).
- Removed unnecessary `@Serializer` annotation that caused compilation warnings.
- `Country.forCode()` and `CountryCode.parse()` now throw `IllegalArgumentException` instead of `IllegalStateException` for invalid input.
