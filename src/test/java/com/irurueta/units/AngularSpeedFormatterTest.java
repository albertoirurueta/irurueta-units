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
 * Unit tests for {@link AngularSpeedFormatter}.
 */
class AngularSpeedFormatterTest {

    /**
     * Value used when formatting and parsing angular speeds.
     */
    private static final double VALUE = 5.5;

    /**
     * Number of digits used when limiting or setting digit counts.
     */
    private static final int DIGITS = 2;

    /**
     * Checks that the empty constructor uses the default locale.
     */
    @Test
    void constructor_whenEmpty_usesDefaultLocale() {
        final var formatter = new AngularSpeedFormatter();

        assertEquals(Locale.getDefault(), formatter.getLocale());
        assertEquals(NumberFormat.getInstance().getMaximumFractionDigits(), formatter.getMaximumFractionDigits());
        assertEquals(NumberFormat.getInstance().getMaximumIntegerDigits(), formatter.getMaximumIntegerDigits());
        assertEquals(NumberFormat.getInstance().getMinimumFractionDigits(), formatter.getMinimumFractionDigits());
        assertEquals(NumberFormat.getInstance().getMinimumIntegerDigits(), formatter.getMinimumIntegerDigits());
        assertEquals(NumberFormat.getInstance().getRoundingMode(), formatter.getRoundingMode());
        assertEquals(UnitLocale.getDefault(), formatter.getUnitSystem());
        assertEquals(NumberFormat.getInstance().isGroupingUsed(), formatter.isGroupingUsed());
        assertEquals(NumberFormat.getInstance().isParseIntegerOnly(), formatter.isParseIntegerOnly());
        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that the constructor with locale uses that locale.
     */
    @Test
    void constructor_whenLocale_usesLocale() {
        final var locale = new Locale("es", "ES");
        final var formatter = new AngularSpeedFormatter(locale);

        assertEquals(locale, formatter.getLocale());
        assertEquals(NumberFormat.getInstance(locale).getMaximumFractionDigits(), formatter.getMaximumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMaximumIntegerDigits(), formatter.getMaximumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumFractionDigits(), formatter.getMinimumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumIntegerDigits(), formatter.getMinimumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getRoundingMode(), formatter.getRoundingMode());
        assertEquals(UnitLocale.getFrom(locale), formatter.getUnitSystem());
        assertEquals(NumberFormat.getInstance(locale).isGroupingUsed(), formatter.isGroupingUsed());
        assertEquals(NumberFormat.getInstance(locale).isParseIntegerOnly(), formatter.isParseIntegerOnly());
        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null locale is rejected.
     */
    @Test
    void constructor_whenNullLocale_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new AngularSpeedFormatter((Locale) null));
    }

    /**
     * Checks that the copy constructor copies the configuration of another formatter.
     */
    @Test
    void constructor_whenFormatter_copiesFormatter() {
        final var locale = new Locale("es", "ES");
        final var formatter = new AngularSpeedFormatter(locale);
        final var formatter2 = new AngularSpeedFormatter(formatter);

        assertEquals(locale, formatter2.getLocale());
        assertEquals(NumberFormat.getInstance(locale).getMaximumFractionDigits(),
                formatter2.getMaximumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMaximumIntegerDigits(), formatter2.getMaximumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumFractionDigits(),
                formatter2.getMinimumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumIntegerDigits(), formatter2.getMinimumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getRoundingMode(), formatter2.getRoundingMode());
        assertEquals(UnitLocale.getFrom(locale), formatter2.getUnitSystem());
        assertEquals(NumberFormat.getInstance(locale).isGroupingUsed(), formatter2.isGroupingUsed());
        assertEquals(NumberFormat.getInstance(locale).isParseIntegerOnly(), formatter2.isParseIntegerOnly());
        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter2.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null formatter is rejected by the copy constructor.
     */
    @Test
    void constructor_whenNullFormatter_throwsNullPointerException() {
        //noinspection DataFlowIssue
        assertThrows(NullPointerException.class, () -> new AngularSpeedFormatter((AngularSpeedFormatter) null));
    }

    /**
     * Checks that formatters with the same locale are equal.
     */
    @Test
    void equals_whenSameLocale_returnsTrue() {
        final var formatter1 = new AngularSpeedFormatter(Locale.ENGLISH);
        final var formatter2 = new AngularSpeedFormatter(Locale.ENGLISH);

        //noinspection EqualsWithItself
        assertEquals(formatter1, formatter1);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that formatters with a different locale are not equal.
     */
    @Test
    void equals_whenDifferentLocale_returnsFalse() {
        final var formatter1 = new AngularSpeedFormatter(Locale.ENGLISH);
        final var formatter3 = new AngularSpeedFormatter(Locale.FRENCH);

        assertNotEquals(formatter1, formatter3);
    }

    /**
     * Checks that a formatter is not equal to null or to an object of a different type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var formatter1 = new AngularSpeedFormatter(Locale.ENGLISH);

        assertNotEquals(formatter1, new Object());
        assertNotEquals(null, formatter1);
    }

    /**
     * Checks that formatters with the same locale have the same hash code.
     */
    @Test
    void hashCode_whenSameLocale_returnsSameHashCode() {
        final var formatter1 = new AngularSpeedFormatter(Locale.ENGLISH);
        final var formatter2 = new AngularSpeedFormatter(Locale.ENGLISH);

        assertEquals(formatter1.hashCode(), formatter1.hashCode());
        assertEquals(formatter1.hashCode(), formatter2.hashCode());
    }

    /**
     * Checks that formatters with a different locale have different hash codes.
     */
    @Test
    void hashCode_whenDifferentLocale_returnsDifferentHashCode() {
        final var formatter1 = new AngularSpeedFormatter(Locale.ENGLISH);
        final var formatter3 = new AngularSpeedFormatter(Locale.FRENCH);

        assertNotEquals(formatter1.hashCode(), formatter3.hashCode());
    }

    /**
     * Checks that a BigDecimal value is formatted with every unit symbol.
     */
    @Test
    void format_whenBigDecimalAndUnit_returnsValueAndSymbol() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));

        assertEquals("5,5 º/s", formatter.format(new BigDecimal(VALUE), AngularSpeedUnit.DEGREES_PER_SECOND));
        assertEquals("5,5 rad/s", formatter.format(new BigDecimal(VALUE), AngularSpeedUnit.RADIANS_PER_SECOND));
    }

    /**
     * Checks that a BigDecimal value is formatted into a buffer with every unit symbol.
     */
    @Test
    void format_whenBigDecimalUnitAndBuffer_appendsValueAndSymbol() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));

        assertEquals("5,5 º/s", formatter.format(new BigDecimal(VALUE), AngularSpeedUnit.DEGREES_PER_SECOND,
                new StringBuffer(), new FieldPosition(0)).toString());
        assertEquals("5,5 rad/s", formatter.format(new BigDecimal(VALUE), AngularSpeedUnit.RADIANS_PER_SECOND,
                new StringBuffer(), new FieldPosition(0)).toString());
    }

    /**
     * Checks that a primitive value is formatted with every unit symbol.
     */
    @Test
    void format_whenDoubleAndUnit_returnsValueAndSymbol() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));

        assertEquals("5,5 º/s", formatter.format(VALUE, AngularSpeedUnit.DEGREES_PER_SECOND));
        assertEquals("5,5 rad/s", formatter.format(VALUE, AngularSpeedUnit.RADIANS_PER_SECOND));
    }

    /**
     * Checks that a primitive value is formatted into a buffer with every unit symbol.
     */
    @Test
    void format_whenDoubleUnitAndBuffer_appendsValueAndSymbol() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));

        assertEquals("5,5 º/s", formatter.format(VALUE, AngularSpeedUnit.DEGREES_PER_SECOND, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 rad/s", formatter.format(VALUE, AngularSpeedUnit.RADIANS_PER_SECOND, new StringBuffer(),
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that an angular speed is formatted with its unit symbol.
     */
    @Test
    void format_whenAngularSpeed_returnsValueAndSymbol() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));

        assertEquals("5,5 º/s", formatter.format(new AngularSpeed(VALUE, AngularSpeedUnit.DEGREES_PER_SECOND)));
        assertEquals("5,5 rad/s", formatter.format(new AngularSpeed(VALUE, AngularSpeedUnit.RADIANS_PER_SECOND)));
    }

    /**
     * Checks that an angular speed is formatted into a buffer with its unit symbol.
     */
    @Test
    void format_whenAngularSpeedAndBuffer_appendsValueAndSymbol() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));

        assertEquals("5,5 º/s", formatter.format(new AngularSpeed(VALUE, AngularSpeedUnit.DEGREES_PER_SECOND),
                new StringBuffer(), new FieldPosition(0)).toString());
        assertEquals("5,5 rad/s", formatter.format(new AngularSpeed(VALUE, AngularSpeedUnit.RADIANS_PER_SECOND),
                new StringBuffer(), new FieldPosition(0)).toString());
    }

    /**
     * Checks that a BigDecimal value is formatted and converted using the locale unit system.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndUnit_returnsValueAndSymbol() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 º/s", formatter.formatAndConvert(new BigDecimal("5.50"),
                AngularSpeedUnit.DEGREES_PER_SECOND));
        assertEquals("5,5 rad/s", formatter.formatAndConvert(new BigDecimal("5.50"),
                AngularSpeedUnit.RADIANS_PER_SECOND));
    }

    /**
     * Checks that a primitive value is formatted and converted using the locale unit system.
     */
    @Test
    void formatAndConvert_whenDoubleAndUnit_returnsValueAndSymbol() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 º/s", formatter.formatAndConvert(VALUE, AngularSpeedUnit.DEGREES_PER_SECOND));
        assertEquals("5,5 rad/s", formatter.formatAndConvert(VALUE, AngularSpeedUnit.RADIANS_PER_SECOND));
    }

    /**
     * Checks that an angular speed is formatted and converted using the locale unit system.
     */
    @Test
    void formatAndConvert_whenAngularSpeed_returnsValueAndSymbol() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 º/s", formatter.formatAndConvert(new AngularSpeed(VALUE,
                AngularSpeedUnit.DEGREES_PER_SECOND)));
        assertEquals("5,5 rad/s", formatter.formatAndConvert(new AngularSpeed(VALUE,
                AngularSpeedUnit.RADIANS_PER_SECOND)));
    }

    /**
     * Checks that a BigDecimal value is formatted and converted for both unit systems.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndUnitSystem_returnsValueAndSymbol() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 º/s", formatter.formatAndConvert(new BigDecimal("5.50"),
                AngularSpeedUnit.DEGREES_PER_SECOND, UnitSystem.METRIC));
        assertEquals("5,5 rad/s", formatter.formatAndConvert(new BigDecimal("5.50"),
                AngularSpeedUnit.RADIANS_PER_SECOND, UnitSystem.METRIC));

        assertEquals("5,5 º/s", formatter.formatAndConvert(new BigDecimal("5.50"),
                AngularSpeedUnit.DEGREES_PER_SECOND, UnitSystem.IMPERIAL));
        assertEquals("5,5 rad/s", formatter.formatAndConvert(new BigDecimal("5.50"),
                AngularSpeedUnit.RADIANS_PER_SECOND, UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a primitive value is formatted and converted for both unit systems.
     */
    @Test
    void formatAndConvert_whenDoubleAndUnitSystem_returnsValueAndSymbol() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 º/s", formatter.formatAndConvert(VALUE, AngularSpeedUnit.DEGREES_PER_SECOND,
                UnitSystem.METRIC));
        assertEquals("5,5 rad/s", formatter.formatAndConvert(VALUE, AngularSpeedUnit.RADIANS_PER_SECOND,
                UnitSystem.METRIC));

        assertEquals("5,5 º/s", formatter.formatAndConvert(VALUE, AngularSpeedUnit.DEGREES_PER_SECOND,
                UnitSystem.IMPERIAL));
        assertEquals("5,5 rad/s", formatter.formatAndConvert(VALUE, AngularSpeedUnit.RADIANS_PER_SECOND,
                UnitSystem.IMPERIAL));
    }

    /**
     * Checks that an angular speed is formatted and converted for both unit systems.
     */
    @Test
    void formatAndConvert_whenAngularSpeedAndUnitSystem_returnsValueAndSymbol() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 º/s", formatter.formatAndConvert(new AngularSpeed(VALUE,
                AngularSpeedUnit.DEGREES_PER_SECOND), UnitSystem.METRIC));
        assertEquals("5,5 rad/s", formatter.formatAndConvert(new AngularSpeed(VALUE,
                AngularSpeedUnit.RADIANS_PER_SECOND), UnitSystem.METRIC));

        assertEquals("5,5 º/s", formatter.formatAndConvert(new AngularSpeed(VALUE,
                AngularSpeedUnit.DEGREES_PER_SECOND), UnitSystem.IMPERIAL));
        assertEquals("5,5 rad/s", formatter.formatAndConvert(new AngularSpeed(VALUE,
                AngularSpeedUnit.RADIANS_PER_SECOND), UnitSystem.IMPERIAL));
    }

    /**
     * Checks that the available locales are those of the number format.
     */
    @Test
    void getAvailableLocales_whenCalled_returnsNumberFormatLocales() {
        final var locales = AngularSpeedFormatter.getAvailableLocales();

        assertArrayEquals(locales, NumberFormat.getAvailableLocales());
    }

    /**
     * Checks that the default maximum fraction digits are those of the number format.
     */
    @Test
    void getMaximumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AngularSpeedFormatter();

        assertEquals(formatter.getMaximumFractionDigits(), NumberFormat.getInstance().getMaximumFractionDigits());
    }

    /**
     * Checks that the maximum fraction digits can be set.
     */
    @Test
    void setMaximumFractionDigits_whenValue_updatesValue() {
        final var formatter = new AngularSpeedFormatter();

        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumFractionDigits());
    }

    /**
     * Checks that the default maximum integer digits are those of the number format.
     */
    @Test
    void getMaximumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AngularSpeedFormatter();

        assertEquals(formatter.getMaximumIntegerDigits(), NumberFormat.getInstance().getMaximumIntegerDigits());
    }

    /**
     * Checks that the maximum integer digits can be set.
     */
    @Test
    void setMaximumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new AngularSpeedFormatter();

        formatter.setMaximumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumIntegerDigits());
    }

    /**
     * Checks that the default minimum fraction digits are those of the number format.
     */
    @Test
    void getMinimumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AngularSpeedFormatter();

        assertEquals(formatter.getMinimumFractionDigits(), NumberFormat.getInstance().getMinimumFractionDigits());
    }

    /**
     * Checks that the minimum fraction digits can be set.
     */
    @Test
    void setMinimumFractionDigits_whenValue_updatesValue() {
        final var formatter = new AngularSpeedFormatter();

        formatter.setMinimumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumFractionDigits());
    }

    /**
     * Checks that the default minimum integer digits are those of the number format.
     */
    @Test
    void getMinimumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AngularSpeedFormatter();

        assertEquals(formatter.getMinimumIntegerDigits(), NumberFormat.getInstance().getMinimumIntegerDigits());
    }

    /**
     * Checks that the minimum integer digits can be set.
     */
    @Test
    void setMinimumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new AngularSpeedFormatter();

        formatter.setMinimumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumIntegerDigits());
    }

    /**
     * Checks that the default rounding mode is that of the number format.
     */
    @Test
    void getRoundingMode_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AngularSpeedFormatter();

        assertEquals(formatter.getRoundingMode(), NumberFormat.getInstance().getRoundingMode());
    }

    /**
     * Checks that the rounding mode can be set.
     */
    @Test
    void setRoundingMode_whenValue_updatesValue() {
        final var formatter = new AngularSpeedFormatter();

        formatter.setRoundingMode(RoundingMode.UNNECESSARY);

        assertEquals(RoundingMode.UNNECESSARY, formatter.getRoundingMode());
    }

    /**
     * Checks that grouping is used by default as in the number format.
     */
    @Test
    void isGroupingUsed_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AngularSpeedFormatter();

        assertEquals(formatter.isGroupingUsed(), NumberFormat.getInstance().isGroupingUsed());
    }

    /**
     * Checks that grouping use can be toggled.
     */
    @Test
    void setGroupingUsed_whenToggled_updatesValue() {
        final var formatter = new AngularSpeedFormatter();

        formatter.setGroupingUsed(!formatter.isGroupingUsed());

        assertEquals(formatter.isGroupingUsed(), !NumberFormat.getInstance().isGroupingUsed());
    }

    /**
     * Checks that integer-only parsing is disabled by default as in the number format.
     */
    @Test
    void isParseIntegerOnly_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AngularSpeedFormatter();

        assertEquals(formatter.isParseIntegerOnly(), NumberFormat.getInstance().isParseIntegerOnly());
    }

    /**
     * Checks that integer-only parsing can be toggled.
     */
    @Test
    void setParseIntegerOnly_whenToggled_updatesValue() {
        final var formatter = new AngularSpeedFormatter();

        formatter.setParseIntegerOnly(!formatter.isParseIntegerOnly());

        assertEquals(formatter.isParseIntegerOnly(), !NumberFormat.getInstance().isParseIntegerOnly());
    }

    /**
     * Checks that the default value and unit format pattern is returned.
     */
    @Test
    void getValueAndUnitFormatPattern_whenDefault_returnsDefaultPattern() {
        final var formatter = new AngularSpeedFormatter();

        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that the value and unit format pattern can be set.
     */
    @Test
    void setValueAndUnitFormatPattern_whenPattern_updatesPattern() {
        final var formatter = new AngularSpeedFormatter();

        formatter.setValueAndUnitFormatPattern("{0}{1}");

        assertEquals("{0}{1}", formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null value and unit format pattern is rejected.
     */
    @Test
    void setValueAndUnitFormatPattern_whenNullPattern_throwsIllegalArgumentException() {
        final var formatter = new AngularSpeedFormatter();

        assertThrows(IllegalArgumentException.class, () -> formatter.setValueAndUnitFormatPattern(null));
    }

    /**
     * Checks that a metric locale yields the metric unit system.
     */
    @Test
    void getUnitSystem_whenMetricLocale_returnsMetric() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem());
    }

    /**
     * Checks that an imperial locale yields the imperial unit system.
     */
    @Test
    void getUnitSystem_whenImperialLocale_returnsImperial() {
        final var formatter = new AngularSpeedFormatter(new Locale("en", "US"));

        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem());
    }

    /**
     * Checks that every unit symbol, with or without trailing space, is a valid unit.
     */
    @Test
    void isValidUnit_whenKnownSymbol_returnsTrue() {
        final var formatter = new AngularSpeedFormatter();

        assertTrue(formatter.isValidUnit("º/s"));
        assertTrue(formatter.isValidUnit("º/s "));

        assertTrue(formatter.isValidUnit("rad/s"));
        assertTrue(formatter.isValidUnit("rad/s "));
    }

    /**
     * Checks that an unknown symbol is not a valid unit.
     */
    @Test
    void isValidUnit_whenUnknownSymbol_returnsFalse() {
        final var formatter = new AngularSpeedFormatter();

        assertFalse(formatter.isValidUnit("w"));
    }

    /**
     * Checks that texts with a value and a known unit are valid measurements.
     */
    @Test
    void isValidMeasurement_whenKnownUnit_returnsTrue() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isValidMeasurement("5,5 º/s"));
        assertTrue(formatter.isValidMeasurement("5,5 rad/s"));
    }

    /**
     * Checks that a text without a value and a known unit is not a valid measurement.
     */
    @Test
    void isValidMeasurement_whenUnknownUnitOrNoValue_returnsFalse() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isValidMeasurement("m"));
    }

    /**
     * Checks that metric units are detected in texts and unknown units are not.
     */
    @Test
    void isMetricUnit_whenText_detectsMetricUnits() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isMetricUnit("5,5 º/s"));
        assertTrue(formatter.isMetricUnit("5,5 rad/s"));
        assertFalse(formatter.isMetricUnit("5,5 s"));
    }

    /**
     * Checks that no unit of the family is imperial.
     */
    @Test
    void isImperialUnit_whenText_returnsFalse() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isImperialUnit("5,5 º/s"));
        assertFalse(formatter.isImperialUnit("5,5 rad/s"));
        assertFalse(formatter.isImperialUnit("5,5 s"));
    }

    /**
     * Checks that the unit system is found from texts with a known unit.
     */
    @Test
    void getUnitSystem_whenKnownUnitText_returnsUnitSystem() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 º/s"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 rad/s"));
    }

    /**
     * Checks that no unit system is found from a text with an unknown unit.
     */
    @Test
    void getUnitSystem_whenUnknownUnitText_returnsNull() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));

        assertNull(formatter.getUnitSystem("5,5 s"));
    }

    /**
     * Checks that texts with a known unit are parsed into angular speeds.
     */
    @Test
    void parse_whenKnownUnitText_returnsAngularSpeed() throws ParseException, UnknownUnitException {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));

        final var s1 = formatter.parse("5,5 º/s");
        assertEquals(VALUE, s1.getValue().doubleValue(), 0.0);
        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s1.getUnit());

        final var s2 = formatter.parse("5,5 rad/s");
        assertEquals(VALUE, s2.getValue().doubleValue(), 0.0);
        assertEquals(AngularSpeedUnit.RADIANS_PER_SECOND, s2.getUnit());
    }

    /**
     * Checks that a text with an unknown unit is rejected.
     */
    @Test
    void parse_whenUnknownUnit_throwsUnknownUnitException() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));

        assertThrows(UnknownUnitException.class, () -> formatter.parse("5,5 s"));
    }

    /**
     * Checks that a text without a value is rejected.
     */
    @Test
    void parse_whenNoValue_throwsParseException() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));

        assertThrows(ParseException.class, () -> formatter.parse("m"));
    }

    /**
     * Checks that the unit is found from texts with a known unit.
     */
    @Test
    void findUnit_whenKnownUnitText_returnsUnit() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, formatter.findUnit("5,5 º/s"));
        assertEquals(AngularSpeedUnit.RADIANS_PER_SECOND, formatter.findUnit("5,5 rad/s"));
    }

    /**
     * Checks that no unit is found from a text with an unknown unit.
     */
    @Test
    void findUnit_whenUnknownUnitText_returnsNull() {
        final var formatter = new AngularSpeedFormatter(new Locale("es", "ES"));

        assertNull(formatter.findUnit("5,5 s"));
    }

    /**
     * Checks that the symbol of every unit is returned.
     */
    @Test
    void getUnitSymbol_whenValidUnit_returnsSymbol() {
        final var formatter = new AngularSpeedFormatter();

        assertEquals(AngularSpeedFormatter.DEGREES_PER_SECOND,
                formatter.getUnitSymbol(AngularSpeedUnit.DEGREES_PER_SECOND));
        assertEquals(AngularSpeedFormatter.RADIANS_PER_SECOND,
                formatter.getUnitSymbol(AngularSpeedUnit.RADIANS_PER_SECOND));
    }
}
