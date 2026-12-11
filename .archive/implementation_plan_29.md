# Implementation plan: Code best practices

## Task summary

Bring the existing code in line with the Java conventions in `.claude/skills/iru-java-code-one-task/reference/`
(member ordering, `var`, test names, test Javadoc, named constants), with no behaviour or public API change, and record
the conventions in `CLAUDE.md` and `checkstyle.xml` so they are preserved.

Source: GitHub issue #29
Base branch: develop
Evidence: none

Choices made on the user's behalf (challenge during review):

- **Test name separator**: the issue shows `""`; taken as underscores, as in the skills:
  `methodBeingTested_whenCondition_expectedResult`.
- **This is the dedicated restyle** that `mandatory-rules.md` and `class-member-ordering.md` ask for, so their "leave
  untouched code alone" rule does not apply to the files named here.
- **Distance tests go first** (Group 4) as the pattern that the other families copy in Groups 5 and 6.
- **Test Checkstyle runs use a temporary config and POM**: test sources are not added to the project's own Checkstyle
  run, which would also enforce rules the issue does not ask for (`MultipleStringLiterals`, `ImportOrder`).

Open clarifications: none

## Acceptance criteria coverage

| # | Criterion | Verification method | Covered by tasks | Evidence |
|---|---|---|---|---|
| 1 | "AC1 (R1). `mvn checkstyle:check` reports 0 violations with the two new modules, and the three files named for visibility order follow R1." | `mvn checkstyle:check`; review of the three files | Task 2, Task 3, Task 4, Task 5 | text |
| 2 | "AC2 (R1, R2). The production diff contains only member moves and the R2 edits (including the license header), with no public API change." | sorted `javap -protected` comparison and diff review | Task 1, Task 2, Task 3, Task 4, Task 23 | text |
| 3 | "AC3 (R2). The only explicitly typed locals left in production code are the seven listed in R2; none are left in tests." | source scan | Task 2, Task 4, Task 7, Task 9 to Task 20, Task 23 | text |
| 4 | "AC4 (R3). Every `@Test` method name matches `^[a-z][A-Za-z0-9]*_when[A-Z0-9][A-Za-z0-9]*_[a-z][A-Za-z0-9]*$`." | source scan | Task 7 to Task 21, Task 23 | text |
| 5 | "AC5 (R3, R4). `mvn test` passes with at least 1346 tests, and JaCoCo line and branch coverage are no lower than before." | unit tests and JaCoCo, against Task 1 | Task 1, Task 7 to Task 21, Task 23 | text |
| 6 | "AC6 (R4). With test sources included, Checkstyle reports no `MagicNumber` or `JavadocVariable` violations, and every test type and method has Javadoc." | Checkstyle with a temporary config | Task 7 to Task 21, Task 23 | text |
| 7 | "AC7 (R4). `MeasurementTest` and `MeasureFormatterTest` exist, and `SerializationHelper` meets R4." | unit tests `MeasurementTest`, `MeasureFormatterTest` | Task 8 | text |
| 8 | "AC8 (R5). `CLAUDE.md` and `checkstyle.xml` contain the R5 changes." | file review | Task 5, Task 6 | text |
| 9 | "AC-DOC. Functional documentation: not required — internal refactor with no change in behaviour, configuration or interfaces." | not required: internal refactor | Task 24 | none |

## Current code state

- Single package `com.irurueta.units`, Java 21, Maven without wrapper, JUnit 5.13.4, Mockito 5.19.0 (declared but not
  used yet). 17 measurement families of `<X>Unit`, `<X>`, `<X>Converter` and `<X>Formatter`.
- Baseline at a38dc33: 1346 tests pass; 0 Checkstyle violations. Adding `OverloadMethodsDeclarationOrder` gives 56
  (all in production code); adding `FinalParameters` gives 0.
- Tests: 67 test classes plus `SerializationHelper`. The 16 `Force`, `Pressure`, `Energy` and `Power` test classes
  already follow the naming and Javadoc rules: use `ForceUnitTest` as the style reference. The other 51 classes hold
  the 1053 misnamed methods.
- `SerializationHelper.java` (tests) and `TemperatureFormatter.java` have no license header.
- **Build side effect**: every Maven run rewrites `src/main/resources/com/irurueta/units/build-info.properties`, which
  is tracked. Run `git restore src/main/resources/com/irurueta/units/build-info.properties` after builds; it must not
  appear in the diff. `.DS_Store` and `.secrets.baseline` are untracked and were there before: leave them.
- Precedent: `.archive/implementation_plan_23.md` (baseline first, edits by file set, final comparison).

### Rules for every test task (Tasks 7 to 21)

Read `mandatory-rules.md`, `testing.md`, `javadoc.md` and `class-member-ordering.md` first. Then, in each file:

1. **Names**: rename to `methodBeingTested_whenCondition_expectedResult`. The first part is the production method name,
   or `constructor`. With no particular condition use `whenCalled`.
2. **Split** a test that checks several behaviours (typically `testConstructor`, `testGetSetX`, `testIsSetX`,
   `testEquals`, and tests mixing success with `assertThrows`). Keep every existing assertion; never weaken one.
3. **Numeric suffixes** (`testAdd1` to `testAdd7`): read the body and name the overload exercised, for example
   `add_whenTwoValuesAndResultUnit_returnsSum`.
4. **Javadoc** on the class, every test, field and helper: one sentence with the scenario and expected outcome.
5. **Constants**: no literal that Checkstyle `MagicNumber` reports (anything but -1, 0, 1 and 2); use `private static
   final` constants at the top of the class.
6. **Locals**: `final var`. Where a local is reassigned, split the test or use separate locals.
7. Leave `new Random()`, `new Locale(...)` and the wildcard assertion import as they are (out of scope). No production
   file is edited in these tasks.

Example, from `DistanceTest.testConstructor`:

```java
/**
 * Checks that a null value is rejected.
 */
@Test
void constructor_whenNullValue_throwsIllegalArgumentException() {
    assertThrows(IllegalArgumentException.class, () -> new Distance(null, DistanceUnit.METER));
}
```

## Implementation steps

### Group 1 (Parallelizable: yes)

- [x] Task 1. Record the baseline (no source change)
  - [x] Task 1.1. Run `mvn clean package` and note here the test count and the JaCoCo line and branch totals
    (covered/total) from `target/site/jacoco/jacoco.csv`. Delegate to `iru-gate-runner`.
    Baseline: 1346 tests, 0 failures/errors/skipped; JaCoCo line 3414/3423 (99.7%), branch 1273/1295 (98.3%).
  - [x] Task 1.2. Save the sorted output of `javap -protected` for every class in `target/classes` to a temporary
    directory outside the repository, and note its path here for Task 23.
    Saved to a temporary directory.
  - [x] Task 1.3. Restore `build-info.properties`.

### Group 2 (Parallelizable: yes)

Checkstyle only reaches 0 once all four tasks have landed; validate at the end of the group. Move members together with
their Javadoc; change no signature or body beyond what is listed.

- [x] Task 2. Group overloads in the 17 measurement classes _(java)_ — implemented; validated: 1346 tests pass, line 99.7%/branch 98.3% unchanged, Checkstyle 0 violations, SpotBugs/PMD no errors
  - [x] Task 2.1. In `Acceleration`, `Angle`, `AngularAcceleration`, `AngularSpeed`, `Distance`, `Energy`, `Force`,
    `Frequency`, `MagneticFluxDensity`, `Power`, `Pressure`, `Speed`, `Surface`, `Temperature`, `Time`, `Volume` and
    `Weight`, make all `add` overloads contiguous, followed by all `addAndReturnNew`, then all `subtract`, then all
    `subtractAndReturnNew`.
  - [x] Task 2.2. In `AngularAcceleration.java:144`, declare `result` with `final var`.
- [x] Task 3. Group overloads in the 17 converters _(java)_ — implemented; validated: 1346 tests pass, line 99.7%/branch 98.3% unchanged, Checkstyle 0 violations, SpotBugs/PMD no errors
  - [x] Task 3.1. In each `<X>Converter` of the same 17 families, move `convertAndReturnNew` after the last `convert`
    overload.
- [x] Task 4. Fix the base classes, formatters and remaining production findings _(java)_ -- implemented; validated: 1346 tests pass, line 99.7%/branch 98.3% unchanged, Checkstyle 0 violations, SpotBugs/PMD no errors
  - [x] Task 4.1. `Measurement`: package-private constructor above the private one; both `equals` overloads contiguous;
    private static `validate` after the last public method and before the nested record.
  - [x] Task 4.2. `MeasureFormatter`: both `getUnitSystem` overloads contiguous; methods in the order public, protected
    (`clone`), package-private (`getNumberFormat`, `internalParse`, `containsSymbol`, `internalClone`), private
    (`requireLocale`).
  - [x] Task 4.3. `FrequencyFormatter`, `MagneticFluxDensityFormatter`, `TimeFormatter`: both `getUnitSystem` overloads
    contiguous. `TimeFormatter`: public `parseMultiple` above private `splitUnit`.
  - [x] Task 4.4. Use `var`: `BuildInfo.java:130` (`final var stream`), `BuildInfo.java:155` (`var info`),
    `SpeedFormatter.java:223` and `UnitLocale.java:68` (`final var`). Leave the seven locals that cannot use `var`
    (issue R2) as they are.
  - [x] Task 4.5. `TimeUnit.java:143`: `final` catch parameter. `TemperatureFormatter`: add the license header used by
    the other formatters.
- [x] Task 5. Add the Checkstyle modules
  - [x] Task 5.1. (done; validated: 1346 tests pass, line 99.7%/branch 98.3% unchanged, Checkstyle 0 violations, SpotBugs/PMD no errors) In `checkstyle.xml`, add `OverloadMethodsDeclarationOrder` next to `DeclarationOrder`, and
    `FinalParameters`, both inside `TreeWalker`.

### Group 3 (Parallelizable: yes)

- [x] Task 6. Document the conventions in `CLAUDE.md`
  - [x] Task 6.1. Add a "Code conventions" section, applying to production and test code, with: member and visibility
    order, contiguous overloads, `final var`, `final` parameters, the test name pattern with an example, one behaviour
    per test, test Javadoc, named constants in tests, JUnit assertions, and Mockito instead of fakes. Link to
    `.claude/skills/iru-java-code-one-task/reference/`.
  - [x] Task 6.2. State that Checkstyle enforces overload grouping and `final` parameters, but not method visibility
    order, test names or test sources, so those need review.
  - [x] Task 6.3. Add `Force`, `Pressure`, `Energy` and `Power` to both lists of measurement families.

### Group 4 (Parallelizable: yes)

- [x] Task 7. Convert the Distance tests as the pattern for the other families _(java)_ — validated: 1463 tests pass, line 3414/3423, branch 1277/1295, Checkstyle 0.
  - [x] Task 7.1. Apply the test rules to `DistanceTest`, `DistanceConverterTest`, `DistanceFormatterTest` and
    `DistanceUnitTest`.
- [x] Task 8. Add the missing tests and convert the shared ones _(java)_ — implemented, tests added; validated: 1463 tests pass, line 3414/3423, branch 1277/1295, Checkstyle 0.
  - [x] Task 8.1. `MeasurementTest` (new): constructors, including null arguments; both `equals`; `hashCode`; getters
    and setters, including nulls. Use `mock(Measurement.class, withSettings().useConstructor(...)
    .defaultAnswer(CALLS_REAL_METHODS))`.
  - [x] Task 8.2. `MeasureFormatterTest` (new): constructors, including a null locale; `equals` and `hashCode`;
    `format`; number-format accessors; `setValueAndUnitFormatPattern(null)`; `isValidUnit`, `isValidMeasurement`,
    `isMetricUnit`, `isImperialUnit`; `internalParse` with an unknown unit; `containsSymbol`; `clone`. Same approach,
    stubbing the abstract methods.
  - [x] Task 8.3. `SerializationHelper`: license header, `final`, private constructor, Javadoc. — implemented, tests added; validated: 1463 tests pass, line 3414/3423, branch 1277/1295, Checkstyle 0.
  - [x] Task 8.4. Apply the test rules to `BuildInfoTest`, `UnitLocaleTest`, `UnitsExceptionTest` and
    `UnknownUnitExceptionTest`.

### Group 5 (Parallelizable: yes)

Each task applies the test rules to that family's test classes, using the converted Distance tests as the model.

- [x] Task 9. Convert the Acceleration tests: `AccelerationTest`, `AccelerationConverterTest`,
  `AccelerationFormatterTest`, `AccelerationUnitTest` _(java)_ — converted, 126 tests pass; validated: tests pass, line 3414/3423, branch 1277/1295, Checkstyle 0
- [x] Task 10. Convert the Angle tests: `AngleTest`, `AngleConverterTest`, `AngleFormatterTest` _(java)_ — implemented (188 tests pass); validated: tests pass, line 3414/3423, branch 1277/1295, Checkstyle 0
- [x] Task 11. Convert the AngularAcceleration tests: `AngularAccelerationTest`, `AngularAccelerationConverterTest`,
  `AngularAccelerationFormatterTest` _(java)_ — implemented; validated: tests pass, line 3414/3423, branch 1277/1295, Checkstyle 0
- [x] Task 12. Convert the AngularSpeed tests: `AngularSpeedTest`, `AngularSpeedConverterTest`,
  `AngularSpeedFormatterTest` _(java)_ — implemented; validated: tests pass, line 3414/3423, branch 1277/1295, Checkstyle 0
- [x] Task 13. Convert the Frequency tests: `FrequencyTest`, `FrequencyConverterTest`, `FrequencyFormatterTest` _(java)_ — implemented (FrequencyTest, FrequencyConverterTest, FrequencyFormatterTest); validated: tests pass, line 3414/3423, branch 1277/1295, Checkstyle 0
- [x] Task 14. Convert the MagneticFluxDensity tests: `MagneticFluxDensityTest`, `MagneticFluxDensityConverterTest`,
  `MagneticFluxDensityFormatterTest` _(java)_ -- converted (118 tests pass); validated: tests pass, line 3414/3423, branch 1277/1295, Checkstyle 0

### Group 6 (Parallelizable: yes)

Same as Group 5; kept separate so that each group is validated at a reviewable size.

- [x] Task 15. Convert the Speed tests: `SpeedTest`, `SpeedConverterTest`, `SpeedFormatterTest`, `SpeedUnitTest` _(java)_ — implemented; 80 tests split into 128, all pass; group validation pending
- [x] Task 16. Convert the Surface tests: `SurfaceTest`, `SurfaceConverterTest`, `SurfaceFormatterTest`,
  `SurfaceUnitTest` _(java)_ — converted; 87 -> 145 tests, all pass in scratch copy; group validation pending
- [x] Task 17. Convert the Temperature tests: `TemperatureTest`, `TemperatureConverterTest`,
  `TemperatureFormatterTest`, `TemperatureUnitTest` _(java)_ — converted; tests 76 -> 114 (all pass); group validation pending
- [x] Task 18. Convert the Time tests: `TimeTest`, `TimeConverterTest`, `TimeFormatterTest`, `TimeUnitTest` _(java)_ — implemented (4 test files; 90 -> 150 tests, all pass in scratch copy); group validation pending
- [x] Task 19. Convert the Volume tests: `VolumeTest`, `VolumeConverterTest`, `VolumeFormatterTest`,
  `VolumeUnitTest` _(java)_ -- converted (5/16/36/29 tests became 8/36/66/41, all pass in scratch copy); group validation pending
- [x] Task 20. Convert the Weight tests: `WeightTest`, `WeightConverterTest`, `WeightFormatterTest`,
  `WeightUnitTest` _(java)_ -- implemented (87 -> 143 tests, all pass in scratch copy); group validation pending
- [x] Task 21. Finish the Force, Pressure, Energy and Power tests (16 classes): replace magic numbers, use `final var`
  and fill any Javadoc gap; their names already comply _(java)_ — implemented (11 of 16 files changed, no Javadoc gaps); 293 tests pass in scratch copy, 0 MagicNumber violations; group validation pending

### Group 7 (Parallelizable: no — Task 23 verifies the final state and Task 24 documents it)

- [x] Task 22. Add a `### Changed` entry under `## [Unreleased]` in `CHANGELOG.md`: code and tests follow the project's
  Java conventions, with no behaviour or public API change (GitHub issue #29).
  Result: CHANGELOG.md `### Changed` entry added under Unreleased.
- [x] Task 23. Verify the acceptance criteria — verified.
  - [x] Task 23.1. `mvn clean package` and `mvn checkstyle:check` through `iru-gate-runner`: at least 1346 tests, all
    passing, 0 violations, and line and branch coverage no lower than Task 1.
    Result: 2093 tests, 0 failures; JaCoCo line 3414/3423, branch 1277/1295 (baseline 1273); Checkstyle 0 violations.
  - [x] Task 23.2. Compare sorted `javap -protected` output with Task 1.2: no difference.
    Result: sorted javap -protected identical to baseline (1704 lines).
  - [x] Task 23.3. From a temporary copy of `checkstyle.xml` and `pom.xml` outside version control, with
    `includeTestSourceDirectory` on and `MissingJavadocType` and `MissingJavadocMethod` added at `private` scope: no
    `MagicNumber`, `JavadocVariable` or missing-Javadoc violation in `src/test`. The command-line property for test
    sources has no effect, so it must be set in the POM copy.
    Result: temp config/POM in scratchpad; 0 MagicNumber/JavadocVariable/missing-Javadoc violations in src/test.
  - [x] Task 23.4. Scan for test names that do not match the AC4 pattern and for explicitly typed locals (AC3).
    Result: 2093 `@Test` names all match AC4; only the seven allowed explicit locals remain in production, none in tests.
  - [x] Task 23.5. Restore `build-info.properties` and confirm `git status` shows no unintended file.
    Result: build-info.properties restored; git status has no unintended file.
- [x] Task 24. Run `/iru-update-docs`; no page change is expected (AC-DOC: not required)
