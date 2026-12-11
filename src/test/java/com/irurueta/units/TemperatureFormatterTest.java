/*
 * Copyright (C) 2020 Alberto Irurueta Carro (alberto@irurueta.com)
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
 * Unit tests for {@link TemperatureFormatter}.
 */
class TemperatureFormatterTest {

    /**
     * Temperature value used in formatting and parsing tests.
     */
    private static final double VALUE = 5.5;

    /**
     * Value used to initialize the internal number format of a formatter.
     */
    private static final double HALF = 0.5;

    /**
     * Number of digits used when setting digit limits on a formatter.
     */
    private static final int DIGITS = 2;

    /**
     * Checks that the empty constructor uses the default locale and number format settings.
     */
    @Test
    void constructor_whenEmpty_usesDefaultLocale() {
        final var formatter = new TemperatureFormatter();

        assertEquals(Locale.getDefault(), formatter.getLocale());
        assertEquals(NumberFormat.getInstance().getMaximumFractionDigits(), formatter.getMaximumFractionDigits());
        assertEquals(NumberFormat.getInstance().getMaximumIntegerDigits(), formatter.getMaximumIntegerDigits());
        assertEquals(NumberFormat.getInstance().getMinimumFractionDigits(), formatter.getMinimumFractionDigits());
        assertEquals(NumberFormat.getInstance().getMinimumIntegerDigits(), formatter.getMinimumIntegerDigits());
        assertEquals(NumberFormat.getInstance().getRoundingMode(), formatter.getRoundingMode());
        assertEquals(NumberFormat.getInstance().isGroupingUsed(), formatter.isGroupingUsed());
        assertEquals(NumberFormat.getInstance().isParseIntegerOnly(), formatter.isParseIntegerOnly());
        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
        assertEquals(UnitLocale.getFrom(Locale.getDefault()), formatter.getUnitSystem());
    }

    /**
     * Checks that the locale constructor uses the provided locale.
     */
    @Test
    void constructor_whenLocale_usesLocale() {
        final var locale = new Locale("es", "ES");

        final var formatter = new TemperatureFormatter(locale);

        assertEquals(locale, formatter.getLocale());
        assertEquals(NumberFormat.getInstance(locale).getMaximumFractionDigits(), formatter.getMaximumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMaximumIntegerDigits(), formatter.getMaximumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumFractionDigits(), formatter.getMinimumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumIntegerDigits(), formatter.getMinimumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getRoundingMode(), formatter.getRoundingMode());
        assertEquals(NumberFormat.getInstance(locale).isGroupingUsed(), formatter.isGroupingUsed());
        assertEquals(NumberFormat.getInstance(locale).isParseIntegerOnly(), formatter.isParseIntegerOnly());
        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem());
    }

    /**
     * Checks that a null locale is rejected.
     */
    @Test
    void constructor_whenNullLocale_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new TemperatureFormatter((Locale) null));
    }

    /**
     * Checks that the copy constructor copies the settings of the provided formatter.
     */
    @Test
    void constructor_whenFormatter_copiesFormatter() {
        final var locale = new Locale("es", "ES");
        final var formatter = new TemperatureFormatter(locale);

        final var formatter2 = new TemperatureFormatter(formatter);

        assertEquals(locale, formatter2.getLocale());
        assertEquals(NumberFormat.getInstance(locale).getMaximumFractionDigits(),
                formatter2.getMaximumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMaximumIntegerDigits(), formatter2.getMaximumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumFractionDigits(),
                formatter2.getMinimumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumIntegerDigits(), formatter2.getMinimumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getRoundingMode(), formatter2.getRoundingMode());
        assertEquals(NumberFormat.getInstance(locale).isGroupingUsed(), formatter2.isGroupingUsed());
        assertEquals(NumberFormat.getInstance(locale).isParseIntegerOnly(), formatter2.isParseIntegerOnly());
        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter2.getValueAndUnitFormatPattern());
        assertEquals(UnitSystem.METRIC, formatter2.getUnitSystem());
    }

    /**
     * Checks that a null formatter is rejected by the copy constructor.
     */
    @Test
    void constructor_whenNullFormatter_throwsNullPointerException() {
        //noinspection DataFlowIssue
        assertThrows(NullPointerException.class, () -> new TemperatureFormatter((TemperatureFormatter) null));
    }

    /**
     * Checks that cloning a new formatter returns an equal but different instance.
     */
    @Test
    void clone_whenNewFormatter_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new TemperatureFormatter();
        final var formatter2 = (TemperatureFormatter) formatter1.clone();

        assertNotSame(formatter1, formatter2);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that cloning a formatter whose internal number format has been initialized returns an equal copy.
     */
    @Test
    void clone_whenNumberFormatInitialized_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new TemperatureFormatter();
        assertNotNull(formatter1.format(HALF, TemperatureUnit.CELSIUS, new StringBuffer(), new FieldPosition(0)));
        final var formatter3 = (TemperatureFormatter) formatter1.clone();

        assertNotSame(formatter1, formatter3);
        assertEquals(formatter1, formatter3);
    }

    /**
     * Checks that formatters with the same locale are equal.
     */
    @Test
    void equals_whenSameLocale_returnsTrue() {
        final var formatter1 = new TemperatureFormatter(Locale.ENGLISH);
        final var formatter2 = new TemperatureFormatter(Locale.ENGLISH);

        //noinspection EqualsWithItself
        assertEquals(formatter1, formatter1);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that formatters with different locales are not equal.
     */
    @Test
    void equals_whenDifferentLocale_returnsFalse() {
        final var formatter1 = new TemperatureFormatter(Locale.ENGLISH);
        final var formatter3 = new TemperatureFormatter(Locale.FRENCH);

        assertNotEquals(formatter1, formatter3);
    }

    /**
     * Checks that a formatter is not equal to null or to an object of a different type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var formatter1 = new TemperatureFormatter(Locale.ENGLISH);

        assertNotEquals(formatter1, new Object());
        assertNotEquals(null, formatter1);
    }

    /**
     * Checks that formatters with the same locale have the same hash code.
     */
    @Test
    void hashCode_whenSameLocale_returnsSameHashCode() {
        final var formatter1 = new TemperatureFormatter(Locale.ENGLISH);
        final var formatter2 = new TemperatureFormatter(Locale.ENGLISH);

        assertEquals(formatter1.hashCode(), formatter1.hashCode());
        assertEquals(formatter1.hashCode(), formatter2.hashCode());
    }

    /**
     * Checks that formatters with different locales have different hash codes.
     */
    @Test
    void hashCode_whenDifferentLocale_returnsDifferentHashCode() {
        final var formatter1 = new TemperatureFormatter(Locale.ENGLISH);
        final var formatter3 = new TemperatureFormatter(Locale.FRENCH);

        assertNotEquals(formatter1.hashCode(), formatter3.hashCode());
    }

    /**
     * Checks that a BigDecimal value is formatted with the symbol of each unit.
     */
    @Test
    void format_whenBigDecimalAndUnit_returnsValueAndSymbol() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));

        assertEquals("5,5 ºC", formatter.format(new BigDecimal(VALUE), TemperatureUnit.CELSIUS));
        assertEquals("5,5 ºF", formatter.format(new BigDecimal(VALUE), TemperatureUnit.FAHRENHEIT));
        assertEquals("5,5 K", formatter.format(new BigDecimal(VALUE), TemperatureUnit.KELVIN));
    }

    /**
     * Checks that a BigDecimal value is formatted into a buffer with the symbol of each unit.
     */
    @Test
    void format_whenBigDecimalUnitAndBuffer_appendsValueAndSymbol() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));

        final var buffer1 = new StringBuffer();
        assertEquals("5,5 ºC", formatter.format(new BigDecimal(VALUE), TemperatureUnit.CELSIUS, buffer1,
                new FieldPosition(0)).toString());

        final var buffer2 = new StringBuffer();
        assertEquals("5,5 ºF", formatter.format(new BigDecimal(VALUE), TemperatureUnit.FAHRENHEIT, buffer2,
                new FieldPosition(0)).toString());

        final var buffer3 = new StringBuffer();
        assertEquals("5,5 K", formatter.format(new BigDecimal(VALUE), TemperatureUnit.KELVIN, buffer3,
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a double value is formatted with the symbol of each unit.
     */
    @Test
    void format_whenDoubleAndUnit_returnsValueAndSymbol() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));

        assertEquals("5,5 ºC", formatter.format(VALUE, TemperatureUnit.CELSIUS));
        assertEquals("5,5 ºF", formatter.format(VALUE, TemperatureUnit.FAHRENHEIT));
        assertEquals("5,5 K", formatter.format(VALUE, TemperatureUnit.KELVIN));
    }

    /**
     * Checks that a double value is formatted into a buffer with the symbol of each unit.
     */
    @Test
    void format_whenDoubleUnitAndBuffer_appendsValueAndSymbol() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));

        final var buffer1 = new StringBuffer();
        assertEquals("5,5 ºC", formatter.format(VALUE, TemperatureUnit.CELSIUS, buffer1,
                new FieldPosition(0)).toString());

        final var buffer2 = new StringBuffer();
        assertEquals("5,5 ºF", formatter.format(VALUE, TemperatureUnit.FAHRENHEIT, buffer2,
                new FieldPosition(0)).toString());

        final var buffer3 = new StringBuffer();
        assertEquals("5,5 K", formatter.format(VALUE, TemperatureUnit.KELVIN, buffer3,
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a temperature is formatted with the symbol of its unit.
     */
    @Test
    void format_whenTemperature_returnsValueAndSymbol() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));

        assertEquals("5,5 K", formatter.format(new Temperature(VALUE, TemperatureUnit.KELVIN)));
        assertEquals("5,5 ºF", formatter.format(new Temperature(VALUE, TemperatureUnit.FAHRENHEIT)));
        assertEquals("5,5 ºC", formatter.format(new Temperature(VALUE, TemperatureUnit.CELSIUS)));
    }

    /**
     * Checks that a temperature is formatted into a buffer with the symbol of its unit.
     */
    @Test
    void format_whenTemperatureAndBuffer_appendsValueAndSymbol() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));

        final var buffer1 = new StringBuffer();
        assertEquals("5,5 K", formatter.format(new Temperature(VALUE, TemperatureUnit.KELVIN), buffer1,
                new FieldPosition(0)).toString());

        final var buffer2 = new StringBuffer();
        assertEquals("5,5 ºF", formatter.format(new Temperature(VALUE, TemperatureUnit.FAHRENHEIT), buffer2,
                new FieldPosition(0)).toString());

        final var buffer3 = new StringBuffer();
        assertEquals("5,5 ºC", formatter.format(new Temperature(VALUE, TemperatureUnit.CELSIUS), buffer3,
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a BigDecimal value is formatted and converted for the formatter locale.
     */
    @Test
    void formatAndConvert_whenBigDecimal_returnsFormattedValue() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals(formatter.format(VALUE, TemperatureUnit.CELSIUS),
                formatter.formatAndConvert(new BigDecimal(VALUE), TemperatureUnit.CELSIUS));
        assertEquals(formatter.format(VALUE, TemperatureUnit.FAHRENHEIT),
                formatter.formatAndConvert(new BigDecimal(VALUE), TemperatureUnit.FAHRENHEIT));
        assertEquals(formatter.format(VALUE, TemperatureUnit.KELVIN),
                formatter.formatAndConvert(new BigDecimal(VALUE), TemperatureUnit.KELVIN));
    }

    /**
     * Checks that a double value is formatted and converted for the formatter locale.
     */
    @Test
    void formatAndConvert_whenDouble_returnsFormattedValue() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals(formatter.format(VALUE, TemperatureUnit.CELSIUS),
                formatter.formatAndConvert(VALUE, TemperatureUnit.CELSIUS));
        assertEquals(formatter.format(VALUE, TemperatureUnit.FAHRENHEIT),
                formatter.formatAndConvert(VALUE, TemperatureUnit.FAHRENHEIT));
        assertEquals(formatter.format(VALUE, TemperatureUnit.KELVIN),
                formatter.formatAndConvert(VALUE, TemperatureUnit.KELVIN));
    }

    /**
     * Checks that a temperature is formatted and converted for the formatter locale.
     */
    @Test
    void formatAndConvert_whenTemperature_returnsFormattedValue() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 K", formatter.formatAndConvert(new Temperature(VALUE, TemperatureUnit.KELVIN)));
        assertEquals("5,5 ºF", formatter.formatAndConvert(new Temperature(VALUE, TemperatureUnit.FAHRENHEIT)));
        assertEquals("5,5 ºC", formatter.formatAndConvert(new Temperature(VALUE, TemperatureUnit.CELSIUS)));
    }

    /**
     * Checks that a BigDecimal value is formatted and converted for the provided unit system.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndUnitSystem_returnsFormattedValue() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals(formatter.format(VALUE, TemperatureUnit.CELSIUS),
                formatter.formatAndConvert(new BigDecimal(VALUE), TemperatureUnit.CELSIUS, UnitSystem.METRIC));
        assertEquals(formatter.format(VALUE, TemperatureUnit.FAHRENHEIT),
                formatter.formatAndConvert(new BigDecimal(VALUE), TemperatureUnit.FAHRENHEIT, UnitSystem.IMPERIAL));
        assertEquals(formatter.format(VALUE, TemperatureUnit.KELVIN),
                formatter.formatAndConvert(new BigDecimal(VALUE), TemperatureUnit.KELVIN, UnitSystem.METRIC));
    }

    /**
     * Checks that a double value is formatted and converted for the provided unit system.
     */
    @Test
    void formatAndConvert_whenDoubleAndUnitSystem_returnsFormattedValue() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals(formatter.format(VALUE, TemperatureUnit.CELSIUS),
                formatter.formatAndConvert(VALUE, TemperatureUnit.CELSIUS, UnitSystem.METRIC));
        assertEquals(formatter.format(VALUE, TemperatureUnit.FAHRENHEIT),
                formatter.formatAndConvert(VALUE, TemperatureUnit.FAHRENHEIT, UnitSystem.IMPERIAL));
        assertEquals(formatter.format(VALUE, TemperatureUnit.KELVIN),
                formatter.formatAndConvert(VALUE, TemperatureUnit.KELVIN, UnitSystem.METRIC));
    }

    /**
     * Checks that a temperature is formatted and converted for the provided unit system.
     */
    @Test
    void formatAndConvert_whenTemperatureAndUnitSystem_returnsFormattedValue() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 K", formatter.formatAndConvert(new Temperature(VALUE, TemperatureUnit.KELVIN),
                UnitSystem.METRIC));
        assertEquals("5,5 ºF", formatter.formatAndConvert(new Temperature(VALUE, TemperatureUnit.FAHRENHEIT),
                UnitSystem.IMPERIAL));
        assertEquals("5,5 ºC", formatter.formatAndConvert(new Temperature(VALUE, TemperatureUnit.CELSIUS),
                UnitSystem.METRIC));
    }

    /**
     * Checks that the available locales are those of the number format.
     */
    @Test
    void getAvailableLocales_whenCalled_returnsNumberFormatLocales() {
        final var locales = TemperatureFormatter.getAvailableLocales();
        assertArrayEquals(locales, NumberFormat.getAvailableLocales());
    }

    /**
     * Checks that the default MaximumFractionDigits is that of the number format.
     */
    @Test
    void getMaximumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new TemperatureFormatter();

        assertEquals(formatter.getMaximumFractionDigits(), NumberFormat.getInstance().getMaximumFractionDigits());
    }

    /**
     * Checks that a new MaximumFractionDigits replaces the default one.
     */
    @Test
    void setMaximumFractionDigits_whenValue_updatesValue() {
        final var formatter = new TemperatureFormatter();

        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumFractionDigits());
    }

    /**
     * Checks that the default MaximumIntegerDigits is that of the number format.
     */
    @Test
    void getMaximumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new TemperatureFormatter();

        assertEquals(formatter.getMaximumIntegerDigits(), NumberFormat.getInstance().getMaximumIntegerDigits());
    }

    /**
     * Checks that a new MaximumIntegerDigits replaces the default one.
     */
    @Test
    void setMaximumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new TemperatureFormatter();

        formatter.setMaximumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumIntegerDigits());
    }

    /**
     * Checks that the default MinimumFractionDigits is that of the number format.
     */
    @Test
    void getMinimumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new TemperatureFormatter();

        assertEquals(formatter.getMinimumFractionDigits(), NumberFormat.getInstance().getMinimumFractionDigits());
    }

    /**
     * Checks that a new MinimumFractionDigits replaces the default one.
     */
    @Test
    void setMinimumFractionDigits_whenValue_updatesValue() {
        final var formatter = new TemperatureFormatter();

        formatter.setMinimumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumFractionDigits());
    }

    /**
     * Checks that the default MinimumIntegerDigits is that of the number format.
     */
    @Test
    void getMinimumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new TemperatureFormatter();

        assertEquals(formatter.getMinimumIntegerDigits(), NumberFormat.getInstance().getMinimumIntegerDigits());
    }

    /**
     * Checks that a new MinimumIntegerDigits replaces the default one.
     */
    @Test
    void setMinimumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new TemperatureFormatter();

        formatter.setMinimumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumIntegerDigits());
    }

    /**
     * Checks that the default rounding mode is that of the number format.
     */
    @Test
    void getRoundingMode_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new TemperatureFormatter();

        assertEquals(formatter.getRoundingMode(), NumberFormat.getInstance().getRoundingMode());
    }

    /**
     * Checks that a new rounding mode replaces the default one.
     */
    @Test
    void setRoundingMode_whenValue_updatesValue() {
        final var formatter = new TemperatureFormatter();

        formatter.setRoundingMode(RoundingMode.UNNECESSARY);

        assertEquals(RoundingMode.UNNECESSARY, formatter.getRoundingMode());
    }

    /**
     * Checks that the default grouping flag is that of the number format.
     */
    @Test
    void isGroupingUsed_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new TemperatureFormatter();

        assertEquals(formatter.isGroupingUsed(), NumberFormat.getInstance().isGroupingUsed());
    }

    /**
     * Checks that toggling the grouping flag updates it.
     */
    @Test
    void setGroupingUsed_whenToggled_updatesValue() {
        final var formatter = new TemperatureFormatter();

        formatter.setGroupingUsed(!formatter.isGroupingUsed());

        assertEquals(formatter.isGroupingUsed(), !NumberFormat.getInstance().isGroupingUsed());
    }

    /**
     * Checks that the default parse integer only flag is that of the number format.
     */
    @Test
    void isParseIntegerOnly_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new TemperatureFormatter();

        assertEquals(formatter.isParseIntegerOnly(), NumberFormat.getInstance().isParseIntegerOnly());
    }

    /**
     * Checks that toggling the parse integer only flag updates it.
     */
    @Test
    void setParseIntegerOnly_whenToggled_updatesValue() {
        final var formatter = new TemperatureFormatter();

        formatter.setParseIntegerOnly(!formatter.isParseIntegerOnly());

        assertEquals(!NumberFormat.getInstance().isParseIntegerOnly(), formatter.isParseIntegerOnly());
    }

    /**
     * Checks that the default value and unit pattern is returned.
     */
    @Test
    void getValueAndUnitFormatPattern_whenDefault_returnsDefaultPattern() {
        final var formatter = new TemperatureFormatter();

        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a new value and unit pattern replaces the default one.
     */
    @Test
    void setValueAndUnitFormatPattern_whenPattern_updatesPattern() {
        final var formatter = new TemperatureFormatter();

        formatter.setValueAndUnitFormatPattern("{0}{1}");

        assertEquals("{0}{1}", formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null pattern is rejected.
     */
    @Test
    void setValueAndUnitFormatPattern_whenNullPattern_throwsIllegalArgumentException() {
        final var formatter = new TemperatureFormatter();

        assertThrows(IllegalArgumentException.class, () -> formatter.setValueAndUnitFormatPattern(null));
    }

    /**
     * Checks that a metric locale yields the metric unit system.
     */
    @Test
    void getUnitSystem_whenMetricLocale_returnsMetric() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem());
    }

    /**
     * Checks that an imperial locale yields the imperial unit system.
     */
    @Test
    void getUnitSystem_whenImperialLocale_returnsImperial() {
        final var formatter = new TemperatureFormatter(new Locale("en", "US"));

        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem());
    }

    /**
     * Checks that known unit symbols, with or without trailing space, are valid.
     */
    @Test
    void isValidUnit_whenKnownSymbol_returnsTrue() {
        final var formatter = new TemperatureFormatter();

        assertTrue(formatter.isValidUnit("ºC"));
        assertTrue(formatter.isValidUnit("ºC "));

        assertTrue(formatter.isValidUnit("ºF"));
        assertTrue(formatter.isValidUnit("ºF "));

        assertTrue(formatter.isValidUnit("K"));
        assertTrue(formatter.isValidUnit("K "));
    }

    /**
     * Checks that an unknown unit symbol is not valid.
     */
    @Test
    void isValidUnit_whenUnknownSymbol_returnsFalse() {
        final var formatter = new TemperatureFormatter();

        assertFalse(formatter.isValidUnit("w"));
    }

    /**
     * Checks that measurements with a known unit are valid.
     */
    @Test
    void isValidMeasurement_whenKnownUnit_returnsTrue() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isValidMeasurement("5,5 ºC"));
        assertTrue(formatter.isValidMeasurement("5,5 ºF"));
        assertTrue(formatter.isValidMeasurement("5,5 K"));
    }

    /**
     * Checks that a text without a known measurement is not valid.
     */
    @Test
    void isValidMeasurement_whenUnknownUnitOrNoValue_returnsFalse() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isValidMeasurement("m"));
    }

    /**
     * Checks that metric units are detected in a text and imperial ones are not.
     */
    @Test
    void isMetricUnit_whenText_detectsMetricUnits() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isMetricUnit("5,5 ºC"));
        assertTrue(formatter.isMetricUnit("5,5 K"));
        assertFalse(formatter.isMetricUnit("5,5 ºF"));
    }

    /**
     * Checks that imperial units are detected in a text and metric ones are not.
     */
    @Test
    void isImperialUnit_whenText_detectsImperialUnits() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isImperialUnit("5,5 ºC"));
        assertFalse(formatter.isImperialUnit("5,5 K"));
        assertTrue(formatter.isImperialUnit("5,5 ºF"));
    }

    /**
     * Checks that the unit system is found from a text with a known unit.
     */
    @Test
    void getUnitSystem_whenKnownUnitText_returnsUnitSystem() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 ºC"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 K"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 ºF"));
    }

    /**
     * Checks that a text with a known unit is parsed into a temperature.
     */
    @Test
    void parse_whenKnownUnitText_returnsTemperature() throws ParseException, UnknownUnitException {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));

        final var celsius = formatter.parse("5,5 ºC");
        assertEquals(VALUE, celsius.getValue().doubleValue(), 0.0);
        assertEquals(TemperatureUnit.CELSIUS, celsius.getUnit());

        final var fahrenheit = formatter.parse("5,5 ºF");
        assertEquals(VALUE, fahrenheit.getValue().doubleValue(), 0.0);
        assertEquals(TemperatureUnit.FAHRENHEIT, fahrenheit.getUnit());

        final var kelvin = formatter.parse("5,5 K");
        assertEquals(VALUE, kelvin.getValue().doubleValue(), 0.0);
        assertEquals(TemperatureUnit.KELVIN, kelvin.getUnit());
    }

    /**
     * Checks that a text with an unknown unit is rejected.
     */
    @Test
    void parse_whenUnknownUnit_throwsUnknownUnitException() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));

        assertThrows(UnknownUnitException.class, () -> formatter.parse("5,5 s"));
    }

    /**
     * Checks that a text without a value is rejected.
     */
    @Test
    void parse_whenNoValue_throwsParseException() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));

        assertThrows(ParseException.class, () -> formatter.parse("m"));
    }

    /**
     * Checks that the unit is found in a text with a known unit.
     */
    @Test
    void findUnit_whenKnownUnitText_returnsUnit() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));

        assertEquals(TemperatureUnit.CELSIUS, formatter.findUnit("5,5 ºC"));
        assertEquals(TemperatureUnit.FAHRENHEIT, formatter.findUnit("5,5 ºF"));
        assertEquals(TemperatureUnit.KELVIN, formatter.findUnit("5,5 K"));
    }

    /**
     * Checks that no unit is found in a text with an unknown unit.
     */
    @Test
    void findUnit_whenUnknownUnitText_returnsNull() {
        final var formatter = new TemperatureFormatter(new Locale("es", "ES"));

        assertNull(formatter.findUnit("5,5 s"));
    }

    /**
     * Checks that every unit maps to its symbol.
     */
    @Test
    void getUnitSymbol_whenValidUnit_returnsSymbol() {
        final var formatter = new TemperatureFormatter();

        assertEquals(TemperatureFormatter.CELSIUS, formatter.getUnitSymbol(TemperatureUnit.CELSIUS));
        assertEquals(TemperatureFormatter.FAHRENHEIT, formatter.getUnitSymbol(TemperatureUnit.FAHRENHEIT));
        assertEquals(TemperatureFormatter.KELVIN, formatter.getUnitSymbol(TemperatureUnit.KELVIN));
    }
}
