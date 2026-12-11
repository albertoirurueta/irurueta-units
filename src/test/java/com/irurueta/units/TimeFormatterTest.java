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
 * Unit tests for {@link TimeFormatter}.
 */
class TimeFormatterTest {

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Value used when formatting and parsing times.
     */
    private static final double VALUE = 3.0;

    /**
     * Value formatted as the fourth century.
     */
    private static final double FOURTH = 4.0;

    /**
     * Amount without decimals to be formatted and parsed.
     */
    private static final double WHOLE_VALUE = 5.0;

    /**
     * Amount with decimals to be formatted.
     */
    private static final double DECIMAL_VALUE = 5.5;

    /**
     * Amount of weeks with decimals to be formatted.
     */
    private static final double DECIMAL_WEEKS = 3.5;

    /**
     * Hours of a time at half past the hour.
     */
    private static final double HALF_PAST_HOURS = 3.5;

    /**
     * Amount with a fraction that is split into smaller units.
     */
    private static final double SPLIT_VALUE = 1.5;

    /**
     * Arbitrary value to be formatted.
     */
    private static final double SAMPLE_VALUE = 0.5;

    /**
     * Hours of a time at a quarter past the hour.
     */
    private static final double QUARTER_PAST_HOURS = 3.25;

    /**
     * Hours equivalent to three hours, twenty five minutes and thirty seconds.
     */
    private static final double HOURS_WITH_SECONDS = 3.425;

    /**
     * Hours of a time at noon.
     */
    private static final double NOON_HOURS = 12.0;

    /**
     * Hours value having more than two digits.
     */
    private static final double MANY_HOURS = 123.0;

    /**
     * Minutes (or seconds) that exceed one hour (or minute).
     */
    private static final double MINUTES_OVER_HOUR = 61.0;

    /**
     * Minutes in a time expressed as a fraction of an hour.
     */
    private static final double MINUTES_FRACTION = 25.0;

    /**
     * Seconds, including decimals, in a time expressed as a fraction of a minute.
     */
    private static final double SECONDS_FRACTION = 30.5;

    /**
     * Number of seconds in one minute.
     */
    private static final double SECONDS_PER_MINUTE = 60.0;

    /**
     * Days component of a composed time.
     */
    private static final double DAYS_PART = 7.0;

    /**
     * Hours component of a composed time.
     */
    private static final double HOURS_PART = 7.0;

    /**
     * Minutes component of a composed time.
     */
    private static final double MINUTES_PART = 48.0;

    /**
     * Seconds component of a composed time.
     */
    private static final double SECONDS_PART = 22.0;

    /**
     * Milliseconds component of a composed time.
     */
    private static final double MILLISECONDS_PART = 138.0;

    /**
     * Microseconds component of a composed time.
     */
    private static final double MICROSECONDS_PART = 385.0;

    /**
     * Nanoseconds component of a composed time.
     */
    private static final double NANOSECONDS_PART = 460.0;

    /**
     * Nanoseconds component, including decimals, of a composed time.
     */
    private static final double NANOSECONDS_PART_WITH_DECIMALS = 460.466;

    /**
     * Checks that the empty constructor uses the default locale and the metric unit system.
     */
    @Test
    void constructor_whenEmpty_usesDefaultLocale() {
        final var formatter = new TimeFormatter();

        assertEquals(Locale.getDefault(), formatter.getLocale());
        assertEquals(NumberFormat.getInstance().getMaximumFractionDigits(), formatter.getMaximumFractionDigits());
        assertEquals(NumberFormat.getInstance().getMaximumIntegerDigits(), formatter.getMaximumIntegerDigits());
        assertEquals(NumberFormat.getInstance().getMinimumFractionDigits(), formatter.getMinimumFractionDigits());
        assertEquals(NumberFormat.getInstance().getMinimumIntegerDigits(), formatter.getMinimumIntegerDigits());
        assertEquals(NumberFormat.getInstance().getRoundingMode(), formatter.getRoundingMode());
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem());
        assertEquals(NumberFormat.getInstance().isGroupingUsed(), formatter.isGroupingUsed());
        assertEquals(NumberFormat.getInstance().isParseIntegerOnly(), formatter.isParseIntegerOnly());
        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that the constructor with locale uses that locale and the metric unit system.
     */
    @Test
    void constructor_whenLocale_usesLocale() {
        final var locale = new Locale("es", "ES");
        final var formatter = new TimeFormatter(locale);

        assertEquals(locale, formatter.getLocale());
        assertEquals(NumberFormat.getInstance(locale).getMaximumFractionDigits(), formatter.getMaximumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMaximumIntegerDigits(), formatter.getMaximumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumFractionDigits(), formatter.getMinimumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumIntegerDigits(), formatter.getMinimumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getRoundingMode(), formatter.getRoundingMode());
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem());
        assertEquals(NumberFormat.getInstance(locale).isGroupingUsed(), formatter.isGroupingUsed());
        assertEquals(NumberFormat.getInstance(locale).isParseIntegerOnly(), formatter.isParseIntegerOnly());
        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null locale is rejected.
     */
    @Test
    void constructor_whenNullLocale_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new TimeFormatter((Locale) null));
    }

    /**
     * Checks that the copy constructor copies the configuration of the source formatter.
     */
    @Test
    void constructor_whenFormatter_copiesFormatter() {
        final var locale = new Locale("es", "ES");
        final var formatter = new TimeFormatter(locale);
        final var formatter2 = new TimeFormatter(formatter);

        assertEquals(locale, formatter2.getLocale());
        assertEquals(NumberFormat.getInstance(locale).getMaximumFractionDigits(),
                formatter2.getMaximumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMaximumIntegerDigits(), formatter2.getMaximumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumFractionDigits(),
                formatter2.getMinimumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumIntegerDigits(), formatter2.getMinimumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getRoundingMode(), formatter2.getRoundingMode());
        assertEquals(UnitSystem.METRIC, formatter2.getUnitSystem());
        assertEquals(NumberFormat.getInstance(locale).isGroupingUsed(), formatter2.isGroupingUsed());
        assertEquals(NumberFormat.getInstance(locale).isParseIntegerOnly(), formatter2.isParseIntegerOnly());
        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter2.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null source formatter is rejected by the copy constructor.
     */
    @Test
    void constructor_whenNullFormatter_throwsNullPointerException() {
        //noinspection DataFlowIssue
        assertThrows(NullPointerException.class, () -> new TimeFormatter((TimeFormatter) null));
    }

    /**
     * Checks that two new formatters are different but equal instances.
     */
    @Test
    void clone_whenNewFormatter_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new TimeFormatter();
        final var formatter2 = new TimeFormatter();

        assertNotSame(formatter1, formatter2);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that a clone made after initializing the internal number format is an equal but different instance.
     */
    @Test
    void clone_whenNumberFormatInitialized_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new TimeFormatter();

        assertNotNull(formatter1.format(SAMPLE_VALUE, TimeUnit.SECOND, new StringBuffer(), new FieldPosition(0)));
        final var formatter3 = (TimeFormatter) formatter1.clone();

        assertNotSame(formatter1, formatter3);
        assertEquals(formatter1, formatter3);
    }

    /**
     * Checks that a formatter equals itself and formatters with the same locale.
     */
    @Test
    void equals_whenSameLocale_returnsTrue() {
        final var formatter1 = new TimeFormatter(Locale.ENGLISH);
        final var formatter2 = new TimeFormatter(Locale.ENGLISH);

        //noinspection EqualsWithItself
        assertEquals(formatter1, formatter1);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that formatters with different locales are not equal.
     */
    @Test
    void equals_whenDifferentLocale_returnsFalse() {
        final var formatter1 = new TimeFormatter(Locale.ENGLISH);
        final var formatter3 = new TimeFormatter(Locale.FRENCH);

        assertNotEquals(formatter1, formatter3);
    }

    /**
     * Checks that a formatter is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var formatter1 = new TimeFormatter(Locale.ENGLISH);

        assertNotEquals(formatter1, new Object());
        assertNotEquals(null, formatter1);
    }

    /**
     * Checks that formatters with the same locale have the same hash code.
     */
    @Test
    void hashCode_whenSameLocale_returnsSameHashCode() {
        final var formatter1 = new TimeFormatter(Locale.ENGLISH);
        final var formatter2 = new TimeFormatter(Locale.ENGLISH);

        assertEquals(formatter1.hashCode(), formatter1.hashCode());
        assertEquals(formatter1.hashCode(), formatter2.hashCode());
    }

    /**
     * Checks that formatters with different locales have different hash codes.
     */
    @Test
    void hashCode_whenDifferentLocale_returnsDifferentHashCode() {
        final var formatter1 = new TimeFormatter(Locale.ENGLISH);
        final var formatter3 = new TimeFormatter(Locale.FRENCH);

        assertNotEquals(formatter1.hashCode(), formatter3.hashCode());
    }

    /**
     * Checks that a BigDecimal value is formatted with every unit symbol.
     */
    @Test
    void format_whenBigDecimalAndUnit_returnsValueAndSymbol() {
        final var value = VALUE;
        final var l = new Locale("es", "ES");

        final var formatter = new TimeFormatter(l);
        assertEquals("3 ns", formatter.format(new BigDecimal(value), TimeUnit.NANOSECOND));
        assertEquals("3 µs", formatter.format(new BigDecimal(value), TimeUnit.MICROSECOND));
        assertEquals("3 ms", formatter.format(new BigDecimal(value), TimeUnit.MILLISECOND));
        assertEquals("3 s", formatter.format(new BigDecimal(value), TimeUnit.SECOND));
        assertEquals("3 min", formatter.format(new BigDecimal(value), TimeUnit.MINUTE));
        assertEquals("3 h", formatter.format(new BigDecimal(value), TimeUnit.HOUR));
        assertEquals("3 d", formatter.format(new BigDecimal(value), TimeUnit.DAY));
        assertEquals("3 wk", formatter.format(new BigDecimal(value), TimeUnit.WEEK));
        assertEquals("3 mon", formatter.format(new BigDecimal(value), TimeUnit.MONTH));
        assertEquals("3 yr", formatter.format(new BigDecimal(value), TimeUnit.YEAR));
        assertEquals("1st c.", formatter.format(new BigDecimal("1.0"), TimeUnit.CENTURY));
        assertEquals("2nd c.", formatter.format(new BigDecimal("2.0"), TimeUnit.CENTURY));
        assertEquals("3rd c.", formatter.format(new BigDecimal("3.0"), TimeUnit.CENTURY));
        assertEquals("4th c.", formatter.format(new BigDecimal("4.0"), TimeUnit.CENTURY));
    }

    /**
     * Checks that a BigDecimal value is formatted into a buffer with every unit symbol.
     */
    @Test
    void format_whenBigDecimalUnitAndBuffer_appendsValueAndSymbol() {
        final var value = VALUE;
        final var l = new Locale("es", "ES");

        final var formatter = new TimeFormatter(l);
        assertEquals("3 ns", formatter.format(new BigDecimal(value), TimeUnit.NANOSECOND, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 µs", formatter.format(new BigDecimal(value), TimeUnit.MICROSECOND, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 ms", formatter.format(new BigDecimal(value), TimeUnit.MILLISECOND, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 s", formatter.format(new BigDecimal(value), TimeUnit.SECOND, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 min", formatter.format(new BigDecimal(value), TimeUnit.MINUTE, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 h", formatter.format(new BigDecimal(value), TimeUnit.HOUR, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 d", formatter.format(new BigDecimal(value), TimeUnit.DAY, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 wk", formatter.format(new BigDecimal(value), TimeUnit.WEEK, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 mon", formatter.format(new BigDecimal(value), TimeUnit.MONTH, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 yr", formatter.format(new BigDecimal(value), TimeUnit.YEAR, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("1st c.", formatter.format(new BigDecimal("1.0"), TimeUnit.CENTURY, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("2nd c.", formatter.format(new BigDecimal("2.0"), TimeUnit.CENTURY, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3rd c.", formatter.format(new BigDecimal("3.0"), TimeUnit.CENTURY, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("4th c.", formatter.format(new BigDecimal("4.0"), TimeUnit.CENTURY, new StringBuffer(),
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a primitive value is formatted with every unit symbol.
     */
    @Test
    void format_whenDoubleAndUnit_returnsValueAndSymbol() {
        final var value = VALUE;
        final var l = new Locale("es", "ES");

        final var formatter = new TimeFormatter(l);
        assertEquals("3 ns", formatter.format(value, TimeUnit.NANOSECOND));
        assertEquals("3 µs", formatter.format(value, TimeUnit.MICROSECOND));
        assertEquals("3 ms", formatter.format(value, TimeUnit.MILLISECOND));
        assertEquals("3 s", formatter.format(value, TimeUnit.SECOND));
        assertEquals("3 min", formatter.format(value, TimeUnit.MINUTE));
        assertEquals("3 h", formatter.format(value, TimeUnit.HOUR));
        assertEquals("3 d", formatter.format(value, TimeUnit.DAY));
        assertEquals("3 wk", formatter.format(value, TimeUnit.WEEK));
        assertEquals("3 mon", formatter.format(value, TimeUnit.MONTH));
        assertEquals("3 yr", formatter.format(value, TimeUnit.YEAR));
        assertEquals("1st c.", formatter.format(1.0, TimeUnit.CENTURY));
        assertEquals("2nd c.", formatter.format(2.0, TimeUnit.CENTURY));
        assertEquals("3rd c.", formatter.format(VALUE, TimeUnit.CENTURY));
        assertEquals("4th c.", formatter.format(FOURTH, TimeUnit.CENTURY));
    }

    /**
     * Checks that a primitive value is formatted into a buffer with every unit symbol.
     */
    @Test
    void format_whenDoubleUnitAndBuffer_appendsValueAndSymbol() {
        final var value = VALUE;
        final var l = new Locale("es", "ES");

        final var formatter = new TimeFormatter(l);
        assertEquals("3 ns", formatter.format(value, TimeUnit.NANOSECOND, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 µs", formatter.format(value, TimeUnit.MICROSECOND, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 ms", formatter.format(value, TimeUnit.MILLISECOND, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 s", formatter.format(value, TimeUnit.SECOND, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 min", formatter.format(value, TimeUnit.MINUTE, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 h", formatter.format(value, TimeUnit.HOUR, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 d", formatter.format(value, TimeUnit.DAY, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 wk", formatter.format(value, TimeUnit.WEEK, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 mon", formatter.format(value, TimeUnit.MONTH, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 yr", formatter.format(value, TimeUnit.YEAR, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("1st c.", formatter.format(1.0, TimeUnit.CENTURY, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("2nd c.", formatter.format(2.0, TimeUnit.CENTURY, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3rd c.", formatter.format(VALUE, TimeUnit.CENTURY, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("4th c.", formatter.format(FOURTH, TimeUnit.CENTURY, new StringBuffer(),
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a time is formatted with every unit symbol.
     */
    @Test
    void format_whenTime_returnsValueAndSymbol() {
        final var value = VALUE;
        final var l = new Locale("es", "ES");

        final var formatter = new TimeFormatter(l);
        assertEquals("3 ns", formatter.format(new Time(value, TimeUnit.NANOSECOND)));
        assertEquals("3 µs", formatter.format(new Time(value, TimeUnit.MICROSECOND)));
        assertEquals("3 ms", formatter.format(new Time(value, TimeUnit.MILLISECOND)));
        assertEquals("3 s", formatter.format(new Time(value, TimeUnit.SECOND)));
        assertEquals("3 min", formatter.format(new Time(value, TimeUnit.MINUTE)));
        assertEquals("3 h", formatter.format(new Time(value, TimeUnit.HOUR)));
        assertEquals("3 d", formatter.format(new Time(value, TimeUnit.DAY)));
        assertEquals("3 wk", formatter.format(new Time(value, TimeUnit.WEEK)));
        assertEquals("3 mon", formatter.format(new Time(value, TimeUnit.MONTH)));
        assertEquals("3 yr", formatter.format(new Time(value, TimeUnit.YEAR)));
        assertEquals("1st c.", formatter.format(new Time(1.0, TimeUnit.CENTURY)));
        assertEquals("2nd c.", formatter.format(new Time(2.0, TimeUnit.CENTURY)));
        assertEquals("3rd c.", formatter.format(new Time(VALUE, TimeUnit.CENTURY)));
        assertEquals("4th c.", formatter.format(new Time(FOURTH, TimeUnit.CENTURY)));
    }

    /**
     * Checks that a time is formatted into a buffer with every unit symbol.
     */
    @Test
    void format_whenTimeAndBuffer_appendsValueAndSymbol() {
        final var value = VALUE;
        final var l = new Locale("es", "ES");

        final var formatter = new TimeFormatter(l);
        assertEquals("3 ns", formatter.format(new Time(value, TimeUnit.NANOSECOND), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 µs", formatter.format(new Time(value, TimeUnit.MICROSECOND), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 ms", formatter.format(new Time(value, TimeUnit.MILLISECOND), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 s", formatter.format(new Time(value, TimeUnit.SECOND), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 min", formatter.format(new Time(value, TimeUnit.MINUTE), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 h", formatter.format(new Time(value, TimeUnit.HOUR), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 d", formatter.format(new Time(value, TimeUnit.DAY), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 wk", formatter.format(new Time(value, TimeUnit.WEEK), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 mon", formatter.format(new Time(value, TimeUnit.MONTH), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3 yr", formatter.format(new Time(value, TimeUnit.YEAR), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("1st c.", formatter.format(new Time(1.0, TimeUnit.CENTURY), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("2nd c.", formatter.format(new Time(2.0, TimeUnit.CENTURY), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("3rd c.", formatter.format(new Time(VALUE, TimeUnit.CENTURY), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("4th c.", formatter.format(new Time(FOURTH, TimeUnit.CENTURY), new StringBuffer(),
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a BigDecimal value is formatted and converted for the formatter locale.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndMetricLocale_returnsConvertedValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new TimeFormatter(l);
        formatter.setMaximumFractionDigits(2);
        assertEquals("5,5 ns", formatter.formatAndConvert(new BigDecimal("5.50"), TimeUnit.NANOSECOND));
        assertEquals("5,5 µs", formatter.formatAndConvert(new BigDecimal("5.50"), TimeUnit.MICROSECOND));
        assertEquals("5,5 ms", formatter.formatAndConvert(new BigDecimal("5.50"), TimeUnit.MILLISECOND));
        assertEquals("5,5 s", formatter.formatAndConvert(new BigDecimal("5.50"), TimeUnit.SECOND));
        assertEquals("5,5 min", formatter.formatAndConvert(new BigDecimal("5.50"), TimeUnit.MINUTE));
        assertEquals("5,5 h", formatter.formatAndConvert(new BigDecimal("5.50"), TimeUnit.HOUR));
        assertEquals("5,5 d", formatter.formatAndConvert(new BigDecimal("5.50"), TimeUnit.DAY));
        assertEquals("3,5 wk", formatter.formatAndConvert(new BigDecimal("3.50"), TimeUnit.WEEK));
        assertEquals("5,5 mon", formatter.formatAndConvert(new BigDecimal("5.50"), TimeUnit.MONTH));
        assertEquals("5,5 yr", formatter.formatAndConvert(new BigDecimal("5.50"), TimeUnit.YEAR));
        assertEquals("5th c.", formatter.formatAndConvert(new BigDecimal("5.0"), TimeUnit.CENTURY));
    }

    /**
     * Checks that a primitive value is formatted and converted for the formatter locale.
     */
    @Test
    void formatAndConvert_whenDoubleAndMetricLocale_returnsConvertedValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new TimeFormatter(l);
        formatter.setMaximumFractionDigits(2);
        assertEquals("5,5 ns", formatter.formatAndConvert(DECIMAL_VALUE, TimeUnit.NANOSECOND));
        assertEquals("5,5 µs", formatter.formatAndConvert(DECIMAL_VALUE, TimeUnit.MICROSECOND));
        assertEquals("5,5 ms", formatter.formatAndConvert(DECIMAL_VALUE, TimeUnit.MILLISECOND));
        assertEquals("5,5 s", formatter.formatAndConvert(DECIMAL_VALUE, TimeUnit.SECOND));
        assertEquals("5,5 min", formatter.formatAndConvert(DECIMAL_VALUE, TimeUnit.MINUTE));
        assertEquals("5,5 h", formatter.formatAndConvert(DECIMAL_VALUE, TimeUnit.HOUR));
        assertEquals("5,5 d", formatter.formatAndConvert(DECIMAL_VALUE, TimeUnit.DAY));
        assertEquals("3,5 wk", formatter.formatAndConvert(DECIMAL_WEEKS, TimeUnit.WEEK));
        assertEquals("5,5 mon", formatter.formatAndConvert(DECIMAL_VALUE, TimeUnit.MONTH));
        assertEquals("5,5 yr", formatter.formatAndConvert(DECIMAL_VALUE, TimeUnit.YEAR));
        assertEquals("5th c.", formatter.formatAndConvert(WHOLE_VALUE, TimeUnit.CENTURY));
    }

    /**
     * Checks that a time is formatted and converted for the formatter locale.
     */
    @Test
    void formatAndConvert_whenTimeAndMetricLocale_returnsConvertedValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new TimeFormatter(l);
        formatter.setMaximumFractionDigits(2);
        assertEquals("5,5 ns", formatter.formatAndConvert(new Time(DECIMAL_VALUE, TimeUnit.NANOSECOND)));
        assertEquals("5,5 µs", formatter.formatAndConvert(new Time(DECIMAL_VALUE, TimeUnit.MICROSECOND)));
        assertEquals("5,5 ms", formatter.formatAndConvert(new Time(DECIMAL_VALUE, TimeUnit.MILLISECOND)));
        assertEquals("5,5 s", formatter.formatAndConvert(new Time(DECIMAL_VALUE, TimeUnit.SECOND)));
        assertEquals("5,5 min", formatter.formatAndConvert(new Time(DECIMAL_VALUE, TimeUnit.MINUTE)));
        assertEquals("5,5 h", formatter.formatAndConvert(new Time(DECIMAL_VALUE, TimeUnit.HOUR)));
        assertEquals("5,5 d", formatter.formatAndConvert(new Time(DECIMAL_VALUE, TimeUnit.DAY)));
        assertEquals("3,5 wk", formatter.formatAndConvert(new Time(DECIMAL_WEEKS, TimeUnit.WEEK)));
        assertEquals("5,5 mon", formatter.formatAndConvert(new Time(DECIMAL_VALUE, TimeUnit.MONTH)));
        assertEquals("5,5 yr", formatter.formatAndConvert(new Time(DECIMAL_VALUE, TimeUnit.YEAR)));
        assertEquals("5th c.", formatter.formatAndConvert(new Time(WHOLE_VALUE, TimeUnit.CENTURY)));
    }

    /**
     * Checks that a BigDecimal value is formatted and converted when the unit system is null.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndNullUnitSystem_returnsConvertedValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new TimeFormatter(l);
        formatter.setMaximumFractionDigits(2);
        assertEquals("5,5 ns", formatter.formatAndConvert(new BigDecimal("5.50"), TimeUnit.NANOSECOND,
                null));
        assertEquals("5,5 µs", formatter.formatAndConvert(new BigDecimal("5.50"), TimeUnit.MICROSECOND,
                null));
        assertEquals("5,5 ms", formatter.formatAndConvert(new BigDecimal("5.50"), TimeUnit.MILLISECOND,
                null));
        assertEquals("5,5 s", formatter.formatAndConvert(new BigDecimal("5.50"), TimeUnit.SECOND,
                null));
        assertEquals("5,5 min", formatter.formatAndConvert(new BigDecimal("5.50"), TimeUnit.MINUTE,
                null));
        assertEquals("5,5 h", formatter.formatAndConvert(new BigDecimal("5.50"), TimeUnit.HOUR,
                null));
        assertEquals("5,5 d", formatter.formatAndConvert(new BigDecimal("5.50"), TimeUnit.DAY,
                null));
        assertEquals("3,5 wk", formatter.formatAndConvert(new BigDecimal("3.50"), TimeUnit.WEEK,
                null));
        assertEquals("5,5 mon", formatter.formatAndConvert(new BigDecimal("5.50"), TimeUnit.MONTH,
                null));
        assertEquals("5,5 yr", formatter.formatAndConvert(new BigDecimal("5.50"), TimeUnit.YEAR,
                null));
        assertEquals("5th c.", formatter.formatAndConvert(new BigDecimal("5.0"), TimeUnit.CENTURY,
                null));
    }

    /**
     * Checks that a primitive value is formatted and converted when the unit system is null.
     */
    @Test
    void formatAndConvert_whenDoubleAndNullUnitSystem_returnsConvertedValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new TimeFormatter(l);
        formatter.setMaximumFractionDigits(2);
        assertEquals("5,5 ns", formatter.formatAndConvert(DECIMAL_VALUE, TimeUnit.NANOSECOND, null));
        assertEquals("5,5 µs", formatter.formatAndConvert(DECIMAL_VALUE, TimeUnit.MICROSECOND, null));
        assertEquals("5,5 ms", formatter.formatAndConvert(DECIMAL_VALUE, TimeUnit.MILLISECOND, null));
        assertEquals("5,5 s", formatter.formatAndConvert(DECIMAL_VALUE, TimeUnit.SECOND, null));
        assertEquals("5,5 min", formatter.formatAndConvert(DECIMAL_VALUE, TimeUnit.MINUTE, null));
        assertEquals("5,5 h", formatter.formatAndConvert(DECIMAL_VALUE, TimeUnit.HOUR, null));
        assertEquals("5,5 d", formatter.formatAndConvert(DECIMAL_VALUE, TimeUnit.DAY, null));
        assertEquals("3,5 wk", formatter.formatAndConvert(DECIMAL_WEEKS, TimeUnit.WEEK, null));
        assertEquals("5,5 mon", formatter.formatAndConvert(DECIMAL_VALUE, TimeUnit.MONTH, null));
        assertEquals("5,5 yr", formatter.formatAndConvert(DECIMAL_VALUE, TimeUnit.YEAR, null));
        assertEquals("5th c.", formatter.formatAndConvert(WHOLE_VALUE, TimeUnit.CENTURY, null));
    }

    /**
     * Checks that a time is formatted and converted when the unit system is null.
     */
    @Test
    void formatAndConvert_whenTimeAndNullUnitSystem_returnsConvertedValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new TimeFormatter(l);
        formatter.setMaximumFractionDigits(2);
        assertEquals("5,5 ns", formatter.formatAndConvert(new Time(DECIMAL_VALUE, TimeUnit.NANOSECOND),
                null));
        assertEquals("5,5 µs", formatter.formatAndConvert(new Time(DECIMAL_VALUE, TimeUnit.MICROSECOND),
                null));
        assertEquals("5,5 ms", formatter.formatAndConvert(new Time(DECIMAL_VALUE, TimeUnit.MILLISECOND),
                null));
        assertEquals("5,5 s", formatter.formatAndConvert(new Time(DECIMAL_VALUE, TimeUnit.SECOND),
                null));
        assertEquals("5,5 min", formatter.formatAndConvert(new Time(DECIMAL_VALUE, TimeUnit.MINUTE),
                null));
        assertEquals("5,5 h", formatter.formatAndConvert(new Time(DECIMAL_VALUE, TimeUnit.HOUR),
                null));
        assertEquals("5,5 d", formatter.formatAndConvert(new Time(DECIMAL_VALUE, TimeUnit.DAY),
                null));
        assertEquals("3,5 wk", formatter.formatAndConvert(new Time(DECIMAL_WEEKS, TimeUnit.WEEK),
                null));
        assertEquals("5,5 mon", formatter.formatAndConvert(new Time(DECIMAL_VALUE, TimeUnit.MONTH),
                null));
        assertEquals("5,5 yr", formatter.formatAndConvert(new Time(DECIMAL_VALUE, TimeUnit.YEAR),
                null));
        assertEquals("5th c.", formatter.formatAndConvert(new Time(WHOLE_VALUE, TimeUnit.CENTURY),
                null));
    }

    /**
     * Checks that the available locales are those of the number format.
     */
    @Test
    void getAvailableLocales_whenCalled_returnsNumberFormatLocales() {
        final var locales = TimeFormatter.getAvailableLocales();
        assertArrayEquals(NumberFormat.getAvailableLocales(), locales);
    }

    /**
     * Checks that the default maximum fraction digits are those of the number format.
     */
    @Test
    void getMaximumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new TimeFormatter();

        assertEquals(NumberFormat.getInstance().getMaximumFractionDigits(), formatter.getMaximumFractionDigits());
    }

    /**
     * Checks that the maximum fraction digits can be set.
     */
    @Test
    void setMaximumFractionDigits_whenValue_updatesValue() {
        final var formatter = new TimeFormatter();

        formatter.setMaximumFractionDigits(2);

        assertEquals(2, formatter.getMaximumFractionDigits());
    }

    /**
     * Checks that the default maximum integer digits are those of the number format.
     */
    @Test
    void getMaximumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new TimeFormatter();

        assertEquals(formatter.getMaximumIntegerDigits(), NumberFormat.getInstance().getMaximumIntegerDigits());
    }

    /**
     * Checks that the maximum integer digits can be set.
     */
    @Test
    void setMaximumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new TimeFormatter();

        formatter.setMaximumIntegerDigits(2);

        assertEquals(2, formatter.getMaximumIntegerDigits());
    }

    /**
     * Checks that the default minimum fraction digits are those of the number format.
     */
    @Test
    void getMinimumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new TimeFormatter();

        assertEquals(formatter.getMinimumFractionDigits(), NumberFormat.getInstance().getMinimumFractionDigits());
    }

    /**
     * Checks that the minimum fraction digits can be set.
     */
    @Test
    void setMinimumFractionDigits_whenValue_updatesValue() {
        final var formatter = new TimeFormatter();

        formatter.setMinimumFractionDigits(2);

        assertEquals(2, formatter.getMinimumFractionDigits());
    }

    /**
     * Checks that the default minimum integer digits are those of the number format.
     */
    @Test
    void getMinimumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new TimeFormatter();

        assertEquals(formatter.getMinimumIntegerDigits(), NumberFormat.getInstance().getMinimumIntegerDigits());
    }

    /**
     * Checks that the minimum integer digits can be set.
     */
    @Test
    void setMinimumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new TimeFormatter();

        formatter.setMinimumIntegerDigits(2);

        assertEquals(2, formatter.getMinimumIntegerDigits());
    }

    /**
     * Checks that the default rounding mode is that of the number format.
     */
    @Test
    void getRoundingMode_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new TimeFormatter();

        assertEquals(formatter.getRoundingMode(), NumberFormat.getInstance().getRoundingMode());
    }

    /**
     * Checks that the rounding mode can be set.
     */
    @Test
    void setRoundingMode_whenValue_updatesValue() {
        final var formatter = new TimeFormatter();

        formatter.setRoundingMode(RoundingMode.UNNECESSARY);

        assertEquals(RoundingMode.UNNECESSARY, formatter.getRoundingMode());
    }

    /**
     * Checks that grouping use by default is that of the number format.
     */
    @Test
    void isGroupingUsed_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new TimeFormatter();

        assertEquals(formatter.isGroupingUsed(), NumberFormat.getInstance().isGroupingUsed());
    }

    /**
     * Checks that grouping use can be toggled.
     */
    @Test
    void setGroupingUsed_whenValue_updatesValue() {
        final var formatter = new TimeFormatter();

        formatter.setGroupingUsed(!formatter.isGroupingUsed());

        assertEquals(!NumberFormat.getInstance().isGroupingUsed(), formatter.isGroupingUsed());
    }

    /**
     * Checks that integer-only parsing by default is that of the number format.
     */
    @Test
    void isParseIntegerOnly_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new TimeFormatter();

        assertEquals(formatter.isParseIntegerOnly(), NumberFormat.getInstance().isParseIntegerOnly());
    }

    /**
     * Checks that integer-only parsing can be toggled.
     */
    @Test
    void setParseIntegerOnly_whenValue_updatesValue() {
        final var formatter = new TimeFormatter();

        formatter.setParseIntegerOnly(!formatter.isParseIntegerOnly());

        assertEquals(!NumberFormat.getInstance().isParseIntegerOnly(), formatter.isParseIntegerOnly());
    }

    /**
     * Checks that the default value and unit format pattern is returned.
     */
    @Test
    void getValueAndUnitFormatPattern_whenDefault_returnsDefaultPattern() {
        final var formatter = new TimeFormatter();

        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that the value and unit format pattern can be set.
     */
    @Test
    void setValueAndUnitFormatPattern_whenPattern_updatesPattern() {
        final var formatter = new TimeFormatter();

        formatter.setValueAndUnitFormatPattern("{0}{1}");

        assertEquals("{0}{1}", formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null pattern is rejected.
     */
    @Test
    void setValueAndUnitFormatPattern_whenNullPattern_throwsIllegalArgumentException() {
        final var formatter = new TimeFormatter();

        assertThrows(IllegalArgumentException.class, () -> formatter.setValueAndUnitFormatPattern(null));
    }

    /**
     * Checks that the unit system is metric regardless of the locale.
     */
    @Test
    void getUnitSystem_whenAnyLocale_returnsMetric() {
        final var formatter1 = new TimeFormatter(new Locale("es", "ES"));
        final var formatter2 = new TimeFormatter(new Locale("en", "US"));

        assertEquals(UnitSystem.METRIC, formatter1.getUnitSystem());
        assertEquals(UnitSystem.METRIC, formatter2.getUnitSystem());
    }

    /**
     * Checks that every known unit symbol is valid.
     */
    @Test
    void isValidUnit_whenKnownSymbol_returnsTrue() {
        final var formatter = new TimeFormatter();

        assertTrue(formatter.isValidUnit("ns"));
        assertTrue(formatter.isValidUnit("µs"));
        assertTrue(formatter.isValidUnit("s"));
        assertTrue(formatter.isValidUnit("min"));
        assertTrue(formatter.isValidUnit("h"));
        assertTrue(formatter.isValidUnit("d"));
        assertTrue(formatter.isValidUnit("wk"));
        assertTrue(formatter.isValidUnit("mon"));
        assertTrue(formatter.isValidUnit("yr"));
        assertTrue(formatter.isValidUnit("st c."));
        assertTrue(formatter.isValidUnit("nd c."));
        assertTrue(formatter.isValidUnit("rd c."));
        assertTrue(formatter.isValidUnit("th c."));
    }

    /**
     * Checks that texts with a known unit are valid measurements.
     */
    @Test
    void isValidMeasurement_whenKnownUnit_returnsTrue() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isValidMeasurement("5 ns"));
        assertTrue(formatter.isValidMeasurement("5 µs"));
        assertTrue(formatter.isValidMeasurement("5 ms"));
        assertTrue(formatter.isValidMeasurement("5 s"));
        assertTrue(formatter.isValidMeasurement("5 min"));
        assertTrue(formatter.isValidMeasurement("5 h"));
        assertTrue(formatter.isValidMeasurement("5 d"));
        assertTrue(formatter.isValidMeasurement("5 wk"));
        assertTrue(formatter.isValidMeasurement("5 mon"));
        assertTrue(formatter.isValidMeasurement("5 yr"));
        assertTrue(formatter.isValidMeasurement("1st c."));
        assertTrue(formatter.isValidMeasurement("2nd c."));
        assertTrue(formatter.isValidMeasurement("3rd c."));
        assertTrue(formatter.isValidMeasurement("5th c."));
    }

    /**
     * Checks that a text with an unknown unit is not a valid measurement.
     */
    @Test
    void isValidMeasurement_whenUnknownUnit_returnsFalse() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isValidMeasurement("m"));
    }

    /**
     * Checks that only international system units are detected as metric.
     */
    @Test
    void isMetricUnit_whenText_detectsMetricUnits() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isMetricUnit("5 ns"));
        assertTrue(formatter.isMetricUnit("5 µs"));
        assertTrue(formatter.isMetricUnit("5 ms"));
        assertTrue(formatter.isMetricUnit("5 s"));
        assertFalse(formatter.isMetricUnit("5 min"));
        assertFalse(formatter.isMetricUnit("5 h"));
        assertFalse(formatter.isMetricUnit("5 d"));
        assertFalse(formatter.isMetricUnit("5 wk"));
        assertFalse(formatter.isMetricUnit("5 mon"));
        assertFalse(formatter.isMetricUnit("5 yr"));
        assertFalse(formatter.isMetricUnit("5th c."));
    }

    /**
     * Checks that texts with international system units map to the metric system.
     */
    @Test
    void getUnitSystem_whenMetricUnitText_returnsMetric() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5 ns"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5 µs"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5 ms"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5 s"));
    }

    /**
     * Checks that texts with units outside the international system have no unit system.
     */
    @Test
    void getUnitSystem_whenNonInternationalSystemUnitText_returnsNull() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertNull(formatter.getUnitSystem("5 min"));
        assertNull(formatter.getUnitSystem("5 h"));
        assertNull(formatter.getUnitSystem("5 d"));
        assertNull(formatter.getUnitSystem("5 wk"));
        assertNull(formatter.getUnitSystem("5 mon"));
        assertNull(formatter.getUnitSystem("5 yr"));
        assertNull(formatter.getUnitSystem("5th c."));
    }

    /**
     * Checks that texts with every unit are parsed into a time.
     */
    @Test
    void parse_whenKnownUnitText_returnsTime() throws ParseException, UnknownUnitException {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertEquals(WHOLE_VALUE, formatter.parse("5 ns").getValue().doubleValue(), 0.0);
        assertEquals(TimeUnit.NANOSECOND, formatter.parse("5 ns").getUnit());
        assertEquals(WHOLE_VALUE, formatter.parse("5 µs").getValue().doubleValue(), 0.0);
        assertEquals(TimeUnit.MICROSECOND, formatter.parse("5 µs").getUnit());
        assertEquals(WHOLE_VALUE, formatter.parse("5 ms").getValue().doubleValue(), 0.0);
        assertEquals(TimeUnit.MILLISECOND, formatter.parse("5 ms").getUnit());
        assertEquals(WHOLE_VALUE, formatter.parse("5 s").getValue().doubleValue(), 0.0);
        assertEquals(TimeUnit.SECOND, formatter.parse("5 s").getUnit());
        assertEquals(WHOLE_VALUE, formatter.parse("5 min").getValue().doubleValue(), 0.0);
        assertEquals(TimeUnit.MINUTE, formatter.parse("5 min").getUnit());
        assertEquals(WHOLE_VALUE, formatter.parse("5 h").getValue().doubleValue(), 0.0);
        assertEquals(TimeUnit.HOUR, formatter.parse("5 h").getUnit());
        assertEquals(WHOLE_VALUE, formatter.parse("5 d").getValue().doubleValue(), 0.0);
        assertEquals(TimeUnit.DAY, formatter.parse("5 d").getUnit());
        assertEquals(WHOLE_VALUE, formatter.parse("5 wk").getValue().doubleValue(), 0.0);
        assertEquals(TimeUnit.WEEK, formatter.parse("5 wk").getUnit());
        assertEquals(WHOLE_VALUE, formatter.parse("5 mon").getValue().doubleValue(), 0.0);
        assertEquals(TimeUnit.MONTH, formatter.parse("5 mon").getUnit());
        assertEquals(WHOLE_VALUE, formatter.parse("5 yr").getValue().doubleValue(), 0.0);
        assertEquals(TimeUnit.YEAR, formatter.parse("5 yr").getUnit());
        assertEquals(1.0, formatter.parse("1st c.").getValue().doubleValue(), 0.0);
        assertEquals(TimeUnit.CENTURY, formatter.parse("1st c.").getUnit());
        assertEquals(2.0, formatter.parse("2nd c.").getValue().doubleValue(), 0.0);
        assertEquals(TimeUnit.CENTURY, formatter.parse("2nd c.").getUnit());
        assertEquals(VALUE, formatter.parse("3rd c.").getValue().doubleValue(), 0.0);
        assertEquals(TimeUnit.CENTURY, formatter.parse("3rd c.").getUnit());
        assertEquals(WHOLE_VALUE, formatter.parse("5th c.").getValue().doubleValue(), 0.0);
        assertEquals(TimeUnit.CENTURY, formatter.parse("5th c.").getUnit());
    }

    /**
     * Checks that a text with an unknown unit is rejected.
     */
    @Test
    void parse_whenUnknownUnit_throwsUnknownUnitException() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertThrows(UnknownUnitException.class, () -> formatter.parse("5,5 m"));
    }

    /**
     * Checks that a text without a value is rejected.
     */
    @Test
    void parse_whenNoValue_throwsParseException() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertThrows(ParseException.class, () -> formatter.parse("m"));
    }

    /**
     * Checks that the unit is found in texts with known units.
     */
    @Test
    void findUnit_whenKnownUnitText_returnsUnit() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertEquals(TimeUnit.NANOSECOND, formatter.findUnit("5 ns"));
        assertEquals(TimeUnit.MICROSECOND, formatter.findUnit("5 µs"));
        assertEquals(TimeUnit.MILLISECOND, formatter.findUnit("5 ms"));
        assertEquals(TimeUnit.SECOND, formatter.findUnit("5 s"));
        assertEquals(TimeUnit.MINUTE, formatter.findUnit("5 min"));
        assertEquals(TimeUnit.HOUR, formatter.findUnit("5 h"));
        assertEquals(TimeUnit.DAY, formatter.findUnit("5 d"));
        assertEquals(TimeUnit.WEEK, formatter.findUnit("5 wk"));
        assertEquals(TimeUnit.MONTH, formatter.findUnit("5 mon"));
        assertEquals(TimeUnit.YEAR, formatter.findUnit("5 yr"));
        assertEquals(TimeUnit.CENTURY, formatter.findUnit("1st c."));
        assertEquals(TimeUnit.CENTURY, formatter.findUnit("2nd c."));
        assertEquals(TimeUnit.CENTURY, formatter.findUnit("5th c."));
    }

    /**
     * Checks that no unit is found in a text with an unknown unit.
     */
    @Test
    void findUnit_whenUnknownUnitText_returnsNull() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertNull(formatter.findUnit("5,5 m"));
    }

    /**
     * Checks that every unit maps to its symbol.
     */
    @Test
    void getUnitSymbol_whenValidUnit_returnsSymbol() {
        final var formatter = new TimeFormatter();

        assertEquals(TimeFormatter.NANOSECOND_SYMBOL, formatter.getUnitSymbol(TimeUnit.NANOSECOND));
        assertEquals(TimeFormatter.MICROSECOND_SYMBOL, formatter.getUnitSymbol(TimeUnit.MICROSECOND));
        assertEquals(TimeFormatter.MILLISECOND_SYMBOL, formatter.getUnitSymbol(TimeUnit.MILLISECOND));
        assertEquals(TimeFormatter.SECOND_SYMBOL, formatter.getUnitSymbol(TimeUnit.SECOND));
        assertEquals(TimeFormatter.MINUTE_SYMBOL, formatter.getUnitSymbol(TimeUnit.MINUTE));
        assertEquals(TimeFormatter.HOUR_SYMBOL, formatter.getUnitSymbol(TimeUnit.HOUR));
        assertEquals(TimeFormatter.DAY_SYMBOL, formatter.getUnitSymbol(TimeUnit.DAY));
        assertEquals(TimeFormatter.WEEK_SYMBOL, formatter.getUnitSymbol(TimeUnit.WEEK));
        assertEquals(TimeFormatter.MONTH_SYMBOL, formatter.getUnitSymbol(TimeUnit.MONTH));
        assertEquals(TimeFormatter.YEAR_SYMBOL, formatter.getUnitSymbol(TimeUnit.YEAR));
        assertEquals(TimeFormatter.CENTURY_SYMBOL, formatter.getUnitSymbol(TimeUnit.CENTURY));
    }

    /**
     * Checks that times are formatted as hours and minutes.
     */
    @Test
    void formatHourMinute_whenTime_returnsHourAndMinutes() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        final var t1 = new Time(QUARTER_PAST_HOURS, TimeUnit.HOUR);
        final var t2 = new Time(HALF_PAST_HOURS, TimeUnit.HOUR);
        final var t3 = new Time(FOURTH, TimeUnit.HOUR);
        final var t4 = new Time(NOON_HOURS, TimeUnit.HOUR);
        final var t5 = new Time(MANY_HOURS, TimeUnit.HOUR);
        final var t6 = new Time(HOURS_WITH_SECONDS, TimeUnit.HOUR);
        final var t7 = new Time(VALUE, TimeUnit.HOUR).addAndReturnNew(new Time(MINUTES_OVER_HOUR, TimeUnit.MINUTE),
                TimeUnit.HOUR);

        assertEquals("03:15", formatter.formatHourMinute(t1));
        assertEquals("03:30", formatter.formatHourMinute(t2));
        assertEquals("04:00", formatter.formatHourMinute(t3));
        assertEquals("12:00", formatter.formatHourMinute(t4));
        assertEquals("123:00", formatter.formatHourMinute(t5));
        assertEquals("03:25,5", formatter.formatHourMinute(t6));
        assertEquals("04:01", formatter.formatHourMinute(t7));
    }

    /**
     * Checks that texts with hours and minutes are parsed into a time.
     */
    @Test
    void parseHourMinute_whenHourAndMinutes_returnsTime() throws ParseException, UnknownUnitException {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        final var t1 = TimeConverter.convertAndReturnNew(formatter.parseHourMinute("03:15"), TimeUnit.HOUR);

        assertEquals(QUARTER_PAST_HOURS, t1.getValue().doubleValue(), ERROR);

        final var t2 = TimeConverter.convertAndReturnNew(formatter.parseHourMinute("03:30"), TimeUnit.HOUR);

        assertEquals(HALF_PAST_HOURS, t2.getValue().doubleValue(), ERROR);

        final var t3 = TimeConverter.convertAndReturnNew(formatter.parseHourMinute("04:00"), TimeUnit.HOUR);

        assertEquals(FOURTH, t3.getValue().doubleValue(), ERROR);

        final var t4 = TimeConverter.convertAndReturnNew(formatter.parseHourMinute("12:00"), TimeUnit.HOUR);

        assertEquals(NOON_HOURS, t4.getValue().doubleValue(), ERROR);

        final var t5 = TimeConverter.convertAndReturnNew(formatter.parseHourMinute("123:00"), TimeUnit.HOUR);

        assertEquals(MANY_HOURS, t5.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that minutes with decimals are rejected.
     */
    @Test
    void parseHourMinute_whenDecimalMinutes_throwsUnknownUnitException() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertThrows(UnknownUnitException.class, () -> TimeConverter.convertAndReturnNew(
                formatter.parseHourMinute("03:25,5"), TimeUnit.HOUR));
    }

    /**
     * Checks that times are formatted as hours, minutes and seconds.
     */
    @Test
    void formatHourMinuteSecond_whenTime_returnsHourMinutesAndSeconds() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        final var t1 = new Time(QUARTER_PAST_HOURS, TimeUnit.HOUR);
        final var t2 = new Time(HALF_PAST_HOURS, TimeUnit.HOUR);
        final var t3 = new Time(FOURTH, TimeUnit.HOUR);
        final var t4 = new Time(NOON_HOURS, TimeUnit.HOUR);
        final var t5 = new Time(MANY_HOURS, TimeUnit.HOUR);
        final var t6 = new Time(HOURS_WITH_SECONDS, TimeUnit.HOUR);
        final var t7 = new Time(VALUE + (MINUTES_FRACTION + (SECONDS_FRACTION / SECONDS_PER_MINUTE))
                / SECONDS_PER_MINUTE, TimeUnit.HOUR);
        final var t8 = new Time(VALUE, TimeUnit.HOUR).
                addAndReturnNew(new Time(MINUTES_OVER_HOUR, TimeUnit.MINUTE), TimeUnit.HOUR).
                addAndReturnNew(new Time(MINUTES_OVER_HOUR, TimeUnit.SECOND), TimeUnit.HOUR);

        assertEquals("03:15:00", formatter.formatHourMinuteSecond(t1));
        assertEquals("03:30:00", formatter.formatHourMinuteSecond(t2));
        assertEquals("04:00:00", formatter.formatHourMinuteSecond(t3));
        assertEquals("12:00:00", formatter.formatHourMinuteSecond(t4));
        assertEquals("123:00:00", formatter.formatHourMinuteSecond(t5));
        assertEquals("03:25:30", formatter.formatHourMinuteSecond(t6));
        assertEquals("03:25:30,5", formatter.formatHourMinuteSecond(t7));
        assertEquals("04:02:01", formatter.formatHourMinuteSecond(t8));
    }

    /**
     * Checks that texts with hours, minutes and seconds are parsed into a time.
     */
    @Test
    void parseHourMinuteSecond_whenHourMinutesAndSeconds_returnsTime() throws ParseException, UnknownUnitException {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        final var t1 = TimeConverter.convertAndReturnNew(formatter.parseHourMinuteSecond("03:15:00"),
                TimeUnit.HOUR);

        assertEquals(QUARTER_PAST_HOURS, t1.getValue().doubleValue(), ERROR);

        final var t2 = TimeConverter.convertAndReturnNew(formatter.parseHourMinuteSecond("03:30:00"),
                TimeUnit.HOUR);

        assertEquals(HALF_PAST_HOURS, t2.getValue().doubleValue(), ERROR);

        final var t3 = TimeConverter.convertAndReturnNew(formatter.parseHourMinuteSecond("04:00:00"),
                TimeUnit.HOUR);

        assertEquals(FOURTH, t3.getValue().doubleValue(), ERROR);

        final var t4 = TimeConverter.convertAndReturnNew(formatter.parseHourMinuteSecond("12:00:00"),
                TimeUnit.HOUR);

        assertEquals(NOON_HOURS, t4.getValue().doubleValue(), ERROR);

        final var t5 = TimeConverter.convertAndReturnNew(formatter.parseHourMinuteSecond("123:00:00"),
                TimeUnit.HOUR);

        assertEquals(MANY_HOURS, t5.getValue().doubleValue(), ERROR);

        final var t6 = TimeConverter.convertAndReturnNew(formatter.parseHourMinuteSecond("03:25:30"),
                TimeUnit.HOUR);

        assertEquals(HOURS_WITH_SECONDS, t6.getValue().doubleValue(), ERROR);

        final var value = new Time(VALUE, TimeUnit.HOUR).
                addAndReturnNew(new Time(MINUTES_OVER_HOUR, TimeUnit.MINUTE), TimeUnit.HOUR).
                addAndReturnNew(new Time(MINUTES_OVER_HOUR, TimeUnit.SECOND), TimeUnit.HOUR).
                getValue().doubleValue();

        final var t7 = TimeConverter.convertAndReturnNew(formatter.parseHourMinuteSecond("04:02:01"),
                TimeUnit.HOUR);

        assertEquals(t7.getValue().doubleValue(), value, ERROR);
    }

    /**
     * Checks that seconds with decimals are rejected.
     */
    @Test
    void parseHourMinuteSecond_whenDecimalSeconds_throwsUnknownUnitException() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertThrows(UnknownUnitException.class, () -> formatter.parseHourMinuteSecond("03:25:30,5"));
    }

    /**
     * Checks that a time is formatted with all units.
     */
    @Test
    void formatMultiple_whenFlagAll_returnsAllUnits() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertEquals("1st c.",
                formatter.formatMultiple(new Time(1.0, TimeUnit.CENTURY), TimeFormatter.FORMAT_ALL));
        assertEquals("2nd c.",
                formatter.formatMultiple(new Time(2.0, TimeUnit.CENTURY), TimeFormatter.FORMAT_ALL));
        assertEquals("3rd c.",
                formatter.formatMultiple(new Time(VALUE, TimeUnit.CENTURY), TimeFormatter.FORMAT_ALL));
        assertEquals("4th c.",
                formatter.formatMultiple(new Time(FOURTH, TimeUnit.CENTURY), TimeFormatter.FORMAT_ALL));
        assertEquals("1 yr",
                formatter.formatMultiple(new Time(1.0, TimeUnit.YEAR), TimeFormatter.FORMAT_ALL));
        assertEquals("1 mon",
                formatter.formatMultiple(new Time(1.0, TimeUnit.MONTH), TimeFormatter.FORMAT_ALL));
        assertEquals("1 wk",
                formatter.formatMultiple(new Time(1.0, TimeUnit.WEEK), TimeFormatter.FORMAT_ALL));
        assertEquals("1 d",
                formatter.formatMultiple(new Time(1.0, TimeUnit.DAY), TimeFormatter.FORMAT_ALL));
        assertEquals("1 h",
                formatter.formatMultiple(new Time(1.0, TimeUnit.HOUR), TimeFormatter.FORMAT_ALL));
        assertEquals("1 min",
                formatter.formatMultiple(new Time(1.0, TimeUnit.MINUTE), TimeFormatter.FORMAT_ALL));
        assertEquals("1 s",
                formatter.formatMultiple(new Time(1.0, TimeUnit.SECOND), TimeFormatter.FORMAT_ALL));
        assertEquals("1 ms",
                formatter.formatMultiple(new Time(1.0, TimeUnit.MILLISECOND), TimeFormatter.FORMAT_ALL));
        assertEquals("1 µs",
                formatter.formatMultiple(new Time(1.0, TimeUnit.MICROSECOND), TimeFormatter.FORMAT_ALL));
        assertEquals("1 ns",
                formatter.formatMultiple(new Time(1.0, TimeUnit.NANOSECOND), TimeFormatter.FORMAT_ALL));
    }

    /**
     * Checks that a time is formatted using only the unit selected by each single unit flag.
     */
    @Test
    void formatMultiple_whenSingleUnitFlag_returnsOnlyThatUnit() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertEquals("1,5nd c.",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.CENTURY), TimeFormatter.FORMAT_CENTURIES));
        assertEquals("150 yr",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.CENTURY), TimeFormatter.FORMAT_YEARS));
        assertEquals("18,25 mon",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.YEAR), TimeFormatter.FORMAT_MONTHS));
        assertEquals("6,429 wk",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.MONTH), TimeFormatter.FORMAT_WEEKS));
        assertEquals("10,5 d",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.WEEK), TimeFormatter.FORMAT_DAYS));
        assertEquals("36 h",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.DAY), TimeFormatter.FORMAT_HOURS));
        assertEquals("90 min",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.HOUR), TimeFormatter.FORMAT_MINUTES));
        assertEquals("90 s",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.MINUTE), TimeFormatter.FORMAT_SECONDS));
        assertEquals("1.500 ms",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.SECOND), TimeFormatter.FORMAT_MILLISECONDS));
        assertEquals("1.500 µs",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.MILLISECOND),
                        TimeFormatter.FORMAT_MICROSECONDS));
        assertEquals("1.500 ns",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.MICROSECOND),
                        TimeFormatter.FORMAT_NANOSECONDS));
    }

    /**
     * Checks that a time is formatted with the time flags.
     */
    @Test
    void formatMultiple_whenTimeFlags_returnsTimeUnits() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        final var t = new Time(VALUE, TimeUnit.DAY).
                addAndReturnNew(new Time(HOURS_PART, TimeUnit.HOUR), TimeUnit.DAY).
                addAndReturnNew(new Time(MINUTES_PART, TimeUnit.MINUTE), TimeUnit.DAY).
                addAndReturnNew(new Time(SECONDS_PART, TimeUnit.SECOND), TimeUnit.DAY).
                addAndReturnNew(new Time(MILLISECONDS_PART, TimeUnit.MILLISECOND), TimeUnit.DAY).
                addAndReturnNew(new Time(MICROSECONDS_PART, TimeUnit.MICROSECOND), TimeUnit.DAY).
                addAndReturnNew(new Time(NANOSECONDS_PART_WITH_DECIMALS, TimeUnit.NANOSECOND), TimeUnit.DAY);

        assertEquals("79 h 48 min 22 s 138 ms 385 µs 460,466 ns",
                formatter.formatMultiple(t, TimeFormatter.FORMAT_TIME_ALL));
        assertEquals("79 h 48 min 22,138 s",
                formatter.formatMultiple(t, TimeFormatter.FORMAT_TIME_STANDARD));
    }

    /**
     * Checks that a time is formatted with the date flags.
     */
    @Test
    void formatMultiple_whenDateFlags_returnsDateUnits() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        final var t = new Time(1.0, TimeUnit.CENTURY).
                addAndReturnNew(new Time(2.0, TimeUnit.YEAR), TimeUnit.DAY).
                addAndReturnNew(new Time(VALUE, TimeUnit.MONTH), TimeUnit.DAY).
                addAndReturnNew(new Time(1.0, TimeUnit.WEEK), TimeUnit.WEEK).
                addAndReturnNew(new Time(2.0, TimeUnit.DAY), TimeUnit.DAY);

        assertEquals("1st c. 2 yr 3 mon 1 wk 2 d",
                formatter.formatMultiple(t, TimeFormatter.FORMAT_DATE_ALL));
        assertEquals("102 yr 3 mon 9 d",
                formatter.formatMultiple(t, TimeFormatter.FORMAT_DATE_STANDARD));
    }

    /**
     * Checks that a time is formatted with all units, including zero values.
     */
    @Test
    void formatMultiple_whenZeroValuesIncludedAndFlagAll_returnsAllUnits() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertEquals("1st c. 0 yr 0 mon 0 wk 0 d 0 h 0 min 0 s 0 ms 0 µs 0 ns",
                formatter.formatMultiple(new Time(1.0, TimeUnit.CENTURY), TimeFormatter.FORMAT_ALL, false));
        assertEquals("2nd c. 0 yr 0 mon 0 wk 0 d 0 h 0 min 0 s 0 ms 0 µs 0 ns",
                formatter.formatMultiple(new Time(2.0, TimeUnit.CENTURY), TimeFormatter.FORMAT_ALL, false));
        assertEquals("3rd c. 0 yr 0 mon 0 wk 0 d 0 h 0 min 0 s 0 ms 0 µs 0 ns",
                formatter.formatMultiple(new Time(VALUE, TimeUnit.CENTURY), TimeFormatter.FORMAT_ALL, false));
        assertEquals("4th c. 0 yr 0 mon 0 wk 0 d 0 h 0 min 0 s 0 ms 0 µs 0 ns",
                formatter.formatMultiple(new Time(FOURTH, TimeUnit.CENTURY), TimeFormatter.FORMAT_ALL, false));
        assertEquals("0st c. 1 yr 0 mon 0 wk 0 d 0 h 0 min 0 s 0 ms 0 µs 0 ns",
                formatter.formatMultiple(new Time(1.0, TimeUnit.YEAR), TimeFormatter.FORMAT_ALL, false));
        assertEquals("0st c. 0 yr 1 mon 0 wk 0 d 0 h 0 min 0 s 0 ms 0 µs 0 ns",
                formatter.formatMultiple(new Time(1.0, TimeUnit.MONTH), TimeFormatter.FORMAT_ALL, false));
        assertEquals("0st c. 0 yr 0 mon 1 wk 0 d 0 h 0 min 0 s 0 ms 0 µs 0 ns",
                formatter.formatMultiple(new Time(1.0, TimeUnit.WEEK), TimeFormatter.FORMAT_ALL, false));
        assertEquals("0st c. 0 yr 0 mon 0 wk 1 d 0 h 0 min 0 s 0 ms 0 µs 0 ns",
                formatter.formatMultiple(new Time(1.0, TimeUnit.DAY), TimeFormatter.FORMAT_ALL, false));
        assertEquals("0st c. 0 yr 0 mon 0 wk 0 d 1 h 0 min 0 s 0 ms 0 µs 0 ns",
                formatter.formatMultiple(new Time(1.0, TimeUnit.HOUR), TimeFormatter.FORMAT_ALL, false));
        assertEquals("0st c. 0 yr 0 mon 0 wk 0 d 0 h 1 min 0 s 0 ms 0 µs 0 ns",
                formatter.formatMultiple(new Time(1.0, TimeUnit.MINUTE), TimeFormatter.FORMAT_ALL, false));
        assertEquals("0st c. 0 yr 0 mon 0 wk 0 d 0 h 0 min 1 s 0 ms 0 µs 0 ns",
                formatter.formatMultiple(new Time(1.0, TimeUnit.SECOND), TimeFormatter.FORMAT_ALL, false));
        assertEquals("0st c. 0 yr 0 mon 0 wk 0 d 0 h 0 min 0 s 1 ms 0 µs 0 ns",
                formatter.formatMultiple(new Time(1.0, TimeUnit.MILLISECOND), TimeFormatter.FORMAT_ALL, false));
        assertEquals("0st c. 0 yr 0 mon 0 wk 0 d 0 h 0 min 0 s 0 ms 1 µs 0 ns",
                formatter.formatMultiple(new Time(1.0, TimeUnit.MICROSECOND), TimeFormatter.FORMAT_ALL, false));
        assertEquals("0st c. 0 yr 0 mon 0 wk 0 d 0 h 0 min 0 s 0 ms 0 µs 1 ns",
                formatter.formatMultiple(new Time(1.0, TimeUnit.NANOSECOND), TimeFormatter.FORMAT_ALL, false));
    }

    /**
     * Checks that a time is formatted using only the unit selected by each single unit flag, including zero values.
     */
    @Test
    void formatMultiple_whenZeroValuesIncludedAndSingleUnitFlag_returnsOnlyThatUnit() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertEquals("1,5nd c.",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.CENTURY),
                        TimeFormatter.FORMAT_CENTURIES, false));
        assertEquals("150 yr",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.CENTURY), TimeFormatter.FORMAT_YEARS, false));
        assertEquals("18,25 mon",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.YEAR), TimeFormatter.FORMAT_MONTHS, false));
        assertEquals("6,429 wk",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.MONTH), TimeFormatter.FORMAT_WEEKS, false));
        assertEquals("10,5 d",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.WEEK), TimeFormatter.FORMAT_DAYS, false));
        assertEquals("36 h",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.DAY), TimeFormatter.FORMAT_HOURS, false));
        assertEquals("90 min",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.HOUR), TimeFormatter.FORMAT_MINUTES, false));
        assertEquals("90 s",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.MINUTE), TimeFormatter.FORMAT_SECONDS, false));
        assertEquals("1.500 ms",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.SECOND),
                        TimeFormatter.FORMAT_MILLISECONDS, false));
        assertEquals("1.500 µs",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.MILLISECOND),
                        TimeFormatter.FORMAT_MICROSECONDS, false));
        assertEquals("1.500 ns",
                formatter.formatMultiple(new Time(SPLIT_VALUE, TimeUnit.MICROSECOND),
                        TimeFormatter.FORMAT_NANOSECONDS, false));
    }

    /**
     * Checks that a time is formatted with the time flags, including zero values.
     */
    @Test
    void formatMultiple_whenZeroValuesIncludedAndTimeFlags_returnsTimeUnits() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        final var t = new Time(VALUE, TimeUnit.DAY).
                addAndReturnNew(new Time(HOURS_PART, TimeUnit.HOUR), TimeUnit.DAY).
                addAndReturnNew(new Time(MINUTES_PART, TimeUnit.MINUTE), TimeUnit.DAY).
                addAndReturnNew(new Time(SECONDS_PART, TimeUnit.SECOND), TimeUnit.DAY).
                addAndReturnNew(new Time(MILLISECONDS_PART, TimeUnit.MILLISECOND), TimeUnit.DAY).
                addAndReturnNew(new Time(MICROSECONDS_PART, TimeUnit.MICROSECOND), TimeUnit.DAY).
                addAndReturnNew(new Time(NANOSECONDS_PART_WITH_DECIMALS, TimeUnit.NANOSECOND), TimeUnit.DAY);

        assertEquals("79 h 48 min 22 s 138 ms 385 µs 460,466 ns",
                formatter.formatMultiple(t, TimeFormatter.FORMAT_TIME_ALL, false));
        assertEquals("79 h 48 min 22,138 s",
                formatter.formatMultiple(t, TimeFormatter.FORMAT_TIME_STANDARD, false));
    }

    /**
     * Checks that a time is formatted with the date flags, including zero values.
     */
    @Test
    void formatMultiple_whenZeroValuesIncludedAndDateFlags_returnsDateUnits() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        final var t = new Time(1.0, TimeUnit.CENTURY).
                addAndReturnNew(new Time(2.0, TimeUnit.YEAR), TimeUnit.DAY).
                addAndReturnNew(new Time(VALUE, TimeUnit.MONTH), TimeUnit.DAY).
                addAndReturnNew(new Time(0.0, TimeUnit.WEEK), TimeUnit.WEEK).
                addAndReturnNew(new Time(2.0, TimeUnit.DAY), TimeUnit.DAY);

        assertEquals("1st c. 2 yr 3 mon 0 wk 2 d",
                formatter.formatMultiple(t, TimeFormatter.FORMAT_DATE_ALL, false));
        assertEquals("102 yr 3 mon 2 d",
                formatter.formatMultiple(t, TimeFormatter.FORMAT_DATE_STANDARD, false));
    }

    /**
     * Checks that texts with a single unit are parsed into the equivalent time.
     */
    @Test
    void parseMultiple_whenSingleUnitText_returnsTime() throws ParseException, UnknownUnitException {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertParsedMultiple(formatter, "1st c.", TimeUnit.CENTURY,
                new Time(1.0, TimeUnit.CENTURY));
        assertParsedMultiple(formatter, "2nd c.", TimeUnit.CENTURY,
                new Time(2.0, TimeUnit.CENTURY));
        assertParsedMultiple(formatter, "3rd c.", TimeUnit.CENTURY,
                new Time(VALUE, TimeUnit.CENTURY));
        assertParsedMultiple(formatter, "4th c.", TimeUnit.CENTURY,
                new Time(FOURTH, TimeUnit.CENTURY));
        assertParsedMultiple(formatter, "1 yr", TimeUnit.YEAR,
                new Time(1.0, TimeUnit.YEAR));
        assertParsedMultiple(formatter, "1 mon", TimeUnit.MONTH,
                new Time(1.0, TimeUnit.MONTH));
        assertParsedMultiple(formatter, "1 wk", TimeUnit.WEEK,
                new Time(1.0, TimeUnit.WEEK));
        assertParsedMultiple(formatter, "1 d", TimeUnit.DAY,
                new Time(1.0, TimeUnit.DAY));
        assertParsedMultiple(formatter, "1 h", TimeUnit.HOUR,
                new Time(1.0, TimeUnit.HOUR));
        assertParsedMultiple(formatter, "1 min", TimeUnit.MINUTE,
                new Time(1.0, TimeUnit.MINUTE));
        assertParsedMultiple(formatter, "1 s", TimeUnit.SECOND,
                new Time(1.0, TimeUnit.SECOND));
        assertParsedMultiple(formatter, "1 ms", TimeUnit.MILLISECOND,
                new Time(1.0, TimeUnit.MILLISECOND));
        assertParsedMultiple(formatter, "1 µs", TimeUnit.MICROSECOND,
                new Time(1.0, TimeUnit.MICROSECOND));
        assertParsedMultiple(formatter, "1 ns", TimeUnit.NANOSECOND,
                new Time(1.0, TimeUnit.NANOSECOND));
    }

    /**
     * Checks that texts expressed in a smaller unit are parsed into the equivalent time.
     */
    @Test
    void parseMultiple_whenSingleUnitTextWithEquivalentUnits_returnsTime() throws ParseException, UnknownUnitException {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertParsedMultiple(formatter, "150 yr", TimeUnit.CENTURY,
                new Time(SPLIT_VALUE, TimeUnit.CENTURY));
        assertParsedMultiple(formatter, "36 h", TimeUnit.DAY,
                new Time(SPLIT_VALUE, TimeUnit.DAY));
        assertParsedMultiple(formatter, "90 min", TimeUnit.HOUR,
                new Time(SPLIT_VALUE, TimeUnit.HOUR));
        assertParsedMultiple(formatter, "90 s", TimeUnit.MINUTE,
                new Time(SPLIT_VALUE, TimeUnit.MINUTE));
        assertParsedMultiple(formatter, "1500 ms", TimeUnit.SECOND,
                new Time(SPLIT_VALUE, TimeUnit.SECOND));
        assertParsedMultiple(formatter, "1500 µs", TimeUnit.MILLISECOND,
                new Time(SPLIT_VALUE, TimeUnit.MILLISECOND));
        assertParsedMultiple(formatter, "1500 ns", TimeUnit.MICROSECOND,
                new Time(SPLIT_VALUE, TimeUnit.MICROSECOND));
    }

    /**
     * Checks that texts with several units are parsed into the sum of their components.
     */
    @Test
    void parseMultiple_whenMultipleUnitsText_returnsTime() throws ParseException, UnknownUnitException {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertParsedMultiple(formatter, "79 h 48 min 22 s 138 ms 385 µs 460 ns", TimeUnit.DAY,
                new Time(VALUE, TimeUnit.DAY).
                addAndReturnNew(new Time(HOURS_PART, TimeUnit.HOUR), TimeUnit.DAY).
                addAndReturnNew(new Time(MINUTES_PART, TimeUnit.MINUTE), TimeUnit.DAY).
                addAndReturnNew(new Time(SECONDS_PART, TimeUnit.SECOND), TimeUnit.DAY).
                addAndReturnNew(new Time(MILLISECONDS_PART, TimeUnit.MILLISECOND), TimeUnit.DAY).
                addAndReturnNew(new Time(MICROSECONDS_PART, TimeUnit.MICROSECOND), TimeUnit.DAY).
                addAndReturnNew(new Time(NANOSECONDS_PART, TimeUnit.NANOSECOND), TimeUnit.DAY));
        assertParsedMultiple(formatter, "79 h 48 min 22 s", TimeUnit.DAY,
                new Time(VALUE, TimeUnit.DAY).
                addAndReturnNew(new Time(HOURS_PART, TimeUnit.HOUR), TimeUnit.DAY).
                addAndReturnNew(new Time(MINUTES_PART, TimeUnit.MINUTE), TimeUnit.DAY).
                addAndReturnNew(new Time(SECONDS_PART, TimeUnit.SECOND), TimeUnit.DAY));
        assertParsedMultiple(formatter, "1st c. 2 yr 3 mon 0 wk 2 d", TimeUnit.DAY,
                new Time(1.0, TimeUnit.CENTURY).
                addAndReturnNew(new Time(2.0, TimeUnit.YEAR), TimeUnit.DAY).
                addAndReturnNew(new Time(VALUE, TimeUnit.MONTH), TimeUnit.DAY).
                addAndReturnNew(new Time(2.0, TimeUnit.DAY), TimeUnit.DAY));
        assertParsedMultiple(formatter, "102 yr 3 mon 2 d", TimeUnit.DAY,
                new Time(1.0, TimeUnit.CENTURY).
                addAndReturnNew(new Time(2.0, TimeUnit.YEAR), TimeUnit.DAY).
                addAndReturnNew(new Time(VALUE, TimeUnit.MONTH), TimeUnit.DAY).
                addAndReturnNew(new Time(2.0, TimeUnit.DAY), TimeUnit.DAY));
        assertParsedMultiple(formatter, "7 d 3h", TimeUnit.DAY,
                new Time(DAYS_PART, TimeUnit.DAY).
                addAndReturnNew(new Time(VALUE, TimeUnit.HOUR), TimeUnit.DAY));
    }

    /**
     * Checks that components with decimals or thousand separators are ignored.
     */
    @Test
    void parseMultiple_whenDecimalOrThousandSeparatedComponents_ignoresThoseComponents()
            throws ParseException, UnknownUnitException {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertParsedMultiple(formatter, "79 h 48 min 22 s 138 ms 385 µs 460,466 ns", TimeUnit.DAY,
                new Time(VALUE, TimeUnit.DAY).
                addAndReturnNew(new Time(HOURS_PART, TimeUnit.HOUR), TimeUnit.DAY).
                addAndReturnNew(new Time(MINUTES_PART, TimeUnit.MINUTE), TimeUnit.DAY).
                addAndReturnNew(new Time(SECONDS_PART, TimeUnit.SECOND), TimeUnit.DAY).
                addAndReturnNew(new Time(MILLISECONDS_PART, TimeUnit.MILLISECOND), TimeUnit.DAY).
                addAndReturnNew(new Time(MICROSECONDS_PART, TimeUnit.MICROSECOND), TimeUnit.DAY));
        assertParsedMultiple(formatter, "79 h 48 min 22,138 s", TimeUnit.DAY,
                new Time(VALUE, TimeUnit.DAY).
                addAndReturnNew(new Time(HOURS_PART, TimeUnit.HOUR), TimeUnit.DAY).
                addAndReturnNew(new Time(MINUTES_PART, TimeUnit.MINUTE), TimeUnit.DAY));
    }

    /**
     * Checks that decimals and thousand separators are not allowed in a single component.
     */
    @Test
    void parseMultiple_whenDecimalOrThousandSeparators_throwsUnknownUnitException() {
        final var formatter = new TimeFormatter(new Locale("es", "ES"));

        assertThrows(UnknownUnitException.class, () -> formatter.parseMultiple("1,5nd c."));
        assertThrows(UnknownUnitException.class, () -> formatter.parseMultiple("18,25 mon"));
        assertThrows(UnknownUnitException.class, () -> formatter.parseMultiple("6,429 wk"));
        assertThrows(UnknownUnitException.class, () -> formatter.parseMultiple("10,5 d"));
        assertThrows(UnknownUnitException.class, () -> formatter.parseMultiple("1.500 ms"));
        assertThrows(UnknownUnitException.class, () -> formatter.parseMultiple("1.500 µs"));
        assertThrows(UnknownUnitException.class, () -> formatter.parseMultiple("1.500 ns"));
    }

    /**
     * Asserts that parsing the text and converting the result to the unit gives the expected time.
     *
     * @param formatter formatter used to parse the text.
     * @param text      text to be parsed.
     * @param unit      unit the parsed time is converted to.
     * @param expected  expected time.
     * @throws ParseException       if the text cannot be parsed.
     * @throws UnknownUnitException if a unit in the text is unknown.
     */
    private static void assertParsedMultiple(final TimeFormatter formatter, final String text, final TimeUnit unit,
                                             final Time expected) throws ParseException, UnknownUnitException {
        final var time = TimeConverter.convertAndReturnNew(formatter.parseMultiple(text), unit);
        assertTrue(time.equals(expected, ERROR));
    }
}
