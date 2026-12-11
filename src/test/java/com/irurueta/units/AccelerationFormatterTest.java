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
 * Unit tests for {@link AccelerationFormatter}.
 */
class AccelerationFormatterTest {

    /**
     * Value used when formatting and parsing accelerations.
     */
    private static final double VALUE = 5.5;

    /**
     * Arbitrary value to be formatted.
     */
    private static final double SAMPLE_VALUE = 0.5;

    /**
     * Number of digits used when limiting or setting digit counts.
     */
    private static final int DIGITS = 2;

    /**
     * Value and unit format pattern used when replacing the default one.
     */
    private static final String NEW_PATTERN = "{0}{1}";

    /**
     * Checks that the empty constructor uses the default locale.
     */
    @Test
    void constructor_whenEmpty_usesDefaultLocale() {
        final var formatter = new AccelerationFormatter();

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
        final var formatter = new AccelerationFormatter(locale);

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
        assertThrows(IllegalArgumentException.class, () -> new AccelerationFormatter((Locale) null));
    }

    /**
     * Checks that the copy constructor copies the configuration of the source formatter.
     */
    @Test
    void constructor_whenFormatter_copiesFormatter() {
        final var locale = new Locale("es", "ES");
        final var formatter = new AccelerationFormatter(locale);
        final var formatter2 = new AccelerationFormatter(formatter);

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
     * Checks that a null source formatter is rejected.
     */
    @Test
    void constructor_whenNullFormatter_throwsNullPointerException() {
        //noinspection DataFlowIssue
        assertThrows(NullPointerException.class, () -> new AccelerationFormatter((AccelerationFormatter) null));
    }

    /**
     * Checks that cloning a new formatter returns an equal copy.
     */
    @Test
    void clone_whenNewFormatter_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new AccelerationFormatter();
        final var formatter2 = (AccelerationFormatter) formatter1.clone();

        assertNotSame(formatter1, formatter2);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that cloning a formatter with an initialized internal number format returns an equal copy.
     */
    @Test
    void clone_whenNumberFormatInitialized_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new AccelerationFormatter();
        assertNotNull(formatter1.format(SAMPLE_VALUE, AccelerationUnit.METERS_PER_SQUARED_SECOND, new StringBuffer(),
                new FieldPosition(0)));
        final var formatter3 = (AccelerationFormatter) formatter1.clone();

        assertNotSame(formatter1, formatter3);
        assertEquals(formatter1, formatter3);
    }

    /**
     * Checks that formatters with the same locale are equal.
     */
    @Test
    void equals_whenSameLocale_returnsTrue() {
        final var formatter1 = new AccelerationFormatter(Locale.ENGLISH);
        final var formatter2 = new AccelerationFormatter(Locale.ENGLISH);

        //noinspection EqualsWithItself
        assertEquals(formatter1, formatter1);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that formatters with different locales are not equal.
     */
    @Test
    void equals_whenDifferentLocale_returnsFalse() {
        final var formatter1 = new AccelerationFormatter(Locale.ENGLISH);
        final var formatter3 = new AccelerationFormatter(Locale.FRENCH);

        assertNotEquals(formatter1, formatter3);
    }

    /**
     * Checks that a formatter is not equal to null or to an object of a different type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var formatter1 = new AccelerationFormatter(Locale.ENGLISH);

        assertNotEquals(formatter1, new Object());
        assertNotEquals(null, formatter1);
    }

    /**
     * Checks that formatters with the same locale have the same hash code.
     */
    @Test
    void hashCode_whenSameLocale_returnsSameHashCode() {
        final var formatter1 = new AccelerationFormatter(Locale.ENGLISH);
        final var formatter2 = new AccelerationFormatter(Locale.ENGLISH);

        assertEquals(formatter1.hashCode(), formatter1.hashCode());
        assertEquals(formatter1.hashCode(), formatter2.hashCode());
    }

    /**
     * Checks that formatters with different locales have different hash codes.
     */
    @Test
    void hashCode_whenDifferentLocale_returnsDifferentHashCode() {
        final var formatter1 = new AccelerationFormatter(Locale.ENGLISH);
        final var formatter3 = new AccelerationFormatter(Locale.FRENCH);

        assertNotEquals(formatter1.hashCode(), formatter3.hashCode());
    }

    /**
     * Checks that a BigDecimal value is formatted with the symbol of every unit.
     */
    @Test
    void format_whenBigDecimalAndUnit_returnsValueAndSymbol() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        assertEquals("5,5 m/s²", formatter.format(new BigDecimal(VALUE), AccelerationUnit.METERS_PER_SQUARED_SECOND));
        assertEquals("5,5 g₀", formatter.format(new BigDecimal(VALUE), AccelerationUnit.G));
        assertEquals("5,5 ft/s²", formatter.format(new BigDecimal(VALUE), AccelerationUnit.FEET_PER_SQUARED_SECOND));
    }

    /**
     * Checks that a BigDecimal value is appended to a buffer with the symbol of every unit.
     */
    @Test
    void format_whenBigDecimalUnitAndBuffer_appendsValueAndSymbol() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        final var buffer1 = new StringBuffer();
        assertEquals("5,5 m/s²",
                formatter.format(new BigDecimal(VALUE), AccelerationUnit.METERS_PER_SQUARED_SECOND, buffer1,
                    new FieldPosition(0)).toString());

        final var buffer2 = new StringBuffer();
        assertEquals("5,5 g₀", formatter.format(new BigDecimal(VALUE), AccelerationUnit.G, buffer2,
                new FieldPosition(0)).toString());

        final var buffer3 = new StringBuffer();
        assertEquals("5,5 ft/s²",
                formatter.format(new BigDecimal(VALUE), AccelerationUnit.FEET_PER_SQUARED_SECOND, buffer3,
                    new FieldPosition(0)).toString());
    }

    /**
     * Checks that a primitive value is formatted with the symbol of every unit.
     */
    @Test
    void format_whenDoubleAndUnit_returnsValueAndSymbol() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        assertEquals("5,5 m/s²", formatter.format(VALUE, AccelerationUnit.METERS_PER_SQUARED_SECOND));
        assertEquals("5,5 g₀", formatter.format(VALUE, AccelerationUnit.G));
        assertEquals("5,5 ft/s²", formatter.format(VALUE, AccelerationUnit.FEET_PER_SQUARED_SECOND));
    }

    /**
     * Checks that a primitive value is appended to a buffer with the symbol of every unit.
     */
    @Test
    void format_whenDoubleUnitAndBuffer_appendsValueAndSymbol() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        final var buffer1 = new StringBuffer();
        assertEquals("5,5 m/s²",
                formatter.format(VALUE, AccelerationUnit.METERS_PER_SQUARED_SECOND, buffer1,
                        new FieldPosition(0)).toString());

        final var buffer2 = new StringBuffer();
        assertEquals("5,5 g₀", formatter.format(VALUE, AccelerationUnit.G, buffer2, new FieldPosition(0)).toString());

        final var buffer3 = new StringBuffer();
        assertEquals("5,5 ft/s²",
                formatter.format(VALUE, AccelerationUnit.FEET_PER_SQUARED_SECOND, buffer3,
                        new FieldPosition(0)).toString());
    }

    /**
     * Checks that an acceleration is formatted with the symbol of its unit.
     */
    @Test
    void format_whenAcceleration_returnsValueAndSymbol() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        assertEquals("5,5 m/s²", formatter.format(new Acceleration(VALUE, AccelerationUnit.METERS_PER_SQUARED_SECOND)));
        assertEquals("5,5 g₀", formatter.format(new Acceleration(VALUE, AccelerationUnit.G)));
        assertEquals("5,5 ft/s²", formatter.format(new Acceleration(VALUE, AccelerationUnit.FEET_PER_SQUARED_SECOND)));
    }

    /**
     * Checks that an acceleration is appended to a buffer with the symbol of its unit.
     */
    @Test
    void format_whenAccelerationAndBuffer_appendsValueAndSymbol() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        final var buffer1 = new StringBuffer();
        assertEquals("5,5 m/s²",
                formatter.format(new Acceleration(VALUE, AccelerationUnit.METERS_PER_SQUARED_SECOND), buffer1,
                    new FieldPosition(0)).toString());

        final var buffer2 = new StringBuffer();
        assertEquals("5,5 g₀", formatter.format(new Acceleration(VALUE, AccelerationUnit.G), buffer2,
                new FieldPosition(0)).toString());

        final var buffer3 = new StringBuffer();
        assertEquals("5,5 ft/s²",
                formatter.format(new Acceleration(VALUE, AccelerationUnit.FEET_PER_SQUARED_SECOND), buffer3,
                    new FieldPosition(0)).toString());
    }

    /**
     * Checks that a BigDecimal value is converted to the metric system for a metric locale.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndMetricLocale_returnsMetricValue() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 m/s²",
                formatter.formatAndConvert(new BigDecimal("5.5"), AccelerationUnit.METERS_PER_SQUARED_SECOND));
        assertEquals("9,81 m/s²", formatter.formatAndConvert(new BigDecimal(1), AccelerationUnit.G));
    }

    /**
     * Checks that a BigDecimal value is kept in the imperial system for an imperial locale.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndImperialLocale_returnsImperialValue() {
        final var formatter = new AccelerationFormatter(new Locale("en", "US"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5.5 ft/s²",
                formatter.formatAndConvert(new BigDecimal("5.5"), AccelerationUnit.FEET_PER_SQUARED_SECOND));
    }

    /**
     * Checks that a primitive value is converted to the metric system for a metric locale.
     */
    @Test
    void formatAndConvert_whenDoubleAndMetricLocale_returnsMetricValue() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 m/s²", formatter.formatAndConvert(VALUE, AccelerationUnit.METERS_PER_SQUARED_SECOND));
        assertEquals("9,81 m/s²", formatter.formatAndConvert(1.0, AccelerationUnit.G));
    }

    /**
     * Checks that a primitive value is kept in the imperial system for an imperial locale.
     */
    @Test
    void formatAndConvert_whenDoubleAndImperialLocale_returnsImperialValue() {
        final var formatter = new AccelerationFormatter(new Locale("en", "US"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5.5 ft/s²", formatter.formatAndConvert(VALUE, AccelerationUnit.FEET_PER_SQUARED_SECOND));
    }

    /**
     * Checks that an acceleration is converted to the metric system for a metric locale.
     */
    @Test
    void formatAndConvert_whenAccelerationAndMetricLocale_returnsMetricValue() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 m/s²",
                formatter.formatAndConvert(new Acceleration(VALUE, AccelerationUnit.METERS_PER_SQUARED_SECOND)));
        assertEquals("9,81 m/s²", formatter.formatAndConvert(new Acceleration(1.0, AccelerationUnit.G)));
    }

    /**
     * Checks that an acceleration is kept in the imperial system for an imperial locale.
     */
    @Test
    void formatAndConvert_whenAccelerationAndImperialLocale_returnsImperialValue() {
        final var formatter = new AccelerationFormatter(new Locale("en", "US"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5.5 ft/s²",
                formatter.formatAndConvert(new Acceleration(VALUE, AccelerationUnit.FEET_PER_SQUARED_SECOND)));
    }

    /**
     * Checks that a BigDecimal value is converted to the metric system.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndMetricUnitSystem_returnsMetricValue() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 m/s²",
                formatter.formatAndConvert(new BigDecimal("5.5"), AccelerationUnit.METERS_PER_SQUARED_SECOND,
                        UnitSystem.METRIC));
        assertEquals("9,81 m/s²", formatter.formatAndConvert(new BigDecimal("1.0"), AccelerationUnit.G,
                UnitSystem.METRIC));

        assertEquals("1,68 m/s²",
                formatter.formatAndConvert(new BigDecimal("5.5"), AccelerationUnit.FEET_PER_SQUARED_SECOND,
                        UnitSystem.METRIC));
    }

    /**
     * Checks that a BigDecimal value is converted to the imperial system.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndImperialUnitSystem_returnsImperialValue() {
        final var formatter = new AccelerationFormatter(new Locale("en", "US"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5.5 ft/s²",
                formatter.formatAndConvert(new BigDecimal("5.5"), AccelerationUnit.FEET_PER_SQUARED_SECOND,
                        UnitSystem.IMPERIAL));

        assertEquals("18.04 ft/s²",
                formatter.formatAndConvert(new BigDecimal("5.5"), AccelerationUnit.METERS_PER_SQUARED_SECOND,
                UnitSystem.IMPERIAL));
        assertEquals("32.17 ft/s²", formatter.formatAndConvert(new BigDecimal("1.0"), AccelerationUnit.G,
                UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a primitive value is converted to the metric system.
     */
    @Test
    void formatAndConvert_whenDoubleAndMetricUnitSystem_returnsMetricValue() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 m/s²",
                formatter.formatAndConvert(VALUE, AccelerationUnit.METERS_PER_SQUARED_SECOND, UnitSystem.METRIC));
        assertEquals("9,81 m/s²", formatter.formatAndConvert(1.0, AccelerationUnit.G, UnitSystem.METRIC));

        assertEquals("1,68 m/s²",
                formatter.formatAndConvert(VALUE, AccelerationUnit.FEET_PER_SQUARED_SECOND, UnitSystem.METRIC));
    }

    /**
     * Checks that a primitive value is converted to the imperial system.
     */
    @Test
    void formatAndConvert_whenDoubleAndImperialUnitSystem_returnsImperialValue() {
        final var formatter = new AccelerationFormatter(new Locale("en", "US"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5.5 ft/s²",
                formatter.formatAndConvert(VALUE, AccelerationUnit.FEET_PER_SQUARED_SECOND, UnitSystem.IMPERIAL));

        assertEquals("18.04 ft/s²",
                formatter.formatAndConvert(VALUE, AccelerationUnit.METERS_PER_SQUARED_SECOND, UnitSystem.IMPERIAL));
        assertEquals("32.17 ft/s²", formatter.formatAndConvert(1.0, AccelerationUnit.G, UnitSystem.IMPERIAL));
    }

    /**
     * Checks that an acceleration is converted to the metric system.
     */
    @Test
    void formatAndConvert_whenAccelerationAndMetricUnitSystem_returnsMetricValue() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 m/s²",
                formatter.formatAndConvert(new Acceleration(VALUE, AccelerationUnit.METERS_PER_SQUARED_SECOND),
                        UnitSystem.METRIC));
        assertEquals("9,81 m/s²", formatter.formatAndConvert(new Acceleration(1.0, AccelerationUnit.G),
                UnitSystem.METRIC));

        assertEquals("1,68 m/s²",
                formatter.formatAndConvert(new Acceleration(VALUE, AccelerationUnit.FEET_PER_SQUARED_SECOND),
                        UnitSystem.METRIC));
    }

    /**
     * Checks that an acceleration is converted to the imperial system.
     */
    @Test
    void formatAndConvert_whenAccelerationAndImperialUnitSystem_returnsImperialValue() {
        final var formatter = new AccelerationFormatter(new Locale("en", "US"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5.5 ft/s²",
                formatter.formatAndConvert(new Acceleration(VALUE, AccelerationUnit.FEET_PER_SQUARED_SECOND),
                        UnitSystem.IMPERIAL));

        assertEquals("18.04 ft/s²",
                formatter.formatAndConvert(new Acceleration(VALUE, AccelerationUnit.METERS_PER_SQUARED_SECOND),
                UnitSystem.IMPERIAL));
        assertEquals("32.17 ft/s²", formatter.formatAndConvert(new Acceleration(1.0, AccelerationUnit.G),
                UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a BigDecimal value is always converted to the metric system.
     */
    @Test
    void formatAndConvertMetric_whenBigDecimalAndUnit_returnsMetricValue() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 m/s²",
                formatter.formatAndConvertMetric(new BigDecimal("5.5"), AccelerationUnit.METERS_PER_SQUARED_SECOND));
        assertEquals("9,81 m/s²", formatter.formatAndConvertMetric(new BigDecimal("1.0"), AccelerationUnit.G));

        assertEquals("1,68 m/s²",
                formatter.formatAndConvertMetric(new BigDecimal("5.5"), AccelerationUnit.FEET_PER_SQUARED_SECOND));
    }

    /**
     * Checks that a BigDecimal value is always converted to the imperial system.
     */
    @Test
    void formatAndConvertImperial_whenBigDecimalAndUnit_returnsImperialValue() {
        final var formatter = new AccelerationFormatter(new Locale("en", "US"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5.5 ft/s²",
                formatter.formatAndConvertImperial(new BigDecimal("5.5"), AccelerationUnit.FEET_PER_SQUARED_SECOND));

        assertEquals("18.04 ft/s²",
                formatter.formatAndConvertImperial(new BigDecimal("5.5"), AccelerationUnit.METERS_PER_SQUARED_SECOND));
        assertEquals("32.17 ft/s²", formatter.formatAndConvertImperial(new BigDecimal("1.0"), AccelerationUnit.G));
    }

    /**
     * Checks that the available locales are those of NumberFormat.
     */
    @Test
    void getAvailableLocales_whenCalled_returnsNumberFormatLocales() {
        final var locales = AccelerationFormatter.getAvailableLocales();

        assertArrayEquals(locales, NumberFormat.getAvailableLocales());
    }

    /**
     * Checks that the default MaximumFractionDigits is that of NumberFormat.
     */
    @Test
    void getMaximumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AccelerationFormatter();

        assertEquals(formatter.getMaximumFractionDigits(), NumberFormat.getInstance().getMaximumFractionDigits());
    }

    /**
     * Checks that a new MaximumFractionDigits replaces the default one.
     */
    @Test
    void setMaximumFractionDigits_whenValue_updatesValue() {
        final var formatter = new AccelerationFormatter();

        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumFractionDigits());
    }

    /**
     * Checks that the default MaximumIntegerDigits is that of NumberFormat.
     */
    @Test
    void getMaximumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AccelerationFormatter();

        assertEquals(formatter.getMaximumIntegerDigits(), NumberFormat.getInstance().getMaximumIntegerDigits());
    }

    /**
     * Checks that a new MaximumIntegerDigits replaces the default one.
     */
    @Test
    void setMaximumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new AccelerationFormatter();

        formatter.setMaximumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumIntegerDigits());
    }

    /**
     * Checks that the default MinimumFractionDigits is that of NumberFormat.
     */
    @Test
    void getMinimumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AccelerationFormatter();

        assertEquals(formatter.getMinimumFractionDigits(), NumberFormat.getInstance().getMinimumFractionDigits());
    }

    /**
     * Checks that a new MinimumFractionDigits replaces the default one.
     */
    @Test
    void setMinimumFractionDigits_whenValue_updatesValue() {
        final var formatter = new AccelerationFormatter();

        formatter.setMinimumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumFractionDigits());
    }

    /**
     * Checks that the default MinimumIntegerDigits is that of NumberFormat.
     */
    @Test
    void getMinimumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AccelerationFormatter();

        assertEquals(formatter.getMinimumIntegerDigits(), NumberFormat.getInstance().getMinimumIntegerDigits());
    }

    /**
     * Checks that a new MinimumIntegerDigits replaces the default one.
     */
    @Test
    void setMinimumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new AccelerationFormatter();

        formatter.setMinimumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumIntegerDigits());
    }

    /**
     * Checks that the default rounding mode is that of NumberFormat.
     */
    @Test
    void getRoundingMode_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AccelerationFormatter();

        assertEquals(formatter.getRoundingMode(), NumberFormat.getInstance().getRoundingMode());
    }

    /**
     * Checks that a new rounding mode replaces the default one.
     */
    @Test
    void setRoundingMode_whenValue_updatesValue() {
        final var formatter = new AccelerationFormatter();

        formatter.setRoundingMode(RoundingMode.UNNECESSARY);

        assertEquals(RoundingMode.UNNECESSARY, formatter.getRoundingMode());
    }

    /**
     * Checks that the default grouping is that of NumberFormat.
     */
    @Test
    void isGroupingUsed_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AccelerationFormatter();

        assertEquals(formatter.isGroupingUsed(), NumberFormat.getInstance().isGroupingUsed());
    }

    /**
     * Checks that toggling grouping inverts the default value.
     */
    @Test
    void setGroupingUsed_whenToggled_updatesValue() {
        final var formatter = new AccelerationFormatter();

        formatter.setGroupingUsed(!formatter.isGroupingUsed());

        assertEquals(formatter.isGroupingUsed(), !NumberFormat.getInstance().isGroupingUsed());
    }

    /**
     * Checks that the default integer-only parsing is that of NumberFormat.
     */
    @Test
    void isParseIntegerOnly_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new AccelerationFormatter();

        assertEquals(formatter.isParseIntegerOnly(), NumberFormat.getInstance().isParseIntegerOnly());
    }

    /**
     * Checks that toggling integer-only parsing inverts the default value.
     */
    @Test
    void setParseIntegerOnly_whenToggled_updatesValue() {
        final var formatter = new AccelerationFormatter();

        formatter.setParseIntegerOnly(!formatter.isParseIntegerOnly());

        assertEquals(formatter.isParseIntegerOnly(), !NumberFormat.getInstance().isParseIntegerOnly());
    }

    /**
     * Checks that the default value and unit pattern is returned.
     */
    @Test
    void getValueAndUnitFormatPattern_whenDefault_returnsDefaultPattern() {
        final var formatter = new AccelerationFormatter();

        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a new value and unit pattern replaces the default one.
     */
    @Test
    void setValueAndUnitFormatPattern_whenPattern_updatesPattern() {
        final var formatter = new AccelerationFormatter();

        formatter.setValueAndUnitFormatPattern(NEW_PATTERN);

        assertEquals(NEW_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null pattern is rejected.
     */
    @Test
    void setValueAndUnitFormatPattern_whenNullPattern_throwsIllegalArgumentException() {
        final var formatter = new AccelerationFormatter();

        assertThrows(IllegalArgumentException.class, () -> formatter.setValueAndUnitFormatPattern(null));
    }

    /**
     * Checks that a metric locale yields the metric system.
     */
    @Test
    void getUnitSystem_whenMetricLocale_returnsMetric() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem());
    }

    /**
     * Checks that an imperial locale yields the imperial system.
     */
    @Test
    void getUnitSystem_whenImperialLocale_returnsImperial() {
        final var formatter = new AccelerationFormatter(new Locale("en", "US"));

        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem());
    }

    /**
     * Checks that every known unit symbol, with or without trailing space, is valid.
     */
    @Test
    void isValidUnit_whenKnownSymbol_returnsTrue() {
        final var formatter = new AccelerationFormatter();

        assertTrue(formatter.isValidUnit("m/s²"));
        assertTrue(formatter.isValidUnit("m/s² "));

        assertTrue(formatter.isValidUnit("g₀"));
        assertTrue(formatter.isValidUnit("g₀ "));

        assertTrue(formatter.isValidUnit("ft/s²"));
        assertTrue(formatter.isValidUnit("ft/s² "));
    }

    /**
     * Checks that measurements with a known unit are valid.
     */
    @Test
    void isValidMeasurement_whenKnownUnit_returnsTrue() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isValidMeasurement("5,5 m/s²"));
        assertTrue(formatter.isValidMeasurement("5,5 g₀"));
        assertTrue(formatter.isValidMeasurement("5,5 ft/s²"));
    }

    /**
     * Checks that measurements with an unknown unit or without a value are not valid.
     */
    @Test
    void isValidMeasurement_whenUnknownUnitOrNoValue_returnsFalse() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isValidMeasurement("5,5 s"));
        assertFalse(formatter.isValidMeasurement("m"));
    }

    /**
     * Checks that metric symbols are detected as metric.
     */
    @Test
    void isMetricUnit_whenMetricSymbol_returnsTrue() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isMetricUnit("5,5 m/s²"));
        assertTrue(formatter.isMetricUnit("5,5 g₀"));
    }

    /**
     * Checks that imperial and unknown symbols are not detected as metric.
     */
    @Test
    void isMetricUnit_whenImperialOrUnknownSymbol_returnsFalse() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isMetricUnit("5,5 ft/s²"));
        assertFalse(formatter.isMetricUnit("5,5 s"));
    }

    /**
     * Checks that imperial symbols are detected as imperial.
     */
    @Test
    void isImperialUnit_whenImperialSymbol_returnsTrue() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isImperialUnit("5,5 ft/s²"));
    }

    /**
     * Checks that metric and unknown symbols are not detected as imperial.
     */
    @Test
    void isImperialUnit_whenMetricOrUnknownSymbol_returnsFalse() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isImperialUnit("5,5 m/s²"));
        assertFalse(formatter.isImperialUnit("5,5 g₀"));
        assertFalse(formatter.isImperialUnit("5,5 s"));
    }

    /**
     * Checks that the unit system is found from the symbol in a text.
     */
    @Test
    void getUnitSystem_whenKnownSymbol_returnsUnitSystem() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 m/s²"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 g₀"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 ft/s²"));
    }

    /**
     * Checks that no unit system is found for an unknown symbol.
     */
    @Test
    void getUnitSystem_whenUnknownSymbol_returnsNull() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        assertNull(formatter.getUnitSystem("5,5 s"));
    }

    /**
     * Checks that a text with the m/s² symbol is parsed.
     */
    @Test
    void parse_whenMetersPerSquaredSecondText_returnsAcceleration() throws ParseException, UnknownUnitException {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        final var a = formatter.parse("5,5 m/s²");

        assertEquals(VALUE, a.getValue().doubleValue(), 0.0);
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a.getUnit());
    }

    /**
     * Checks that a text with the g₀ symbol is parsed.
     */
    @Test
    void parse_whenGText_returnsAcceleration() throws ParseException, UnknownUnitException {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        final var a = formatter.parse("5,5 g₀");

        assertEquals(VALUE, a.getValue().doubleValue(), 0.0);
        assertEquals(AccelerationUnit.G, a.getUnit());
    }

    /**
     * Checks that a text with the ft/s² symbol is parsed.
     */
    @Test
    void parse_whenFeetPerSquaredSecondText_returnsAcceleration() throws ParseException, UnknownUnitException {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        final var a = formatter.parse("5,5 ft/s²");

        assertEquals(VALUE, a.getValue().doubleValue(), 0.0);
        assertEquals(AccelerationUnit.FEET_PER_SQUARED_SECOND, a.getUnit());
    }

    /**
     * Checks that a text with an unknown unit is rejected.
     */
    @Test
    void parse_whenUnknownUnit_throwsUnknownUnitException() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        assertThrows(UnknownUnitException.class, () -> formatter.parse("5,5 s"));
    }

    /**
     * Checks that a text without a value is rejected.
     */
    @Test
    void parse_whenNoValue_throwsParseException() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        assertThrows(ParseException.class, () -> formatter.parse("m"));
    }

    /**
     * Checks that the unit is found from the symbol in a text.
     */
    @Test
    void findUnit_whenKnownSymbol_returnsUnit() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, formatter.findUnit("5,5 m/s²"));
        assertEquals(AccelerationUnit.G, formatter.findUnit("5,5 g₀"));
        assertEquals(AccelerationUnit.FEET_PER_SQUARED_SECOND, formatter.findUnit("5,5 ft/s²"));
    }

    /**
     * Checks that no unit is found for an unknown symbol.
     */
    @Test
    void findUnit_whenUnknownSymbol_returnsNull() {
        final var formatter = new AccelerationFormatter(new Locale("es", "ES"));

        assertNull(formatter.findUnit("5,5 s"));
    }

    /**
     * Checks that every unit maps to its symbol.
     */
    @Test
    void getUnitSymbol_whenUnit_returnsSymbol() {
        final var formatter = new AccelerationFormatter();

        assertEquals(AccelerationFormatter.METERS_PER_SQUARED_SECOND,
                formatter.getUnitSymbol(AccelerationUnit.METERS_PER_SQUARED_SECOND));
        assertEquals(AccelerationFormatter.G, formatter.getUnitSymbol(AccelerationUnit.G));
        assertEquals(AccelerationFormatter.FEET_PER_SQUARED_SECOND,
                formatter.getUnitSymbol(AccelerationUnit.FEET_PER_SQUARED_SECOND));
    }
}
