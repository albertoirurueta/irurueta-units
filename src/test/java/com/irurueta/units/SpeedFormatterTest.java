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
 * Unit tests for {@link SpeedFormatter}.
 */
class SpeedFormatterTest {

    /**
     * Value used when formatting and parsing speeds.
     */
    private static final double VALUE = 5.5;

    /**
     * Speed in meters per second that stays in meters per second when converted.
     */
    private static final double LOW_SPEED = 0.1;

    /**
     * Speed in meters per second that is converted to kilometers per hour.
     */
    private static final double MEDIUM_SPEED = 3.6;

    /**
     * Speed in meters per second that is converted to kilometers per second.
     */
    private static final double HIGH_SPEED = 3600.0;

    /**
     * Speed in miles per hour that is converted to kilometers per hour.
     */
    private static final double HIGH_MPH = 65.0;

    /**
     * Speed low enough to be formatted in feet per second.
     */
    private static final double SLOW_SPEED = 0.5;

    /**
     * Number of digits used when limiting or setting digit counts.
     */
    private static final int DIGITS = 2;

    /**
     * Checks that the empty constructor uses the default locale and number format settings.
     */
    @Test
    void constructor_whenEmpty_usesDefaultLocale() {
        final var formatter = new SpeedFormatter();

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
     * Checks that the locale constructor uses the provided locale and its number format settings.
     */
    @Test
    void constructor_whenLocale_usesLocale() {
        final var locale = new Locale("es", "ES");
        final var formatter = new SpeedFormatter(locale);

        assertEquals(locale, formatter.getLocale());
        assertEquals(NumberFormat.getInstance(locale).getMaximumFractionDigits(),
                formatter.getMaximumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMaximumIntegerDigits(), formatter.getMaximumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumFractionDigits(),
                formatter.getMinimumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumIntegerDigits(), formatter.getMinimumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getRoundingMode(), formatter.getRoundingMode());
        assertEquals(UnitLocale.getFrom(locale), formatter.getUnitSystem());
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
        assertThrows(IllegalArgumentException.class, () -> new SpeedFormatter((Locale) null));
    }

    /**
     * Checks that the copy constructor copies the settings of the provided formatter.
     */
    @Test
    void constructor_whenFormatter_copiesFormatter() {
        final var locale = new Locale("es", "ES");
        final var formatter = new SpeedFormatter(locale);
        final var formatter2 = new SpeedFormatter(formatter);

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
        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN,
                formatter2.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null formatter is rejected by the copy constructor.
     */
    @Test
    void constructor_whenNullFormatter_throwsNullPointerException() {
        //noinspection DataFlowIssue
        assertThrows(NullPointerException.class, () -> new SpeedFormatter((SpeedFormatter) null));
    }

    /**
     * Checks that cloning a new formatter returns an equal copy.
     */
    @Test
    void clone_whenNewFormatter_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new SpeedFormatter();
        final var formatter2 = (SpeedFormatter) formatter1.clone();

        assertNotSame(formatter1, formatter2);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that cloning a formatter with an initialized internal number format returns an equal copy.
     */
    @Test
    void clone_whenNumberFormatInitialized_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new SpeedFormatter();

        assertNotNull(formatter1.format(SLOW_SPEED, SpeedUnit.METERS_PER_SECOND, new StringBuffer(),
                new FieldPosition(0)));
        final var formatter3 = (SpeedFormatter) formatter1.clone();

        assertNotSame(formatter1, formatter3);
        assertEquals(formatter1, formatter3);
    }

    /**
     * Checks that formatters with the same locale are equal, including to themselves.
     */
    @Test
    void equals_whenSameLocale_returnsTrue() {
        final var formatter1 = new SpeedFormatter(Locale.ENGLISH);
        final var formatter2 = new SpeedFormatter(Locale.ENGLISH);

        //noinspection EqualsWithItself
        assertEquals(formatter1, formatter1);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that formatters with different locales are not equal.
     */
    @Test
    void equals_whenDifferentLocale_returnsFalse() {
        final var formatter1 = new SpeedFormatter(Locale.ENGLISH);
        final var formatter3 = new SpeedFormatter(Locale.FRENCH);

        assertNotEquals(formatter1, formatter3);
    }

    /**
     * Checks that a formatter is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var formatter1 = new SpeedFormatter(Locale.ENGLISH);

        assertNotEquals(formatter1, new Object());

        assertNotEquals(null, formatter1);
    }

    /**
     * Checks that formatters with the same locale have the same hash code.
     */
    @Test
    void hashCode_whenSameLocale_returnsSameHashCode() {
        final var formatter1 = new SpeedFormatter(Locale.ENGLISH);
        final var formatter2 = new SpeedFormatter(Locale.ENGLISH);

        assertEquals(formatter1.hashCode(), formatter1.hashCode());
        assertEquals(formatter1.hashCode(), formatter2.hashCode());
    }

    /**
     * Checks that formatters with different locales have different hash codes.
     */
    @Test
    void hashCode_whenDifferentLocale_returnsDifferentHashCode() {
        final var formatter1 = new SpeedFormatter(Locale.ENGLISH);
        final var formatter3 = new SpeedFormatter(Locale.FRENCH);

        assertNotEquals(formatter1.hashCode(), formatter3.hashCode());
    }

    /**
     * Checks that a BigDecimal value is formatted with every unit symbol.
     */
    @Test
    void format_whenBigDecimalAndUnit_returnsValueAndSymbol() {
        final var l = new Locale("es", "ES");

        final var formatter = new SpeedFormatter(l);

        assertEquals("5,5 m/s", formatter.format(new BigDecimal(VALUE), SpeedUnit.METERS_PER_SECOND));
        assertEquals("5,5 Km/h", formatter.format(new BigDecimal(VALUE), SpeedUnit.KILOMETERS_PER_HOUR));
        assertEquals("5,5 Km/s", formatter.format(new BigDecimal(VALUE), SpeedUnit.KILOMETERS_PER_SECOND));
        assertEquals("5,5 ft/s", formatter.format(new BigDecimal(VALUE), SpeedUnit.FEET_PER_SECOND));
        assertEquals("5,5 mph", formatter.format(new BigDecimal(VALUE), SpeedUnit.MILES_PER_HOUR));
    }

    /**
     * Checks that a BigDecimal value is appended to a buffer with every unit symbol.
     */
    @Test
    void format_whenBigDecimalUnitAndBuffer_appendsValueAndSymbol() {
        final var l = new Locale("es", "ES");

        final var formatter = new SpeedFormatter(l);

        final var buffer1 = new StringBuffer();
        assertEquals("5,5 m/s", formatter.format(new BigDecimal(VALUE), SpeedUnit.METERS_PER_SECOND, buffer1,
                new FieldPosition(0)).toString());

        final var buffer2 = new StringBuffer();
        assertEquals("5,5 Km/h", formatter.format(new BigDecimal(VALUE), SpeedUnit.KILOMETERS_PER_HOUR, buffer2,
                new FieldPosition(0)).toString());

        final var buffer3 = new StringBuffer();
        assertEquals("5,5 Km/s", formatter.format(new BigDecimal(VALUE), SpeedUnit.KILOMETERS_PER_SECOND, buffer3,
                new FieldPosition(0)).toString());

        final var buffer4 = new StringBuffer();
        assertEquals("5,5 ft/s", formatter.format(new BigDecimal(VALUE), SpeedUnit.FEET_PER_SECOND, buffer4,
                new FieldPosition(0)).toString());

        final var buffer5 = new StringBuffer();
        assertEquals("5,5 mph", formatter.format(new BigDecimal(VALUE), SpeedUnit.MILES_PER_HOUR, buffer5,
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a double value is formatted with every unit symbol.
     */
    @Test
    void format_whenDoubleAndUnit_returnsValueAndSymbol() {
        final var l = new Locale("es", "ES");

        final var formatter = new SpeedFormatter(l);

        assertEquals("5,5 m/s", formatter.format(VALUE, SpeedUnit.METERS_PER_SECOND));
        assertEquals("5,5 Km/h", formatter.format(VALUE, SpeedUnit.KILOMETERS_PER_HOUR));
        assertEquals("5,5 Km/s", formatter.format(VALUE, SpeedUnit.KILOMETERS_PER_SECOND));
        assertEquals("5,5 ft/s", formatter.format(VALUE, SpeedUnit.FEET_PER_SECOND));
        assertEquals("5,5 mph", formatter.format(VALUE, SpeedUnit.MILES_PER_HOUR));
    }

    /**
     * Checks that a double value is appended to a buffer with every unit symbol.
     */
    @Test
    void format_whenDoubleUnitAndBuffer_appendsValueAndSymbol() {
        final var l = new Locale("es", "ES");

        final var formatter = new SpeedFormatter(l);

        final var buffer1 = new StringBuffer();
        assertEquals("5,5 m/s", formatter.format(VALUE, SpeedUnit.METERS_PER_SECOND, buffer1,
                new FieldPosition(0)).toString());

        final var buffer2 = new StringBuffer();
        assertEquals("5,5 Km/h", formatter.format(VALUE, SpeedUnit.KILOMETERS_PER_HOUR, buffer2,
                new FieldPosition(0)).toString());

        final var buffer3 = new StringBuffer();
        assertEquals("5,5 Km/s", formatter.format(VALUE, SpeedUnit.KILOMETERS_PER_SECOND, buffer3,
                new FieldPosition(0)).toString());

        final var buffer4 = new StringBuffer();
        assertEquals("5,5 ft/s", formatter.format(VALUE, SpeedUnit.FEET_PER_SECOND, buffer4,
                new FieldPosition(0)).toString());

        final var buffer5 = new StringBuffer();
        assertEquals("5,5 mph", formatter.format(VALUE, SpeedUnit.MILES_PER_HOUR, buffer5,
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a speed is formatted with every unit symbol.
     */
    @Test
    void format_whenSpeed_returnsValueAndSymbol() {
        final var l = new Locale("es", "ES");

        final var formatter = new SpeedFormatter(l);

        assertEquals("5,5 m/s", formatter.format(new Speed(VALUE, SpeedUnit.METERS_PER_SECOND)));
        assertEquals("5,5 Km/h", formatter.format(new Speed(VALUE, SpeedUnit.KILOMETERS_PER_HOUR)));
        assertEquals("5,5 Km/s", formatter.format(new Speed(VALUE, SpeedUnit.KILOMETERS_PER_SECOND)));
        assertEquals("5,5 ft/s", formatter.format(new Speed(VALUE, SpeedUnit.FEET_PER_SECOND)));
        assertEquals("5,5 mph", formatter.format(new Speed(VALUE, SpeedUnit.MILES_PER_HOUR)));
    }

    /**
     * Checks that a speed is appended to a buffer with every unit symbol.
     */
    @Test
    void format_whenSpeedAndBuffer_appendsValueAndSymbol() {
        final var l = new Locale("es", "ES");

        final var formatter = new SpeedFormatter(l);

        final var buffer1 = new StringBuffer();
        assertEquals("5,5 m/s", formatter.format(new Speed(VALUE, SpeedUnit.METERS_PER_SECOND), buffer1,
                new FieldPosition(0)).toString());

        final var buffer2 = new StringBuffer();
        assertEquals("5,5 Km/h", formatter.format(new Speed(VALUE, SpeedUnit.KILOMETERS_PER_HOUR), buffer2,
                new FieldPosition(0)).toString());

        final var buffer3 = new StringBuffer();
        assertEquals("5,5 Km/s", formatter.format(new Speed(VALUE, SpeedUnit.KILOMETERS_PER_SECOND), buffer3,
                new FieldPosition(0)).toString());

        final var buffer4 = new StringBuffer();
        assertEquals("5,5 ft/s", formatter.format(new Speed(VALUE, SpeedUnit.FEET_PER_SECOND), buffer4,
                new FieldPosition(0)).toString());

        final var buffer5 = new StringBuffer();
        assertEquals("5,5 mph", formatter.format(new Speed(VALUE, SpeedUnit.MILES_PER_HOUR), buffer5,
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a BigDecimal value is converted to the metric system of the formatter locale and formatted.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndMetricLocale_returnsMetricValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new SpeedFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0,1 m/s", formatter.formatAndConvert(new BigDecimal("0.1"),
                SpeedUnit.METERS_PER_SECOND));
        assertEquals("12,96 Km/h", formatter.formatAndConvert(new BigDecimal("3.6"),
                SpeedUnit.METERS_PER_SECOND));
        assertEquals("3,6 Km/s", formatter.formatAndConvert(new BigDecimal("3600.0"),
                SpeedUnit.METERS_PER_SECOND));
        assertEquals("104,61 Km/h", formatter.formatAndConvert(new BigDecimal("65.0"),
                SpeedUnit.MILES_PER_HOUR));
    }

    /**
     * Checks that a BigDecimal value is converted to the imperial system of the formatter locale and formatted.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndImperialLocale_returnsImperialValue() {
        final var l = new Locale("en", "US");

        final var formatter = new SpeedFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0.73 ft/s", formatter.formatAndConvert(new BigDecimal("0.5"),
                SpeedUnit.MILES_PER_HOUR));
        assertEquals("65 mph", formatter.formatAndConvert(new BigDecimal("65.0"),
                SpeedUnit.MILES_PER_HOUR));
    }

    /**
     * Checks that a double value is converted to the metric system of the formatter locale and formatted.
     */
    @Test
    void formatAndConvert_whenDoubleAndMetricLocale_returnsMetricValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new SpeedFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0,1 m/s", formatter.formatAndConvert(LOW_SPEED, SpeedUnit.METERS_PER_SECOND));
        assertEquals("12,96 Km/h", formatter.formatAndConvert(MEDIUM_SPEED, SpeedUnit.METERS_PER_SECOND));
        assertEquals("3,6 Km/s", formatter.formatAndConvert(HIGH_SPEED, SpeedUnit.METERS_PER_SECOND));
        assertEquals("104,61 Km/h", formatter.formatAndConvert(HIGH_MPH, SpeedUnit.MILES_PER_HOUR));
    }

    /**
     * Checks that a double value is converted to the imperial system of the formatter locale and formatted.
     */
    @Test
    void formatAndConvert_whenDoubleAndImperialLocale_returnsImperialValue() {
        final var l = new Locale("en", "US");

        final var formatter = new SpeedFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0.73 ft/s", formatter.formatAndConvert(SLOW_SPEED, SpeedUnit.MILES_PER_HOUR));
        assertEquals("65 mph", formatter.formatAndConvert(HIGH_MPH, SpeedUnit.MILES_PER_HOUR));
    }

    /**
     * Checks that a speed value is converted to the metric system of the formatter locale and formatted.
     */
    @Test
    void formatAndConvert_whenSpeedAndMetricLocale_returnsMetricValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new SpeedFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0,1 m/s", formatter.formatAndConvert(new Speed(LOW_SPEED, SpeedUnit.METERS_PER_SECOND)));
        assertEquals("12,96 Km/h", formatter.formatAndConvert(new Speed(MEDIUM_SPEED, SpeedUnit.METERS_PER_SECOND)));
        assertEquals("3,6 Km/s", formatter.formatAndConvert(new Speed(HIGH_SPEED, SpeedUnit.METERS_PER_SECOND)));
        assertEquals("104,61 Km/h", formatter.formatAndConvert(new Speed(HIGH_MPH, SpeedUnit.MILES_PER_HOUR)));
    }

    /**
     * Checks that a speed value is converted to the imperial system of the formatter locale and formatted.
     */
    @Test
    void formatAndConvert_whenSpeedAndImperialLocale_returnsImperialValue() {
        final var l = new Locale("en", "US");

        final var formatter = new SpeedFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0.73 ft/s", formatter.formatAndConvert(new Speed(SLOW_SPEED, SpeedUnit.MILES_PER_HOUR)));
        assertEquals("65 mph", formatter.formatAndConvert(new Speed(HIGH_MPH, SpeedUnit.MILES_PER_HOUR)));
    }

    /**
     * Checks that a BigDecimal value is converted to the metric unit system and formatted.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndMetricUnitSystem_returnsMetricValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new SpeedFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0,1 m/s", formatter.formatAndConvert(new BigDecimal("0.1"),
                SpeedUnit.METERS_PER_SECOND,
                UnitSystem.METRIC));
        assertEquals("12,96 Km/h", formatter.formatAndConvert(new BigDecimal("3.6"),
                SpeedUnit.METERS_PER_SECOND,
                UnitSystem.METRIC));
        assertEquals("3,6 Km/s", formatter.formatAndConvert(new BigDecimal("3600.0"),
                SpeedUnit.METERS_PER_SECOND,
                UnitSystem.METRIC));
        assertEquals("104,61 Km/h", formatter.formatAndConvert(new BigDecimal("65.0"),
                SpeedUnit.MILES_PER_HOUR,
                UnitSystem.METRIC));
    }

    /**
     * Checks that a BigDecimal value is converted to the imperial unit system and formatted.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndImperialUnitSystem_returnsImperialValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new SpeedFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0,73 ft/s", formatter.formatAndConvert(new BigDecimal("0.5"),
                SpeedUnit.MILES_PER_HOUR,
                UnitSystem.IMPERIAL));
        assertEquals("65 mph", formatter.formatAndConvert(new BigDecimal("65.0"),
                SpeedUnit.MILES_PER_HOUR,
                UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a double value is converted to the metric unit system and formatted.
     */
    @Test
    void formatAndConvert_whenDoubleAndMetricUnitSystem_returnsMetricValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new SpeedFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0,1 m/s", formatter.formatAndConvert(LOW_SPEED, SpeedUnit.METERS_PER_SECOND,
                UnitSystem.METRIC));
        assertEquals("12,96 Km/h", formatter.formatAndConvert(MEDIUM_SPEED, SpeedUnit.METERS_PER_SECOND,
                UnitSystem.METRIC));
        assertEquals("3,6 Km/s", formatter.formatAndConvert(HIGH_SPEED, SpeedUnit.METERS_PER_SECOND,
                UnitSystem.METRIC));
        assertEquals("104,61 Km/h", formatter.formatAndConvert(HIGH_MPH, SpeedUnit.MILES_PER_HOUR,
                UnitSystem.METRIC));
    }

    /**
     * Checks that a double value is converted to the imperial unit system and formatted.
     */
    @Test
    void formatAndConvert_whenDoubleAndImperialUnitSystem_returnsImperialValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new SpeedFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0,73 ft/s", formatter.formatAndConvert(SLOW_SPEED, SpeedUnit.MILES_PER_HOUR,
                UnitSystem.IMPERIAL));
        assertEquals("65 mph", formatter.formatAndConvert(HIGH_MPH, SpeedUnit.MILES_PER_HOUR,
                UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a speed value is converted to the metric unit system and formatted.
     */
    @Test
    void formatAndConvert_whenSpeedAndMetricUnitSystem_returnsMetricValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new SpeedFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0,1 m/s", formatter.formatAndConvert(new Speed(LOW_SPEED, SpeedUnit.METERS_PER_SECOND),
                UnitSystem.METRIC));
        assertEquals("12,96 Km/h", formatter.formatAndConvert(new Speed(MEDIUM_SPEED, SpeedUnit.METERS_PER_SECOND),
                UnitSystem.METRIC));
        assertEquals("3,6 Km/s", formatter.formatAndConvert(new Speed(HIGH_SPEED, SpeedUnit.METERS_PER_SECOND),
                UnitSystem.METRIC));
        assertEquals("104,61 Km/h", formatter.formatAndConvert(new Speed(HIGH_MPH, SpeedUnit.MILES_PER_HOUR),
                UnitSystem.METRIC));
    }

    /**
     * Checks that a speed value is converted to the imperial unit system and formatted.
     */
    @Test
    void formatAndConvert_whenSpeedAndImperialUnitSystem_returnsImperialValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new SpeedFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0,73 ft/s", formatter.formatAndConvert(new Speed(SLOW_SPEED, SpeedUnit.MILES_PER_HOUR),
                UnitSystem.IMPERIAL));
        assertEquals("65 mph", formatter.formatAndConvert(new Speed(HIGH_MPH, SpeedUnit.MILES_PER_HOUR),
                UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a BigDecimal value is converted to the metric system and formatted.
     */
    @Test
    void formatAndConvertMetric_whenBigDecimalAndUnit_returnsMetricValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new SpeedFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0,1 m/s", formatter.formatAndConvertMetric(new BigDecimal("0.1"),
                SpeedUnit.METERS_PER_SECOND));
        assertEquals("12,96 Km/h", formatter.formatAndConvertMetric(new BigDecimal("3.6"),
                SpeedUnit.METERS_PER_SECOND));
        assertEquals("3,6 Km/s", formatter.formatAndConvertMetric(new BigDecimal("3600.0"),
                SpeedUnit.METERS_PER_SECOND));
        assertEquals("0,22 m/s", formatter.formatAndConvertMetric(new BigDecimal("0.5"),
                SpeedUnit.MILES_PER_HOUR));
        assertEquals("104,61 Km/h", formatter.formatAndConvertMetric(new BigDecimal("65.0"),
                SpeedUnit.MILES_PER_HOUR));
    }

    /**
     * Checks that a BigDecimal value is converted to the imperial system and formatted.
     */
    @Test
    void formatAndConvertImperial_whenBigDecimalAndUnit_returnsImperialValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new SpeedFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0,73 ft/s", formatter.formatAndConvertImperial(new BigDecimal("0.5"),
                SpeedUnit.MILES_PER_HOUR));
        assertEquals("65 mph", formatter.formatAndConvertImperial(new BigDecimal("65.0"),
                SpeedUnit.MILES_PER_HOUR));
    }

    /**
     * Checks that the available locales are those of NumberFormat.
     */
    @Test
    void getAvailableLocales_whenCalled_returnsNumberFormatLocales() {
        final var locales = SpeedFormatter.getAvailableLocales();
        assertArrayEquals(locales, NumberFormat.getAvailableLocales());
    }

    /**
     * Checks that the default MaximumFractionDigits matches the one of NumberFormat.
     */
    @Test
    void getMaximumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new SpeedFormatter();

        assertEquals(formatter.getMaximumFractionDigits(), NumberFormat.getInstance().getMaximumFractionDigits());
    }

    /**
     * Checks that a new MaximumFractionDigits can be set.
     */
    @Test
    void setMaximumFractionDigits_whenValue_updatesValue() {
        final var formatter = new SpeedFormatter();

        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumFractionDigits());
    }

    /**
     * Checks that the default MaximumIntegerDigits matches the one of NumberFormat.
     */
    @Test
    void getMaximumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new SpeedFormatter();

        assertEquals(formatter.getMaximumIntegerDigits(), NumberFormat.getInstance().getMaximumIntegerDigits());
    }

    /**
     * Checks that a new MaximumIntegerDigits can be set.
     */
    @Test
    void setMaximumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new SpeedFormatter();

        formatter.setMaximumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumIntegerDigits());
    }

    /**
     * Checks that the default MinimumFractionDigits matches the one of NumberFormat.
     */
    @Test
    void getMinimumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new SpeedFormatter();

        assertEquals(formatter.getMinimumFractionDigits(), NumberFormat.getInstance().getMinimumFractionDigits());
    }

    /**
     * Checks that a new MinimumFractionDigits can be set.
     */
    @Test
    void setMinimumFractionDigits_whenValue_updatesValue() {
        final var formatter = new SpeedFormatter();

        formatter.setMinimumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumFractionDigits());
    }

    /**
     * Checks that the default MinimumIntegerDigits matches the one of NumberFormat.
     */
    @Test
    void getMinimumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new SpeedFormatter();

        assertEquals(formatter.getMinimumIntegerDigits(), NumberFormat.getInstance().getMinimumIntegerDigits());
    }

    /**
     * Checks that a new MinimumIntegerDigits can be set.
     */
    @Test
    void setMinimumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new SpeedFormatter();

        formatter.setMinimumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumIntegerDigits());
    }

    /**
     * Checks that the default rounding mode matches the one of NumberFormat.
     */
    @Test
    void getRoundingMode_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new SpeedFormatter();

        assertEquals(formatter.getRoundingMode(), NumberFormat.getInstance().getRoundingMode());
    }

    /**
     * Checks that a new rounding mode can be set.
     */
    @Test
    void setRoundingMode_whenValue_updatesValue() {
        final var formatter = new SpeedFormatter();

        formatter.setRoundingMode(RoundingMode.UNNECESSARY);

        assertEquals(RoundingMode.UNNECESSARY, formatter.getRoundingMode());
    }

    /**
     * Checks that the default grouping flag matches the one of NumberFormat.
     */
    @Test
    void isGroupingUsed_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new SpeedFormatter();

        assertEquals(formatter.isGroupingUsed(), NumberFormat.getInstance().isGroupingUsed());
    }

    /**
     * Checks that the grouping flag can be toggled.
     */
    @Test
    void setGroupingUsed_whenToggled_updatesValue() {
        final var formatter = new SpeedFormatter();

        formatter.setGroupingUsed(!formatter.isGroupingUsed());

        assertEquals(formatter.isGroupingUsed(), !NumberFormat.getInstance().isGroupingUsed());
    }

    /**
     * Checks that the default parse integer only flag matches the one of NumberFormat.
     */
    @Test
    void isParseIntegerOnly_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new SpeedFormatter();

        assertEquals(formatter.isParseIntegerOnly(), NumberFormat.getInstance().isParseIntegerOnly());
    }

    /**
     * Checks that the parse integer only flag can be toggled.
     */
    @Test
    void setParseIntegerOnly_whenToggled_updatesValue() {
        final var formatter = new SpeedFormatter();

        formatter.setParseIntegerOnly(!formatter.isParseIntegerOnly());

        assertEquals(formatter.isParseIntegerOnly(), !NumberFormat.getInstance().isParseIntegerOnly());
    }

    /**
     * Checks that the default value and unit format pattern is returned.
     */
    @Test
    void getValueAndUnitFormatPattern_whenDefault_returnsDefaultPattern() {
        final var formatter = new SpeedFormatter();

        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a new value and unit format pattern can be set.
     */
    @Test
    void setValueAndUnitFormatPattern_whenPattern_updatesPattern() {
        final var formatter = new SpeedFormatter();

        formatter.setValueAndUnitFormatPattern("{0}{1}");

        assertEquals("{0}{1}", formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null pattern is rejected.
     */
    @Test
    void setValueAndUnitFormatPattern_whenNullPattern_throwsIllegalArgumentException() {
        final var formatter = new SpeedFormatter();

        assertThrows(IllegalArgumentException.class, () -> formatter.setValueAndUnitFormatPattern(null));
    }

    /**
     * Checks that a metric locale yields the metric unit system.
     */
    @Test
    void getUnitSystem_whenMetricLocale_returnsMetric() {
        final var formatter = new SpeedFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem());
    }

    /**
     * Checks that an imperial locale yields the imperial unit system.
     */
    @Test
    void getUnitSystem_whenImperialLocale_returnsImperial() {
        final var formatter = new SpeedFormatter(new Locale("en", "US"));

        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem());
    }

    /**
     * Checks that known unit symbols are valid, with and without trailing whitespace.
     */
    @Test
    void isValidUnit_whenKnownSymbol_returnsTrue() {
        final var formatter = new SpeedFormatter();

        assertTrue(formatter.isValidUnit("m/s"));
        assertTrue(formatter.isValidUnit("m/s "));

        assertTrue(formatter.isValidUnit("Km/h"));
        assertTrue(formatter.isValidUnit("Km/h "));

        assertTrue(formatter.isValidUnit("Km/s"));
        assertTrue(formatter.isValidUnit("Km/s "));

        assertTrue(formatter.isValidUnit("mph"));
        assertTrue(formatter.isValidUnit("mph "));
    }

    /**
     * Checks that texts with a known unit are valid measurements.
     */
    @Test
    void isValidMeasurement_whenKnownUnit_returnsTrue() {
        final var formatter = new SpeedFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isValidMeasurement("5,5 m/s"));
        assertTrue(formatter.isValidMeasurement("5,5 Km/h"));
        assertTrue(formatter.isValidMeasurement("5,5 Km/s"));
        assertTrue(formatter.isValidMeasurement("5,5 ft/s"));
        assertTrue(formatter.isValidMeasurement("5,5 mph"));
    }

    /**
     * Checks that texts with an unknown unit or without a value are not valid measurements.
     */
    @Test
    void isValidMeasurement_whenUnknownUnitOrNoValue_returnsFalse() {
        final var formatter = new SpeedFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isValidMeasurement("5,5 s"));
        assertFalse(formatter.isValidMeasurement("m"));
    }

    /**
     * Checks that metric units are detected as metric and others are not.
     */
    @Test
    void isMetricUnit_whenText_detectsMetricUnits() {
        final var formatter = new SpeedFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isMetricUnit("5,5 m/s"));
        assertTrue(formatter.isMetricUnit("5,5 Km/h"));
        assertTrue(formatter.isMetricUnit("5,5 Km/s"));
        assertFalse(formatter.isMetricUnit("5,5 ft/s"));
        assertFalse(formatter.isMetricUnit("5,5 mph"));
        assertFalse(formatter.isMetricUnit("5,5 s"));
    }

    /**
     * Checks that imperial units are detected as imperial and others are not.
     */
    @Test
    void isImperialUnit_whenText_detectsImperialUnits() {
        final var formatter = new SpeedFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isImperialUnit("5,5 m/s"));
        assertFalse(formatter.isImperialUnit("5,5 Km/h"));
        assertFalse(formatter.isImperialUnit("5,5 Km/s"));
        assertTrue(formatter.isImperialUnit("5,5 ft/s"));
        assertTrue(formatter.isImperialUnit("5,5 mph"));
        assertFalse(formatter.isImperialUnit("5,5 s"));
    }

    /**
     * Checks that the unit system is detected from texts with a known unit.
     */
    @Test
    void getUnitSystem_whenKnownUnitText_returnsUnitSystem() {
        final var formatter = new SpeedFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 m/s"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 Km/h"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 Km/s"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 ft/s"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 mph"));
    }

    /**
     * Checks that no unit system is detected from a text with an unknown unit.
     */
    @Test
    void getUnitSystem_whenUnknownUnitText_returnsNull() {
        final var formatter = new SpeedFormatter(new Locale("es", "ES"));

        assertNull(formatter.getUnitSystem("5,5 s"));
    }

    /**
     * Checks that texts with a known unit are parsed into the expected speed.
     */
    @Test
    void parse_whenKnownUnitText_returnsSpeed() throws ParseException, UnknownUnitException {
        final var formatter = new SpeedFormatter(new Locale("es", "ES"));

        final var s1 = formatter.parse("5,5 m/s");
        assertEquals(VALUE, s1.getValue().doubleValue(), 0.0);
        assertEquals(SpeedUnit.METERS_PER_SECOND, s1.getUnit());

        final var s2 = formatter.parse("5,5 Km/h");
        assertEquals(VALUE, s2.getValue().doubleValue(), 0.0);
        assertEquals(SpeedUnit.KILOMETERS_PER_HOUR, s2.getUnit());

        final var s3 = formatter.parse("5,5 Km/s");
        assertEquals(VALUE, s3.getValue().doubleValue(), 0.0);
        assertEquals(SpeedUnit.KILOMETERS_PER_SECOND, s3.getUnit());

        final var s4 = formatter.parse("5,5 ft/s");
        assertEquals(VALUE, s4.getValue().doubleValue(), 0.0);
        assertEquals(SpeedUnit.FEET_PER_SECOND, s4.getUnit());

        final var s5 = formatter.parse("5,5 mph");
        assertEquals(VALUE, s5.getValue().doubleValue(), 0.0);
        assertEquals(SpeedUnit.MILES_PER_HOUR, s5.getUnit());
    }

    /**
     * Checks that a text with an unknown unit is rejected.
     */
    @Test
    void parse_whenUnknownUnit_throwsUnknownUnitException() {
        final var formatter = new SpeedFormatter(new Locale("es", "ES"));

        assertThrows(UnknownUnitException.class, () -> formatter.parse("5,5 s"));
    }

    /**
     * Checks that a text without a value is rejected.
     */
    @Test
    void parse_whenNoValue_throwsParseException() {
        final var formatter = new SpeedFormatter(new Locale("es", "ES"));

        assertThrows(ParseException.class, () -> formatter.parse("m"));
    }

    /**
     * Checks that the unit is found in texts with a known unit.
     */
    @Test
    void findUnit_whenKnownUnitText_returnsUnit() {
        final var formatter = new SpeedFormatter(new Locale("es", "ES"));

        assertEquals(SpeedUnit.METERS_PER_SECOND, formatter.findUnit("5,5 m/s"));
        assertEquals(SpeedUnit.KILOMETERS_PER_HOUR, formatter.findUnit("5,5 Km/h"));
        assertEquals(SpeedUnit.KILOMETERS_PER_SECOND, formatter.findUnit("5,5 Km/s"));
        assertEquals(SpeedUnit.FEET_PER_SECOND, formatter.findUnit("5,5 ft/s"));
        assertEquals(SpeedUnit.MILES_PER_HOUR, formatter.findUnit("5,5 mph"));
    }

    /**
     * Checks that no unit is found in a text with an unknown unit.
     */
    @Test
    void findUnit_whenUnknownUnitText_returnsNull() {
        final var formatter = new SpeedFormatter(new Locale("es", "ES"));

        assertNull(formatter.findUnit("5,5 s"));
    }

    /**
     * Checks that every unit has its expected symbol.
     */
    @Test
    void getUnitSymbol_whenValidUnit_returnsSymbol() {
        final var formatter = new SpeedFormatter();

        assertEquals(SpeedFormatter.METERS_PER_SECOND, formatter.getUnitSymbol(SpeedUnit.METERS_PER_SECOND));
        assertEquals(SpeedFormatter.KILOMETERS_PER_HOUR, formatter.getUnitSymbol(SpeedUnit.KILOMETERS_PER_HOUR));
        assertEquals(SpeedFormatter.KILOMETERS_PER_SECOND, formatter.getUnitSymbol(SpeedUnit.KILOMETERS_PER_SECOND));
        assertEquals(SpeedFormatter.FEET_PER_SECOND, formatter.getUnitSymbol(SpeedUnit.FEET_PER_SECOND));
        assertEquals(SpeedFormatter.MILES_PER_HOUR, formatter.getUnitSymbol(SpeedUnit.MILES_PER_HOUR));
    }
}
