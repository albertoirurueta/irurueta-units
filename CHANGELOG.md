# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project adheres to
[Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added

- Maven now rejects `SNAPSHOT` dependencies in release builds. Projects with a `-SNAPSHOT` version can still
  use them (GitHub issue #35).

## [1.4.2] - 2026-12-11

### Changed

- Code and tests now follow the project's Java conventions (member ordering, `var` for locals, test naming and
  Javadoc), with no behavior or public API change (GitHub issue #29).

### Fixed

- Formatters now use a pattern set with `setValueAndUnitFormatPattern` when appending to a `StringBuffer`, even if they
  had already formatted into one.
- Equal formatters now always have the same hash code; previously it changed after formatting into a `StringBuffer`.

## [1.4.1] - 2026-11-12

### Added

- Added `Force`, `Pressure`, `Energy` and `Power` measurement families, each with its unit enum, measurement class,
  converter and formatter (`ForceUnit`, `PressureUnit`, `EnergyUnit`, `PowerUnit` and related classes), plus unit tests
  (GitHub issue #13).
- Power includes `GIGAWATT` and Energy includes `MEGAJOULE`. Formatters match unit symbols as whole tokens, so
  unsupported prefixed units (for example `hPa` or `TW`) raise `UnknownUnitException` instead of being misparsed.

### Changed

- Raised the Java compiler source/target and CI JDK version from 17 to 21.
- Replaced the standalone `sonar-scanner` CLI step in the GitHub workflows with the `sonar-maven-plugin`
  (`mvn sonar:sonar`), so SonarCloud analysis runs under the same JDK 21 toolchain as the rest of the build.
  Sonar organization/project key/host settings moved from `sonar-project.properties` (removed) into
  `pom.xml` properties.
- Cleaned up pre-existing static analysis findings (Checkstyle, PMD and SpotBugs) across the library with no behavior
  change: named constants instead of magic numbers, `final` utility/helper classes, no redundant modifiers or hidden
  fields, and consistent indentation; the one line over the 120-column limit was wrapped. `checkstyle.xml` is now
  wired into the build via `maven-checkstyle-plugin` (`mvn checkstyle:check`) (GitHub issue #23).
- All converter utility classes, `BuildInfo` and `UnitLocale` are now `final`; public method signatures are
  unchanged.

### Fixed

- Formatters across all existing measurement families now match unit symbols as whole tokens when parsing, so a
  symbol that is only the suffix of a longer letter run is no longer misdetected.

## [1.4.0] - 2026-06-30

### Changed

- Added an Antora-based documentation site under `docs/` (site config, ROOT module, `reference.adoc`) and
  updated `README.md` with links to it.
- No changes to library source or tests in this release — it is documentation/tooling only.

## [1.3.2] - 2025-09-18

### Changed

- Migrated Maven Central publishing from the Nexus staging plugin/OSSRH to the Central Publishing Maven
  Plugin.
- Updated the license URL to `https` and bumped dependency/plugin versions (JUnit Jupiter, Mockito,
  Checkstyle, PMD, SpotBugs, JXR, Surefire/Failsafe, JaCoCo).
- Minor updates to GitHub Actions workflow files.

## [1.3.1] - 2024-10-19

### Fixed

- Corrected the `junit-jupiter` dependency to be scoped as `test`, since it was previously leaking as a
  compile-scope dependency to consumers of the library.

### Changed

- Synced dependency versions.

## [1.3.0] - 2024-10-15

### Changed

- Raised the Java compiler source/target from 1.7 to 17.
- Migrated the test suite from JUnit 4 to JUnit 5.
- Adopted Java type inference (`var`) in parts of the codebase.
- Bumped numerous build plugin versions (Checkstyle, PMD, SpotBugs, JaCoCo, Surefire/Failsafe, and others).

## [1.2.0] - 2023-11-15

### Changed

- Consolidated the duplicated `clone()` implementation from every `<X>Formatter` subclass into the shared
  `MeasureFormatter` base class.
- Applied checkstyle-driven formatting and Javadoc-alignment fixes across formatter and converter classes.
- Updated test assertions across the suite to follow the `assertEquals(expected, actual)` argument
  convention.
- Updated dependency versions and added a `manual_develop.yml` GitHub Actions workflow.

## [1.1.0] - 2021-12-11

### Added

- Initial reconstructed release: a Java library for representing, converting, formatting, and parsing
  physical measurement units, covering Distance, Speed, Temperature, Volume, Weight, Time, Surface,
  Acceleration, Angle, AngularSpeed, AngularAcceleration, Frequency, and MagneticFluxDensity.
- Each unit family follows the same `<X>Unit` / `<X>` / `<X>Converter` / `<X>Formatter` shape, built on the
  shared `Measurement`, `MeasureFormatter`, `UnitSystem`, and `UnitLocale` base types.
- Project migrated from Travis CI to GitHub Actions, with Checkstyle rules and SonarCloud/code-quality
  tooling in place.

[Unreleased]: https://github.com/albertoirurueta/irurueta-units/compare/1.4.2...HEAD
[1.4.2]: https://github.com/albertoirurueta/irurueta-units/compare/1.4.1...1.4.2
[1.4.1]: https://github.com/albertoirurueta/irurueta-units/compare/1.4.0...1.4.1
[1.4.0]: https://github.com/albertoirurueta/irurueta-units/compare/1.3.2...1.4.0
[1.3.2]: https://github.com/albertoirurueta/irurueta-units/compare/1.3.1...1.3.2
[1.3.1]: https://github.com/albertoirurueta/irurueta-units/compare/1.3.0...1.3.1
[1.3.0]: https://github.com/albertoirurueta/irurueta-units/compare/1.2.0...1.3.0
[1.2.0]: https://github.com/albertoirurueta/irurueta-units/compare/1.1.0...1.2.0
[1.1.0]: https://github.com/albertoirurueta/irurueta-units/releases/tag/1.1.0
