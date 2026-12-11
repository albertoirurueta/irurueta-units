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
 * Unit tests for {@link VolumeFormatter}.
 */
class VolumeFormatterTest {

    /**
     * Value used when formatting and parsing volumes.
     */
    private static final double VALUE = 5.5;

    /**
     * Value in milliliters that is converted to liters.
     */
    private static final double MILLILITERS_AS_LITERS = 5000.50;

    /**
     * Value in liters that is converted to hectoliters.
     */
    private static final double LITERS_AS_HECTOLITERS = 500.50;

    /**
     * Value in hectoliters that is converted to cubic meters.
     */
    private static final double HECTOLITERS_AS_CUBIC_METERS = 50.50;

    /**
     * Half of a unit, used to build a volume to format.
     */
    private static final double HALF = 0.5;

    /**
     * Number of digits used when limiting or setting digit counts.
     */
    private static final int DIGITS = 2;

    /**
     * Checks that the empty constructor uses the default locale.
     */
    @Test
    void constructor_whenEmpty_usesDefaultLocale() {
        final var formatter = new VolumeFormatter();

        assertEquals(Locale.getDefault(), formatter.getLocale());
        assertEquals(NumberFormat.getInstance().getMaximumFractionDigits(),
                formatter.getMaximumFractionDigits());
        assertEquals(NumberFormat.getInstance().getMaximumIntegerDigits(),
                formatter.getMaximumIntegerDigits());
        assertEquals(NumberFormat.getInstance().getMinimumFractionDigits(),
                formatter.getMinimumFractionDigits());
        assertEquals(NumberFormat.getInstance().getMinimumIntegerDigits(),
                formatter.getMinimumIntegerDigits());
        assertEquals(NumberFormat.getInstance().getRoundingMode(), formatter.getRoundingMode());
        assertEquals(UnitLocale.getDefault(), formatter.getUnitSystem());
        assertEquals(NumberFormat.getInstance().isGroupingUsed(), formatter.isGroupingUsed());
        assertEquals(NumberFormat.getInstance().isParseIntegerOnly(), formatter.isParseIntegerOnly());
        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN,
                formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that the constructor with locale uses that locale.
     */
    @Test
    void constructor_whenLocale_usesLocale() {
        final var locale = new Locale("es", "ES");
        final var formatter = new VolumeFormatter(locale);

        assertEquals(locale, formatter.getLocale());
        assertEquals(NumberFormat.getInstance(locale).getMaximumFractionDigits(),
                formatter.getMaximumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMaximumIntegerDigits(),
                formatter.getMaximumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumFractionDigits(),
                formatter.getMinimumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumIntegerDigits(),
                formatter.getMinimumIntegerDigits());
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
        assertThrows(IllegalArgumentException.class, () -> new VolumeFormatter((Locale) null));
    }

    /**
     * Checks that the copy constructor copies the configuration of the source formatter.
     */
    @Test
    void constructor_whenFormatter_copiesFormatter() {
        final var locale = new Locale("es", "ES");
        final var formatter = new VolumeFormatter(locale);
        final var formatter2 = new VolumeFormatter(formatter);

        assertEquals(locale, formatter2.getLocale());
        assertEquals(NumberFormat.getInstance(locale).getMaximumFractionDigits(),
                formatter2.getMaximumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMaximumIntegerDigits(),
                formatter2.getMaximumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumFractionDigits(),
                formatter2.getMinimumFractionDigits());
        assertEquals(NumberFormat.getInstance(locale).getMinimumIntegerDigits(),
                formatter2.getMinimumIntegerDigits());
        assertEquals(NumberFormat.getInstance(locale).getRoundingMode(), formatter2.getRoundingMode());
        assertEquals(UnitLocale.getFrom(locale), formatter2.getUnitSystem());
        assertEquals(NumberFormat.getInstance(locale).isGroupingUsed(), formatter2.isGroupingUsed());
        assertEquals(NumberFormat.getInstance(locale).isParseIntegerOnly(), formatter2.isParseIntegerOnly());
        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN,
                formatter2.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null source formatter is rejected by the copy constructor.
     */
    @Test
    void constructor_whenNullFormatter_throwsNullPointerException() {
        //noinspection DataFlowIssue
        assertThrows(NullPointerException.class, () -> new VolumeFormatter((VolumeFormatter) null));
    }

    /**
     * Checks that a clone is an equal but different instance.
     */
    @Test
    void clone_whenNewFormatter_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new VolumeFormatter();
        final var formatter2 = (VolumeFormatter) formatter1.clone();

        assertNotSame(formatter1, formatter2);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that a clone made after initializing the internal number format is an equal but different instance.
     */
    @Test
    void clone_whenNumberFormatInitialized_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new VolumeFormatter();

        assertNotNull(formatter1.format(HALF, VolumeUnit.LITER, new StringBuffer(), new FieldPosition(0)));
        final var formatter3 = (VolumeFormatter) formatter1.clone();

        assertNotSame(formatter1, formatter3);
        assertEquals(formatter1, formatter3);
    }

    /**
     * Checks that formatters with the same locale are equal.
     */
    @Test
    void equals_whenSameLocale_returnsTrue() {
        final var formatter1 = new VolumeFormatter(Locale.ENGLISH);
        final var formatter2 = new VolumeFormatter(Locale.ENGLISH);

        //noinspection EqualsWithItself
        assertEquals(formatter1, formatter1);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that formatters with different locales are not equal.
     */
    @Test
    void equals_whenDifferentLocale_returnsFalse() {
        final var formatter1 = new VolumeFormatter(Locale.ENGLISH);
        final var formatter3 = new VolumeFormatter(Locale.FRENCH);

        assertNotEquals(formatter1, formatter3);
    }

    /**
     * Checks that a formatter is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var formatter1 = new VolumeFormatter(Locale.ENGLISH);

        assertNotEquals(formatter1, new Object());

        assertNotEquals(null, formatter1);
    }

    /**
     * Checks that equal formatters have the same hash code.
     */
    @Test
    void hashCode_whenSameLocale_returnsSameHashCode() {
        final var formatter1 = new VolumeFormatter(Locale.ENGLISH);
        final var formatter2 = new VolumeFormatter(Locale.ENGLISH);

        assertEquals(formatter1.hashCode(), formatter1.hashCode());
        assertEquals(formatter1.hashCode(), formatter2.hashCode());
    }

    /**
     * Checks that formatters with different locales have different hash codes.
     */
    @Test
    void hashCode_whenDifferentLocale_returnsDifferentHashCode() {
        final var formatter1 = new VolumeFormatter(Locale.ENGLISH);
        final var formatter3 = new VolumeFormatter(Locale.FRENCH);

        assertNotEquals(formatter1.hashCode(), formatter3.hashCode());
    }

    /**
     * Checks that a BigDecimal value is formatted with every unit symbol.
     */
    @Test
    void format_whenBigDecimalAndUnit_returnsValueAndSymbol() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));

        assertEquals("5,5 cm³", formatter.format(new BigDecimal(VALUE), VolumeUnit.CUBIC_CENTIMETER));
        assertEquals("5,5 mL", formatter.format(new BigDecimal(VALUE), VolumeUnit.MILLILITER));
        assertEquals("5,5 dm³", formatter.format(new BigDecimal(VALUE), VolumeUnit.CUBIC_DECIMETER));
        assertEquals("5,5 L", formatter.format(new BigDecimal(VALUE), VolumeUnit.LITER));
        assertEquals("5,5 hL", formatter.format(new BigDecimal(VALUE), VolumeUnit.HECTOLITER));
        assertEquals("5,5 m³", formatter.format(new BigDecimal(VALUE), VolumeUnit.CUBIC_METER));
        assertEquals("5,5 in³", formatter.format(new BigDecimal(VALUE), VolumeUnit.CUBIC_INCH));
        assertEquals("5,5 pt", formatter.format(new BigDecimal(VALUE), VolumeUnit.PINT));
        assertEquals("5,5 gal", formatter.format(new BigDecimal(VALUE), VolumeUnit.GALLON));
        assertEquals("5,5 ft³", formatter.format(new BigDecimal(VALUE), VolumeUnit.CUBIC_FOOT));
        assertEquals("5,5 bbl", formatter.format(new BigDecimal(VALUE), VolumeUnit.BARREL));
    }

    /**
     * Checks that a BigDecimal value is formatted into a buffer with every unit symbol.
     */
    @Test
    void format_whenBigDecimalUnitAndBuffer_appendsValueAndSymbol() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));

        assertEquals("5,5 cm³", formatter.format(new BigDecimal(VALUE), VolumeUnit.CUBIC_CENTIMETER,
                new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 mL", formatter.format(new BigDecimal(VALUE), VolumeUnit.MILLILITER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 dm³", formatter.format(new BigDecimal(VALUE), VolumeUnit.CUBIC_DECIMETER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 L", formatter.format(new BigDecimal(VALUE), VolumeUnit.LITER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 hL", formatter.format(new BigDecimal(VALUE), VolumeUnit.HECTOLITER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 m³", formatter.format(new BigDecimal(VALUE), VolumeUnit.CUBIC_METER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 in³", formatter.format(new BigDecimal(VALUE), VolumeUnit.CUBIC_INCH, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 pt", formatter.format(new BigDecimal(VALUE), VolumeUnit.PINT, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 gal", formatter.format(new BigDecimal(VALUE), VolumeUnit.GALLON, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ft³", formatter.format(new BigDecimal(VALUE), VolumeUnit.CUBIC_FOOT, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 bbl", formatter.format(new BigDecimal(VALUE), VolumeUnit.BARREL, new StringBuffer(),
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a primitive value is formatted with every unit symbol.
     */
    @Test
    void format_whenDoubleAndUnit_returnsValueAndSymbol() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));

        assertEquals("5,5 cm³", formatter.format(VALUE, VolumeUnit.CUBIC_CENTIMETER));
        assertEquals("5,5 mL", formatter.format(VALUE, VolumeUnit.MILLILITER));
        assertEquals("5,5 dm³", formatter.format(VALUE, VolumeUnit.CUBIC_DECIMETER));
        assertEquals("5,5 L", formatter.format(VALUE, VolumeUnit.LITER));
        assertEquals("5,5 hL", formatter.format(VALUE, VolumeUnit.HECTOLITER));
        assertEquals("5,5 m³", formatter.format(VALUE, VolumeUnit.CUBIC_METER));
        assertEquals("5,5 in³", formatter.format(VALUE, VolumeUnit.CUBIC_INCH));
        assertEquals("5,5 pt", formatter.format(VALUE, VolumeUnit.PINT));
        assertEquals("5,5 gal", formatter.format(VALUE, VolumeUnit.GALLON));
        assertEquals("5,5 ft³", formatter.format(VALUE, VolumeUnit.CUBIC_FOOT));
        assertEquals("5,5 bbl", formatter.format(VALUE, VolumeUnit.BARREL));
    }

    /**
     * Checks that a primitive value is formatted into a buffer with every unit symbol.
     */
    @Test
    void format_whenDoubleUnitAndBuffer_appendsValueAndSymbol() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));

        assertEquals("5,5 cm³", formatter.format(VALUE, VolumeUnit.CUBIC_CENTIMETER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 mL", formatter.format(VALUE, VolumeUnit.MILLILITER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 dm³", formatter.format(VALUE, VolumeUnit.CUBIC_DECIMETER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 L", formatter.format(VALUE, VolumeUnit.LITER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 hL", formatter.format(VALUE, VolumeUnit.HECTOLITER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 m³", formatter.format(VALUE, VolumeUnit.CUBIC_METER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 in³", formatter.format(VALUE, VolumeUnit.CUBIC_INCH, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 pt", formatter.format(VALUE, VolumeUnit.PINT, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 gal", formatter.format(VALUE, VolumeUnit.GALLON, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ft³", formatter.format(VALUE, VolumeUnit.CUBIC_FOOT, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 bbl", formatter.format(VALUE, VolumeUnit.BARREL, new StringBuffer(),
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a volume is formatted with every unit symbol.
     */
    @Test
    void format_whenVolume_returnsValueAndSymbol() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));

        assertEquals("5,5 cm³", formatter.format(new Volume(VALUE, VolumeUnit.CUBIC_CENTIMETER)));
        assertEquals("5,5 mL", formatter.format(new Volume(VALUE, VolumeUnit.MILLILITER)));
        assertEquals("5,5 dm³", formatter.format(new Volume(VALUE, VolumeUnit.CUBIC_DECIMETER)));
        assertEquals("5,5 L", formatter.format(new Volume(VALUE, VolumeUnit.LITER)));
        assertEquals("5,5 hL", formatter.format(new Volume(VALUE, VolumeUnit.HECTOLITER)));
        assertEquals("5,5 m³", formatter.format(new Volume(VALUE, VolumeUnit.CUBIC_METER)));
        assertEquals("5,5 in³", formatter.format(new Volume(VALUE, VolumeUnit.CUBIC_INCH)));
        assertEquals("5,5 pt", formatter.format(new Volume(VALUE, VolumeUnit.PINT)));
        assertEquals("5,5 gal", formatter.format(new Volume(VALUE, VolumeUnit.GALLON)));
        assertEquals("5,5 ft³", formatter.format(new Volume(VALUE, VolumeUnit.CUBIC_FOOT)));
        assertEquals("5,5 bbl", formatter.format(new Volume(VALUE, VolumeUnit.BARREL)));
    }

    /**
     * Checks that a volume is formatted into a buffer with every unit symbol.
     */
    @Test
    void format_whenVolumeAndBuffer_appendsValueAndSymbol() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));

        assertEquals("5,5 cm³", formatter.format(new Volume(VALUE, VolumeUnit.CUBIC_CENTIMETER), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 mL", formatter.format(new Volume(VALUE, VolumeUnit.MILLILITER), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 dm³", formatter.format(new Volume(VALUE, VolumeUnit.CUBIC_DECIMETER), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 L", formatter.format(new Volume(VALUE, VolumeUnit.LITER), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 hL", formatter.format(new Volume(VALUE, VolumeUnit.HECTOLITER), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 m³", formatter.format(new Volume(VALUE, VolumeUnit.CUBIC_METER), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 in³", formatter.format(new Volume(VALUE, VolumeUnit.CUBIC_INCH), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 pt", formatter.format(new Volume(VALUE, VolumeUnit.PINT), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 gal", formatter.format(new Volume(VALUE, VolumeUnit.GALLON), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ft³", formatter.format(new Volume(VALUE, VolumeUnit.CUBIC_FOOT), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 bbl", formatter.format(new Volume(VALUE, VolumeUnit.BARREL), new StringBuffer(),
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a BigDecimal measurement is converted to the best metric unit for a metric locale.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndMetricLocale_returnsMetricValue() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 cm³", formatter.formatAndConvert(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_CENTIMETER));
        assertEquals("5,5 cm³", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.MILLILITER));
        assertEquals("5 L", formatter.formatAndConvert(new BigDecimal("5000.50"), VolumeUnit.MILLILITER));
        assertEquals("5,5 L", formatter.formatAndConvert(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_DECIMETER));
        assertEquals("5,5 L", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.LITER));
        assertEquals("5 hL", formatter.formatAndConvert(new BigDecimal("500.50"), VolumeUnit.LITER));
        assertEquals("5,5 hL", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.HECTOLITER));
        assertEquals("5,05 m³", formatter.formatAndConvert(new BigDecimal("50.50"),
                VolumeUnit.HECTOLITER));
        assertEquals("5,5 m³", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.CUBIC_METER));

        assertEquals("90,13 cm³", formatter.formatAndConvert(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_INCH));
        assertEquals("2,6 L", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.PINT));
        assertEquals("20,82 L", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.GALLON));
        assertEquals("1,56 hL", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.CUBIC_FOOT));
        assertEquals("8,74 hL", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.BARREL));
    }

    /**
     * Checks that a BigDecimal measurement is converted to the best imperial unit for a imperial locale.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndImperialLocale_returnsImperialValue() {
        final var formatter = new VolumeFormatter(new Locale("en", "US"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0.34 in³", formatter.formatAndConvert(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_CENTIMETER));
        assertEquals("0.34 in³", formatter.formatAndConvert(new BigDecimal("5.50"),
                VolumeUnit.MILLILITER));
        assertEquals("1.45 gal", formatter.formatAndConvert(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_DECIMETER));
        assertEquals("1.45 gal", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.LITER));
        assertEquals("3.46 bbl", formatter.formatAndConvert(new BigDecimal("5.50"),
                VolumeUnit.HECTOLITER));
        assertEquals("34.59 bbl", formatter.formatAndConvert(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_METER));

        assertEquals("5.5 in³", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.CUBIC_INCH));
        assertEquals("5.5 pt", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.PINT));
        assertEquals("5.5 gal", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.GALLON));
        assertEquals("5.5 ft³", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.CUBIC_FOOT));
        assertEquals("5.5 bbl", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.BARREL));
    }

    /**
     * Checks that a primitive measurement is converted to the best metric unit for a metric locale.
     */
    @Test
    void formatAndConvert_whenDoubleAndMetricLocale_returnsMetricValue() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 cm³", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_CENTIMETER));
        assertEquals("5,5 cm³", formatter.formatAndConvert(VALUE, VolumeUnit.MILLILITER));
        assertEquals("5 L", formatter.formatAndConvert(MILLILITERS_AS_LITERS, VolumeUnit.MILLILITER));
        assertEquals("5,5 L", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_DECIMETER));
        assertEquals("5,5 L", formatter.formatAndConvert(VALUE, VolumeUnit.LITER));
        assertEquals("5 hL", formatter.formatAndConvert(LITERS_AS_HECTOLITERS, VolumeUnit.LITER));
        assertEquals("5,5 hL", formatter.formatAndConvert(VALUE, VolumeUnit.HECTOLITER));
        assertEquals("5,05 m³", formatter.formatAndConvert(HECTOLITERS_AS_CUBIC_METERS, VolumeUnit.HECTOLITER));
        assertEquals("5,5 m³", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_METER));

        assertEquals("90,13 cm³", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_INCH));
        assertEquals("2,6 L", formatter.formatAndConvert(VALUE, VolumeUnit.PINT));
        assertEquals("20,82 L", formatter.formatAndConvert(VALUE, VolumeUnit.GALLON));
        assertEquals("1,56 hL", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_FOOT));
        assertEquals("8,74 hL", formatter.formatAndConvert(VALUE, VolumeUnit.BARREL));
    }

    /**
     * Checks that a primitive measurement is converted to the best imperial unit for a imperial locale.
     */
    @Test
    void formatAndConvert_whenDoubleAndImperialLocale_returnsImperialValue() {
        final var formatter = new VolumeFormatter(new Locale("en", "US"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0.34 in³", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_CENTIMETER));
        assertEquals("0.34 in³", formatter.formatAndConvert(VALUE, VolumeUnit.MILLILITER));
        assertEquals("1.45 gal", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_DECIMETER));
        assertEquals("1.45 gal", formatter.formatAndConvert(VALUE, VolumeUnit.LITER));
        assertEquals("3.46 bbl", formatter.formatAndConvert(VALUE, VolumeUnit.HECTOLITER));
        assertEquals("34.59 bbl", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_METER));

        assertEquals("5.5 in³", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_INCH));
        assertEquals("5.5 pt", formatter.formatAndConvert(VALUE, VolumeUnit.PINT));
        assertEquals("5.5 gal", formatter.formatAndConvert(VALUE, VolumeUnit.GALLON));
        assertEquals("5.5 ft³", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_FOOT));
        assertEquals("5.5 bbl", formatter.formatAndConvert(VALUE, VolumeUnit.BARREL));
    }

    /**
     * Checks that a volume is converted to the best metric unit for a metric locale.
     */
    @Test
    void formatAndConvert_whenVolumeAndMetricLocale_returnsMetricValue() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 cm³", formatter.formatAndConvert(new Volume(VALUE,
                VolumeUnit.CUBIC_CENTIMETER)));
        assertEquals("5,5 cm³", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.MILLILITER)));
        assertEquals("5 L", formatter.formatAndConvert(new Volume(MILLILITERS_AS_LITERS, VolumeUnit.MILLILITER)));
        assertEquals("5,5 L", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.CUBIC_DECIMETER)));
        assertEquals("5,5 L", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.LITER)));
        assertEquals("5 hL", formatter.formatAndConvert(new Volume(LITERS_AS_HECTOLITERS, VolumeUnit.LITER)));
        assertEquals("5,5 hL", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.HECTOLITER)));
        assertEquals("5,05 m³", formatter.formatAndConvert(new Volume(HECTOLITERS_AS_CUBIC_METERS,
                VolumeUnit.HECTOLITER)));
        assertEquals("5,5 m³", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.CUBIC_METER)));

        assertEquals("90,13 cm³", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.CUBIC_INCH)));
        assertEquals("2,6 L", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.PINT)));
        assertEquals("20,82 L", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.GALLON)));
        assertEquals("1,56 hL", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.CUBIC_FOOT)));
        assertEquals("8,74 hL", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.BARREL)));
    }

    /**
     * Checks that a volume is converted to the best imperial unit for a imperial locale.
     */
    @Test
    void formatAndConvert_whenVolumeAndImperialLocale_returnsImperialValue() {
        final var formatter = new VolumeFormatter(new Locale("en", "US"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0.34 in³", formatter.formatAndConvert(new Volume(VALUE,
                VolumeUnit.CUBIC_CENTIMETER)));
        assertEquals("0.34 in³", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.MILLILITER)));
        assertEquals("1.45 gal", formatter.formatAndConvert(new Volume(VALUE,
                VolumeUnit.CUBIC_DECIMETER)));
        assertEquals("1.45 gal", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.LITER)));
        assertEquals("3.46 bbl", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.HECTOLITER)));
        assertEquals("34.59 bbl", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.CUBIC_METER)));

        assertEquals("5.5 in³", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.CUBIC_INCH)));
        assertEquals("5.5 pt", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.PINT)));
        assertEquals("5.5 gal", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.GALLON)));
        assertEquals("5.5 ft³", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.CUBIC_FOOT)));
        assertEquals("5.5 bbl", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.BARREL)));
    }

    /**
     * Checks that a BigDecimal measurement is converted to the metric unit system.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndMetricUnitSystem_returnsMetricValue() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 cm³", formatter.formatAndConvert(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_CENTIMETER, UnitSystem.METRIC));
        assertEquals("5,5 cm³", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.MILLILITER,
                UnitSystem.METRIC));
        assertEquals("5,5 L", formatter.formatAndConvert(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_DECIMETER, UnitSystem.METRIC));
        assertEquals("5,5 L", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.LITER,
                UnitSystem.METRIC));
        assertEquals("5,5 hL", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.HECTOLITER,
                UnitSystem.METRIC));
        assertEquals("5,5 m³", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.CUBIC_METER,
                UnitSystem.METRIC));
        assertEquals("90,13 cm³", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.CUBIC_INCH,
                UnitSystem.METRIC));
        assertEquals("2,6 L", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.PINT,
                UnitSystem.METRIC));
        assertEquals("20,82 L", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.GALLON,
                UnitSystem.METRIC));
        assertEquals("1,56 hL", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.CUBIC_FOOT,
                UnitSystem.METRIC));
        assertEquals("8,74 hL", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.BARREL,
                UnitSystem.METRIC));
    }

    /**
     * Checks that a BigDecimal measurement is converted to the imperial unit system.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndImperialUnitSystem_returnsImperialValue() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0,34 in³", formatter.formatAndConvert(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_CENTIMETER, UnitSystem.IMPERIAL));
        assertEquals("0,34 in³", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.MILLILITER,
                UnitSystem.IMPERIAL));
        assertEquals("1,45 gal", formatter.formatAndConvert(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_DECIMETER, UnitSystem.IMPERIAL));
        assertEquals("1,45 gal", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.LITER,
                UnitSystem.IMPERIAL));
        assertEquals("3,46 bbl", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.HECTOLITER,
                UnitSystem.IMPERIAL));
        assertEquals("34,59 bbl", formatter.formatAndConvert(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_METER, UnitSystem.IMPERIAL));
        assertEquals("5,5 in³", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.CUBIC_INCH,
                UnitSystem.IMPERIAL));
        assertEquals("5,5 pt", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.PINT,
                UnitSystem.IMPERIAL));
        assertEquals("5,5 gal", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.GALLON,
                UnitSystem.IMPERIAL));
        assertEquals("5,5 ft³", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.CUBIC_FOOT,
                UnitSystem.IMPERIAL));
        assertEquals("5,5 bbl", formatter.formatAndConvert(new BigDecimal("5.50"), VolumeUnit.BARREL,
                UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a primitive measurement is converted to the metric unit system.
     */
    @Test
    void formatAndConvert_whenDoubleAndMetricUnitSystem_returnsMetricValue() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 cm³", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_CENTIMETER,
                UnitSystem.METRIC));
        assertEquals("5,5 cm³", formatter.formatAndConvert(VALUE, VolumeUnit.MILLILITER,
                UnitSystem.METRIC));
        assertEquals("5,5 L", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_DECIMETER,
                UnitSystem.METRIC));
        assertEquals("5,5 L", formatter.formatAndConvert(VALUE, VolumeUnit.LITER,
                UnitSystem.METRIC));
        assertEquals("5,5 hL", formatter.formatAndConvert(VALUE, VolumeUnit.HECTOLITER,
                UnitSystem.METRIC));
        assertEquals("5,5 m³", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_METER,
                UnitSystem.METRIC));
        assertEquals("90,13 cm³", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_INCH,
                UnitSystem.METRIC));
        assertEquals("2,6 L", formatter.formatAndConvert(VALUE, VolumeUnit.PINT, UnitSystem.METRIC));
        assertEquals("20,82 L", formatter.formatAndConvert(VALUE, VolumeUnit.GALLON, UnitSystem.METRIC));
        assertEquals("1,56 hL", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_FOOT,
                UnitSystem.METRIC));
        assertEquals("8,74 hL", formatter.formatAndConvert(VALUE, VolumeUnit.BARREL, UnitSystem.METRIC));
    }

    /**
     * Checks that a primitive measurement is converted to the imperial unit system.
     */
    @Test
    void formatAndConvert_whenDoubleAndImperialUnitSystem_returnsImperialValue() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0,34 in³", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_CENTIMETER,
                UnitSystem.IMPERIAL));
        assertEquals("0,34 in³", formatter.formatAndConvert(VALUE, VolumeUnit.MILLILITER,
                UnitSystem.IMPERIAL));
        assertEquals("1,45 gal", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_DECIMETER,
                UnitSystem.IMPERIAL));
        assertEquals("1,45 gal", formatter.formatAndConvert(VALUE, VolumeUnit.LITER,
                UnitSystem.IMPERIAL));
        assertEquals("3,46 bbl", formatter.formatAndConvert(VALUE, VolumeUnit.HECTOLITER,
                UnitSystem.IMPERIAL));
        assertEquals("34,59 bbl", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_METER,
                UnitSystem.IMPERIAL));
        assertEquals("5,5 in³", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_INCH,
                UnitSystem.IMPERIAL));
        assertEquals("5,5 pt", formatter.formatAndConvert(VALUE, VolumeUnit.PINT, UnitSystem.IMPERIAL));
        assertEquals("5,5 gal", formatter.formatAndConvert(VALUE, VolumeUnit.GALLON,
                UnitSystem.IMPERIAL));
        assertEquals("5,5 ft³", formatter.formatAndConvert(VALUE, VolumeUnit.CUBIC_FOOT,
                UnitSystem.IMPERIAL));
        assertEquals("5,5 bbl", formatter.formatAndConvert(VALUE, VolumeUnit.BARREL,
                UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a volume is converted to the metric unit system.
     */
    @Test
    void formatAndConvert_whenVolumeAndMetricUnitSystem_returnsMetricValue() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 cm³", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.CUBIC_CENTIMETER),
                UnitSystem.METRIC));
        assertEquals("5,5 cm³", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.MILLILITER),
                UnitSystem.METRIC));
        assertEquals("5,5 L", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.CUBIC_DECIMETER),
                UnitSystem.METRIC));
        assertEquals("5,5 L", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.LITER),
                UnitSystem.METRIC));
        assertEquals("5,5 hL", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.HECTOLITER),
                UnitSystem.METRIC));
        assertEquals("5,5 m³", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.CUBIC_METER),
                UnitSystem.METRIC));
        assertEquals("90,13 cm³", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.CUBIC_INCH),
                UnitSystem.METRIC));
        assertEquals("2,6 L", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.PINT),
                UnitSystem.METRIC));
        assertEquals("20,82 L", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.GALLON),
                UnitSystem.METRIC));
        assertEquals("1,56 hL", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.CUBIC_FOOT),
                UnitSystem.METRIC));
        assertEquals("8,74 hL", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.BARREL),
                UnitSystem.METRIC));
    }

    /**
     * Checks that a volume is converted to the imperial unit system.
     */
    @Test
    void formatAndConvert_whenVolumeAndImperialUnitSystem_returnsImperialValue() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0,34 in³", formatter.formatAndConvert(new Volume(VALUE,
                VolumeUnit.CUBIC_CENTIMETER), UnitSystem.IMPERIAL));
        assertEquals("0,34 in³", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.MILLILITER),
                UnitSystem.IMPERIAL));
        assertEquals("1,45 gal", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.CUBIC_DECIMETER),
                UnitSystem.IMPERIAL));
        assertEquals("1,45 gal", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.LITER),
                UnitSystem.IMPERIAL));
        assertEquals("3,46 bbl", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.HECTOLITER),
                UnitSystem.IMPERIAL));
        assertEquals("34,59 bbl", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.CUBIC_METER),
                UnitSystem.IMPERIAL));
        assertEquals("5,5 in³", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.CUBIC_INCH),
                UnitSystem.IMPERIAL));
        assertEquals("5,5 pt", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.PINT),
                UnitSystem.IMPERIAL));
        assertEquals("5,5 gal", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.GALLON),
                UnitSystem.IMPERIAL));
        assertEquals("5,5 ft³", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.CUBIC_FOOT),
                UnitSystem.IMPERIAL));
        assertEquals("5,5 bbl", formatter.formatAndConvert(new Volume(VALUE, VolumeUnit.BARREL),
                UnitSystem.IMPERIAL));
    }

    /**
     * Checks that BigDecimal measurements are converted to the best metric unit.
     */
    @Test
    void formatAndConvertMetric_whenBigDecimalAndUnit_returnsMetricValue() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 cm³", formatter.formatAndConvertMetric(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_CENTIMETER));
        assertEquals("5,5 cm³", formatter.formatAndConvertMetric(new BigDecimal("5.50"),
                VolumeUnit.MILLILITER));
        assertEquals("5,5 L", formatter.formatAndConvertMetric(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_DECIMETER));
        assertEquals("5,5 L", formatter.formatAndConvertMetric(new BigDecimal("5.50"), VolumeUnit.LITER));
        assertEquals("5,5 hL", formatter.formatAndConvertMetric(new BigDecimal("5.50"),
                VolumeUnit.HECTOLITER));
        assertEquals("5,5 m³", formatter.formatAndConvertMetric(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_METER));
        assertEquals("90,13 cm³", formatter.formatAndConvertMetric(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_INCH));
        assertEquals("2,6 L", formatter.formatAndConvertMetric(new BigDecimal("5.50"), VolumeUnit.PINT));
        assertEquals("20,82 L", formatter.formatAndConvertMetric(new BigDecimal("5.50"),
                VolumeUnit.GALLON));
        assertEquals("1,56 hL", formatter.formatAndConvertMetric(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_FOOT));
        assertEquals("8,74 hL", formatter.formatAndConvertMetric(new BigDecimal("5.50"),
                VolumeUnit.BARREL));
    }

    /**
     * Checks that BigDecimal measurements are converted to the best imperial unit.
     */
    @Test
    void formatAndConvertImperial_whenBigDecimalAndUnit_returnsImperialValue() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("0,34 in³", formatter.formatAndConvertImperial(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_CENTIMETER));
        assertEquals("0,34 in³", formatter.formatAndConvertImperial(new BigDecimal("5.50"),
                VolumeUnit.MILLILITER));
        assertEquals("1,45 gal", formatter.formatAndConvertImperial(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_DECIMETER));
        assertEquals("1,45 gal", formatter.formatAndConvertImperial(new BigDecimal("5.50"),
                VolumeUnit.LITER));
        assertEquals("3,46 bbl", formatter.formatAndConvertImperial(new BigDecimal("5.50"),
                VolumeUnit.HECTOLITER));
        assertEquals("34,59 bbl", formatter.formatAndConvertImperial(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_METER));
        assertEquals("5,5 in³", formatter.formatAndConvertImperial(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_INCH));
        assertEquals("5,5 pt", formatter.formatAndConvertImperial(new BigDecimal("5.50"),
                VolumeUnit.PINT));
        assertEquals("5,5 gal", formatter.formatAndConvertImperial(new BigDecimal("5.50"),
                VolumeUnit.GALLON));
        assertEquals("5,5 ft³", formatter.formatAndConvertImperial(new BigDecimal("5.50"),
                VolumeUnit.CUBIC_FOOT));
        assertEquals("5,5 bbl", formatter.formatAndConvertImperial(new BigDecimal("5.50"),
                VolumeUnit.BARREL));
    }

    /**
     * Checks that the available locales are those of the number format.
     */
    @Test
    void getAvailableLocales_whenCalled_returnsNumberFormatLocales() {
        final var locales = VolumeFormatter.getAvailableLocales();
        assertArrayEquals(locales, NumberFormat.getAvailableLocales());
    }

    /**
     * Checks that the default maximum fraction digits are those of the number format.
     */
    @Test
    void getMaximumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new VolumeFormatter();

        assertEquals(formatter.getMaximumFractionDigits(), NumberFormat.getInstance().getMaximumFractionDigits());
    }

    /**
     * Checks that the maximum fraction digits can be set.
     */
    @Test
    void setMaximumFractionDigits_whenValue_updatesValue() {
        final var formatter = new VolumeFormatter();

        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumFractionDigits());
    }

    /**
     * Checks that the default maximum integer digits are those of the number format.
     */
    @Test
    void getMaximumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new VolumeFormatter();

        assertEquals(formatter.getMaximumIntegerDigits(), NumberFormat.getInstance().getMaximumIntegerDigits());
    }

    /**
     * Checks that the maximum integer digits can be set.
     */
    @Test
    void setMaximumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new VolumeFormatter();

        formatter.setMaximumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumIntegerDigits());
    }

    /**
     * Checks that the default minimum fraction digits are those of the number format.
     */
    @Test
    void getMinimumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new VolumeFormatter();

        assertEquals(formatter.getMinimumFractionDigits(), NumberFormat.getInstance().getMinimumFractionDigits());
    }

    /**
     * Checks that the minimum fraction digits can be set.
     */
    @Test
    void setMinimumFractionDigits_whenValue_updatesValue() {
        final var formatter = new VolumeFormatter();

        formatter.setMinimumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumFractionDigits());
    }

    /**
     * Checks that the default minimum integer digits are those of the number format.
     */
    @Test
    void getMinimumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new VolumeFormatter();

        assertEquals(formatter.getMinimumIntegerDigits(), NumberFormat.getInstance().getMinimumIntegerDigits());
    }

    /**
     * Checks that the minimum integer digits can be set.
     */
    @Test
    void setMinimumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new VolumeFormatter();

        formatter.setMinimumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumIntegerDigits());
    }

    /**
     * Checks that the default rounding mode is that of the number format.
     */
    @Test
    void getRoundingMode_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new VolumeFormatter();

        assertEquals(formatter.getRoundingMode(), NumberFormat.getInstance().getRoundingMode());
    }

    /**
     * Checks that the rounding mode can be set.
     */
    @Test
    void setRoundingMode_whenValue_updatesValue() {
        final var formatter = new VolumeFormatter();

        formatter.setRoundingMode(RoundingMode.UNNECESSARY);

        assertEquals(RoundingMode.UNNECESSARY, formatter.getRoundingMode());
    }

    /**
     * Checks that grouping is used by default as in the number format.
     */
    @Test
    void isGroupingUsed_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new VolumeFormatter();

        assertEquals(formatter.isGroupingUsed(), NumberFormat.getInstance().isGroupingUsed());
    }

    /**
     * Checks that grouping use can be toggled.
     */
    @Test
    void setGroupingUsed_whenToggled_updatesValue() {
        final var formatter = new VolumeFormatter();

        formatter.setGroupingUsed(!formatter.isGroupingUsed());

        assertEquals(formatter.isGroupingUsed(), !NumberFormat.getInstance().isGroupingUsed());
    }

    /**
     * Checks that integer-only parsing is disabled by default as in the number format.
     */
    @Test
    void isParseIntegerOnly_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new VolumeFormatter();

        assertEquals(formatter.isParseIntegerOnly(), NumberFormat.getInstance().isParseIntegerOnly());
    }

    /**
     * Checks that integer-only parsing can be toggled.
     */
    @Test
    void setParseIntegerOnly_whenToggled_updatesValue() {
        final var formatter = new VolumeFormatter();

        formatter.setParseIntegerOnly(!formatter.isParseIntegerOnly());

        assertEquals(formatter.isParseIntegerOnly(), !NumberFormat.getInstance().isParseIntegerOnly());
    }

    /**
     * Checks that the default value and unit format pattern is returned.
     */
    @Test
    void getValueAndUnitFormatPattern_whenDefault_returnsDefaultPattern() {
        final var formatter = new VolumeFormatter();

        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that the value and unit format pattern can be set.
     */
    @Test
    void setValueAndUnitFormatPattern_whenPattern_updatesPattern() {
        final var formatter = new VolumeFormatter();

        formatter.setValueAndUnitFormatPattern("{0}{1}");

        assertEquals("{0}{1}", formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null pattern is rejected.
     */
    @Test
    void setValueAndUnitFormatPattern_whenNullPattern_throwsIllegalArgumentException() {
        final var formatter = new VolumeFormatter();

        assertThrows(IllegalArgumentException.class, () -> formatter.setValueAndUnitFormatPattern(null));
    }

    /**
     * Checks that a metric locale yields the metric unit system.
     */
    @Test
    void getUnitSystem_whenMetricLocale_returnsMetric() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem());
    }

    /**
     * Checks that an imperial locale yields the imperial unit system.
     */
    @Test
    void getUnitSystem_whenImperialLocale_returnsImperial() {
        final var formatter = new VolumeFormatter(new Locale("en", "US"));

        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem());
    }

    /**
     * Checks that every known symbol, with or without trailing space, is a valid unit.
     */
    @Test
    void isValidUnit_whenKnownSymbol_returnsTrue() {
        final var formatter = new VolumeFormatter();

        assertTrue(formatter.isValidUnit("cm³"));
        assertTrue(formatter.isValidUnit("cm³ "));

        assertTrue(formatter.isValidUnit("mL"));
        assertTrue(formatter.isValidUnit("mL "));

        assertTrue(formatter.isValidUnit("dm³"));
        assertTrue(formatter.isValidUnit("dm³ "));

        assertTrue(formatter.isValidUnit("L"));
        assertTrue(formatter.isValidUnit("L "));

        assertTrue(formatter.isValidUnit("hL"));
        assertTrue(formatter.isValidUnit("hL "));

        assertTrue(formatter.isValidUnit("m³"));
        assertTrue(formatter.isValidUnit("m³ "));

        assertTrue(formatter.isValidUnit("in³"));
        assertTrue(formatter.isValidUnit("in³ "));

        assertTrue(formatter.isValidUnit("pt"));
        assertTrue(formatter.isValidUnit("pt "));

        assertTrue(formatter.isValidUnit("gal"));
        assertTrue(formatter.isValidUnit("gal "));

        assertTrue(formatter.isValidUnit("ft³"));
        assertTrue(formatter.isValidUnit("ft³ "));

        assertTrue(formatter.isValidUnit("bbl"));
        assertTrue(formatter.isValidUnit("bbl "));
    }

    /**
     * Checks that an unknown symbol is not a valid unit.
     */
    @Test
    void isValidUnit_whenUnknownSymbol_returnsFalse() {
        final var formatter = new VolumeFormatter();

        assertFalse(formatter.isValidUnit("w"));
    }

    /**
     * Checks that texts with a value and a known unit are valid measurements.
     */
    @Test
    void isValidMeasurement_whenKnownUnit_returnsTrue() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isValidMeasurement("5,5 cm³"));
        assertTrue(formatter.isValidMeasurement("5,5 mL"));
        assertTrue(formatter.isValidMeasurement("5,5 dm³"));
        assertTrue(formatter.isValidMeasurement("5,5 L"));
        assertTrue(formatter.isValidMeasurement("5,5 hL"));
        assertTrue(formatter.isValidMeasurement("5,5 m³"));
        assertTrue(formatter.isValidMeasurement("5,5 in³"));
        assertTrue(formatter.isValidMeasurement("5,5 pt"));
        assertTrue(formatter.isValidMeasurement("5,5 gal"));
        assertTrue(formatter.isValidMeasurement("5,5 ft³"));
        assertTrue(formatter.isValidMeasurement("5,5 bbl"));
    }

    /**
     * Checks that texts with an unknown unit or without a value are not valid measurements.
     */
    @Test
    void isValidMeasurement_whenUnknownUnitOrNoValue_returnsFalse() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isValidMeasurement("5,5 s"));
        assertFalse(formatter.isValidMeasurement("m"));
    }

    /**
     * Checks that metric units are detected and imperial or unknown units are not.
     */
    @Test
    void isMetricUnit_whenText_detectsMetricUnits() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isMetricUnit("5,5 cm³"));
        assertTrue(formatter.isMetricUnit("5,5 mL"));
        assertTrue(formatter.isMetricUnit("5,5 dm³"));
        assertTrue(formatter.isMetricUnit("5,5 L"));
        assertTrue(formatter.isMetricUnit("5,5 hL"));
        assertTrue(formatter.isMetricUnit("5,5 m³"));
        assertFalse(formatter.isMetricUnit("5,5 in³"));
        assertFalse(formatter.isMetricUnit("5,5 pt"));
        assertFalse(formatter.isMetricUnit("5,5 gal"));
        assertFalse(formatter.isMetricUnit("5,5 ft³"));
        assertFalse(formatter.isMetricUnit("5,5 bbl"));
        assertFalse(formatter.isMetricUnit("5,5 s"));
        assertFalse(formatter.isMetricUnit("m"));
    }

    /**
     * Checks that imperial units are detected and metric or unknown units are not.
     */
    @Test
    void isImperialUnit_whenText_detectsImperialUnits() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isImperialUnit("5,5 cm³"));
        assertFalse(formatter.isImperialUnit("5,5 mL"));
        assertFalse(formatter.isImperialUnit("5,5 dm³"));
        assertFalse(formatter.isImperialUnit("5,5 L"));
        assertFalse(formatter.isImperialUnit("5,5 hL"));
        assertFalse(formatter.isImperialUnit("5,5 m³"));
        assertTrue(formatter.isImperialUnit("5,5 in³"));
        assertTrue(formatter.isImperialUnit("5,5 pt"));
        assertTrue(formatter.isImperialUnit("5,5 gal"));
        assertTrue(formatter.isImperialUnit("5,5 ft³"));
        assertTrue(formatter.isImperialUnit("5,5 bbl"));
        assertFalse(formatter.isImperialUnit("5,5 s"));
        assertFalse(formatter.isImperialUnit("m"));
    }

    /**
     * Checks that the unit system is detected from the unit of a text.
     */
    @Test
    void getUnitSystem_whenKnownUnitText_returnsUnitSystem() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 cm³"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 mL"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 dm³"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 L"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 hL"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 m³"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 in³"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 pt"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 gal"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 ft³"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 bbl"));
    }

    /**
     * Checks that no unit system is found for texts with an unknown unit or without a value.
     */
    @Test
    void getUnitSystem_whenUnknownUnitText_returnsNull() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));

        assertNull(formatter.getUnitSystem("5,5 s"));
        assertNull(formatter.getUnitSystem("m"));
    }

    /**
     * Checks that texts with a value and a known unit are parsed.
     */
    @Test
    void parse_whenKnownUnitText_returnsVolume() throws ParseException, UnknownUnitException {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));

        final var vCubicCentimeter = formatter.parse("5,5 cm³");
        assertEquals(VALUE, vCubicCentimeter.getValue().doubleValue(), 0.0);
        assertEquals(VolumeUnit.CUBIC_CENTIMETER, vCubicCentimeter.getUnit());

        final var vMilliliter = formatter.parse("5,5 mL");
        assertEquals(VALUE, vMilliliter.getValue().doubleValue(), 0.0);
        assertEquals(VolumeUnit.MILLILITER, vMilliliter.getUnit());

        final var vCubicDecimeter = formatter.parse("5,5 dm³");
        assertEquals(VALUE, vCubicDecimeter.getValue().doubleValue(), 0.0);
        assertEquals(VolumeUnit.CUBIC_DECIMETER, vCubicDecimeter.getUnit());

        final var vLiter = formatter.parse("5,5 L");
        assertEquals(VALUE, vLiter.getValue().doubleValue(), 0.0);
        assertEquals(VolumeUnit.LITER, vLiter.getUnit());

        final var vHectoliter = formatter.parse("5,5 hL");
        assertEquals(VALUE, vHectoliter.getValue().doubleValue(), 0.0);
        assertEquals(VolumeUnit.HECTOLITER, vHectoliter.getUnit());

        final var vCubicMeter = formatter.parse("5,5 m³");
        assertEquals(VALUE, vCubicMeter.getValue().doubleValue(), 0.0);
        assertEquals(VolumeUnit.CUBIC_METER, vCubicMeter.getUnit());

        final var vCubicInch = formatter.parse("5,5 in³");
        assertEquals(VALUE, vCubicInch.getValue().doubleValue(), 0.0);
        assertEquals(VolumeUnit.CUBIC_INCH, vCubicInch.getUnit());

        final var vPint = formatter.parse("5,5 pt");
        assertEquals(VALUE, vPint.getValue().doubleValue(), 0.0);
        assertEquals(VolumeUnit.PINT, vPint.getUnit());

        final var vGallon = formatter.parse("5,5 gal");
        assertEquals(VALUE, vGallon.getValue().doubleValue(), 0.0);
        assertEquals(VolumeUnit.GALLON, vGallon.getUnit());

        final var vCubicFoot = formatter.parse("5,5 ft³");
        assertEquals(VALUE, vCubicFoot.getValue().doubleValue(), 0.0);
        assertEquals(VolumeUnit.CUBIC_FOOT, vCubicFoot.getUnit());

        final var vBarrel = formatter.parse("5,5 bbl");
        assertEquals(VALUE, vBarrel.getValue().doubleValue(), 0.0);
        assertEquals(VolumeUnit.BARREL, vBarrel.getUnit());
    }

    /**
     * Checks that a text with an unknown unit is rejected.
     */
    @Test
    void parse_whenUnknownUnit_throwsUnknownUnitException() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));

        assertThrows(UnknownUnitException.class, () -> formatter.parse("5,5 s"));
    }

    /**
     * Checks that a text without a value is rejected.
     */
    @Test
    void parse_whenNoValue_throwsParseException() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));

        assertThrows(ParseException.class, () -> formatter.parse("m"));
    }

    /**
     * Checks that the unit is found from the text of a measurement.
     */
    @Test
    void findUnit_whenKnownUnitText_returnsUnit() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));

        assertEquals(VolumeUnit.CUBIC_CENTIMETER, formatter.findUnit("5,5 cm³"));
        assertEquals(VolumeUnit.MILLILITER, formatter.findUnit("5,5 mL"));
        assertEquals(VolumeUnit.CUBIC_DECIMETER, formatter.findUnit("5,5 dm³"));
        assertEquals(VolumeUnit.LITER, formatter.findUnit("5,5 L"));
        assertEquals(VolumeUnit.HECTOLITER, formatter.findUnit("5,5 hL"));
        assertEquals(VolumeUnit.CUBIC_METER, formatter.findUnit("5,5 m³"));
        assertEquals(VolumeUnit.CUBIC_INCH, formatter.findUnit("5,5 in³"));
        assertEquals(VolumeUnit.PINT, formatter.findUnit("5,5 pt"));
        assertEquals(VolumeUnit.GALLON, formatter.findUnit("5,5 gal"));
        assertEquals(VolumeUnit.CUBIC_FOOT, formatter.findUnit("5,5 ft³"));
        assertEquals(VolumeUnit.BARREL, formatter.findUnit("5,5 bbl"));
    }

    /**
     * Checks that no unit is found for texts with an unknown unit or without a value.
     */
    @Test
    void findUnit_whenUnknownUnitText_returnsNull() {
        final var formatter = new VolumeFormatter(new Locale("es", "ES"));

        assertNull(formatter.findUnit("5,5 s"));
        assertNull(formatter.findUnit("m"));
    }

    /**
     * Checks the symbol of every unit.
     */
    @Test
    void getUnitSymbol_whenValidUnit_returnsSymbol() {
        final var formatter = new VolumeFormatter();

        assertEquals(VolumeFormatter.CUBIC_CENTIMETER, formatter.getUnitSymbol(VolumeUnit.CUBIC_CENTIMETER));
        assertEquals(VolumeFormatter.MILLILITER, formatter.getUnitSymbol(VolumeUnit.MILLILITER));
        assertEquals(VolumeFormatter.CUBIC_DECIMETER, formatter.getUnitSymbol(VolumeUnit.CUBIC_DECIMETER));
        assertEquals(VolumeFormatter.LITER, formatter.getUnitSymbol(VolumeUnit.LITER));
        assertEquals(VolumeFormatter.HECTOLITER, formatter.getUnitSymbol(VolumeUnit.HECTOLITER));
        assertEquals(VolumeFormatter.CUBIC_METER, formatter.getUnitSymbol(VolumeUnit.CUBIC_METER));
        assertEquals(VolumeFormatter.CUBIC_INCH, formatter.getUnitSymbol(VolumeUnit.CUBIC_INCH));
        assertEquals(VolumeFormatter.PINT, formatter.getUnitSymbol(VolumeUnit.PINT));
        assertEquals(VolumeFormatter.GALLON, formatter.getUnitSymbol(VolumeUnit.GALLON));
        assertEquals(VolumeFormatter.CUBIC_FOOT, formatter.getUnitSymbol(VolumeUnit.CUBIC_FOOT));
        assertEquals(VolumeFormatter.BARREL, formatter.getUnitSymbol(VolumeUnit.BARREL));
    }
}
