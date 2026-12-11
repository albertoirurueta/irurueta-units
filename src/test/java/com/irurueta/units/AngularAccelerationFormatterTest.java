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
 * Unit tests for {@link AngularAccelerationFormatter}.
 */
class AngularAccelerationFormatterTest {

    /**
     * Value used when formatting and parsing angular accelerations.
     */
    private static final double VALUE = 5.5;

    /**
     * Checks that the empty constructor uses the default locale.
     */
    @Test
    void constructor_whenEmpty_usesDefaultLocale() {
        final var formatter = new AngularAccelerationFormatter();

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
        final var formatter = new AngularAccelerationFormatter(locale);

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
        assertThrows(IllegalArgumentException.class, () -> new AngularAccelerationFormatter((Locale) null));
    }

    /**
     * Checks that the copy constructor copies the settings of the formatter.
     */
    @Test
    void constructor_whenFormatter_copiesFormatter() {
        final var locale = new Locale("es", "ES");
        final var formatter = new AngularAccelerationFormatter(locale);
        final var formatter2 = new AngularAccelerationFormatter(formatter);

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
        assertThrows(NullPointerException.class,
                () -> new AngularAccelerationFormatter((AngularAccelerationFormatter) null));
    }

    /**
     * Checks that formatters with the same locale are equal.
     */
    @Test
    void equals_whenSameLocale_returnsTrue() {
        final var formatter1 = new AngularAccelerationFormatter(Locale.ENGLISH);
        final var formatter2 = new AngularAccelerationFormatter(Locale.ENGLISH);

        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that formatters with a different locale are not equal.
     */
    @Test
    void equals_whenDifferentLocale_returnsFalse() {
        final var formatter1 = new AngularAccelerationFormatter(Locale.ENGLISH);
        final var formatter3 = new AngularAccelerationFormatter(Locale.FRENCH);

        assertNotEquals(formatter1, formatter3);
    }

    /**
     * Checks that a formatter is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var formatter1 = new AngularAccelerationFormatter(Locale.ENGLISH);

        assertNotEquals(formatter1, new Object());
        assertNotEquals(null, formatter1);
    }

    /**
     * Checks that formatters with the same locale have the same hash code.
     */
    @Test
    void hashCode_whenSameLocale_returnsSameHashCode() {
        final var formatter1 = new AngularAccelerationFormatter(Locale.ENGLISH);
        final var formatter2 = new AngularAccelerationFormatter(Locale.ENGLISH);

        assertEquals(formatter1.hashCode(), formatter1.hashCode());
        assertEquals(formatter1.hashCode(), formatter2.hashCode());
    }

    /**
     * Checks that formatters with a different locale have different hash codes.
     */
    @Test
    void hashCode_whenDifferentLocale_returnsDifferentHashCode() {
        final var formatter1 = new AngularAccelerationFormatter(Locale.ENGLISH);
        final var formatter3 = new AngularAccelerationFormatter(Locale.FRENCH);

        assertNotEquals(formatter1.hashCode(), formatter3.hashCode());
    }

    /**
     * Checks that a BigDecimal value and unit are formatted.
     */
    @Test
    void format_whenBigDecimalAndUnit_returnsValueAndSymbol() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));

        assertEquals("5,5 º/s²", formatter.format(new BigDecimal(VALUE),
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND));
        assertEquals("5,5 rad/s²", formatter.format(new BigDecimal(VALUE),
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND));
    }

    /**
     * Checks that a BigDecimal value and unit are appended to a buffer.
     */
    @Test
    void format_whenBigDecimalUnitAndBuffer_appendsValueAndSymbol() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));

        final var buffer1 = new StringBuffer();
        assertEquals("5,5 º/s²", formatter.format(new BigDecimal(VALUE),
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, buffer1, new FieldPosition(0)).toString());

        final var buffer2 = new StringBuffer();
        assertEquals("5,5 rad/s²", formatter.format(new BigDecimal(VALUE),
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, buffer2, new FieldPosition(0)).toString());
    }

    /**
     * Checks that a double value and unit are formatted.
     */
    @Test
    void format_whenDoubleAndUnit_returnsValueAndSymbol() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));

        assertEquals("5,5 º/s²", formatter.format(VALUE,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND));
        assertEquals("5,5 rad/s²", formatter.format(VALUE,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND));
    }

    /**
     * Checks that a double value and unit are appended to a buffer.
     */
    @Test
    void format_whenDoubleUnitAndBuffer_appendsValueAndSymbol() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));

        final var buffer1 = new StringBuffer();
        assertEquals("5,5 º/s²", formatter.format(VALUE,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, buffer1, new FieldPosition(0)).toString());

        final var buffer2 = new StringBuffer();
        assertEquals("5,5 rad/s²", formatter.format(VALUE,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, buffer2, new FieldPosition(0)).toString());
    }

    /**
     * Checks that an angular acceleration is formatted.
     */
    @Test
    void format_whenAngularAcceleration_returnsValueAndSymbol() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));

        assertEquals("5,5 º/s²", formatter.format(new AngularAcceleration(VALUE,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND)));
        assertEquals("5,5 rad/s²", formatter.format(new AngularAcceleration(VALUE,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND)));
    }

    /**
     * Checks that an angular acceleration is appended to a buffer.
     */
    @Test
    void format_whenAngularAccelerationAndBuffer_appendsValueAndSymbol() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));

        final var buffer1 = new StringBuffer();
        assertEquals("5,5 º/s²", formatter.format(new AngularAcceleration(VALUE,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND), buffer1, new FieldPosition(0)).toString());

        final var buffer2 = new StringBuffer();
        assertEquals("5,5 rad/s²", formatter.format(new AngularAcceleration(VALUE,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND), buffer2, new FieldPosition(0)).toString());
    }

    /**
     * Checks that a BigDecimal value is formatted and converted using the locale unit system.
     */
    @Test
    void formatAndConvert_whenBigDecimal_returnsFormattedValue() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 º/s²", formatter.formatAndConvert(new BigDecimal("5.50"),
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND));
        assertEquals("5,5 rad/s²", formatter.formatAndConvert(new BigDecimal("5.50"),
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND));
    }

    /**
     * Checks that a double value is formatted and converted using the locale unit system.
     */
    @Test
    void formatAndConvert_whenDouble_returnsFormattedValue() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 º/s²", formatter.formatAndConvert(VALUE,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND));
        assertEquals("5,5 rad/s²", formatter.formatAndConvert(VALUE,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND));
    }

    /**
     * Checks that an angular acceleration is formatted and converted using the locale unit system.
     */
    @Test
    void formatAndConvert_whenAngularAcceleration_returnsFormattedValue() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 º/s²", formatter.formatAndConvert(new AngularAcceleration(VALUE,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND)));
        assertEquals("5,5 rad/s²", formatter.formatAndConvert(new AngularAcceleration(VALUE,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND)));
    }

    /**
     * Checks that a BigDecimal value is formatted and converted using the metric unit system.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndMetricUnitSystem_returnsFormattedValue() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 º/s²", formatter.formatAndConvert(new BigDecimal("5.50"),
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, UnitSystem.METRIC));
        assertEquals("5,5 rad/s²", formatter.formatAndConvert(new BigDecimal("5.50"),
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, UnitSystem.METRIC));
    }

    /**
     * Checks that a double value is formatted and converted using the metric unit system.
     */
    @Test
    void formatAndConvert_whenDoubleAndMetricUnitSystem_returnsFormattedValue() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 º/s²", formatter.formatAndConvert(VALUE,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, UnitSystem.METRIC));
        assertEquals("5,5 rad/s²", formatter.formatAndConvert(VALUE,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, UnitSystem.METRIC));
    }

    /**
     * Checks that an angular acceleration is formatted and converted using the metric unit system.
     */
    @Test
    void formatAndConvert_whenAngularAccelerationAndMetricUnitSystem_returnsFormattedValue() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 º/s²", formatter.formatAndConvert(new AngularAcceleration(VALUE,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND), UnitSystem.METRIC));
        assertEquals("5,5 rad/s²", formatter.formatAndConvert(new AngularAcceleration(VALUE,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND), UnitSystem.METRIC));
    }

    /**
     * Checks that a BigDecimal value is formatted and converted using the imperial unit system.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndImperialUnitSystem_returnsFormattedValue() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 º/s²", formatter.formatAndConvert(new BigDecimal("5.50"),
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, UnitSystem.IMPERIAL));
        assertEquals("5,5 rad/s²", formatter.formatAndConvert(new BigDecimal("5.50"),
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a double value is formatted and converted using the imperial unit system.
     */
    @Test
    void formatAndConvert_whenDoubleAndImperialUnitSystem_returnsFormattedValue() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 º/s²", formatter.formatAndConvert(VALUE,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, UnitSystem.IMPERIAL));
        assertEquals("5,5 rad/s²", formatter.formatAndConvert(VALUE,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, UnitSystem.IMPERIAL));
    }

    /**
     * Checks that an angular acceleration is formatted and converted using the imperial unit system.
     */
    @Test
    void formatAndConvert_whenAngularAccelerationAndImperialUnitSystem_returnsFormattedValue() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 º/s²", formatter.formatAndConvert(new AngularAcceleration(VALUE,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND), UnitSystem.IMPERIAL));
        assertEquals("5,5 rad/s²", formatter.formatAndConvert(new AngularAcceleration(VALUE,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND), UnitSystem.IMPERIAL));
    }

    /**
     * Checks that the available locales are those of NumberFormat.
     */
    @Test
    void getAvailableLocales_whenCalled_returnsNumberFormatLocales() {
        final var locales = AngularAccelerationFormatter.getAvailableLocales();

        assertArrayEquals(locales, NumberFormat.getAvailableLocales());
    }

    /**
     * Checks that the default MaximumFractionDigits is the one of NumberFormat.
     */
    @Test
    void getMaximumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AngularAccelerationFormatter();

        assertEquals(formatter.getMaximumFractionDigits(), NumberFormat.getInstance().getMaximumFractionDigits());
    }

    /**
     * Checks that a new MaximumFractionDigits can be set.
     */
    @Test
    void setMaximumFractionDigits_whenValue_updatesValue() {
        final var formatter = new AngularAccelerationFormatter();

        formatter.setMaximumFractionDigits(2);

        assertEquals(2, formatter.getMaximumFractionDigits());
    }

    /**
     * Checks that the default MaximumIntegerDigits is the one of NumberFormat.
     */
    @Test
    void getMaximumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AngularAccelerationFormatter();

        assertEquals(formatter.getMaximumIntegerDigits(), NumberFormat.getInstance().getMaximumIntegerDigits());
    }

    /**
     * Checks that a new MaximumIntegerDigits can be set.
     */
    @Test
    void setMaximumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new AngularAccelerationFormatter();

        formatter.setMaximumIntegerDigits(2);

        assertEquals(2, formatter.getMaximumIntegerDigits());
    }

    /**
     * Checks that the default MinimumFractionDigits is the one of NumberFormat.
     */
    @Test
    void getMinimumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AngularAccelerationFormatter();

        assertEquals(formatter.getMinimumFractionDigits(), NumberFormat.getInstance().getMinimumFractionDigits());
    }

    /**
     * Checks that a new MinimumFractionDigits can be set.
     */
    @Test
    void setMinimumFractionDigits_whenValue_updatesValue() {
        final var formatter = new AngularAccelerationFormatter();

        formatter.setMinimumFractionDigits(2);

        assertEquals(2, formatter.getMinimumFractionDigits());
    }

    /**
     * Checks that the default MinimumIntegerDigits is the one of NumberFormat.
     */
    @Test
    void getMinimumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AngularAccelerationFormatter();

        assertEquals(formatter.getMinimumIntegerDigits(), NumberFormat.getInstance().getMinimumIntegerDigits());
    }

    /**
     * Checks that a new MinimumIntegerDigits can be set.
     */
    @Test
    void setMinimumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new AngularAccelerationFormatter();

        formatter.setMinimumIntegerDigits(2);

        assertEquals(2, formatter.getMinimumIntegerDigits());
    }

    /**
     * Checks that the default rounding mode is the one of NumberFormat.
     */
    @Test
    void getRoundingMode_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AngularAccelerationFormatter();

        assertEquals(formatter.getRoundingMode(), NumberFormat.getInstance().getRoundingMode());
    }

    /**
     * Checks that a new rounding mode can be set.
     */
    @Test
    void setRoundingMode_whenValue_updatesValue() {
        final var formatter = new AngularAccelerationFormatter();

        formatter.setRoundingMode(RoundingMode.UNNECESSARY);

        assertEquals(RoundingMode.UNNECESSARY, formatter.getRoundingMode());
    }

    /**
     * Checks that the default grouping is the one of NumberFormat.
     */
    @Test
    void isGroupingUsed_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AngularAccelerationFormatter();

        assertEquals(NumberFormat.getInstance().isGroupingUsed(), formatter.isGroupingUsed());
    }

    /**
     * Checks that grouping can be toggled.
     */
    @Test
    void setGroupingUsed_whenToggled_updatesValue() {
        final var formatter = new AngularAccelerationFormatter();

        formatter.setGroupingUsed(!formatter.isGroupingUsed());

        assertEquals(!NumberFormat.getInstance().isGroupingUsed(), formatter.isGroupingUsed());
    }

    /**
     * Checks that the default parse integer only flag is the one of NumberFormat.
     */
    @Test
    void isParseIntegerOnly_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AngularAccelerationFormatter();

        assertEquals(NumberFormat.getInstance().isParseIntegerOnly(), formatter.isParseIntegerOnly());
    }

    /**
     * Checks that the parse integer only flag can be toggled.
     */
    @Test
    void setParseIntegerOnly_whenToggled_updatesValue() {
        final var formatter = new AngularAccelerationFormatter();

        formatter.setParseIntegerOnly(!formatter.isParseIntegerOnly());

        assertEquals(!NumberFormat.getInstance().isParseIntegerOnly(), formatter.isParseIntegerOnly());
    }

    /**
     * Checks that the default value and unit format pattern is returned.
     */
    @Test
    void getValueAndUnitFormatPattern_whenDefault_returnsDefaultPattern() {
        final var formatter = new AngularAccelerationFormatter();

        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a new value and unit format pattern can be set.
     */
    @Test
    void setValueAndUnitFormatPattern_whenPattern_updatesPattern() {
        final var formatter = new AngularAccelerationFormatter();

        formatter.setValueAndUnitFormatPattern("{0}{1}");

        assertEquals("{0}{1}", formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null value and unit format pattern is rejected.
     */
    @Test
    void setValueAndUnitFormatPattern_whenNullPattern_throwsIllegalArgumentException() {
        final var formatter = new AngularAccelerationFormatter();

        assertThrows(IllegalArgumentException.class, () -> formatter.setValueAndUnitFormatPattern(null));
    }

    /**
     * Checks that a metric locale yields the metric unit system.
     */
    @Test
    void getUnitSystem_whenMetricLocale_returnsMetric() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem());
    }

    /**
     * Checks that an imperial locale yields the imperial unit system.
     */
    @Test
    void getUnitSystem_whenImperialLocale_returnsImperial() {
        final var formatter = new AngularAccelerationFormatter(new Locale("en", "US"));

        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem());
    }

    /**
     * Checks that known unit symbols, with or without trailing spaces, are valid units.
     */
    @Test
    void isValidUnit_whenKnownSymbol_returnsTrue() {
        final var formatter = new AngularAccelerationFormatter();

        assertTrue(formatter.isValidUnit("º/s²"));
        assertTrue(formatter.isValidUnit("º/s² "));

        assertTrue(formatter.isValidUnit("rad/s²"));
        assertTrue(formatter.isValidUnit("rad/s² "));
    }

    /**
     * Checks that an unknown symbol is not a valid unit.
     */
    @Test
    void isValidUnit_whenUnknownSymbol_returnsFalse() {
        final var formatter = new AngularAccelerationFormatter();

        assertFalse(formatter.isValidUnit("w"));
    }

    /**
     * Checks that texts with a known unit are valid measurements.
     */
    @Test
    void isValidMeasurement_whenKnownUnit_returnsTrue() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isValidMeasurement("5,5 º/s²"));
        assertTrue(formatter.isValidMeasurement("5,5 rad/s²"));
    }

    /**
     * Checks that a text without value and known unit is not a valid measurement.
     */
    @Test
    void isValidMeasurement_whenUnknownUnitOrNoValue_returnsFalse() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isValidMeasurement("m"));
    }

    /**
     * Checks that texts with known units are detected as metric and unknown ones are not.
     */
    @Test
    void isMetricUnit_whenText_detectsMetricUnits() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isMetricUnit("5,5 º/s²"));
        assertTrue(formatter.isMetricUnit("5,5 rad/s²"));
        assertFalse(formatter.isMetricUnit("5,5 s²"));
    }

    /**
     * Checks that no text is detected as imperial.
     */
    @Test
    void isImperialUnit_whenText_returnsFalse() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isImperialUnit("5,5 º/s²"));
        assertFalse(formatter.isImperialUnit("5,5 rad/s²"));
        assertFalse(formatter.isImperialUnit("5,5 s²"));
    }

    /**
     * Checks that the unit system of a text with a known unit is metric.
     */
    @Test
    void getUnitSystem_whenKnownUnitText_returnsMetric() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 º/s²"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 rad/s²"));
    }

    /**
     * Checks that the unit system of a text with an unknown unit is null.
     */
    @Test
    void getUnitSystem_whenUnknownUnitText_returnsNull() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));

        assertNull(formatter.getUnitSystem("5,5 s²"));
    }

    /**
     * Checks that texts with known units are parsed into angular accelerations.
     */
    @Test
    void parse_whenKnownUnitText_returnsAngularAcceleration() throws ParseException, UnknownUnitException {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));

        final var a1 = formatter.parse("5,5 º/s²");
        assertEquals(VALUE, a1.getValue().doubleValue(), 0.0);
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a1.getUnit());

        final var a2 = formatter.parse("5,5 rad/s²");
        assertEquals(VALUE, a2.getValue().doubleValue(), 0.0);
        assertEquals(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, a2.getUnit());
    }

    /**
     * Checks that a text with an unknown unit cannot be parsed.
     */
    @Test
    void parse_whenUnknownUnit_throwsUnknownUnitException() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));

        assertThrows(UnknownUnitException.class, () -> formatter.parse("5,5 s"));
    }

    /**
     * Checks that a text without a value cannot be parsed.
     */
    @Test
    void parse_whenNoValue_throwsParseException() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));

        assertThrows(ParseException.class, () -> formatter.parse("m"));
    }

    /**
     * Checks that the unit of a text with a known unit is found.
     */
    @Test
    void findUnit_whenKnownUnitText_returnsUnit() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));

        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, formatter.findUnit("5,5 º/s²"));
        assertEquals(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, formatter.findUnit("5,5 rad/s²"));
    }

    /**
     * Checks that no unit is found in a text with an unknown unit.
     */
    @Test
    void findUnit_whenUnknownUnitText_returnsNull() {
        final var formatter = new AngularAccelerationFormatter(new Locale("es", "ES"));

        assertNull(formatter.findUnit("5,5 s"));
    }

    /**
     * Checks that the symbol of each unit is returned.
     */
    @Test
    void getUnitSymbol_whenValidUnit_returnsSymbol() {
        final var formatter = new AngularAccelerationFormatter();

        assertEquals(AngularAccelerationFormatter.DEGREES_PER_SQUARED_SECOND, formatter.getUnitSymbol(
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND));
        assertEquals(AngularAccelerationFormatter.RADIANS_PER_SQUARED_SECOND, formatter.getUnitSymbol(
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND));
    }
}
