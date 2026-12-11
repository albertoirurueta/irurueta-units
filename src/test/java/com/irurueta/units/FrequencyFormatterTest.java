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
 * Unit tests for {@link FrequencyFormatter}.
 */
class FrequencyFormatterTest {

    /**
     * Value used when formatting and parsing frequencies.
     */
    private static final double VALUE = 5.5;

    /**
     * Value in hertz that is converted to kilohertz.
     */
    private static final double HERTZ_AS_KILOHERTZ_VALUE = 5500.0;

    /**
     * Value in hertz that is converted to megahertz.
     */
    private static final double HERTZ_AS_MEGAHERTZ_VALUE = 5500000.0;

    /**
     * Half of a unit, used to build a frequency to format.
     */
    private static final double HALF = 0.5;

    /**
     * Number of digits used when limiting or setting digit counts.
     */
    private static final int DIGITS = 2;

    /**
     * Custom value and unit format pattern.
     */
    private static final String CUSTOM_PATTERN = "{0}{1}";

    /**
     * Checks that the empty constructor uses the default locale.
     */
    @Test
    void constructor_whenEmpty_usesDefaultLocale() {
        final var formatter = new FrequencyFormatter();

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
     * Checks that the constructor with locale uses that locale.
     */
    @Test
    void constructor_whenLocale_usesLocale() {
        final var locale = new Locale("es", "ES");
        final var formatter = new FrequencyFormatter(locale);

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
        assertThrows(IllegalArgumentException.class, () -> new FrequencyFormatter((Locale) null));
    }

    /**
     * Checks that the copy constructor copies the configuration of the source formatter.
     */
    @Test
    void constructor_whenFormatter_copiesFormatter() {
        final var locale = new Locale("es", "ES");
        final var formatter = new FrequencyFormatter(locale);
        final var formatter2 = new FrequencyFormatter(formatter);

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
     * Checks that a null formatter to copy is rejected.
     */
    @Test
    void constructor_whenNullFormatter_throwsNullPointerException() {
        //noinspection DataFlowIssue
        assertThrows(NullPointerException.class, () -> new FrequencyFormatter((FrequencyFormatter) null));
    }

    /**
     * Checks that cloning a new formatter returns an equal but different instance.
     */
    @Test
    void clone_whenNewFormatter_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new FrequencyFormatter();
        final var formatter2 = (FrequencyFormatter) formatter1.clone();

        assertNotSame(formatter1, formatter2);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that cloning a formatter whose internal number format was initialized returns an equal copy.
     */
    @Test
    void clone_whenNumberFormatInitialized_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new FrequencyFormatter();
        assertNotNull(formatter1.format(HALF, FrequencyUnit.HERTZ, new StringBuffer(), new FieldPosition(0)));
        final var formatter3 = (FrequencyFormatter) formatter1.clone();

        assertNotSame(formatter1, formatter3);
        assertEquals(formatter1, formatter3);
    }

    /**
     * Checks that formatters with the same locale are equal.
     */
    @Test
    void equals_whenSameLocale_returnsTrue() {
        final var formatter1 = new FrequencyFormatter(Locale.ENGLISH);
        final var formatter2 = new FrequencyFormatter(Locale.ENGLISH);

        //noinspection EqualsWithItself
        assertEquals(formatter1, formatter1);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that formatters with different locales are not equal.
     */
    @Test
    void equals_whenDifferentLocale_returnsFalse() {
        final var formatter1 = new FrequencyFormatter(Locale.ENGLISH);
        final var formatter3 = new FrequencyFormatter(Locale.FRENCH);

        assertNotEquals(formatter1, formatter3);
    }

    /**
     * Checks that a formatter is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var formatter1 = new FrequencyFormatter(Locale.ENGLISH);

        assertNotEquals(formatter1, new Object());
        assertNotEquals(null, formatter1);
    }

    /**
     * Checks that formatters with the same locale have the same hash code.
     */
    @Test
    void hashCode_whenSameLocale_returnsSameHashCode() {
        final var formatter1 = new FrequencyFormatter(Locale.ENGLISH);
        final var formatter2 = new FrequencyFormatter(Locale.ENGLISH);

        assertEquals(formatter1.hashCode(), formatter1.hashCode());
        assertEquals(formatter1.hashCode(), formatter2.hashCode());
    }

    /**
     * Checks that formatters with different locales have different hash codes.
     */
    @Test
    void hashCode_whenDifferentLocale_returnsDifferentHashCode() {
        final var formatter1 = new FrequencyFormatter(Locale.ENGLISH);
        final var formatter3 = new FrequencyFormatter(Locale.FRENCH);

        assertNotEquals(formatter1.hashCode(), formatter3.hashCode());
    }

    /**
     * Checks formatting of a BigDecimal value with every unit.
     */
    @Test
    void format_whenBigDecimalAndUnit_returnsValueAndSymbol() {
        final var value = VALUE;
        final var l = new Locale("es", "ES");

        final var formatter = new FrequencyFormatter(l);

        assertEquals("5,5 Hz", formatter.format(new BigDecimal(value), FrequencyUnit.HERTZ));
        assertEquals("5,5 KHz", formatter.format(new BigDecimal(value), FrequencyUnit.KILOHERTZ));
        assertEquals("5,5 MHz", formatter.format(new BigDecimal(value), FrequencyUnit.MEGAHERTZ));
        assertEquals("5,5 GHz", formatter.format(new BigDecimal(value), FrequencyUnit.GIGAHERTZ));
        assertEquals("5,5 THz", formatter.format(new BigDecimal(value), FrequencyUnit.TERAHERTZ));
    }

    /**
     * Checks formatting of a BigDecimal value with every unit into a buffer.
     */
    @Test
    void format_whenBigDecimalUnitAndBuffer_appendsValueAndSymbol() {
        final var value = VALUE;
        final var l = new Locale("es", "ES");

        final var formatter = new FrequencyFormatter(l);

        final var buffer1 = new StringBuffer();
        assertEquals("5,5 Hz", formatter.format(new BigDecimal(value), FrequencyUnit.HERTZ, buffer1,
                new FieldPosition(0)).toString());

        final var buffer2 = new StringBuffer();
        assertEquals("5,5 KHz", formatter.format(new BigDecimal(value), FrequencyUnit.KILOHERTZ, buffer2,
                new FieldPosition(0)).toString());

        final var buffer3 = new StringBuffer();
        assertEquals("5,5 MHz", formatter.format(new BigDecimal(value), FrequencyUnit.MEGAHERTZ, buffer3,
                new FieldPosition(0)).toString());

        final var buffer4 = new StringBuffer();
        assertEquals("5,5 GHz", formatter.format(new BigDecimal(value), FrequencyUnit.GIGAHERTZ, buffer4,
                new FieldPosition(0)).toString());

        final var buffer5 = new StringBuffer();
        assertEquals("5,5 THz", formatter.format(new BigDecimal(value), FrequencyUnit.TERAHERTZ, buffer5,
                new FieldPosition(0)).toString());
    }

    /**
     * Checks formatting of a primitive value with every unit.
     */
    @Test
    void format_whenDoubleAndUnit_returnsValueAndSymbol() {
        final var value = VALUE;
        final var l = new Locale("es", "ES");

        final var formatter = new FrequencyFormatter(l);

        assertEquals("5,5 Hz", formatter.format(value, FrequencyUnit.HERTZ));
        assertEquals("5,5 KHz", formatter.format(value, FrequencyUnit.KILOHERTZ));
        assertEquals("5,5 MHz", formatter.format(value, FrequencyUnit.MEGAHERTZ));
        assertEquals("5,5 GHz", formatter.format(value, FrequencyUnit.GIGAHERTZ));
        assertEquals("5,5 THz", formatter.format(value, FrequencyUnit.TERAHERTZ));
    }

    /**
     * Checks formatting of a primitive value with every unit into a buffer.
     */
    @Test
    void format_whenDoubleUnitAndBuffer_appendsValueAndSymbol() {
        final var value = VALUE;
        final var l = new Locale("es", "ES");

        final var formatter = new FrequencyFormatter(l);

        final var buffer1 = new StringBuffer();
        assertEquals("5,5 Hz", formatter.format(value, FrequencyUnit.HERTZ, buffer1,
                new FieldPosition(0)).toString());

        final var buffer2 = new StringBuffer();
        assertEquals("5,5 KHz", formatter.format(value, FrequencyUnit.KILOHERTZ, buffer2,
                new FieldPosition(0)).toString());

        final var buffer3 = new StringBuffer();
        assertEquals("5,5 MHz", formatter.format(value, FrequencyUnit.MEGAHERTZ, buffer3,
                new FieldPosition(0)).toString());

        final var buffer4 = new StringBuffer();
        assertEquals("5,5 GHz", formatter.format(value, FrequencyUnit.GIGAHERTZ, buffer4,
                new FieldPosition(0)).toString());

        final var buffer5 = new StringBuffer();
        assertEquals("5,5 THz", formatter.format(value, FrequencyUnit.TERAHERTZ, buffer5,
                new FieldPosition(0)).toString());
    }

    /**
     * Checks formatting of a frequency with every unit.
     */
    @Test
    void format_whenFrequency_returnsValueAndSymbol() {
        final var value = VALUE;
        final var l = new Locale("es", "ES");

        final var formatter = new FrequencyFormatter(l);

        assertEquals("5,5 Hz", formatter.format(new Frequency(value, FrequencyUnit.HERTZ)));
        assertEquals("5,5 KHz", formatter.format(new Frequency(value, FrequencyUnit.KILOHERTZ)));
        assertEquals("5,5 MHz", formatter.format(new Frequency(value, FrequencyUnit.MEGAHERTZ)));
        assertEquals("5,5 GHz", formatter.format(new Frequency(value, FrequencyUnit.GIGAHERTZ)));
        assertEquals("5,5 THz", formatter.format(new Frequency(value, FrequencyUnit.TERAHERTZ)));
    }

    /**
     * Checks formatting of a frequency with every unit into a buffer.
     */
    @Test
    void format_whenFrequencyAndBuffer_appendsValueAndSymbol() {
        final var value = VALUE;
        final var l = new Locale("es", "ES");

        final var formatter = new FrequencyFormatter(l);

        final var buffer1 = new StringBuffer();
        assertEquals("5,5 Hz", formatter.format(new Frequency(value, FrequencyUnit.HERTZ), buffer1,
                new FieldPosition(0)).toString());

        final var buffer2 = new StringBuffer();
        assertEquals("5,5 KHz", formatter.format(new Frequency(value, FrequencyUnit.KILOHERTZ), buffer2,
                new FieldPosition(0)).toString());

        final var buffer3 = new StringBuffer();
        assertEquals("5,5 MHz", formatter.format(new Frequency(value, FrequencyUnit.MEGAHERTZ), buffer3,
                new FieldPosition(0)).toString());

        final var buffer4 = new StringBuffer();
        assertEquals("5,5 GHz", formatter.format(new Frequency(value, FrequencyUnit.GIGAHERTZ), buffer4,
                new FieldPosition(0)).toString());

        final var buffer5 = new StringBuffer();
        assertEquals("5,5 THz", formatter.format(new Frequency(value, FrequencyUnit.TERAHERTZ), buffer5,
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a BigDecimal value is converted to the most suitable unit and formatted.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndUnit_returnsMetricValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new FrequencyFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 Hz", formatter.formatAndConvert(new BigDecimal("5.50"), FrequencyUnit.HERTZ));
        assertEquals("5,5 KHz", formatter.formatAndConvert(new BigDecimal("5500.00"),
                FrequencyUnit.HERTZ));
        assertEquals("5,5 MHz", formatter.formatAndConvert(new BigDecimal("5500000.00"),
                FrequencyUnit.HERTZ));
        assertEquals("5,5 GHz", formatter.formatAndConvert(new BigDecimal("5500.00"),
                FrequencyUnit.MEGAHERTZ));
        assertEquals("5,5 THz", formatter.formatAndConvert(new BigDecimal("5500000.00"),
                FrequencyUnit.MEGAHERTZ));
    }

    /**
     * Checks that a primitive value is converted to the most suitable unit and formatted.
     */
    @Test
    void formatAndConvert_whenDoubleAndUnit_returnsMetricValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new FrequencyFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 Hz", formatter.formatAndConvert(VALUE, FrequencyUnit.HERTZ));
        assertEquals("5,5 KHz", formatter.formatAndConvert(HERTZ_AS_KILOHERTZ_VALUE, FrequencyUnit.HERTZ));
        assertEquals("5,5 MHz", formatter.formatAndConvert(HERTZ_AS_MEGAHERTZ_VALUE, FrequencyUnit.HERTZ));
        assertEquals("5,5 GHz", formatter.formatAndConvert(HERTZ_AS_KILOHERTZ_VALUE, FrequencyUnit.MEGAHERTZ));
        assertEquals("5,5 THz", formatter.formatAndConvert(HERTZ_AS_MEGAHERTZ_VALUE, FrequencyUnit.MEGAHERTZ));
    }

    /**
     * Checks that a frequency is converted to the most suitable unit and formatted.
     */
    @Test
    void formatAndConvert_whenFrequency_returnsMetricValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new FrequencyFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 Hz", formatter.formatAndConvert(new Frequency(VALUE, FrequencyUnit.HERTZ)));
        assertEquals("5,5 KHz", formatter.formatAndConvert(new Frequency(HERTZ_AS_KILOHERTZ_VALUE,
                FrequencyUnit.HERTZ)));
        assertEquals("5,5 MHz", formatter.formatAndConvert(new Frequency(HERTZ_AS_MEGAHERTZ_VALUE,
                FrequencyUnit.HERTZ)));
        assertEquals("5,5 GHz", formatter.formatAndConvert(new Frequency(HERTZ_AS_KILOHERTZ_VALUE,
                FrequencyUnit.MEGAHERTZ)));
        assertEquals("5,5 THz", formatter.formatAndConvert(new Frequency(HERTZ_AS_MEGAHERTZ_VALUE,
                FrequencyUnit.MEGAHERTZ)));
    }

    /**
     * Checks that a BigDecimal value is converted and formatted using the metric unit system.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndMetricUnitSystem_returnsMetricValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new FrequencyFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 Hz", formatter.formatAndConvert(new BigDecimal("5.50"), FrequencyUnit.HERTZ,
                UnitSystem.METRIC));
        assertEquals("5,5 KHz", formatter.formatAndConvert(new BigDecimal("5500.00"), FrequencyUnit.HERTZ,
                UnitSystem.METRIC));
        assertEquals("5,5 MHz", formatter.formatAndConvert(new BigDecimal("5500000.00"),
                FrequencyUnit.HERTZ, UnitSystem.METRIC));
        assertEquals("5,5 GHz", formatter.formatAndConvert(new BigDecimal("5500.00"),
                FrequencyUnit.MEGAHERTZ, UnitSystem.METRIC));
        assertEquals("5,5 THz", formatter.formatAndConvert(new BigDecimal("5500000.00"),
                FrequencyUnit.MEGAHERTZ, UnitSystem.METRIC));
    }

    /**
     * Checks that a primitive value is converted and formatted using the metric unit system.
     */
    @Test
    void formatAndConvert_whenDoubleAndMetricUnitSystem_returnsMetricValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new FrequencyFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 Hz", formatter.formatAndConvert(VALUE, FrequencyUnit.HERTZ, UnitSystem.METRIC));
        assertEquals("5,5 KHz", formatter.formatAndConvert(HERTZ_AS_KILOHERTZ_VALUE, FrequencyUnit.HERTZ,
                UnitSystem.METRIC));
        assertEquals("5,5 MHz", formatter.formatAndConvert(HERTZ_AS_MEGAHERTZ_VALUE, FrequencyUnit.HERTZ,
                UnitSystem.METRIC));
        assertEquals("5,5 GHz", formatter.formatAndConvert(HERTZ_AS_KILOHERTZ_VALUE, FrequencyUnit.MEGAHERTZ,
                UnitSystem.METRIC));
        assertEquals("5,5 THz", formatter.formatAndConvert(HERTZ_AS_MEGAHERTZ_VALUE, FrequencyUnit.MEGAHERTZ,
                UnitSystem.METRIC));
    }

    /**
     * Checks that a frequency is converted and formatted using the metric unit system.
     */
    @Test
    void formatAndConvert_whenFrequencyAndMetricUnitSystem_returnsMetricValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new FrequencyFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 Hz", formatter.formatAndConvert(new Frequency(VALUE, FrequencyUnit.HERTZ),
                UnitSystem.METRIC));
        assertEquals("5,5 KHz", formatter.formatAndConvert(new Frequency(HERTZ_AS_KILOHERTZ_VALUE, FrequencyUnit.HERTZ),
                UnitSystem.METRIC));
        assertEquals("5,5 MHz", formatter.formatAndConvert(new Frequency(HERTZ_AS_MEGAHERTZ_VALUE,
                FrequencyUnit.HERTZ), UnitSystem.METRIC));
        assertEquals("5,5 GHz", formatter.formatAndConvert(new Frequency(HERTZ_AS_KILOHERTZ_VALUE,
                FrequencyUnit.MEGAHERTZ), UnitSystem.METRIC));
        assertEquals("5,5 THz", formatter.formatAndConvert(new Frequency(HERTZ_AS_MEGAHERTZ_VALUE,
                FrequencyUnit.MEGAHERTZ), UnitSystem.METRIC));
    }

    /**
     * Checks that a BigDecimal value is converted and formatted using metric units.
     */
    @Test
    void formatAndConvertMetric_whenBigDecimalAndUnit_returnsMetricValue() {
        final var l = new Locale("es", "ES");

        final var formatter = new FrequencyFormatter(l);
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 Hz", formatter.formatAndConvertMetric(new BigDecimal("5.50"),
                FrequencyUnit.HERTZ));
        assertEquals("5,5 KHz", formatter.formatAndConvertMetric(new BigDecimal("5500.00"),
                FrequencyUnit.HERTZ));
        assertEquals("5,5 MHz", formatter.formatAndConvertMetric(new BigDecimal("5500000.00"),
                FrequencyUnit.HERTZ));
        assertEquals("5,5 GHz", formatter.formatAndConvertMetric(new BigDecimal("5500.00"),
                FrequencyUnit.MEGAHERTZ));
        assertEquals("5,5 THz", formatter.formatAndConvertMetric(new BigDecimal("5500000.00"),
                FrequencyUnit.MEGAHERTZ));
    }

    /**
     * Checks that the available locales match those of NumberFormat.
     */
    @Test
    void getAvailableLocales_whenCalled_returnsNumberFormatLocales() {
        final var locales = FrequencyFormatter.getAvailableLocales();
        assertArrayEquals(locales, NumberFormat.getAvailableLocales());
    }

    /**
     * Checks that the default maximum fraction digits matches the one of NumberFormat.
     */
    @Test
    void getMaximumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new FrequencyFormatter();

        assertEquals(formatter.getMaximumFractionDigits(), NumberFormat.getInstance().getMaximumFractionDigits());
    }

    /**
     * Checks that the maximum fraction digits can be updated.
     */
    @Test
    void setMaximumFractionDigits_whenValue_updatesValue() {
        final var formatter = new FrequencyFormatter();

        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumFractionDigits());
    }

    /**
     * Checks that the default maximum integer digits matches the one of NumberFormat.
     */
    @Test
    void getMaximumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new FrequencyFormatter();

        assertEquals(formatter.getMaximumIntegerDigits(), NumberFormat.getInstance().getMaximumIntegerDigits());
    }

    /**
     * Checks that the maximum integer digits can be updated.
     */
    @Test
    void setMaximumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new FrequencyFormatter();

        formatter.setMaximumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumIntegerDigits());
    }

    /**
     * Checks that the default minimum fraction digits matches the one of NumberFormat.
     */
    @Test
    void getMinimumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new FrequencyFormatter();

        assertEquals(formatter.getMinimumFractionDigits(), NumberFormat.getInstance().getMinimumFractionDigits());
    }

    /**
     * Checks that the minimum fraction digits can be updated.
     */
    @Test
    void setMinimumFractionDigits_whenValue_updatesValue() {
        final var formatter = new FrequencyFormatter();

        formatter.setMinimumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumFractionDigits());
    }

    /**
     * Checks that the default minimum integer digits matches the one of NumberFormat.
     */
    @Test
    void getMinimumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new FrequencyFormatter();

        assertEquals(formatter.getMinimumIntegerDigits(), NumberFormat.getInstance().getMinimumIntegerDigits());
    }

    /**
     * Checks that the minimum integer digits can be updated.
     */
    @Test
    void setMinimumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new FrequencyFormatter();

        formatter.setMinimumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumIntegerDigits());
    }

    /**
     * Checks that the default rounding mode matches the one of NumberFormat.
     */
    @Test
    void getRoundingMode_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new FrequencyFormatter();

        assertEquals(formatter.getRoundingMode(), NumberFormat.getInstance().getRoundingMode());
    }

    /**
     * Checks that the rounding mode can be updated.
     */
    @Test
    void setRoundingMode_whenValue_updatesValue() {
        final var formatter = new FrequencyFormatter();

        formatter.setRoundingMode(RoundingMode.UNNECESSARY);

        assertEquals(RoundingMode.UNNECESSARY, formatter.getRoundingMode());
    }

    /**
     * Checks that the default grouping flag matches the one of NumberFormat.
     */
    @Test
    void isGroupingUsed_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new FrequencyFormatter();

        assertEquals(formatter.isGroupingUsed(), NumberFormat.getInstance().isGroupingUsed());
    }

    /**
     * Checks that the grouping flag can be toggled.
     */
    @Test
    void setGroupingUsed_whenToggled_updatesValue() {
        final var formatter = new FrequencyFormatter();

        formatter.setGroupingUsed(!formatter.isGroupingUsed());

        assertEquals(!NumberFormat.getInstance().isGroupingUsed(), formatter.isGroupingUsed());
    }

    /**
     * Checks that the default parse integer only flag matches the one of NumberFormat.
     */
    @Test
    void isParseIntegerOnly_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new FrequencyFormatter();

        assertEquals(formatter.isParseIntegerOnly(), NumberFormat.getInstance().isParseIntegerOnly());
    }

    /**
     * Checks that the parse integer only flag can be toggled.
     */
    @Test
    void setParseIntegerOnly_whenToggled_updatesValue() {
        final var formatter = new FrequencyFormatter();

        formatter.setParseIntegerOnly(!formatter.isParseIntegerOnly());

        assertEquals(!NumberFormat.getInstance().isParseIntegerOnly(), formatter.isParseIntegerOnly());
    }

    /**
     * Checks that the default value and unit pattern is returned.
     */
    @Test
    void getValueAndUnitFormatPattern_whenDefault_returnsDefaultPattern() {
        final var formatter = new FrequencyFormatter();

        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that the value and unit pattern can be updated.
     */
    @Test
    void setValueAndUnitFormatPattern_whenPattern_updatesPattern() {
        final var formatter = new FrequencyFormatter();

        formatter.setValueAndUnitFormatPattern(CUSTOM_PATTERN);

        assertEquals(CUSTOM_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null pattern is rejected.
     */
    @Test
    void setValueAndUnitFormatPattern_whenNullPattern_throwsIllegalArgumentException() {
        final var formatter = new FrequencyFormatter();

        assertThrows(IllegalArgumentException.class, () -> formatter.setValueAndUnitFormatPattern(null));
    }

    /**
     * Checks that the unit system is metric for any locale.
     */
    @Test
    void getUnitSystem_whenAnyLocale_returnsMetric() {
        final var formatter1 = new FrequencyFormatter(new Locale("es", "ES"));
        final var formatter2 = new FrequencyFormatter(new Locale("en", "US"));

        assertEquals(UnitSystem.METRIC, formatter1.getUnitSystem());
        assertEquals(UnitSystem.METRIC, formatter2.getUnitSystem());
    }

    /**
     * Checks that every unit symbol, with or without trailing space, is valid.
     */
    @Test
    void isValidUnit_whenKnownSymbol_returnsTrue() {
        final var formatter = new FrequencyFormatter();

        assertTrue(formatter.isValidUnit("Hz"));
        assertTrue(formatter.isValidUnit("Hz "));
        assertTrue(formatter.isValidUnit("KHz"));
        assertTrue(formatter.isValidUnit("KHz "));
        assertTrue(formatter.isValidUnit("MHz"));
        assertTrue(formatter.isValidUnit("MHz "));
        assertTrue(formatter.isValidUnit("GHz"));
        assertTrue(formatter.isValidUnit("GHz "));
        assertTrue(formatter.isValidUnit("THz"));
        assertTrue(formatter.isValidUnit("THz "));
    }

    /**
     * Checks that an unknown symbol is not valid.
     */
    @Test
    void isValidUnit_whenUnknownSymbol_returnsFalse() {
        final var formatter = new FrequencyFormatter();

        assertFalse(formatter.isValidUnit("w"));
    }

    /**
     * Checks that a value followed by any known unit is a valid measurement.
     */
    @Test
    void isValidMeasurement_whenKnownUnit_returnsTrue() {
        final var formatter = new FrequencyFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isValidMeasurement("5,5 Hz"));
        assertTrue(formatter.isValidMeasurement("5,5 KHz"));
        assertTrue(formatter.isValidMeasurement("5,5 MHz"));
        assertTrue(formatter.isValidMeasurement("5,5 GHz"));
        assertTrue(formatter.isValidMeasurement("5,5 THz"));
    }

    /**
     * Checks that a text without value is not a valid measurement.
     */
    @Test
    void isValidMeasurement_whenNoValue_returnsFalse() {
        final var formatter = new FrequencyFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isValidMeasurement("m"));
    }

    /**
     * Checks that every known unit is detected as metric.
     */
    @Test
    void isMetricUnit_whenKnownUnit_returnsTrue() {
        final var formatter = new FrequencyFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isMetricUnit("5,5 Hz"));
        assertTrue(formatter.isMetricUnit("5,5 KHz"));
        assertTrue(formatter.isMetricUnit("5,5 MHz"));
        assertTrue(formatter.isMetricUnit("5,5 GHz"));
        assertTrue(formatter.isMetricUnit("5,5 THz"));
    }

    /**
     * Checks that no known unit is detected as imperial.
     */
    @Test
    void isImperialUnit_whenKnownUnit_returnsFalse() {
        final var formatter = new FrequencyFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isImperialUnit("5,5 Hz"));
        assertFalse(formatter.isImperialUnit("5,5 KHz"));
        assertFalse(formatter.isImperialUnit("5,5 MHz"));
        assertFalse(formatter.isImperialUnit("5,5 GHz"));
        assertFalse(formatter.isImperialUnit("5,5 THz"));
    }

    /**
     * Checks that the unit system of every known unit text is metric.
     */
    @Test
    void getUnitSystem_whenKnownUnitText_returnsMetric() {
        final var formatter = new FrequencyFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 Hz"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 KHz"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 MHz"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 GHz"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 THz"));
    }

    /**
     * Checks that the unit system of a text with an unknown unit is metric.
     */
    @Test
    void getUnitSystem_whenUnknownUnitText_returnsMetric() {
        final var formatter = new FrequencyFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 s"));
    }

    /**
     * Checks that a text with value and any known unit is parsed.
     */
    @Test
    void parse_whenKnownUnitText_returnsFrequency() throws ParseException, UnknownUnitException {
        final var formatter = new FrequencyFormatter(new Locale("es", "ES"));

        final var f1 = formatter.parse("5,5 Hz");
        assertEquals(VALUE, f1.getValue().doubleValue(), 0.0);
        assertEquals(FrequencyUnit.HERTZ, f1.getUnit());

        final var f2 = formatter.parse("5,5 KHz");
        assertEquals(VALUE, f2.getValue().doubleValue(), 0.0);
        assertEquals(FrequencyUnit.KILOHERTZ, f2.getUnit());

        final var f3 = formatter.parse("5,5 MHz");
        assertEquals(VALUE, f3.getValue().doubleValue(), 0.0);
        assertEquals(FrequencyUnit.MEGAHERTZ, f3.getUnit());

        final var f4 = formatter.parse("5,5 GHz");
        assertEquals(VALUE, f4.getValue().doubleValue(), 0.0);
        assertEquals(FrequencyUnit.GIGAHERTZ, f4.getUnit());

        final var f5 = formatter.parse("5,5 THz");
        assertEquals(VALUE, f5.getValue().doubleValue(), 0.0);
        assertEquals(FrequencyUnit.TERAHERTZ, f5.getUnit());
    }

    /**
     * Checks that a text with an unknown unit is rejected.
     */
    @Test
    void parse_whenUnknownUnit_throwsUnknownUnitException() {
        final var formatter = new FrequencyFormatter(new Locale("es", "ES"));

        assertThrows(UnknownUnitException.class, () -> formatter.parse("5,5 s"));
    }

    /**
     * Checks that a text without value is rejected.
     */
    @Test
    void parse_whenNoValue_throwsParseException() {
        final var formatter = new FrequencyFormatter(new Locale("es", "ES"));

        assertThrows(ParseException.class, () -> formatter.parse("m"));
    }

    /**
     * Checks that the unit of every known unit text is found.
     */
    @Test
    void findUnit_whenKnownUnitText_returnsUnit() {
        final var formatter = new FrequencyFormatter(new Locale("es", "ES"));

        assertEquals(FrequencyUnit.HERTZ, formatter.findUnit("5,5 Hz"));
        assertEquals(FrequencyUnit.KILOHERTZ, formatter.findUnit("5,5 KHz"));
        assertEquals(FrequencyUnit.MEGAHERTZ, formatter.findUnit("5,5 MHz"));
        assertEquals(FrequencyUnit.GIGAHERTZ, formatter.findUnit("5,5 GHz"));
        assertEquals(FrequencyUnit.TERAHERTZ, formatter.findUnit("5,5 THz"));
    }

    /**
     * Checks that no unit is found for a text with an unknown unit.
     */
    @Test
    void findUnit_whenUnknownUnitText_returnsNull() {
        final var formatter = new FrequencyFormatter(new Locale("es", "ES"));

        assertNull(formatter.findUnit("5,5 s"));
    }

    /**
     * Checks that the symbol of every unit is returned.
     */
    @Test
    void getUnitSymbol_whenValidUnit_returnsSymbol() {
        final var formatter = new FrequencyFormatter();

        assertEquals(FrequencyFormatter.HERTZ, formatter.getUnitSymbol(FrequencyUnit.HERTZ));
        assertEquals(FrequencyFormatter.KILOHERTZ, formatter.getUnitSymbol(FrequencyUnit.KILOHERTZ));
        assertEquals(FrequencyFormatter.MEGAHERTZ, formatter.getUnitSymbol(FrequencyUnit.MEGAHERTZ));
        assertEquals(FrequencyFormatter.GIGAHERTZ, formatter.getUnitSymbol(FrequencyUnit.GIGAHERTZ));
        assertEquals(FrequencyFormatter.TERAHERTZ, formatter.getUnitSymbol(FrequencyUnit.TERAHERTZ));
    }
}
