/*
 * Copyright (C) 2018 Alberto Irurueta Carro (alberto@irurueta.com)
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

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.FieldPosition;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link AngleFormatter}.
 */
class AngleFormatterTest {

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Value formatted and parsed in most tests.
     */
    private static final double VALUE = 5.5;

    /**
     * Number of digits used when configuring the number format.
     */
    private static final int DIGITS = 2;

    /**
     * Angle in degrees that is an exact number of minutes.
     */
    private static final double ANGLE_A = 45.5;

    /**
     * Angle in degrees whose seconds round up to a full minute.
     */
    private static final double ANGLE_B = 45.55;

    /**
     * Angle in degrees with a non-zero number of seconds.
     */
    private static final double ANGLE_C = 45.555;

    /**
     * Checks that the empty constructor uses the default locale and number format.
     */
    @Test
    void constructor_whenEmpty_usesDefaultLocaleAndFormat() {
        final var formatter = new AngleFormatter();

        assertEquals(Locale.getDefault(), formatter.getLocale());
        assertEquals(UnitLocale.getDefault(), formatter.getUnitSystem());
        assertEquals(NumberFormat.getInstance().getMaximumFractionDigits(), formatter.getMaximumFractionDigits());
        assertEquals(NumberFormat.getInstance().getMaximumIntegerDigits(), formatter.getMaximumIntegerDigits());
        assertEquals(NumberFormat.getInstance().getMinimumFractionDigits(), formatter.getMinimumFractionDigits());
        assertEquals(NumberFormat.getInstance().getMinimumIntegerDigits(), formatter.getMinimumIntegerDigits());
        assertEquals(NumberFormat.getInstance().getRoundingMode(), formatter.getRoundingMode());
        assertEquals(NumberFormat.getInstance().isGroupingUsed(), formatter.isGroupingUsed());
        assertEquals(NumberFormat.getInstance().isParseIntegerOnly(), formatter.isParseIntegerOnly());
        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN,
                formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that the constructor with a locale uses that locale and its number format.
     */
    @Test
    void constructor_whenLocale_usesLocaleAndFormat() {
        final var locale = new Locale("es", "ES");
        final var formatter = new AngleFormatter(locale);

        assertEquals(locale, formatter.getLocale());
        assertEquals(UnitLocale.getFrom(locale), formatter.getUnitSystem());
        assertEquals(NumberFormat.getInstance(locale).getMaximumFractionDigits(), formatter.getMaximumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMaximumIntegerDigits(), formatter.getMaximumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumFractionDigits(), formatter.getMinimumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumIntegerDigits(), formatter.getMinimumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getRoundingMode(), formatter.getRoundingMode());
        assertEquals(NumberFormat.getInstance(locale).isGroupingUsed(), formatter.isGroupingUsed());
        assertEquals(NumberFormat.getInstance(locale).isParseIntegerOnly(), formatter.isParseIntegerOnly());
        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN,
                formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null locale is rejected.
     */
    @Test
    void constructor_whenNullLocale_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new AngleFormatter((Locale) null));
    }

    /**
     * Checks that the copy constructor copies the locale and number format.
     */
    @Test
    void constructor_whenCopy_copiesLocaleAndFormat() {
        final var locale = new Locale("es", "ES");
        final var formatter = new AngleFormatter(locale);
        final var formatter2 = new AngleFormatter(formatter);

        assertEquals(locale, formatter2.getLocale());
        assertEquals(UnitLocale.getFrom(locale), formatter2.getUnitSystem());
        assertEquals(NumberFormat.getInstance(locale).getMaximumFractionDigits(),
                formatter2.getMaximumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMaximumIntegerDigits(), formatter2.getMaximumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumFractionDigits(),
                formatter2.getMinimumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumIntegerDigits(), formatter2.getMinimumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getRoundingMode(), formatter2.getRoundingMode());
        assertEquals(NumberFormat.getInstance(locale).isGroupingUsed(), formatter2.isGroupingUsed());
        assertEquals(NumberFormat.getInstance(locale).isParseIntegerOnly(), formatter2.isParseIntegerOnly());
        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN,
                formatter2.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null formatter to copy is rejected.
     */
    @Test
    void constructor_whenNullFormatter_throwsNullPointerException() {
        //noinspection DataFlowIssue
        assertThrows(NullPointerException.class, () -> new AngleFormatter((AngleFormatter) null));
    }

    /**
     * Checks that formatters with the same locale are equal.
     */
    @Test
    void equals_whenSameOrEqualFormatters_returnsTrue() {
        final var formatter1 = new AngleFormatter(Locale.ENGLISH);
        final var formatter2 = new AngleFormatter(Locale.ENGLISH);

        //noinspection EqualsWithItself
        assertEquals(formatter1, formatter1);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that formatters with different locales are not equal.
     */
    @Test
    void equals_whenDifferentLocale_returnsFalse() {
        final var formatter1 = new AngleFormatter(Locale.ENGLISH);
        final var formatter3 = new AngleFormatter(Locale.FRENCH);

        assertNotEquals(formatter1, formatter3);
    }

    /**
     * Checks that a formatter is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var formatter1 = new AngleFormatter(Locale.ENGLISH);

        assertNotEquals(formatter1, new Object());
        assertNotEquals(null, formatter1);
    }

    /**
     * Checks that equal formatters have the same hash code.
     */
    @Test
    void hashCode_whenEqualFormatters_returnsSameHashCode() {
        final var formatter1 = new AngleFormatter(Locale.ENGLISH);
        final var formatter2 = new AngleFormatter(Locale.ENGLISH);

        assertEquals(formatter1.hashCode(), formatter1.hashCode());
        assertEquals(formatter1.hashCode(), formatter2.hashCode());
    }

    /**
     * Checks that formatters with different locales have different hash codes.
     */
    @Test
    void hashCode_whenDifferentLocale_returnsDifferentHashCode() {
        final var formatter1 = new AngleFormatter(Locale.ENGLISH);
        final var formatter3 = new AngleFormatter(Locale.FRENCH);

        assertNotEquals(formatter1.hashCode(), formatter3.hashCode());
    }

    /**
     * Checks that a BigDecimal value in degrees is formatted with its unit symbol.
     */
    @Test
    void format_whenBigDecimalDegrees_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertEquals("5,5 º", formatter.format(new BigDecimal(VALUE), AngleUnit.DEGREES));
    }

    /**
     * Checks that a BigDecimal value in radians is formatted with its unit symbol.
     */
    @Test
    void format_whenBigDecimalRadians_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertEquals("5,5 rad", formatter.format(new BigDecimal(VALUE), AngleUnit.RADIANS));
    }

    /**
     * Checks that a BigDecimal value in degrees is formatted into a buffer with its unit symbol.
     */
    @Test
    void format_whenBigDecimalDegreesAndBuffer_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        final var buffer = new StringBuffer();
        assertEquals("5,5 º", formatter.format(new BigDecimal(VALUE),
                AngleUnit.DEGREES, buffer, new FieldPosition(0)).toString());
    }

    /**
     * Checks that a BigDecimal value in radians is formatted into a buffer with its unit symbol.
     */
    @Test
    void format_whenBigDecimalRadiansAndBuffer_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        final var buffer = new StringBuffer();
        assertEquals("5,5 rad", formatter.format(new BigDecimal(VALUE),
                AngleUnit.RADIANS, buffer, new FieldPosition(0)).toString());
    }

    /**
     * Checks that a primitive value in degrees is formatted with its unit symbol.
     */
    @Test
    void format_whenDoubleDegrees_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertEquals("5,5 º", formatter.format(VALUE, AngleUnit.DEGREES));
    }

    /**
     * Checks that a primitive value in radians is formatted with its unit symbol.
     */
    @Test
    void format_whenDoubleRadians_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertEquals("5,5 rad", formatter.format(VALUE, AngleUnit.RADIANS));
    }

    /**
     * Checks that a primitive value in degrees is formatted into a buffer with its unit symbol.
     */
    @Test
    void format_whenDoubleDegreesAndBuffer_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        final var buffer = new StringBuffer();
        assertEquals("5,5 º", formatter.format(VALUE,
                AngleUnit.DEGREES, buffer, new FieldPosition(0)).toString());
    }

    /**
     * Checks that a primitive value in radians is formatted into a buffer with its unit symbol.
     */
    @Test
    void format_whenDoubleRadiansAndBuffer_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        final var buffer = new StringBuffer();
        assertEquals("5,5 rad", formatter.format(VALUE,
                AngleUnit.RADIANS, buffer, new FieldPosition(0)).toString());
    }

    /**
     * Checks that an angle in degrees is formatted with its unit symbol.
     */
    @Test
    void format_whenAngleInDegrees_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertEquals("5,5 º", formatter.format(new Angle(VALUE, AngleUnit.DEGREES)));
    }

    /**
     * Checks that an angle in radians is formatted with its unit symbol.
     */
    @Test
    void format_whenAngleInRadians_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertEquals("5,5 rad", formatter.format(new Angle(VALUE, AngleUnit.RADIANS)));
    }

    /**
     * Checks that an angle in degrees is formatted into a buffer with its unit symbol.
     */
    @Test
    void format_whenAngleInDegreesAndBuffer_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        final var buffer = new StringBuffer();
        assertEquals("5,5 º", formatter.format(new Angle(VALUE, AngleUnit.DEGREES), buffer,
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that an angle in radians is formatted into a buffer with its unit symbol.
     */
    @Test
    void format_whenAngleInRadiansAndBuffer_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        final var buffer = new StringBuffer();
        assertEquals("5,5 rad", formatter.format(new Angle(VALUE, AngleUnit.RADIANS), buffer,
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a BigDecimal value in degrees is formatted and converted with its unit symbol.
     */
    @Test
    void formatAndConvert_whenBigDecimalDegrees_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 º", formatter.formatAndConvert(new BigDecimal("5.50"), AngleUnit.DEGREES));
    }

    /**
     * Checks that a BigDecimal value in radians is formatted and converted with its unit symbol.
     */
    @Test
    void formatAndConvert_whenBigDecimalRadians_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 rad", formatter.formatAndConvert(new BigDecimal("5.50"), AngleUnit.RADIANS));
    }

    /**
     * Checks that a primitive value in degrees is formatted and converted with its unit symbol.
     */
    @Test
    void formatAndConvert_whenDoubleDegrees_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 º", formatter.formatAndConvert(VALUE, AngleUnit.DEGREES));
    }

    /**
     * Checks that a primitive value in radians is formatted and converted with its unit symbol.
     */
    @Test
    void formatAndConvert_whenDoubleRadians_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 rad", formatter.formatAndConvert(VALUE, AngleUnit.RADIANS));
    }

    /**
     * Checks that an angle in degrees is formatted and converted with its unit symbol.
     */
    @Test
    void formatAndConvert_whenAngleInDegrees_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 º", formatter.formatAndConvert(new Angle(VALUE, AngleUnit.DEGREES)));
    }

    /**
     * Checks that an angle in radians is formatted and converted with its unit symbol.
     */
    @Test
    void formatAndConvert_whenAngleInRadians_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 rad", formatter.formatAndConvert(new Angle(VALUE, AngleUnit.RADIANS)));
    }

    /**
     * Checks that a BigDecimal value in degrees is formatted and converted for the metric unit system.
     */
    @Test
    void formatAndConvert_whenBigDecimalDegreesAndMetricSystem_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 º", formatter.formatAndConvert(new BigDecimal("5.50"),
                AngleUnit.DEGREES, UnitSystem.METRIC));
    }

    /**
     * Checks that a BigDecimal value in radians is formatted and converted for the metric unit system.
     */
    @Test
    void formatAndConvert_whenBigDecimalRadiansAndMetricSystem_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 rad", formatter.formatAndConvert(new BigDecimal("5.50"),
                AngleUnit.RADIANS, UnitSystem.METRIC));
    }

    /**
     * Checks that a BigDecimal value in degrees is formatted and converted for the imperial unit system.
     */
    @Test
    void formatAndConvert_whenBigDecimalDegreesAndImperialSystem_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 º", formatter.formatAndConvert(new BigDecimal("5.50"),
                AngleUnit.DEGREES, UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a BigDecimal value in radians is formatted and converted for the imperial unit system.
     */
    @Test
    void formatAndConvert_whenBigDecimalRadiansAndImperialSystem_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 rad", formatter.formatAndConvert(new BigDecimal("5.50"),
                AngleUnit.RADIANS, UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a primitive value in degrees is formatted and converted for the metric unit system.
     */
    @Test
    void formatAndConvert_whenDoubleDegreesAndMetricSystem_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 º", formatter.formatAndConvert(VALUE, AngleUnit.DEGREES, UnitSystem.METRIC));
    }

    /**
     * Checks that a primitive value in radians is formatted and converted for the metric unit system.
     */
    @Test
    void formatAndConvert_whenDoubleRadiansAndMetricSystem_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 rad", formatter.formatAndConvert(VALUE, AngleUnit.RADIANS, UnitSystem.METRIC));
    }

    /**
     * Checks that a primitive value in degrees is formatted and converted for the imperial unit system.
     */
    @Test
    void formatAndConvert_whenDoubleDegreesAndImperialSystem_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 º", formatter.formatAndConvert(VALUE, AngleUnit.DEGREES, UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a primitive value in radians is formatted and converted for the imperial unit system.
     */
    @Test
    void formatAndConvert_whenDoubleRadiansAndImperialSystem_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 rad", formatter.formatAndConvert(VALUE, AngleUnit.RADIANS, UnitSystem.IMPERIAL));
    }

    /**
     * Checks that an angle in degrees is formatted and converted for the metric unit system.
     */
    @Test
    void formatAndConvert_whenAngleInDegreesAndMetricSystem_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 º",
                formatter.formatAndConvert(new Angle(VALUE, AngleUnit.DEGREES), UnitSystem.METRIC));
    }

    /**
     * Checks that an angle in radians is formatted and converted for the metric unit system.
     */
    @Test
    void formatAndConvert_whenAngleInRadiansAndMetricSystem_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 rad",
                formatter.formatAndConvert(new Angle(VALUE, AngleUnit.RADIANS), UnitSystem.METRIC));
    }

    /**
     * Checks that an angle in degrees is formatted and converted for the imperial unit system.
     */
    @Test
    void formatAndConvert_whenAngleInDegreesAndImperialSystem_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 º",
                formatter.formatAndConvert(new Angle(VALUE, AngleUnit.DEGREES), UnitSystem.IMPERIAL));
    }

    /**
     * Checks that an angle in radians is formatted and converted for the imperial unit system.
     */
    @Test
    void formatAndConvert_whenAngleInRadiansAndImperialSystem_returnsFormattedText() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 rad",
                formatter.formatAndConvert(new Angle(VALUE, AngleUnit.RADIANS), UnitSystem.IMPERIAL));
    }

    /**
     * Checks that the available locales are those of the number format.
     */
    @Test
    void getAvailableLocales_whenCalled_returnsNumberFormatLocales() {
        final var locales = AngleFormatter.getAvailableLocales();

        assertArrayEquals(locales, NumberFormat.getAvailableLocales());
    }

    /**
     * Checks that the maximum fraction digits default to those of the number format.
     */
    @Test
    void getMaximumFractionDigits_whenCreated_returnsNumberFormatDefault() {
        final var formatter = new AngleFormatter();

        assertEquals(formatter.getMaximumFractionDigits(), NumberFormat.getInstance().getMaximumFractionDigits());
    }

    /**
     * Checks that the maximum fraction digits can be updated.
     */
    @Test
    void setMaximumFractionDigits_whenValidValue_updatesValue() {
        final var formatter = new AngleFormatter();

        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumFractionDigits());
    }

    /**
     * Checks that the maximum integer digits default to those of the number format.
     */
    @Test
    void getMaximumIntegerDigits_whenCreated_returnsNumberFormatDefault() {
        final var formatter = new AngleFormatter();

        assertEquals(formatter.getMaximumIntegerDigits(), NumberFormat.getInstance().getMaximumIntegerDigits());
    }

    /**
     * Checks that the maximum integer digits can be updated.
     */
    @Test
    void setMaximumIntegerDigits_whenValidValue_updatesValue() {
        final var formatter = new AngleFormatter();

        formatter.setMaximumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumIntegerDigits());
    }

    /**
     * Checks that the minimum fraction digits default to those of the number format.
     */
    @Test
    void getMinimumFractionDigits_whenCreated_returnsNumberFormatDefault() {
        final var formatter = new AngleFormatter();

        assertEquals(formatter.getMinimumFractionDigits(), NumberFormat.getInstance().getMinimumFractionDigits());
    }

    /**
     * Checks that the minimum fraction digits can be updated.
     */
    @Test
    void setMinimumFractionDigits_whenValidValue_updatesValue() {
        final var formatter = new AngleFormatter();

        formatter.setMinimumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumFractionDigits());
    }

    /**
     * Checks that the minimum integer digits default to those of the number format.
     */
    @Test
    void getMinimumIntegerDigits_whenCreated_returnsNumberFormatDefault() {
        final var formatter = new AngleFormatter();

        assertEquals(formatter.getMinimumIntegerDigits(), NumberFormat.getInstance().getMinimumIntegerDigits());
    }

    /**
     * Checks that the minimum integer digits can be updated.
     */
    @Test
    void setMinimumIntegerDigits_whenValidValue_updatesValue() {
        final var formatter = new AngleFormatter();

        formatter.setMinimumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumIntegerDigits());
    }

    /**
     * Checks that the rounding mode defaults to that of the number format.
     */
    @Test
    void getRoundingMode_whenCreated_returnsNumberFormatDefault() {
        final var formatter = new AngleFormatter();

        assertEquals(formatter.getRoundingMode(), NumberFormat.getInstance().getRoundingMode());
    }

    /**
     * Checks that the rounding mode can be updated.
     */
    @Test
    void setRoundingMode_whenValidValue_updatesValue() {
        final var formatter = new AngleFormatter();

        formatter.setRoundingMode(RoundingMode.UNNECESSARY);

        assertEquals(RoundingMode.UNNECESSARY, formatter.getRoundingMode());
    }

    /**
     * Checks that grouping defaults to that of the number format.
     */
    @Test
    void isGroupingUsed_whenCreated_returnsNumberFormatDefault() {
        final var formatter = new AngleFormatter();

        assertEquals(formatter.isGroupingUsed(), NumberFormat.getInstance().isGroupingUsed());
    }

    /**
     * Checks that grouping can be toggled.
     */
    @Test
    void setGroupingUsed_whenToggled_updatesValue() {
        final var formatter = new AngleFormatter();

        formatter.setGroupingUsed(!formatter.isGroupingUsed());

        assertEquals(formatter.isGroupingUsed(), !NumberFormat.getInstance().isGroupingUsed());
    }

    /**
     * Checks that integer-only parsing defaults to that of the number format.
     */
    @Test
    void isParseIntegerOnly_whenCreated_returnsNumberFormatDefault() {
        final var formatter = new AngleFormatter();

        assertEquals(formatter.isParseIntegerOnly(), NumberFormat.getInstance().isParseIntegerOnly());
    }

    /**
     * Checks that integer-only parsing can be toggled.
     */
    @Test
    void setParseIntegerOnly_whenToggled_updatesValue() {
        final var formatter = new AngleFormatter();

        formatter.setParseIntegerOnly(!formatter.isParseIntegerOnly());

        assertEquals(formatter.isParseIntegerOnly(), !NumberFormat.getInstance().isParseIntegerOnly());
    }

    /**
     * Checks that the default value and unit pattern is used.
     */
    @Test
    void getValueAndUnitFormatPattern_whenCreated_returnsDefaultPattern() {
        final var formatter = new AngleFormatter();

        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN,
                formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that the value and unit pattern can be updated.
     */
    @Test
    void setValueAndUnitFormatPattern_whenValidPattern_updatesPattern() {
        final var formatter = new AngleFormatter();

        formatter.setValueAndUnitFormatPattern("{0}{1}");

        assertEquals("{0}{1}", formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null pattern is rejected.
     */
    @Test
    void setValueAndUnitFormatPattern_whenNullPattern_throwsIllegalArgumentException() {
        final var formatter = new AngleFormatter();

        assertThrows(IllegalArgumentException.class, () -> formatter.setValueAndUnitFormatPattern(null));
    }

    /**
     * Checks that a Spanish locale uses the metric unit system.
     */
    @Test
    void getUnitSystem_whenSpanishLocale_returnsMetric() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem());
    }

    /**
     * Checks that a US locale uses the imperial unit system.
     */
    @Test
    void getUnitSystem_whenUsLocale_returnsImperial() {
        final var formatter = new AngleFormatter(new Locale("en", "US"));

        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem());
    }

    /**
     * Checks that known unit symbols, with or without trailing space, are valid.
     */
    @Test
    void isValidUnit_whenKnownSymbol_returnsTrue() {
        final var formatter = new AngleFormatter();

        assertTrue(formatter.isValidUnit("º"));
        assertTrue(formatter.isValidUnit("º "));

        assertTrue(formatter.isValidUnit("rad"));
        assertTrue(formatter.isValidUnit("rad "));
    }

    /**
     * Checks that an unknown unit symbol is not valid.
     */
    @Test
    void isValidUnit_whenUnknownSymbol_returnsFalse() {
        final var formatter = new AngleFormatter();

        assertFalse(formatter.isValidUnit("w"));
    }

    /**
     * Checks that measurements with a known unit are valid.
     */
    @Test
    void isValidMeasurement_whenKnownUnit_returnsTrue() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isValidMeasurement("5,5 º"));
        assertTrue(formatter.isValidMeasurement("5,5 rad"));
    }

    /**
     * Checks that a text without a value is not a valid measurement.
     */
    @Test
    void isValidMeasurement_whenNoValue_returnsFalse() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isValidMeasurement("m"));
    }

    /**
     * Checks that degrees and radians are metric units.
     */
    @Test
    void isMetricUnit_whenKnownUnit_returnsTrue() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isMetricUnit("5,5 º"));
        assertTrue(formatter.isMetricUnit("5,5 rad"));
    }

    /**
     * Checks that an unknown unit is not metric.
     */
    @Test
    void isMetricUnit_whenUnknownUnit_returnsFalse() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isMetricUnit("5,5 s"));
    }

    /**
     * Checks that no angle unit is imperial.
     */
    @Test
    void isImperialUnit_whenAnyUnit_returnsFalse() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isImperialUnit("5,5 º"));
        assertFalse(formatter.isImperialUnit("5,5 rad"));
        assertFalse(formatter.isImperialUnit("5,5 s"));
    }

    /**
     * Checks that the unit system of a text with a known unit is metric.
     */
    @Test
    void getUnitSystem_whenKnownUnitInSource_returnsMetric() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 º"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 rad"));
    }

    /**
     * Checks that the unit system of a text with an unknown unit is null.
     */
    @Test
    void getUnitSystem_whenUnknownUnitInSource_returnsNull() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertNull(formatter.getUnitSystem("5,5 s"));
    }

    /**
     * Checks that a text in degrees is parsed.
     */
    @Test
    void parse_whenDegrees_returnsAngleInDegrees() throws ParseException, UnknownUnitException {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        final var a = formatter.parse("5,5 º");

        assertEquals(VALUE, a.getValue().doubleValue(), 0.0);
        assertEquals(AngleUnit.DEGREES, a.getUnit());
    }

    /**
     * Checks that a text in radians is parsed.
     */
    @Test
    void parse_whenRadians_returnsAngleInRadians() throws ParseException, UnknownUnitException {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        final var a = formatter.parse("5,5 rad");

        assertEquals(VALUE, a.getValue().doubleValue(), 0.0);
        assertEquals(AngleUnit.RADIANS, a.getUnit());
    }

    /**
     * Checks that a text with an unknown unit is rejected.
     */
    @Test
    void parse_whenUnknownUnit_throwsUnknownUnitException() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertThrows(UnknownUnitException.class, () -> formatter.parse("5,5 s"));
    }

    /**
     * Checks that a text without a value is rejected.
     */
    @Test
    void parse_whenNoValue_throwsParseException() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertThrows(ParseException.class, () -> formatter.parse("m"));
    }

    /**
     * Checks that the unit is found in a text.
     */
    @Test
    void findUnit_whenKnownUnit_returnsUnit() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertEquals(AngleUnit.DEGREES, formatter.findUnit("5,5 º"));
        assertEquals(AngleUnit.RADIANS, formatter.findUnit("5,5 rad"));
    }

    /**
     * Checks that no unit is found in a text with an unknown unit.
     */
    @Test
    void findUnit_whenUnknownUnit_returnsNull() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertNull(formatter.findUnit("5,5 s"));
    }

    /**
     * Checks that the symbols of degrees and radians are returned.
     */
    @Test
    void getUnitSymbol_whenUnit_returnsSymbol() {
        final var formatter = new AngleFormatter();

        assertEquals(AngleFormatter.DEGREE, formatter.getUnitSymbol(AngleUnit.DEGREES));
        assertEquals(AngleFormatter.RADIAN, formatter.getUnitSymbol(AngleUnit.RADIANS));
    }

    /**
     * Checks that positive and negative angles are formatted as degrees and minutes.
     */
    @Test
    void formatDegreesAndMinutes_whenAngle_returnsDegreesAndMinutes() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        final var angle1 = new Angle(ANGLE_A, AngleUnit.DEGREES);
        final var angle2 = new Angle(-ANGLE_A, AngleUnit.DEGREES);

        assertEquals("45º 30'", formatter.formatDegreesAndMinutes(angle1));
        assertEquals("-46º 30'", formatter.formatDegreesAndMinutes(angle2));
    }

    /**
     * Checks that angles are formatted as degrees, minutes and seconds.
     */
    @Test
    void formatDegreesMinutesAndSeconds_whenAngle_returnsDegreesMinutesAndSeconds() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        final var angle1 = new Angle(ANGLE_A, AngleUnit.DEGREES);
        final var angle2 = new Angle(-ANGLE_A, AngleUnit.DEGREES);
        final var angle3 = new Angle(ANGLE_B, AngleUnit.DEGREES);
        final var angle4 = new Angle(ANGLE_C, AngleUnit.DEGREES);

        assertEquals("45º 30' 0\"", formatter.formatDegreesMinutesAndSeconds(angle1));
        assertEquals("-46º 30' 0\"", formatter.formatDegreesMinutesAndSeconds(angle2));
        assertEquals("45º 32' 60\"", formatter.formatDegreesMinutesAndSeconds(angle3));
        assertEquals("45º 33' 18\"", formatter.formatDegreesMinutesAndSeconds(angle4));
    }

    /**
     * Checks that degrees and minutes text is parsed back into the original angles.
     */
    @Test
    void parseDegreesAndMinutes_whenFormattedAngle_returnsOriginalAngle() throws ParseException, UnknownUnitException {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        final var angle1 = new Angle(ANGLE_A, AngleUnit.DEGREES);
        final var angle2 = new Angle(-ANGLE_A, AngleUnit.DEGREES);

        final var str1 = formatter.formatDegreesAndMinutes(angle1);
        final var str2 = formatter.formatDegreesAndMinutes(angle2);

        assertEquals("45º 30'", str1);
        assertEquals("-46º 30'", str2);

        final var angle1b = formatter.parseDegreesAndMinutes(str1);
        final var angle2b = formatter.parseDegreesAndMinutes(str2);

        assertEquals(AngleUnit.DEGREES, angle1b.getUnit());
        assertEquals(ANGLE_A, angle1b.getValue().doubleValue(), ERROR);

        assertEquals(AngleUnit.DEGREES, angle2b.getUnit());
        assertEquals(-ANGLE_A, angle2b.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a wrong degrees and minutes text is rejected.
     */
    @Test
    void parseDegreesAndMinutes_whenWrongText_throwsUnknownUnitException() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertThrows(UnknownUnitException.class, () -> formatter.parseDegreesAndMinutes("wrong"));
    }

    /**
     * Checks that degrees, minutes and seconds text is parsed back into the original angles.
     */
    @Test
    void parseDegreesMinutesAndSeconds_whenFormattedAngle_returnsOriginalAngle()
            throws ParseException, UnknownUnitException {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        final var angle1 = new Angle(ANGLE_A, AngleUnit.DEGREES);
        final var angle2 = new Angle(-ANGLE_A, AngleUnit.DEGREES);
        final var angle3 = new Angle(ANGLE_B, AngleUnit.DEGREES);
        final var angle4 = new Angle(ANGLE_C, AngleUnit.DEGREES);

        final var str1 = formatter.formatDegreesMinutesAndSeconds(angle1);
        final var str2 = formatter.formatDegreesMinutesAndSeconds(angle2);
        final var str3 = formatter.formatDegreesMinutesAndSeconds(angle3);
        final var str4 = formatter.formatDegreesMinutesAndSeconds(angle4);

        assertEquals("45º 30' 0\"", str1);
        assertEquals("-46º 30' 0\"", str2);
        assertEquals("45º 32' 60\"", str3);
        assertEquals("45º 33' 18\"", str4);

        final var angle1b = formatter.parseDegreesMinutesAndSeconds(str1);
        final var angle2b = formatter.parseDegreesMinutesAndSeconds(str2);
        final var angle3b = formatter.parseDegreesMinutesAndSeconds(str3);
        final var angle4b = formatter.parseDegreesMinutesAndSeconds(str4);

        assertEquals(AngleUnit.DEGREES, angle1b.getUnit());
        assertEquals(ANGLE_A, angle1b.getValue().doubleValue(), ERROR);

        assertEquals(AngleUnit.DEGREES, angle2b.getUnit());
        assertEquals(-ANGLE_A, angle2b.getValue().doubleValue(), ERROR);

        assertEquals(AngleUnit.DEGREES, angle3b.getUnit());
        assertEquals(ANGLE_B, angle3b.getValue().doubleValue(), ERROR);

        assertEquals(AngleUnit.DEGREES, angle4b.getUnit());
        assertEquals(ANGLE_C, angle4b.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a wrong degrees, minutes and seconds text is rejected.
     */
    @Test
    void parseDegreesMinutesAndSeconds_whenWrongText_throwsUnknownUnitException() {
        final var formatter = new AngleFormatter(new Locale("es", "ES"));

        assertThrows(UnknownUnitException.class, () -> formatter.parseDegreesMinutesAndSeconds("wrong"));
    }
}
