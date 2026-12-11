/*
 * Copyright (C) 2026 Alberto Irurueta Carro (alberto@irurueta.com)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.irurueta.units;

import org.junit.jupiter.api.Test;

import java.math.RoundingMode;
import java.text.FieldPosition;
import java.text.ParseException;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Answers.CALLS_REAL_METHODS;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.withSettings;

/**
 * Unit tests for {@link MeasureFormatter}.
 */
class MeasureFormatterTest {

    /**
     * Value used in tests.
     */
    private static final int VALUE = 5;

    /**
     * Number of digits used in tests.
     */
    private static final int DIGITS = 4;

    /**
     * Symbol returned by the stubbed formatter.
     */
    private static final String SYMBOL = "m";

    /**
     * Expected formatted text of {@link #VALUE} and {@link #SYMBOL}.
     */
    private static final String FORMATTED = "5 m";

    /**
     * Checks that the default constructor uses the default locale and pattern.
     */
    @Test
    void constructor_whenEmpty_usesDefaults() {
        final var formatter = create();

        assertEquals(Locale.getDefault(), formatter.getLocale());
        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
        assertNotNull(formatter.getNumberFormat());
    }

    /**
     * Checks that the constructor with a locale stores it.
     */
    @Test
    void constructor_whenLocale_storesLocale() {
        final var formatter = create(Locale.FRANCE);

        assertEquals(Locale.FRANCE, formatter.getLocale());
        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null locale is rejected.
     */
    @Test
    void constructor_whenNullLocale_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> createReal(null));
    }

    /**
     * Checks that formatters with the same configuration are equal and share hash code.
     */
    @Test
    void equals_whenSameConfiguration_returnsTrue() {
        final var formatter1 = createReal(Locale.US);
        final var formatter2 = createReal(Locale.US);

        assertEquals(formatter1, formatter2);
        assertEquals(formatter1.hashCode(), formatter2.hashCode());
        assertEquals(formatter1.getNumberFormat(), formatter2.getNumberFormat());
    }

    /**
     * Checks that a formatter is equal to itself.
     */
    @Test
    void equals_whenSameInstance_returnsTrue() {
        final var formatter = createReal(Locale.US);

        assertEquals(formatter, formatter);
    }

    /**
     * Checks that a formatter is not equal to null nor to another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var formatter = createReal(Locale.US);

        assertNotEquals(null, formatter);
        assertNotEquals(formatter, new Object());
    }

    /**
     * Checks that formatters with different locales are not equal.
     */
    @Test
    void equals_whenDifferentLocale_returnsFalse() {
        final var formatter1 = createReal(Locale.US);
        final var formatter2 = createReal(Locale.FRANCE);

        assertNotEquals(formatter1, formatter2);
    }

    /**
     * Checks that formatters with different patterns are not equal.
     */
    @Test
    void equals_whenDifferentPattern_returnsFalse() {
        final var formatter1 = createReal(Locale.US);
        final var formatter2 = createReal(Locale.US);

        formatter2.setValueAndUnitFormatPattern("{1} {0}");

        assertNotEquals(formatter1, formatter2);
    }

    /**
     * Checks that a formatter has a stable hash code.
     */
    @Test
    void hashCode_whenSameInstance_returnsSameHash() {
        final var formatter = createReal(Locale.US);

        assertEquals(formatter.hashCode(), formatter.hashCode());
    }

    /**
     * Checks that a value and unit are formatted.
     */
    @Test
    void format_whenNumberAndUnit_returnsFormattedText() {
        final var formatter = create(Locale.US);

        assertEquals(FORMATTED, formatter.format(Integer.valueOf(VALUE), DistanceUnit.METER));
    }

    /**
     * Checks that a primitive value and unit are formatted.
     */
    @Test
    void format_whenDoubleAndUnit_returnsFormattedText() {
        final var formatter = create(Locale.US);

        assertEquals(FORMATTED, formatter.format((double) VALUE, DistanceUnit.METER));
    }

    /**
     * Checks that a measurement is formatted.
     */
    @Test
    void format_whenMeasurement_returnsFormattedText() {
        final var formatter = create(Locale.US);

        assertEquals(FORMATTED, formatter.format(new Distance(VALUE, DistanceUnit.METER)));
    }

    /**
     * Checks that formatting appends to a buffer.
     */
    @Test
    void format_whenBuffer_appendsFormattedText() {
        final var formatter = create(Locale.US);

        final var buffer1 = formatter.format(Integer.valueOf(VALUE), DistanceUnit.METER, new StringBuffer(),
                new FieldPosition(0));
        final var buffer2 = formatter.format((double) VALUE, DistanceUnit.METER, new StringBuffer(),
                new FieldPosition(0));
        final var buffer3 = formatter.format(new Distance(VALUE, DistanceUnit.METER), new StringBuffer(),
                new FieldPosition(0));

        assertEquals(FORMATTED, buffer1.toString());
        assertEquals(FORMATTED, buffer2.toString());
        assertEquals(FORMATTED, buffer3.toString());
    }

    /**
     * Checks that the available locales are returned.
     */
    @Test
    void getAvailableLocales_whenCalled_returnsLocales() {
        assertTrue(MeasureFormatter.getAvailableLocales().length > 0);
    }

    /**
     * Checks that the unit system is taken from the locale.
     */
    @Test
    void getUnitSystem_whenLocale_returnsLocaleSystem() {
        assertEquals(UnitSystem.IMPERIAL, create(Locale.US).getUnitSystem());
        assertEquals(UnitSystem.METRIC, create(Locale.FRANCE).getUnitSystem());
    }

    /**
     * Checks fraction digit accessors.
     */
    @Test
    void setMaximumFractionDigits_whenValue_updatesDigits() {
        final var formatter = create(Locale.US);

        formatter.setMaximumFractionDigits(DIGITS);
        formatter.setMinimumFractionDigits(1);

        assertEquals(DIGITS, formatter.getMaximumFractionDigits());
        assertEquals(1, formatter.getMinimumFractionDigits());
    }

    /**
     * Checks integer digit accessors.
     */
    @Test
    void setMaximumIntegerDigits_whenValue_updatesDigits() {
        final var formatter = create(Locale.US);

        formatter.setMaximumIntegerDigits(DIGITS);
        formatter.setMinimumIntegerDigits(1);

        assertEquals(DIGITS, formatter.getMaximumIntegerDigits());
        assertEquals(1, formatter.getMinimumIntegerDigits());
    }

    /**
     * Checks rounding mode accessors.
     */
    @Test
    void setRoundingMode_whenValue_updatesRoundingMode() {
        final var formatter = create(Locale.US);

        formatter.setRoundingMode(RoundingMode.UP);

        assertEquals(RoundingMode.UP, formatter.getRoundingMode());
    }

    /**
     * Checks grouping accessors.
     */
    @Test
    void setGroupingUsed_whenValue_updatesGrouping() {
        final var formatter = create(Locale.US);

        formatter.setGroupingUsed(false);
        assertFalse(formatter.isGroupingUsed());

        formatter.setGroupingUsed(true);
        assertTrue(formatter.isGroupingUsed());
    }

    /**
     * Checks parse integer only accessors.
     */
    @Test
    void setParseIntegerOnly_whenValue_updatesFlag() {
        final var formatter = create(Locale.US);

        formatter.setParseIntegerOnly(true);
        assertTrue(formatter.isParseIntegerOnly());

        formatter.setParseIntegerOnly(false);
        assertFalse(formatter.isParseIntegerOnly());
    }

    /**
     * Checks that a new pattern is stored and used.
     */
    @Test
    void setValueAndUnitFormatPattern_whenValidPattern_updatesPattern() {
        final var formatter = create(Locale.US);

        formatter.setValueAndUnitFormatPattern("{1}{0}");

        assertEquals("{1}{0}", formatter.getValueAndUnitFormatPattern());
        assertEquals("m5", formatter.format(Integer.valueOf(VALUE), DistanceUnit.METER));
    }

    /**
     * Checks that a null pattern is rejected.
     */
    @Test
    void setValueAndUnitFormatPattern_whenNull_throwsIllegalArgumentException() {
        final var formatter = create(Locale.US);

        assertThrows(IllegalArgumentException.class, () -> formatter.setValueAndUnitFormatPattern(null));
    }

    /**
     * Checks unit validity detection.
     */
    @Test
    void isValidUnit_whenKnownAndUnknownUnit_returnsExpectedResult() {
        final var formatter = create(Locale.US);

        assertTrue(formatter.isValidUnit("5 m"));
        assertFalse(formatter.isValidUnit("5 x"));
    }

    /**
     * Checks measurement validity detection.
     */
    @Test
    void isValidMeasurement_whenDifferentSources_returnsExpectedResult() {
        final var formatter = create(Locale.US);

        assertTrue(formatter.isValidMeasurement("5 m"));
        assertFalse(formatter.isValidMeasurement("5 x"));
        assertFalse(formatter.isValidMeasurement("m"));
    }

    /**
     * Checks metric unit detection.
     */
    @Test
    void isMetricUnit_whenDifferentSources_returnsExpectedResult() {
        final var formatter = create(Locale.US);

        assertTrue(formatter.isMetricUnit("5 m"));
        assertFalse(formatter.isMetricUnit("5 ft"));
    }

    /**
     * Checks imperial unit detection.
     */
    @Test
    void isImperialUnit_whenDifferentSources_returnsExpectedResult() {
        final var formatter = create(Locale.US);

        assertTrue(formatter.isImperialUnit("5 ft"));
        assertFalse(formatter.isImperialUnit("5 m"));
    }

    /**
     * Checks that parsing sets value and unit on the measure.
     */
    @Test
    void internalParse_whenKnownUnit_returnsMeasure() throws ParseException, UnknownUnitException {
        final var formatter = create(Locale.US);
        final var measure = new Distance(0, DistanceUnit.MILE);

        final var result = formatter.internalParse("5 m", measure);

        assertSame(measure, result);
        assertEquals(VALUE, result.getValue().intValue());
        assertEquals(DistanceUnit.METER, result.getUnit());
    }

    /**
     * Checks that parsing an unknown unit is rejected.
     */
    @Test
    void internalParse_whenUnknownUnit_throwsUnknownUnitException() {
        final var formatter = create(Locale.US);
        final var measure = new Distance(0, DistanceUnit.MILE);

        assertThrows(UnknownUnitException.class, () -> formatter.internalParse("5 x", measure));
    }

    /**
     * Checks that a symbol at the start or end of text is found.
     */
    @Test
    void containsSymbol_whenSymbolDelimited_returnsTrue() {
        assertTrue(MeasureFormatter.containsSymbol("m", "m"));
        assertTrue(MeasureFormatter.containsSymbol("5 m", "m"));
        assertTrue(MeasureFormatter.containsSymbol("m 5", "m"));
    }

    /**
     * Checks that a symbol embedded in a word is not found.
     */
    @Test
    void containsSymbol_whenSymbolInsideWord_returnsFalse() {
        assertFalse(MeasureFormatter.containsSymbol("5 mi", "m"));
        assertFalse(MeasureFormatter.containsSymbol("5 am", "m"));
        assertFalse(MeasureFormatter.containsSymbol("5 x", "m"));
    }

    /**
     * Checks that a later occurrence of a symbol is found after an invalid one.
     */
    @Test
    void containsSymbol_whenLaterOccurrenceValid_returnsTrue() {
        assertTrue(MeasureFormatter.containsSymbol("mi m", "m"));
    }

    /**
     * Checks that a clone is equal but independent.
     */
    @Test
    void clone_whenFormatUsed_returnsEqualIndependentCopy() throws CloneNotSupportedException {
        final var formatter = create(Locale.US);
        formatter.format(Integer.valueOf(VALUE), DistanceUnit.METER, new StringBuffer(), new FieldPosition(0));

        final var copy = formatter.clone();

        assertNotSame(formatter, copy);
        assertEquals(formatter.getLocale(), copy.getLocale());
        assertEquals(formatter.getValueAndUnitFormatPattern(), copy.getValueAndUnitFormatPattern());
        assertNotSame(formatter.getNumberFormat(), copy.getNumberFormat());
        assertEquals(formatter.getNumberFormat(), copy.getNumberFormat());
    }

    /**
     * Creates a formatter with the default locale, stubbing abstract methods.
     *
     * @return a formatter.
     */
    @SuppressWarnings("unchecked")
    private static MeasureFormatter<Distance, DistanceUnit> create() {
        final var formatter = mock(MeasureFormatter.class,
                withSettings().useConstructor().defaultAnswer(CALLS_REAL_METHODS));
        stub(formatter);
        return formatter;
    }

    /**
     * Creates a formatter for a locale, stubbing abstract methods.
     *
     * @param locale locale of the formatter.
     * @return a formatter.
     */
    @SuppressWarnings("unchecked")
    private static MeasureFormatter<Distance, DistanceUnit> create(final Locale locale) {
        final var formatter = mock(MeasureFormatter.class,
                withSettings().useConstructor(locale).defaultAnswer(CALLS_REAL_METHODS));
        stub(formatter);
        return formatter;
    }

    /**
     * Creates a concrete formatter, since mocks do not delegate {@code equals} to the real implementation.
     *
     * @param locale locale of the formatter.
     * @return a formatter.
     */
    private static MeasureFormatter<Distance, DistanceUnit> createReal(final Locale locale) {
        return new DistanceFormatter(locale);
    }

    /**
     * Stubs the abstract methods of a formatter.
     *
     * @param formatter formatter to be stubbed.
     */
    private static void stub(final MeasureFormatter<Distance, DistanceUnit> formatter) {
        when(formatter.getUnitSymbol(any())).thenReturn(SYMBOL);
        when(formatter.findUnit(any())).thenAnswer(invocation ->
                ((String) invocation.getArgument(0)).contains(SYMBOL) ? DistanceUnit.METER : null);
        when(formatter.getUnitSystem(any(String.class))).thenAnswer(invocation -> {
            final var source = (String) invocation.getArgument(0);
            if (source.contains("ft")) {
                return UnitSystem.IMPERIAL;
            }
            return source.contains(SYMBOL) ? UnitSystem.METRIC : null;
        });
    }
}
