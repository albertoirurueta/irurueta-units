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
 * Unit tests for {@link WeightFormatter}.
 */
class WeightFormatterTest {

    /**
     * Value used when formatting and parsing weights.
     */
    private static final double VALUE = 5.5;

    /**
     * Value in picograms that is converted to nanograms.
     */
    private static final double PICOGRAMS_AS_NANOGRAMS = 5000.50;

    /**
     * Value in picograms that is converted to micrograms.
     */
    private static final double PICOGRAMS_AS_MICROGRAMS = 5000000.50;

    /**
     * Value in picograms that is converted to milligrams.
     */
    private static final double PICOGRAMS_AS_MILLIGRAMS = 5000000000.50;

    /**
     * Value in picograms that is converted to grams.
     */
    private static final double PICOGRAMS_AS_GRAMS = 5000000000000.50;

    /**
     * Value in picograms that is converted to kilograms.
     */
    private static final double PICOGRAMS_AS_KILOGRAMS = 5000000000000000.50;

    /**
     * Value in picograms that is converted to tonnes.
     */
    private static final double PICOGRAMS_AS_TONNES = 5000000000000000000.50;

    /**
     * Value in picograms that is converted to megatonnes.
     */
    private static final double PICOGRAMS_AS_MEGATONNES = 5000000000000000000000000.50;

    /**
     * Arbitrary value to be formatted.
     */
    private static final double SAMPLE_VALUE = 0.5;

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
        final var formatter = new WeightFormatter();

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
        final var formatter = new WeightFormatter(locale);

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
        assertThrows(IllegalArgumentException.class, () -> new WeightFormatter((Locale) null));
    }

    /**
     * Checks that the copy constructor copies the configuration of the source formatter.
     */
    @Test
    void constructor_whenFormatter_copiesFormatter() {
        final var locale = new Locale("es", "ES");
        final var formatter = new WeightFormatter(locale);
        final var formatter2 = new WeightFormatter(formatter);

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
     * Checks that a null source formatter is rejected by the copy constructor.
     */
    @Test
    void constructor_whenNullFormatter_throwsNullPointerException() {
        //noinspection DataFlowIssue
        assertThrows(NullPointerException.class, () -> new WeightFormatter((WeightFormatter) null));
    }

    /**
     * Checks that a clone is an equal but different instance.
     */
    @Test
    void clone_whenNewFormatter_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new WeightFormatter();
        final var formatter2 = (WeightFormatter) formatter1.clone();

        assertNotSame(formatter1, formatter2);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that a clone made after initializing the internal number format is an equal but different instance.
     */
    @Test
    void clone_whenNumberFormatInitialized_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new WeightFormatter();

        assertNotNull(formatter1.format(SAMPLE_VALUE, WeightUnit.GRAM, new StringBuffer(), new FieldPosition(0)));
        final var formatter3 = (WeightFormatter) formatter1.clone();

        assertNotSame(formatter1, formatter3);
        assertEquals(formatter1, formatter3);
    }

    /**
     * Checks that formatters with the same locale are equal.
     */
    @Test
    void equals_whenSameLocale_returnsTrue() {
        final var formatter1 = new WeightFormatter(Locale.ENGLISH);
        final var formatter2 = new WeightFormatter(Locale.ENGLISH);

        //noinspection EqualsWithItself
        assertEquals(formatter1, formatter1);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that formatters with different locales are not equal.
     */
    @Test
    void equals_whenDifferentLocale_returnsFalse() {
        final var formatter1 = new WeightFormatter(Locale.ENGLISH);
        final var formatter3 = new WeightFormatter(Locale.FRENCH);

        assertNotEquals(formatter1, formatter3);
    }

    /**
     * Checks that a formatter is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var formatter1 = new WeightFormatter(Locale.ENGLISH);

        assertNotEquals(formatter1, new Object());
        assertNotEquals(null, formatter1);
    }

    /**
     * Checks that formatters with the same locale have the same hash code.
     */
    @Test
    void hashCode_whenSameLocale_returnsSameHashCode() {
        final var formatter1 = new WeightFormatter(Locale.ENGLISH);
        final var formatter2 = new WeightFormatter(Locale.ENGLISH);

        assertEquals(formatter1.hashCode(), formatter1.hashCode());
        assertEquals(formatter1.hashCode(), formatter2.hashCode());
    }

    /**
     * Checks that formatters with different locales have different hash codes.
     */
    @Test
    void hashCode_whenDifferentLocale_returnsDifferentHashCode() {
        final var formatter1 = new WeightFormatter(Locale.ENGLISH);
        final var formatter3 = new WeightFormatter(Locale.FRENCH);

        assertNotEquals(formatter1.hashCode(), formatter3.hashCode());
    }

    /**
     * Checks that a BigDecimal value is formatted with every unit symbol.
     */
    @Test
    void format_whenBigDecimalAndUnit_returnsValueAndSymbol() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));

        assertEquals("5,5 pg", formatter.format(new BigDecimal(VALUE), WeightUnit.PICOGRAM));
        assertEquals("5,5 ng", formatter.format(new BigDecimal(VALUE), WeightUnit.NANOGRAM));
        assertEquals("5,5 µg", formatter.format(new BigDecimal(VALUE), WeightUnit.MICROGRAM));
        assertEquals("5,5 mg", formatter.format(new BigDecimal(VALUE), WeightUnit.MILLIGRAM));
        assertEquals("5,5 g", formatter.format(new BigDecimal(VALUE), WeightUnit.GRAM));
        assertEquals("5,5 Kg", formatter.format(new BigDecimal(VALUE), WeightUnit.KILOGRAM));
        assertEquals("5,5 t", formatter.format(new BigDecimal(VALUE), WeightUnit.TONNE));
        assertEquals("5,5 Mt", formatter.format(new BigDecimal(VALUE), WeightUnit.MEGATONNE));
        assertEquals("5,5 ton", formatter.format(new BigDecimal(VALUE), WeightUnit.US_TON));
        assertEquals("5,5 ton", formatter.format(new BigDecimal(VALUE), WeightUnit.UK_TON));
        assertEquals("5,5 lb", formatter.format(new BigDecimal(VALUE), WeightUnit.POUND));
        assertEquals("5,5 oz", formatter.format(new BigDecimal(VALUE), WeightUnit.OUNCE));
    }

    /**
     * Checks that a BigDecimal value is formatted into a buffer with every unit symbol.
     */
    @Test
    void format_whenBigDecimalUnitAndBuffer_appendsValueAndSymbol() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));

        assertEquals("5,5 pg", formatter.format(new BigDecimal(VALUE), WeightUnit.PICOGRAM,
                new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ng", formatter.format(new BigDecimal(VALUE), WeightUnit.NANOGRAM,
                new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 µg", formatter.format(new BigDecimal(VALUE), WeightUnit.MICROGRAM,
                new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 mg", formatter.format(new BigDecimal(VALUE), WeightUnit.MILLIGRAM,
                new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 g", formatter.format(new BigDecimal(VALUE), WeightUnit.GRAM,
                new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 Kg", formatter.format(new BigDecimal(VALUE), WeightUnit.KILOGRAM,
                new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 t", formatter.format(new BigDecimal(VALUE), WeightUnit.TONNE,
                new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 Mt", formatter.format(new BigDecimal(VALUE), WeightUnit.MEGATONNE,
                new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ton", formatter.format(new BigDecimal(VALUE), WeightUnit.US_TON,
                new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ton", formatter.format(new BigDecimal(VALUE), WeightUnit.UK_TON,
                new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 lb", formatter.format(new BigDecimal(VALUE), WeightUnit.POUND,
                new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 oz", formatter.format(new BigDecimal(VALUE), WeightUnit.OUNCE,
                new StringBuffer(),
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a primitive value is formatted with every unit symbol.
     */
    @Test
    void format_whenDoubleAndUnit_returnsValueAndSymbol() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));

        assertEquals("5,5 pg", formatter.format(VALUE, WeightUnit.PICOGRAM));
        assertEquals("5,5 ng", formatter.format(VALUE, WeightUnit.NANOGRAM));
        assertEquals("5,5 µg", formatter.format(VALUE, WeightUnit.MICROGRAM));
        assertEquals("5,5 mg", formatter.format(VALUE, WeightUnit.MILLIGRAM));
        assertEquals("5,5 g", formatter.format(VALUE, WeightUnit.GRAM));
        assertEquals("5,5 Kg", formatter.format(VALUE, WeightUnit.KILOGRAM));
        assertEquals("5,5 t", formatter.format(VALUE, WeightUnit.TONNE));
        assertEquals("5,5 Mt", formatter.format(VALUE, WeightUnit.MEGATONNE));
        assertEquals("5,5 ton", formatter.format(VALUE, WeightUnit.US_TON));
        assertEquals("5,5 ton", formatter.format(VALUE, WeightUnit.UK_TON));
        assertEquals("5,5 lb", formatter.format(VALUE, WeightUnit.POUND));
        assertEquals("5,5 oz", formatter.format(VALUE, WeightUnit.OUNCE));
    }

    /**
     * Checks that a primitive value is formatted into a buffer with every unit symbol.
     */
    @Test
    void format_whenDoubleUnitAndBuffer_appendsValueAndSymbol() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));

        assertEquals("5,5 pg", formatter.format(VALUE, WeightUnit.PICOGRAM, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ng", formatter.format(VALUE, WeightUnit.NANOGRAM, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 µg", formatter.format(VALUE, WeightUnit.MICROGRAM, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 mg", formatter.format(VALUE, WeightUnit.MILLIGRAM, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 g", formatter.format(VALUE, WeightUnit.GRAM, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 Kg", formatter.format(VALUE, WeightUnit.KILOGRAM, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 t", formatter.format(VALUE, WeightUnit.TONNE, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 Mt", formatter.format(VALUE, WeightUnit.MEGATONNE, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ton", formatter.format(VALUE, WeightUnit.US_TON, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ton", formatter.format(VALUE, WeightUnit.UK_TON, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 lb", formatter.format(VALUE, WeightUnit.POUND, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 oz", formatter.format(VALUE, WeightUnit.OUNCE, new StringBuffer(),
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a weight is formatted with every unit symbol.
     */
    @Test
    void format_whenWeight_returnsValueAndSymbol() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));

        assertEquals("5,5 pg", formatter.format(new Weight(VALUE, WeightUnit.PICOGRAM)));
        assertEquals("5,5 ng", formatter.format(new Weight(VALUE, WeightUnit.NANOGRAM)));
        assertEquals("5,5 µg", formatter.format(new Weight(VALUE, WeightUnit.MICROGRAM)));
        assertEquals("5,5 mg", formatter.format(new Weight(VALUE, WeightUnit.MILLIGRAM)));
        assertEquals("5,5 g", formatter.format(new Weight(VALUE, WeightUnit.GRAM)));
        assertEquals("5,5 Kg", formatter.format(new Weight(VALUE, WeightUnit.KILOGRAM)));
        assertEquals("5,5 t", formatter.format(new Weight(VALUE, WeightUnit.TONNE)));
        assertEquals("5,5 Mt", formatter.format(new Weight(VALUE, WeightUnit.MEGATONNE)));
        assertEquals("5,5 ton", formatter.format(new Weight(VALUE, WeightUnit.US_TON)));
        assertEquals("5,5 ton", formatter.format(new Weight(VALUE, WeightUnit.UK_TON)));
        assertEquals("5,5 lb", formatter.format(new Weight(VALUE, WeightUnit.POUND)));
        assertEquals("5,5 oz", formatter.format(new Weight(VALUE, WeightUnit.OUNCE)));
    }

    /**
     * Checks that a weight is formatted into a buffer with every unit symbol.
     */
    @Test
    void format_whenWeightAndBuffer_appendsValueAndSymbol() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));

        assertEquals("5,5 pg", formatter.format(new Weight(VALUE, WeightUnit.PICOGRAM), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ng", formatter.format(new Weight(VALUE, WeightUnit.NANOGRAM), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 µg", formatter.format(new Weight(VALUE, WeightUnit.MICROGRAM), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 mg", formatter.format(new Weight(VALUE, WeightUnit.MILLIGRAM), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 g", formatter.format(new Weight(VALUE, WeightUnit.GRAM), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 Kg", formatter.format(new Weight(VALUE, WeightUnit.KILOGRAM), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 t", formatter.format(new Weight(VALUE, WeightUnit.TONNE), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 Mt", formatter.format(new Weight(VALUE, WeightUnit.MEGATONNE), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ton", formatter.format(new Weight(VALUE, WeightUnit.US_TON), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ton", formatter.format(new Weight(VALUE, WeightUnit.UK_TON), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 lb", formatter.format(new Weight(VALUE, WeightUnit.POUND), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 oz", formatter.format(new Weight(VALUE, WeightUnit.OUNCE), new StringBuffer(),
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a BigDecimal measurement is converted to the best metric unit for a metric locale.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndMetricLocale_returnsMetricValue() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 pg", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.PICOGRAM));
        assertEquals("5 ng", formatter.formatAndConvert(new BigDecimal("5000.50"), WeightUnit.PICOGRAM));
        assertEquals("5 µg", formatter.formatAndConvert(new BigDecimal("5000000.50"), WeightUnit.PICOGRAM));
        assertEquals("5 mg", formatter.formatAndConvert(new BigDecimal("5000000000.50"), WeightUnit.PICOGRAM));
        assertEquals("5 g", formatter.formatAndConvert(new BigDecimal("5000000000000.50"), WeightUnit.PICOGRAM));
        assertEquals("5 Kg", formatter.formatAndConvert(new BigDecimal("5000000000000000.50"), WeightUnit.PICOGRAM));
        assertEquals("5 t", formatter.formatAndConvert(new BigDecimal("5000000000000000000.50"), WeightUnit.PICOGRAM));
        assertEquals("5 Mt", formatter.formatAndConvert(new BigDecimal("5000000000000000000000000.50"),
                WeightUnit.PICOGRAM));
        assertEquals("5,5 ng", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.NANOGRAM));
        assertEquals("5,5 µg", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.MICROGRAM));
        assertEquals("5,5 mg", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.MILLIGRAM));
        assertEquals("5,5 g", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.GRAM));
        assertEquals("5,5 Kg", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.KILOGRAM));
        assertEquals("5,5 t", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.TONNE));
        assertEquals("5,5 Mt", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.MEGATONNE));
        assertEquals("4,99 t", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.US_TON));
        assertEquals("5,59 t", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.UK_TON));
        assertEquals("2,49 Kg", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.POUND));
        assertEquals("155,92 g", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.OUNCE));
    }

    /**
     * Checks that a BigDecimal measurement is converted to the best imperial unit for an imperial locale.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndImperialLocale_returnsImperialValue() {
        final var formatter = new WeightFormatter(new Locale("en", "US"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0 oz", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.NANOGRAM));
        assertEquals("0 oz", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.MICROGRAM));
        assertEquals("0 oz", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.MILLIGRAM));
        assertEquals("0.19 oz", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.GRAM));
        assertEquals("12.13 lb", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.KILOGRAM));
        assertEquals("6.06 ton", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.TONNE));
        assertEquals("6,063,947.08 ton", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.MEGATONNE));
        assertEquals("5.5 ton", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.US_TON));
        assertEquals("6.16 ton", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.UK_TON));
        assertEquals("5.5 lb", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.POUND));
        assertEquals("5.5 oz", formatter.formatAndConvert(new BigDecimal("5.50"), WeightUnit.OUNCE));
    }

    /**
     * Checks that a Double measurement is converted to the best metric unit for a metric locale.
     */
    @Test
    void formatAndConvert_whenDoubleAndMetricLocale_returnsMetricValue() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 pg", formatter.formatAndConvert(VALUE, WeightUnit.PICOGRAM));
        assertEquals("5 ng", formatter.formatAndConvert(PICOGRAMS_AS_NANOGRAMS, WeightUnit.PICOGRAM));
        assertEquals("5 µg", formatter.formatAndConvert(PICOGRAMS_AS_MICROGRAMS, WeightUnit.PICOGRAM));
        assertEquals("5 mg", formatter.formatAndConvert(PICOGRAMS_AS_MILLIGRAMS, WeightUnit.PICOGRAM));
        assertEquals("5 g", formatter.formatAndConvert(PICOGRAMS_AS_GRAMS, WeightUnit.PICOGRAM));
        assertEquals("5 Kg", formatter.formatAndConvert(PICOGRAMS_AS_KILOGRAMS, WeightUnit.PICOGRAM));
        assertEquals("5 t", formatter.formatAndConvert(PICOGRAMS_AS_TONNES, WeightUnit.PICOGRAM));
        assertEquals("5 Mt", formatter.formatAndConvert(PICOGRAMS_AS_MEGATONNES, WeightUnit.PICOGRAM));
        assertEquals("5,5 ng", formatter.formatAndConvert(VALUE, WeightUnit.NANOGRAM));
        assertEquals("5,5 µg", formatter.formatAndConvert(VALUE, WeightUnit.MICROGRAM));
        assertEquals("5,5 mg", formatter.formatAndConvert(VALUE, WeightUnit.MILLIGRAM));
        assertEquals("5,5 g", formatter.formatAndConvert(VALUE, WeightUnit.GRAM));
        assertEquals("5,5 Kg", formatter.formatAndConvert(VALUE, WeightUnit.KILOGRAM));
        assertEquals("5,5 t", formatter.formatAndConvert(VALUE, WeightUnit.TONNE));
        assertEquals("5,5 Mt", formatter.formatAndConvert(VALUE, WeightUnit.MEGATONNE));
        assertEquals("4,99 t", formatter.formatAndConvert(VALUE, WeightUnit.US_TON));
        assertEquals("5,59 t", formatter.formatAndConvert(VALUE, WeightUnit.UK_TON));
        assertEquals("2,49 Kg", formatter.formatAndConvert(VALUE, WeightUnit.POUND));
        assertEquals("155,92 g", formatter.formatAndConvert(VALUE, WeightUnit.OUNCE));
    }

    /**
     * Checks that a Double measurement is converted to the best imperial unit for an imperial locale.
     */
    @Test
    void formatAndConvert_whenDoubleAndImperialLocale_returnsImperialValue() {
        final var formatter = new WeightFormatter(new Locale("en", "US"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0 oz", formatter.formatAndConvert(VALUE, WeightUnit.NANOGRAM));
        assertEquals("0 oz", formatter.formatAndConvert(VALUE, WeightUnit.MICROGRAM));
        assertEquals("0 oz", formatter.formatAndConvert(VALUE, WeightUnit.MILLIGRAM));
        assertEquals("0.19 oz", formatter.formatAndConvert(VALUE, WeightUnit.GRAM));
        assertEquals("12.13 lb", formatter.formatAndConvert(VALUE, WeightUnit.KILOGRAM));
        assertEquals("6.06 ton", formatter.formatAndConvert(VALUE, WeightUnit.TONNE));
        assertEquals("6,063,947.08 ton", formatter.formatAndConvert(VALUE, WeightUnit.MEGATONNE));
        assertEquals("5.5 ton", formatter.formatAndConvert(VALUE, WeightUnit.US_TON));
        assertEquals("6.16 ton", formatter.formatAndConvert(VALUE, WeightUnit.UK_TON));
        assertEquals("5.5 lb", formatter.formatAndConvert(VALUE, WeightUnit.POUND));
        assertEquals("5.5 oz", formatter.formatAndConvert(VALUE, WeightUnit.OUNCE));
    }

    /**
     * Checks that a Weight measurement is converted to the best metric unit for a metric locale.
     */
    @Test
    void formatAndConvert_whenWeightAndMetricLocale_returnsMetricValue() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 pg", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.PICOGRAM)));
        assertEquals("5 ng", formatter.formatAndConvert(new Weight(PICOGRAMS_AS_NANOGRAMS, WeightUnit.PICOGRAM)));
        assertEquals("5 µg", formatter.formatAndConvert(new Weight(PICOGRAMS_AS_MICROGRAMS, WeightUnit.PICOGRAM)));
        assertEquals("5 mg", formatter.formatAndConvert(new Weight(PICOGRAMS_AS_MILLIGRAMS, WeightUnit.PICOGRAM)));
        assertEquals("5 g", formatter.formatAndConvert(new Weight(PICOGRAMS_AS_GRAMS, WeightUnit.PICOGRAM)));
        assertEquals("5 Kg", formatter.formatAndConvert(new Weight(PICOGRAMS_AS_KILOGRAMS, WeightUnit.PICOGRAM)));
        assertEquals("5 t", formatter.formatAndConvert(new Weight(PICOGRAMS_AS_TONNES, WeightUnit.PICOGRAM)));
        assertEquals("5 Mt", formatter.formatAndConvert(new Weight(PICOGRAMS_AS_MEGATONNES, WeightUnit.PICOGRAM)));
        assertEquals("5,5 ng", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.NANOGRAM)));
        assertEquals("5,5 µg", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.MICROGRAM)));
        assertEquals("5,5 mg", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.MILLIGRAM)));
        assertEquals("5,5 g", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.GRAM)));
        assertEquals("5,5 Kg", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.KILOGRAM)));
        assertEquals("5,5 t", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.TONNE)));
        assertEquals("5,5 Mt", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.MEGATONNE)));
        assertEquals("4,99 t", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.US_TON)));
        assertEquals("5,59 t", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.UK_TON)));
        assertEquals("2,49 Kg", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.POUND)));
        assertEquals("155,92 g", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.OUNCE)));
    }

    /**
     * Checks that a Weight measurement is converted to the best imperial unit for an imperial locale.
     */
    @Test
    void formatAndConvert_whenWeightAndImperialLocale_returnsImperialValue() {
        final var formatter = new WeightFormatter(new Locale("en", "US"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0 oz", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.NANOGRAM)));
        assertEquals("0 oz", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.MICROGRAM)));
        assertEquals("0 oz", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.MILLIGRAM)));
        assertEquals("0.19 oz", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.GRAM)));
        assertEquals("12.13 lb", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.KILOGRAM)));
        assertEquals("6.06 ton", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.TONNE)));
        assertEquals("6,063,947.08 ton", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.MEGATONNE)));
        assertEquals("5.5 ton", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.US_TON)));
        assertEquals("6.16 ton", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.UK_TON)));
        assertEquals("5.5 lb", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.POUND)));
        assertEquals("5.5 oz", formatter.formatAndConvert(new Weight(VALUE, WeightUnit.OUNCE)));
    }

    /**
     * Checks that a BigDecimal measurement is converted to the requested metric system.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndMetricUnitSystem_returnsMetricValue() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 ng", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.NANOGRAM,
                UnitSystem.METRIC));
        assertEquals("5,5 µg", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.MICROGRAM,
                UnitSystem.METRIC));
        assertEquals("5,5 mg", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.MILLIGRAM,
                UnitSystem.METRIC));
        assertEquals("5,5 g", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.GRAM,
                UnitSystem.METRIC));
        assertEquals("5,5 Kg", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.KILOGRAM,
                UnitSystem.METRIC));
        assertEquals("5,5 t", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.TONNE,
                UnitSystem.METRIC));
        assertEquals("5,5 Mt", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.MEGATONNE,
                UnitSystem.METRIC));
        assertEquals("4,99 t", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.US_TON,
                UnitSystem.METRIC));
        assertEquals("5,59 t", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.UK_TON,
                UnitSystem.METRIC));
        assertEquals("2,49 Kg", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.POUND,
                UnitSystem.METRIC));
        assertEquals("155,92 g", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.OUNCE,
                UnitSystem.METRIC));
    }

    /**
     * Checks that a BigDecimal measurement is converted to the requested imperial system.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndImperialUnitSystem_returnsImperialValue() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0 oz", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.NANOGRAM,
                UnitSystem.IMPERIAL));
        assertEquals("0 oz", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.MICROGRAM,
                UnitSystem.IMPERIAL));
        assertEquals("0 oz", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.MILLIGRAM,
                UnitSystem.IMPERIAL));
        assertEquals("0,19 oz", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.GRAM,
                UnitSystem.IMPERIAL));
        assertEquals("12,13 lb", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.KILOGRAM,
                UnitSystem.IMPERIAL));
        assertEquals("6,06 ton", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.TONNE,
                UnitSystem.IMPERIAL));
        assertEquals("6.063.947,08 ton", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.MEGATONNE,
                UnitSystem.IMPERIAL));
        assertEquals("5,5 ton", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.US_TON,
                UnitSystem.IMPERIAL));
        assertEquals("6,16 ton", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.UK_TON,
                UnitSystem.IMPERIAL));
        assertEquals("5,5 lb", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.POUND,
                UnitSystem.IMPERIAL));
        assertEquals("5,5 oz", formatter.formatAndConvert(new BigDecimal("5.50"),
                WeightUnit.OUNCE,
                UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a Double measurement is converted to the requested metric system.
     */
    @Test
    void formatAndConvert_whenDoubleAndMetricUnitSystem_returnsMetricValue() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 ng", formatter.formatAndConvert(VALUE,
                WeightUnit.NANOGRAM,
                UnitSystem.METRIC));
        assertEquals("5,5 µg", formatter.formatAndConvert(VALUE,
                WeightUnit.MICROGRAM,
                UnitSystem.METRIC));
        assertEquals("5,5 mg", formatter.formatAndConvert(VALUE,
                WeightUnit.MILLIGRAM,
                UnitSystem.METRIC));
        assertEquals("5,5 g", formatter.formatAndConvert(VALUE, WeightUnit.GRAM,
                UnitSystem.METRIC));
        assertEquals("5,5 Kg", formatter.formatAndConvert(VALUE,
                WeightUnit.KILOGRAM,
                UnitSystem.METRIC));
        assertEquals("5,5 t", formatter.formatAndConvert(VALUE, WeightUnit.TONNE,
                UnitSystem.METRIC));
        assertEquals("5,5 Mt", formatter.formatAndConvert(VALUE,
                WeightUnit.MEGATONNE,
                UnitSystem.METRIC));
        assertEquals("4,99 t", formatter.formatAndConvert(VALUE, WeightUnit.US_TON,
                UnitSystem.METRIC));
        assertEquals("5,59 t", formatter.formatAndConvert(VALUE, WeightUnit.UK_TON,
                UnitSystem.METRIC));
        assertEquals("2,49 Kg", formatter.formatAndConvert(VALUE, WeightUnit.POUND,
                UnitSystem.METRIC));
        assertEquals("155,92 g", formatter.formatAndConvert(VALUE,
                WeightUnit.OUNCE,
                UnitSystem.METRIC));
    }

    /**
     * Checks that a Double measurement is converted to the requested imperial system.
     */
    @Test
    void formatAndConvert_whenDoubleAndImperialUnitSystem_returnsImperialValue() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0 oz", formatter.formatAndConvert(VALUE,
                WeightUnit.NANOGRAM,
                UnitSystem.IMPERIAL));
        assertEquals("0 oz", formatter.formatAndConvert(VALUE,
                WeightUnit.MICROGRAM,
                UnitSystem.IMPERIAL));
        assertEquals("0 oz", formatter.formatAndConvert(VALUE,
                WeightUnit.MILLIGRAM,
                UnitSystem.IMPERIAL));
        assertEquals("0,19 oz", formatter.formatAndConvert(VALUE,
                WeightUnit.GRAM,
                UnitSystem.IMPERIAL));
        assertEquals("12,13 lb", formatter.formatAndConvert(VALUE,
                WeightUnit.KILOGRAM,
                UnitSystem.IMPERIAL));
        assertEquals("6,06 ton", formatter.formatAndConvert(VALUE,
                WeightUnit.TONNE,
                UnitSystem.IMPERIAL));
        assertEquals("6.063.947,08 ton", formatter.formatAndConvert(VALUE,
                WeightUnit.MEGATONNE,
                UnitSystem.IMPERIAL));
        assertEquals("5,5 ton", formatter.formatAndConvert(VALUE,
                WeightUnit.US_TON,
                UnitSystem.IMPERIAL));
        assertEquals("6,16 ton", formatter.formatAndConvert(VALUE,
                WeightUnit.UK_TON,
                UnitSystem.IMPERIAL));
        assertEquals("5,5 lb", formatter.formatAndConvert(VALUE,
                WeightUnit.POUND,
                UnitSystem.IMPERIAL));
        assertEquals("5,5 oz", formatter.formatAndConvert(VALUE,
                WeightUnit.OUNCE,
                UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a Weight measurement is converted to the requested metric system.
     */
    @Test
    void formatAndConvert_whenWeightAndMetricUnitSystem_returnsMetricValue() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 ng", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.NANOGRAM),
                UnitSystem.METRIC));
        assertEquals("5,5 µg", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.MICROGRAM),
                UnitSystem.METRIC));
        assertEquals("5,5 mg", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.MILLIGRAM),
                UnitSystem.METRIC));
        assertEquals("5,5 g", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.GRAM),
                UnitSystem.METRIC));
        assertEquals("5,5 Kg", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.KILOGRAM),
                UnitSystem.METRIC));
        assertEquals("5,5 t", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.TONNE),
                UnitSystem.METRIC));
        assertEquals("5,5 Mt", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.MEGATONNE),
                UnitSystem.METRIC));
        assertEquals("4,99 t", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.US_TON),
                UnitSystem.METRIC));
        assertEquals("5,59 t", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.UK_TON),
                UnitSystem.METRIC));
        assertEquals("2,49 Kg", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.POUND),
                UnitSystem.METRIC));
        assertEquals("155,92 g", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.OUNCE),
                UnitSystem.METRIC));
    }

    /**
     * Checks that a Weight measurement is converted to the requested imperial system.
     */
    @Test
    void formatAndConvert_whenWeightAndImperialUnitSystem_returnsImperialValue() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0 oz", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.NANOGRAM),
                UnitSystem.IMPERIAL));
        assertEquals("0 oz", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.MICROGRAM),
                UnitSystem.IMPERIAL));
        assertEquals("0 oz", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.MILLIGRAM),
                UnitSystem.IMPERIAL));
        assertEquals("0,19 oz", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.GRAM),
                UnitSystem.IMPERIAL));
        assertEquals("12,13 lb", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.KILOGRAM),
                UnitSystem.IMPERIAL));
        assertEquals("6,06 ton", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.TONNE),
                UnitSystem.IMPERIAL));
        assertEquals("6.063.947,08 ton", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.MEGATONNE),
                UnitSystem.IMPERIAL));
        assertEquals("5,5 ton", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.US_TON),
                UnitSystem.IMPERIAL));
        assertEquals("6,16 ton", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.UK_TON),
                UnitSystem.IMPERIAL));
        assertEquals("5,5 lb", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.POUND),
                UnitSystem.IMPERIAL));
        assertEquals("5,5 oz", formatter.formatAndConvert(new Weight(VALUE,
                WeightUnit.OUNCE),
                UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a BigDecimal measurement is converted to the best metric unit.
     */
    @Test
    void formatAndConvertMetric_whenBigDecimalAndUnit_returnsMetricValue() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 ng", formatter.formatAndConvertMetric(new BigDecimal("5.50"), WeightUnit.NANOGRAM));
        assertEquals("5,5 µg", formatter.formatAndConvertMetric(new BigDecimal("5.50"), WeightUnit.MICROGRAM));
        assertEquals("5,5 mg", formatter.formatAndConvertMetric(new BigDecimal("5.50"), WeightUnit.MILLIGRAM));
        assertEquals("5,5 g", formatter.formatAndConvertMetric(new BigDecimal("5.50"), WeightUnit.GRAM));
        assertEquals("5,5 Kg", formatter.formatAndConvertMetric(new BigDecimal("5.50"), WeightUnit.KILOGRAM));
        assertEquals("5,5 t", formatter.formatAndConvertMetric(new BigDecimal("5.50"), WeightUnit.TONNE));
        assertEquals("5,5 Mt", formatter.formatAndConvertMetric(new BigDecimal("5.50"), WeightUnit.MEGATONNE));
        assertEquals("4,99 t", formatter.formatAndConvertMetric(new BigDecimal("5.50"), WeightUnit.US_TON));
        assertEquals("5,59 t", formatter.formatAndConvertMetric(new BigDecimal("5.50"), WeightUnit.UK_TON));
        assertEquals("2,49 Kg", formatter.formatAndConvertMetric(new BigDecimal("5.50"), WeightUnit.POUND));
        assertEquals("155,92 g", formatter.formatAndConvertMetric(new BigDecimal("5.50"), WeightUnit.OUNCE));
    }

    /**
     * Checks that a BigDecimal measurement is converted to the best imperial unit.
     */
    @Test
    void formatAndConvertImperial_whenBigDecimalAndUnit_returnsImperialValue() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0 oz", formatter.formatAndConvertImperial(new BigDecimal("5.50"), WeightUnit.NANOGRAM));
        assertEquals("0 oz", formatter.formatAndConvertImperial(new BigDecimal("5.50"), WeightUnit.MICROGRAM));
        assertEquals("0 oz", formatter.formatAndConvertImperial(new BigDecimal("5.50"), WeightUnit.MILLIGRAM));
        assertEquals("0,19 oz", formatter.formatAndConvertImperial(new BigDecimal("5.50"), WeightUnit.GRAM));
        assertEquals("12,13 lb", formatter.formatAndConvertImperial(new BigDecimal("5.50"), WeightUnit.KILOGRAM));
        assertEquals("6,06 ton", formatter.formatAndConvertImperial(new BigDecimal("5.50"), WeightUnit.TONNE));
        assertEquals("6.063.947,08 ton", formatter.formatAndConvertImperial(new BigDecimal("5.50"),
                WeightUnit.MEGATONNE));
        assertEquals("5,5 ton", formatter.formatAndConvertImperial(new BigDecimal("5.50"), WeightUnit.US_TON));
        assertEquals("6,16 ton", formatter.formatAndConvertImperial(new BigDecimal("5.50"), WeightUnit.UK_TON));
        assertEquals("5,5 lb", formatter.formatAndConvertImperial(new BigDecimal("5.50"), WeightUnit.POUND));
        assertEquals("5,5 oz", formatter.formatAndConvertImperial(new BigDecimal("5.50"), WeightUnit.OUNCE));
    }

    /**
     * Checks that the available locales are those of the number format.
     */
    @Test
    void getAvailableLocales_whenCalled_returnsNumberFormatLocales() {
        final var locales = WeightFormatter.getAvailableLocales();

        assertArrayEquals(NumberFormat.getAvailableLocales(), locales);
    }

    /**
     * Checks that the default maximum fraction digits are those of the number format.
     */
    @Test
    void getMaximumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new WeightFormatter();

        assertEquals(formatter.getMaximumFractionDigits(), NumberFormat.getInstance().getMaximumFractionDigits());
    }

    /**
     * Checks that the maximum fraction digits can be set.
     */
    @Test
    void setMaximumFractionDigits_whenValue_updatesValue() {
        final var formatter = new WeightFormatter();

        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumFractionDigits());
    }

    /**
     * Checks that the default maximum integer digits are those of the number format.
     */
    @Test
    void getMaximumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new WeightFormatter();

        assertEquals(formatter.getMaximumIntegerDigits(), NumberFormat.getInstance().getMaximumIntegerDigits());
    }

    /**
     * Checks that the maximum integer digits can be set.
     */
    @Test
    void setMaximumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new WeightFormatter();

        formatter.setMaximumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumIntegerDigits());
    }

    /**
     * Checks that the default minimum fraction digits are those of the number format.
     */
    @Test
    void getMinimumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new WeightFormatter();

        assertEquals(formatter.getMinimumFractionDigits(), NumberFormat.getInstance().getMinimumFractionDigits());
    }

    /**
     * Checks that the minimum fraction digits can be set.
     */
    @Test
    void setMinimumFractionDigits_whenValue_updatesValue() {
        final var formatter = new WeightFormatter();

        formatter.setMinimumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumFractionDigits());
    }

    /**
     * Checks that the default minimum integer digits are those of the number format.
     */
    @Test
    void getMinimumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new WeightFormatter();

        assertEquals(formatter.getMinimumIntegerDigits(), NumberFormat.getInstance().getMinimumIntegerDigits());
    }

    /**
     * Checks that the minimum integer digits can be set.
     */
    @Test
    void setMinimumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new WeightFormatter();

        formatter.setMinimumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumIntegerDigits());
    }

    /**
     * Checks that the default rounding mode is that of the number format.
     */
    @Test
    void getRoundingMode_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new WeightFormatter();

        assertEquals(formatter.getRoundingMode(), NumberFormat.getInstance().getRoundingMode());
    }

    /**
     * Checks that the rounding mode can be set.
     */
    @Test
    void setRoundingMode_whenValue_updatesValue() {
        final var formatter = new WeightFormatter();

        formatter.setRoundingMode(RoundingMode.UNNECESSARY);

        assertEquals(RoundingMode.UNNECESSARY, formatter.getRoundingMode());
    }

    /**
     * Checks that the default grouping usage is that of the number format.
     */
    @Test
    void isGroupingUsed_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new WeightFormatter();

        assertEquals(formatter.isGroupingUsed(), NumberFormat.getInstance().isGroupingUsed());
    }

    /**
     * Checks that the grouping usage can be toggled.
     */
    @Test
    void setGroupingUsed_whenToggled_updatesValue() {
        final var formatter = new WeightFormatter();

        formatter.setGroupingUsed(!formatter.isGroupingUsed());

        assertEquals(!NumberFormat.getInstance().isGroupingUsed(), formatter.isGroupingUsed());
    }

    /**
     * Checks that the default parse integer only flag is that of the number format.
     */
    @Test
    void isParseIntegerOnly_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new WeightFormatter();

        assertEquals(formatter.isParseIntegerOnly(), NumberFormat.getInstance().isParseIntegerOnly());
    }

    /**
     * Checks that the parse integer only flag can be toggled.
     */
    @Test
    void setParseIntegerOnly_whenToggled_updatesValue() {
        final var formatter = new WeightFormatter();

        formatter.setParseIntegerOnly(!formatter.isParseIntegerOnly());

        assertEquals(!NumberFormat.getInstance().isParseIntegerOnly(), formatter.isParseIntegerOnly());
    }

    /**
     * Checks that the default value and unit format pattern is returned.
     */
    @Test
    void getValueAndUnitFormatPattern_whenDefault_returnsDefaultPattern() {
        final var formatter = new WeightFormatter();

        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that the value and unit format pattern can be set.
     */
    @Test
    void setValueAndUnitFormatPattern_whenPattern_updatesPattern() {
        final var formatter = new WeightFormatter();

        formatter.setValueAndUnitFormatPattern(CUSTOM_PATTERN);

        assertEquals(CUSTOM_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null value and unit format pattern is rejected.
     */
    @Test
    void setValueAndUnitFormatPattern_whenNullPattern_throwsIllegalArgumentException() {
        final var formatter = new WeightFormatter();

        assertThrows(IllegalArgumentException.class, () -> formatter.setValueAndUnitFormatPattern(null));
    }

    /**
     * Checks that a metric locale yields the metric unit system.
     */
    @Test
    void getUnitSystem_whenMetricLocale_returnsMetric() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem());
    }

    /**
     * Checks that an imperial locale yields the imperial unit system.
     */
    @Test
    void getUnitSystem_whenImperialLocale_returnsImperial() {
        final var formatter = new WeightFormatter(new Locale("en", "US"));

        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem());
    }

    /**
     * Checks that every unit symbol, with or without trailing space, is a valid unit.
     */
    @Test
    void isValidUnit_whenKnownSymbol_returnsTrue() {
        final var formatter = new WeightFormatter();

        assertTrue(formatter.isValidUnit("pg"));
        assertTrue(formatter.isValidUnit("pg "));

        assertTrue(formatter.isValidUnit("ng"));
        assertTrue(formatter.isValidUnit("ng "));

        assertTrue(formatter.isValidUnit("µg"));
        assertTrue(formatter.isValidUnit("µg "));

        assertTrue(formatter.isValidUnit("mg"));
        assertTrue(formatter.isValidUnit("mg "));

        assertTrue(formatter.isValidUnit("g"));
        assertTrue(formatter.isValidUnit("g "));

        assertTrue(formatter.isValidUnit("Kg"));
        assertTrue(formatter.isValidUnit("Kg "));

        assertTrue(formatter.isValidUnit("t"));
        assertTrue(formatter.isValidUnit("t "));

        assertTrue(formatter.isValidUnit("Mt"));
        assertTrue(formatter.isValidUnit("Mt "));

        assertTrue(formatter.isValidUnit("ton"));
        assertTrue(formatter.isValidUnit("ton "));

        assertTrue(formatter.isValidUnit("lb"));
        assertTrue(formatter.isValidUnit("lb "));

        assertTrue(formatter.isValidUnit("oz"));
        assertTrue(formatter.isValidUnit("oz "));
    }

    /**
     * Checks that an unknown symbol is not a valid unit.
     */
    @Test
    void isValidUnit_whenUnknownSymbol_returnsFalse() {
        final var formatter = new WeightFormatter();

        assertFalse(formatter.isValidUnit("w"));
    }

    /**
     * Checks that texts with a value and a known unit are valid measurements.
     */
    @Test
    void isValidMeasurement_whenKnownUnit_returnsTrue() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isValidMeasurement("5,5 pg"));
        assertTrue(formatter.isValidMeasurement("5,5 ng"));
        assertTrue(formatter.isValidMeasurement("5,5 µg"));
        assertTrue(formatter.isValidMeasurement("5,5 mg"));
        assertTrue(formatter.isValidMeasurement("5,5 g"));
        assertTrue(formatter.isValidMeasurement("5,5 Kg"));
        assertTrue(formatter.isValidMeasurement("5,5 t"));
        assertTrue(formatter.isValidMeasurement("5,5 Mt"));
        assertTrue(formatter.isValidMeasurement("5,5 ton"));
        assertTrue(formatter.isValidMeasurement("5,5 lb"));
        assertTrue(formatter.isValidMeasurement("5,5 oz"));
    }

    /**
     * Checks that texts with an unknown unit or without a value are not valid measurements.
     */
    @Test
    void isValidMeasurement_whenUnknownUnitOrNoValue_returnsFalse() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));

        // a symbol must match as a whole token, so "lg" is not taken as grams
        assertFalse(formatter.isValidMeasurement("5,5 lg"));
        assertFalse(formatter.isValidMeasurement("5,5 s"));
        assertFalse(formatter.isValidMeasurement("m"));
    }

    /**
     * Checks that metric units are detected and imperial or unknown units are not.
     */
    @Test
    void isMetricUnit_whenText_detectsMetricUnits() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isMetricUnit("5,5 pg"));
        assertTrue(formatter.isMetricUnit("5,5 ng"));
        assertTrue(formatter.isMetricUnit("5,5 µg"));
        assertTrue(formatter.isMetricUnit("5,5 mg"));
        assertTrue(formatter.isMetricUnit("5,5 g"));
        assertTrue(formatter.isMetricUnit("5,5 Kg"));
        assertTrue(formatter.isMetricUnit("5,5 t"));
        assertTrue(formatter.isMetricUnit("5,5 Mt"));
        assertFalse(formatter.isMetricUnit("5,5 ton"));
        assertFalse(formatter.isMetricUnit("5,5 lb"));
        assertFalse(formatter.isMetricUnit("5,5 oz"));
        assertFalse(formatter.isMetricUnit("5,5 s"));
    }

    /**
     * Checks that imperial units are detected and metric or unknown units are not.
     */
    @Test
    void isImperialUnit_whenText_detectsImperialUnits() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isImperialUnit("5,5 pg"));
        assertFalse(formatter.isImperialUnit("5,5 ng"));
        assertFalse(formatter.isImperialUnit("5,5 µg"));
        assertFalse(formatter.isImperialUnit("5,5 mg"));
        assertFalse(formatter.isImperialUnit("5,5 g"));
        assertFalse(formatter.isImperialUnit("5,5 Kg"));
        assertFalse(formatter.isImperialUnit("5,5 t"));
        assertFalse(formatter.isImperialUnit("5,5 Mt"));
        assertTrue(formatter.isImperialUnit("5,5 ton"));
        assertTrue(formatter.isImperialUnit("5,5 lb"));
        assertTrue(formatter.isImperialUnit("5,5 oz"));
        assertFalse(formatter.isImperialUnit("5,5 s"));
    }

    /**
     * Checks that the unit system is found from the text of a measurement.
     */
    @Test
    void getUnitSystem_whenKnownUnitText_returnsUnitSystem() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 pg"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 ng"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 µg"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 mg"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 g"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 Kg"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 t"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 Mt"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 ton"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 lb"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 oz"));
    }

    /**
     * Checks that no unit system is found when the unit is unknown.
     */
    @Test
    void getUnitSystem_whenUnknownUnitText_returnsNull() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));

        assertNull(formatter.getUnitSystem("5,5 s"));
    }

    /**
     * Checks that texts with a value and a known unit are parsed.
     */
    @Test
    void parse_whenKnownUnitText_returnsWeight() throws ParseException, UnknownUnitException {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));

        final var wPicogram = formatter.parse("5,5 pg");
        assertEquals(VALUE, wPicogram.getValue().doubleValue(), 0.0);
        assertEquals(WeightUnit.PICOGRAM, wPicogram.getUnit());

        final var wNanogram = formatter.parse("5,5 ng");
        assertEquals(VALUE, wNanogram.getValue().doubleValue(), 0.0);
        assertEquals(WeightUnit.NANOGRAM, wNanogram.getUnit());

        final var wMicrogram = formatter.parse("5,5 µg");
        assertEquals(VALUE, wMicrogram.getValue().doubleValue(), 0.0);
        assertEquals(WeightUnit.MICROGRAM, wMicrogram.getUnit());

        final var wMilligram = formatter.parse("5,5 mg");
        assertEquals(VALUE, wMilligram.getValue().doubleValue(), 0.0);
        assertEquals(WeightUnit.MILLIGRAM, wMilligram.getUnit());

        final var wGram = formatter.parse("5,5 g");
        assertEquals(VALUE, wGram.getValue().doubleValue(), 0.0);
        assertEquals(WeightUnit.GRAM, wGram.getUnit());

        final var wKilogram = formatter.parse("5,5 Kg");
        assertEquals(VALUE, wKilogram.getValue().doubleValue(), 0.0);
        assertEquals(WeightUnit.KILOGRAM, wKilogram.getUnit());

        final var wTonne = formatter.parse("5,5 t");
        assertEquals(VALUE, wTonne.getValue().doubleValue(), 0.0);
        assertEquals(WeightUnit.TONNE, wTonne.getUnit());

        final var wMegatonne = formatter.parse("5,5 Mt");
        assertEquals(VALUE, wMegatonne.getValue().doubleValue(), 0.0);
        assertEquals(WeightUnit.MEGATONNE, wMegatonne.getUnit());

        final var wUsTon = formatter.parse("5,5 ton");
        assertEquals(VALUE, wUsTon.getValue().doubleValue(), 0.0);
        assertEquals(WeightUnit.US_TON, wUsTon.getUnit());

        final var wPound = formatter.parse("5,5 lb");
        assertEquals(VALUE, wPound.getValue().doubleValue(), 0.0);
        assertEquals(WeightUnit.POUND, wPound.getUnit());

        final var wOunce = formatter.parse("5,5 oz");
        assertEquals(VALUE, wOunce.getValue().doubleValue(), 0.0);
        assertEquals(WeightUnit.OUNCE, wOunce.getUnit());
    }

    /**
     * Checks that a text with an unknown unit is rejected.
     */
    @Test
    void parse_whenUnknownUnit_throwsUnknownUnitException() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));

        assertThrows(UnknownUnitException.class, () -> formatter.parse("5,5 s"));
    }

    /**
     * Checks that a text without a value is rejected.
     */
    @Test
    void parse_whenNoValue_throwsParseException() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));

        assertThrows(ParseException.class, () -> formatter.parse("m"));
    }

    /**
     * Checks that the unit is found from the text of a measurement.
     */
    @Test
    void findUnit_whenKnownUnitText_returnsUnit() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));

        assertEquals(WeightUnit.PICOGRAM, formatter.findUnit("5,5 pg"));
        assertEquals(WeightUnit.NANOGRAM, formatter.findUnit("5,5 ng"));
        assertEquals(WeightUnit.MICROGRAM, formatter.findUnit("5,5 µg"));
        assertEquals(WeightUnit.MILLIGRAM, formatter.findUnit("5,5 mg"));
        assertEquals(WeightUnit.GRAM, formatter.findUnit("5,5 g"));
        assertEquals(WeightUnit.KILOGRAM, formatter.findUnit("5,5 Kg"));
        assertEquals(WeightUnit.TONNE, formatter.findUnit("5,5 t"));
        assertEquals(WeightUnit.MEGATONNE, formatter.findUnit("5,5 Mt"));
        assertEquals(WeightUnit.US_TON, formatter.findUnit("5,5 ton"));
        assertEquals(WeightUnit.POUND, formatter.findUnit("5,5 lb"));
        assertEquals(WeightUnit.OUNCE, formatter.findUnit("5,5 oz"));
    }

    /**
     * Checks that no unit is found when the unit is unknown.
     */
    @Test
    void findUnit_whenUnknownUnitText_returnsNull() {
        final var formatter = new WeightFormatter(new Locale("es", "ES"));

        assertNull(formatter.findUnit("5,5 s"));
    }

    /**
     * Checks that every unit maps to its symbol.
     */
    @Test
    void getUnitSymbol_whenValidUnit_returnsSymbol() {
        final var formatter = new WeightFormatter();

        assertEquals(WeightFormatter.PICOGRAM, formatter.getUnitSymbol(WeightUnit.PICOGRAM));
        assertEquals(WeightFormatter.NANOGRAM, formatter.getUnitSymbol(WeightUnit.NANOGRAM));
        assertEquals(WeightFormatter.MICROGRAM, formatter.getUnitSymbol(WeightUnit.MICROGRAM));
        assertEquals(WeightFormatter.MILLIGRAM, formatter.getUnitSymbol(WeightUnit.MILLIGRAM));
        assertEquals(WeightFormatter.GRAM, formatter.getUnitSymbol(WeightUnit.GRAM));
        assertEquals(WeightFormatter.KILOGRAM, formatter.getUnitSymbol(WeightUnit.KILOGRAM));
        assertEquals(WeightFormatter.TONNE, formatter.getUnitSymbol(WeightUnit.TONNE));
        assertEquals(WeightFormatter.MEGATONNE, formatter.getUnitSymbol(WeightUnit.MEGATONNE));
        assertEquals(WeightFormatter.US_UK_TON, formatter.getUnitSymbol(WeightUnit.US_TON));
        assertEquals(WeightFormatter.US_UK_TON, formatter.getUnitSymbol(WeightUnit.UK_TON));
        assertEquals(WeightFormatter.POUND, formatter.getUnitSymbol(WeightUnit.POUND));
        assertEquals(WeightFormatter.OUNCE, formatter.getUnitSymbol(WeightUnit.OUNCE));
    }
}
