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
 * Unit tests for {@link MagneticFluxDensityFormatter}.
 */
class MagneticFluxDensityFormatterTest {

    /**
     * Value used when formatting and parsing magnetic flux densities.
     */
    private static final double VALUE = 5.5;

    /**
     * Value in nanoteslas that is converted to microteslas.
     */
    private static final double NANOTESLAS_AS_MICROTESLAS = 5500.0;

    /**
     * Value in nanoteslas that is converted to milliteslas.
     */
    private static final double NANOTESLAS_AS_MILLITESLAS = 5500000.0;

    /**
     * Value in nanoteslas that is converted to teslas.
     */
    private static final double NANOTESLAS_AS_TESLAS = 5500000000.0;

    /**
     * Value in nanoteslas that is converted to kiloteslas.
     */
    private static final double NANOTESLAS_AS_KILOTESLAS = 5500000000000.0;

    /**
     * Value in nanoteslas that is converted to megateslas.
     */
    private static final double NANOTESLAS_AS_MEGATESLAS = 5500000000000000.0;

    /**
     * Value in nanoteslas that is converted to gigateslas.
     */
    private static final double NANOTESLAS_AS_GIGATESLAS = 5500000000000000000.0;

    /**
     * Value in microteslas that is converted to nanoteslas.
     */
    private static final double MICROTESLAS_AS_NANOTESLAS = 5.5e-3;

    /**
     * Value in microteslas that is converted to milliteslas.
     */
    private static final double MICROTESLAS_AS_MILLITESLAS = 5500.0;

    /**
     * Half of a unit, used to build a magnetic flux density to format.
     */
    private static final double HALF = 0.5;

    /**
     * Checks that the empty constructor uses the default locale.
     */
    @Test
    void constructor_whenEmpty_usesDefaultLocale() {
        final var formatter = new MagneticFluxDensityFormatter();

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
        final var formatter = new MagneticFluxDensityFormatter(locale);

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
        assertThrows(IllegalArgumentException.class, () -> new MagneticFluxDensityFormatter((Locale) null));
    }

    /**
     * Checks that the copy constructor copies the configuration of another formatter.
     */
    @Test
    void constructor_whenFormatter_copiesFormatter() {
        final var locale = new Locale("es", "ES");
        final var formatter = new MagneticFluxDensityFormatter(locale);
        final var formatter2 = new MagneticFluxDensityFormatter(formatter);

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
     * Checks that a null formatter is rejected by the copy constructor.
     */
    @Test
    void constructor_whenNullFormatter_throwsNullPointerException() {
        //noinspection DataFlowIssue
        assertThrows(NullPointerException.class, () -> new MagneticFluxDensityFormatter(
                (MagneticFluxDensityFormatter) null));
    }

    /**
     * Checks that a clone of a new formatter is equal but not the same instance.
     */
    @Test
    void clone_whenNewFormatter_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new MagneticFluxDensityFormatter();
        final var formatter2 = (MagneticFluxDensityFormatter) formatter1.clone();

        assertNotSame(formatter1, formatter2);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that a clone made after the internal number format is initialized is equal but not the same instance.
     */
    @Test
    void clone_whenNumberFormatInitialized_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new MagneticFluxDensityFormatter();
        assertNotNull(formatter1.format(HALF, MagneticFluxDensityUnit.TESLA, new StringBuffer(),
                new FieldPosition(0)));
        final var formatter3 = (MagneticFluxDensityFormatter) formatter1.clone();

        assertNotSame(formatter1, formatter3);
        assertEquals(formatter1, formatter3);
    }

    /**
     * Checks that formatters with the same locale are equal.
     */
    @Test
    void equals_whenSameLocale_returnsTrue() {
        final var formatter1 = new MagneticFluxDensityFormatter(Locale.ENGLISH);
        final var formatter2 = new MagneticFluxDensityFormatter(Locale.ENGLISH);

        //noinspection EqualsWithItself
        assertEquals(formatter1, formatter1);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that formatters with different locales are not equal.
     */
    @Test
    void equals_whenDifferentLocale_returnsFalse() {
        final var formatter1 = new MagneticFluxDensityFormatter(Locale.ENGLISH);
        final var formatter3 = new MagneticFluxDensityFormatter(Locale.FRENCH);

        assertNotEquals(formatter1, formatter3);
    }

    /**
     * Checks that a formatter is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var formatter1 = new MagneticFluxDensityFormatter(Locale.ENGLISH);

        assertNotEquals(formatter1, new Object());
        assertNotEquals(null, formatter1);
    }

    /**
     * Checks that formatters with the same locale have the same hash code.
     */
    @Test
    void hashCode_whenSameLocale_returnsSameHashCode() {
        final var formatter1 = new MagneticFluxDensityFormatter(Locale.ENGLISH);
        final var formatter2 = new MagneticFluxDensityFormatter(Locale.ENGLISH);

        assertEquals(formatter1.hashCode(), formatter1.hashCode());
        assertEquals(formatter1.hashCode(), formatter2.hashCode());
    }

    /**
     * Checks that formatters with different locales have different hash codes.
     */
    @Test
    void hashCode_whenDifferentLocale_returnsDifferentHashCode() {
        final var formatter1 = new MagneticFluxDensityFormatter(Locale.ENGLISH);
        final var formatter3 = new MagneticFluxDensityFormatter(Locale.FRENCH);

        assertNotEquals(formatter1.hashCode(), formatter3.hashCode());
    }

    /**
     * Checks that a BigDecimal value is formatted with every unit symbol.
     */
    @Test
    void format_whenBigDecimalAndUnit_returnsValueAndSymbol() {
        final var value = VALUE;
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));

        assertEquals("5,5 nT", formatter.format(new BigDecimal(value), MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 µT", formatter.format(new BigDecimal(value), MagneticFluxDensityUnit.MICROTESLA));
        assertEquals("5,5 mT", formatter.format(new BigDecimal(value), MagneticFluxDensityUnit.MILLITESLA));
        assertEquals("5,5 T", formatter.format(new BigDecimal(value), MagneticFluxDensityUnit.TESLA));
        assertEquals("5,5 KT", formatter.format(new BigDecimal(value), MagneticFluxDensityUnit.KILOTESLA));
        assertEquals("5,5 MT", formatter.format(new BigDecimal(value), MagneticFluxDensityUnit.MEGATESLA));
        assertEquals("5,5 GT", formatter.format(new BigDecimal(value), MagneticFluxDensityUnit.GIGATESLA));
    }

    /**
     * Checks that a BigDecimal value is formatted into a buffer with every unit symbol.
     */
    @Test
    void format_whenBigDecimalUnitAndBuffer_appendsValueAndSymbol() {
        final var value = VALUE;
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));

        assertEquals("5,5 nT", formatter.format(new BigDecimal(value), MagneticFluxDensityUnit.NANOTESLA,
                new StringBuffer(), new FieldPosition(0)).toString());
        assertEquals("5,5 µT", formatter.format(new BigDecimal(value), MagneticFluxDensityUnit.MICROTESLA,
                new StringBuffer(), new FieldPosition(0)).toString());
        assertEquals("5,5 mT", formatter.format(new BigDecimal(value), MagneticFluxDensityUnit.MILLITESLA,
                new StringBuffer(), new FieldPosition(0)).toString());
        assertEquals("5,5 T", formatter.format(new BigDecimal(value), MagneticFluxDensityUnit.TESLA, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 KT", formatter.format(new BigDecimal(value), MagneticFluxDensityUnit.KILOTESLA,
                new StringBuffer(), new FieldPosition(0)).toString());
        assertEquals("5,5 MT", formatter.format(new BigDecimal(value), MagneticFluxDensityUnit.MEGATESLA,
                new StringBuffer(), new FieldPosition(0)).toString());
        assertEquals("5,5 GT", formatter.format(new BigDecimal(value), MagneticFluxDensityUnit.GIGATESLA,
                new StringBuffer(), new FieldPosition(0)).toString());
    }

    /**
     * Checks that a primitive value is formatted with every unit symbol.
     */
    @Test
    void format_whenDoubleAndUnit_returnsValueAndSymbol() {
        final var value = VALUE;
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));

        assertEquals("5,5 nT", formatter.format(value, MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 µT", formatter.format(value, MagneticFluxDensityUnit.MICROTESLA));
        assertEquals("5,5 mT", formatter.format(value, MagneticFluxDensityUnit.MILLITESLA));
        assertEquals("5,5 T", formatter.format(value, MagneticFluxDensityUnit.TESLA));
        assertEquals("5,5 KT", formatter.format(value, MagneticFluxDensityUnit.KILOTESLA));
        assertEquals("5,5 MT", formatter.format(value, MagneticFluxDensityUnit.MEGATESLA));
        assertEquals("5,5 GT", formatter.format(value, MagneticFluxDensityUnit.GIGATESLA));
    }

    /**
     * Checks that a primitive value is formatted into a buffer with every unit symbol.
     */
    @Test
    void format_whenDoubleUnitAndBuffer_appendsValueAndSymbol() {
        final var value = VALUE;
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));

        assertEquals("5,5 nT", formatter.format(value, MagneticFluxDensityUnit.NANOTESLA, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 µT", formatter.format(value, MagneticFluxDensityUnit.MICROTESLA, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 mT", formatter.format(value, MagneticFluxDensityUnit.MILLITESLA, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 T", formatter.format(value, MagneticFluxDensityUnit.TESLA, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 KT", formatter.format(value, MagneticFluxDensityUnit.KILOTESLA, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 MT", formatter.format(value, MagneticFluxDensityUnit.MEGATESLA, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 GT", formatter.format(value, MagneticFluxDensityUnit.GIGATESLA, new StringBuffer(),
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a measurement is formatted with its own unit symbol.
     */
    @Test
    void format_whenMeasurement_returnsValueAndSymbol() {
        final var value = VALUE;
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));

        assertEquals("5,5 nT", formatter.format(new MagneticFluxDensity(value,
                MagneticFluxDensityUnit.NANOTESLA)));
        assertEquals("5,5 µT", formatter.format(new MagneticFluxDensity(value,
                MagneticFluxDensityUnit.MICROTESLA)));
        assertEquals("5,5 mT", formatter.format(new MagneticFluxDensity(value,
                MagneticFluxDensityUnit.MILLITESLA)));
        assertEquals("5,5 T", formatter.format(new MagneticFluxDensity(value, MagneticFluxDensityUnit.TESLA)));
        assertEquals("5,5 KT", formatter.format(new MagneticFluxDensity(value,
                MagneticFluxDensityUnit.KILOTESLA)));
        assertEquals("5,5 MT", formatter.format(new MagneticFluxDensity(value,
                MagneticFluxDensityUnit.MEGATESLA)));
        assertEquals("5,5 GT", formatter.format(new MagneticFluxDensity(value,
                MagneticFluxDensityUnit.GIGATESLA)));
    }

    /**
     * Checks that a measurement is formatted into a buffer with its own unit symbol.
     */
    @Test
    void format_whenMeasurementAndBuffer_appendsValueAndSymbol() {
        final var value = VALUE;
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));

        assertEquals("5,5 nT", formatter.format(new MagneticFluxDensity(value,
                        MagneticFluxDensityUnit.NANOTESLA), new StringBuffer(), new FieldPosition(0)).toString());
        assertEquals("5,5 µT", formatter.format(new MagneticFluxDensity(value,
                        MagneticFluxDensityUnit.MICROTESLA), new StringBuffer(), new FieldPosition(0)).toString());
        assertEquals("5,5 mT", formatter.format(new MagneticFluxDensity(value,
                        MagneticFluxDensityUnit.MILLITESLA), new StringBuffer(), new FieldPosition(0)).toString());
        assertEquals("5,5 T", formatter.format(new MagneticFluxDensity(value, MagneticFluxDensityUnit.TESLA),
                new StringBuffer(), new FieldPosition(0)).toString());
        assertEquals("5,5 KT", formatter.format(new MagneticFluxDensity(value,
                        MagneticFluxDensityUnit.KILOTESLA), new StringBuffer(), new FieldPosition(0)).toString());
        assertEquals("5,5 MT", formatter.format(new MagneticFluxDensity(value,
                        MagneticFluxDensityUnit.MEGATESLA), new StringBuffer(), new FieldPosition(0)).toString());
        assertEquals("5,5 GT", formatter.format(new MagneticFluxDensity(value,
                        MagneticFluxDensityUnit.GIGATESLA), new StringBuffer(), new FieldPosition(0)).toString());
    }

    /**
     * Checks that a BigDecimal value is converted to the best unit and formatted.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndUnit_returnsConvertedValue() {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 nT", formatter.formatAndConvert(new BigDecimal("5.50"),
                MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 µT", formatter.formatAndConvert(new BigDecimal("5500.00"),
                MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 mT", formatter.formatAndConvert(new BigDecimal("5500000.00"),
                MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 T", formatter.formatAndConvert(new BigDecimal("5500000000.00"),
                MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 KT", formatter.formatAndConvert(new BigDecimal("5500000000000.00"),
                MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 MT", formatter.formatAndConvert(new BigDecimal("5500000000000000.00"),
                MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 GT", formatter.formatAndConvert(new BigDecimal("5500000000000000000.00"),
                MagneticFluxDensityUnit.NANOTESLA));

        assertEquals("5,5 nT", formatter.formatAndConvert(new BigDecimal("5.5e-3"),
                MagneticFluxDensityUnit.MICROTESLA));
        assertEquals("5,5 µT", formatter.formatAndConvert(new BigDecimal("5.50"),
                MagneticFluxDensityUnit.MICROTESLA));
        assertEquals("5,5 mT", formatter.formatAndConvert(new BigDecimal("5500.00"),
                MagneticFluxDensityUnit.MICROTESLA));
    }

    /**
     * Checks that a primitive value is converted to the best unit and formatted.
     */
    @Test
    void formatAndConvert_whenDoubleAndUnit_returnsConvertedValue() {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 nT", formatter.formatAndConvert(VALUE, MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 µT", formatter.formatAndConvert(NANOTESLAS_AS_MICROTESLAS,
                MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 mT", formatter.formatAndConvert(NANOTESLAS_AS_MILLITESLAS,
                MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 T", formatter.formatAndConvert(NANOTESLAS_AS_TESLAS,
                MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 KT", formatter.formatAndConvert(NANOTESLAS_AS_KILOTESLAS,
                MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 MT", formatter.formatAndConvert(NANOTESLAS_AS_MEGATESLAS,
                MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 GT", formatter.formatAndConvert(NANOTESLAS_AS_GIGATESLAS,
                MagneticFluxDensityUnit.NANOTESLA));

        assertEquals("5,5 nT", formatter.formatAndConvert(MICROTESLAS_AS_NANOTESLAS,
                MagneticFluxDensityUnit.MICROTESLA));
        assertEquals("5,5 µT", formatter.formatAndConvert(VALUE, MagneticFluxDensityUnit.MICROTESLA));
        assertEquals("5,5 mT", formatter.formatAndConvert(MICROTESLAS_AS_MILLITESLAS,
                MagneticFluxDensityUnit.MICROTESLA));
    }

    /**
     * Checks that a measurement is converted to the best unit and formatted.
     */
    @Test
    void formatAndConvert_whenMeasurement_returnsConvertedValue() {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 nT", formatter.formatAndConvert(new MagneticFluxDensity(VALUE,
                MagneticFluxDensityUnit.NANOTESLA)));
        assertEquals("5,5 µT", formatter.formatAndConvert(new MagneticFluxDensity(NANOTESLAS_AS_MICROTESLAS,
                MagneticFluxDensityUnit.NANOTESLA)));
        assertEquals("5,5 mT", formatter.formatAndConvert(new MagneticFluxDensity(NANOTESLAS_AS_MILLITESLAS,
                MagneticFluxDensityUnit.NANOTESLA)));
        assertEquals("5,5 T", formatter.formatAndConvert(new MagneticFluxDensity(NANOTESLAS_AS_TESLAS,
                MagneticFluxDensityUnit.NANOTESLA)));
        assertEquals("5,5 KT", formatter.formatAndConvert(new MagneticFluxDensity(NANOTESLAS_AS_KILOTESLAS,
                MagneticFluxDensityUnit.NANOTESLA)));
        assertEquals("5,5 MT", formatter.formatAndConvert(new MagneticFluxDensity(NANOTESLAS_AS_MEGATESLAS,
                MagneticFluxDensityUnit.NANOTESLA)));
        assertEquals("5,5 GT", formatter.formatAndConvert(new MagneticFluxDensity(NANOTESLAS_AS_GIGATESLAS,
                MagneticFluxDensityUnit.NANOTESLA)));

        assertEquals("5,5 nT", formatter.formatAndConvert(new MagneticFluxDensity(MICROTESLAS_AS_NANOTESLAS,
                MagneticFluxDensityUnit.MICROTESLA)));
        assertEquals("5,5 µT", formatter.formatAndConvert(new MagneticFluxDensity(VALUE,
                MagneticFluxDensityUnit.MICROTESLA)));
        assertEquals("5,5 mT", formatter.formatAndConvert(new MagneticFluxDensity(MICROTESLAS_AS_MILLITESLAS,
                MagneticFluxDensityUnit.MICROTESLA)));
    }

    /**
     * Checks that a BigDecimal value is converted to the best metric unit and formatted.
     */
    @Test
    void formatAndConvert_whenBigDecimalUnitAndMetricUnitSystem_returnsConvertedValue() {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 nT", formatter.formatAndConvert(new BigDecimal("5.50"),
                MagneticFluxDensityUnit.NANOTESLA, UnitSystem.METRIC));
        assertEquals("5,5 µT", formatter.formatAndConvert(new BigDecimal("5500.00"),
                MagneticFluxDensityUnit.NANOTESLA, UnitSystem.METRIC));
        assertEquals("5,5 mT", formatter.formatAndConvert(new BigDecimal("5500000.00"),
                MagneticFluxDensityUnit.NANOTESLA, UnitSystem.METRIC));
        assertEquals("5,5 T", formatter.formatAndConvert(new BigDecimal("5500000000.00"),
                MagneticFluxDensityUnit.NANOTESLA, UnitSystem.METRIC));
        assertEquals("5,5 KT", formatter.formatAndConvert(new BigDecimal("5500000000000.00"),
                MagneticFluxDensityUnit.NANOTESLA, UnitSystem.METRIC));
        assertEquals("5,5 MT", formatter.formatAndConvert(new BigDecimal("5500000000000000.00"),
                MagneticFluxDensityUnit.NANOTESLA, UnitSystem.METRIC));
        assertEquals("5,5 GT", formatter.formatAndConvert(new BigDecimal("5500000000000000000.00"),
                MagneticFluxDensityUnit.NANOTESLA, UnitSystem.METRIC));

        assertEquals("5,5 nT", formatter.formatAndConvert(new BigDecimal("5.5e-3"),
                MagneticFluxDensityUnit.MICROTESLA, UnitSystem.METRIC));
        assertEquals("5,5 µT", formatter.formatAndConvert(new BigDecimal("5.50"),
                MagneticFluxDensityUnit.MICROTESLA, UnitSystem.METRIC));
        assertEquals("5,5 mT", formatter.formatAndConvert(new BigDecimal("5500.00"),
                MagneticFluxDensityUnit.MICROTESLA, UnitSystem.METRIC));
    }

    /**
     * Checks that a primitive value is converted to the best metric unit and formatted.
     */
    @Test
    void formatAndConvert_whenDoubleUnitAndMetricUnitSystem_returnsConvertedValue() {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 nT", formatter.formatAndConvert(VALUE, MagneticFluxDensityUnit.NANOTESLA,
                UnitSystem.METRIC));
        assertEquals("5,5 µT", formatter.formatAndConvert(NANOTESLAS_AS_MICROTESLAS, MagneticFluxDensityUnit.NANOTESLA,
                UnitSystem.METRIC));
        assertEquals("5,5 mT", formatter.formatAndConvert(NANOTESLAS_AS_MILLITESLAS, MagneticFluxDensityUnit.NANOTESLA,
                UnitSystem.METRIC));
        assertEquals("5,5 T", formatter.formatAndConvert(NANOTESLAS_AS_TESLAS,
                MagneticFluxDensityUnit.NANOTESLA, UnitSystem.METRIC));
        assertEquals("5,5 KT", formatter.formatAndConvert(NANOTESLAS_AS_KILOTESLAS,
                MagneticFluxDensityUnit.NANOTESLA, UnitSystem.METRIC));
        assertEquals("5,5 MT", formatter.formatAndConvert(NANOTESLAS_AS_MEGATESLAS,
                MagneticFluxDensityUnit.NANOTESLA, UnitSystem.METRIC));
        assertEquals("5,5 GT", formatter.formatAndConvert(NANOTESLAS_AS_GIGATESLAS,
                MagneticFluxDensityUnit.NANOTESLA, UnitSystem.METRIC));

        assertEquals("5,5 nT", formatter.formatAndConvert(MICROTESLAS_AS_NANOTESLAS, MagneticFluxDensityUnit.MICROTESLA,
                UnitSystem.METRIC));
        assertEquals("5,5 µT", formatter.formatAndConvert(VALUE, MagneticFluxDensityUnit.MICROTESLA,
                UnitSystem.METRIC));
        assertEquals("5,5 mT", formatter.formatAndConvert(MICROTESLAS_AS_MILLITESLAS,
                MagneticFluxDensityUnit.MICROTESLA,
                UnitSystem.METRIC));
    }

    /**
     * Checks that a measurement is converted to the best metric unit and formatted.
     */
    @Test
    void formatAndConvert_whenMeasurementAndMetricUnitSystem_returnsConvertedValue() {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 nT", formatter.formatAndConvert(
                new MagneticFluxDensity(VALUE, MagneticFluxDensityUnit.NANOTESLA), UnitSystem.METRIC));
        assertEquals("5,5 µT", formatter.formatAndConvert(
                new MagneticFluxDensity(NANOTESLAS_AS_MICROTESLAS, MagneticFluxDensityUnit.NANOTESLA),
                        UnitSystem.METRIC));
        assertEquals("5,5 mT", formatter.formatAndConvert(
                new MagneticFluxDensity(NANOTESLAS_AS_MILLITESLAS, MagneticFluxDensityUnit.NANOTESLA),
                        UnitSystem.METRIC));
        assertEquals("5,5 T", formatter.formatAndConvert(
                new MagneticFluxDensity(NANOTESLAS_AS_TESLAS, MagneticFluxDensityUnit.NANOTESLA), UnitSystem.METRIC));
        assertEquals("5,5 KT", formatter.formatAndConvert(
                new MagneticFluxDensity(NANOTESLAS_AS_KILOTESLAS, MagneticFluxDensityUnit.NANOTESLA),
                        UnitSystem.METRIC));
        assertEquals("5,5 MT", formatter.formatAndConvert(
                new MagneticFluxDensity(NANOTESLAS_AS_MEGATESLAS, MagneticFluxDensityUnit.NANOTESLA),
                UnitSystem.METRIC));
        assertEquals("5,5 GT", formatter.formatAndConvert(
                new MagneticFluxDensity(NANOTESLAS_AS_GIGATESLAS, MagneticFluxDensityUnit.NANOTESLA),
                UnitSystem.METRIC));

        assertEquals("5,5 nT", formatter.formatAndConvert(
                new MagneticFluxDensity(MICROTESLAS_AS_NANOTESLAS, MagneticFluxDensityUnit.MICROTESLA),
                        UnitSystem.METRIC));
        assertEquals("5,5 µT", formatter.formatAndConvert(
                new MagneticFluxDensity(VALUE, MagneticFluxDensityUnit.MICROTESLA), UnitSystem.METRIC));
        assertEquals("5,5 mT", formatter.formatAndConvert(
                new MagneticFluxDensity(MICROTESLAS_AS_MILLITESLAS, MagneticFluxDensityUnit.MICROTESLA),
                        UnitSystem.METRIC));
    }

    /**
     * Checks that a BigDecimal value is converted to the best metric unit and formatted.
     */
    @Test
    void formatAndConvertMetric_whenBigDecimalAndUnit_returnsConvertedValue() {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 nT", formatter.formatAndConvertMetric(new BigDecimal("5.50"),
                MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 µT", formatter.formatAndConvertMetric(new BigDecimal("5500.00"),
                MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 mT", formatter.formatAndConvertMetric(new BigDecimal("5500000.00"),
                MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 T", formatter.formatAndConvertMetric(new BigDecimal("5500000000.00"),
                MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 KT", formatter.formatAndConvertMetric(new BigDecimal("5500000000000.00"),
                MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 MT", formatter.formatAndConvertMetric(new BigDecimal("5500000000000000.00"),
                MagneticFluxDensityUnit.NANOTESLA));
        assertEquals("5,5 GT", formatter.formatAndConvertMetric(new BigDecimal("5500000000000000000.00"),
                MagneticFluxDensityUnit.NANOTESLA));

        assertEquals("5,5 nT", formatter.formatAndConvertMetric(new BigDecimal("5.5e-3"),
                MagneticFluxDensityUnit.MICROTESLA));
        assertEquals("5,5 µT", formatter.formatAndConvertMetric(new BigDecimal("5.50"),
                MagneticFluxDensityUnit.MICROTESLA));
        assertEquals("5,5 mT", formatter.formatAndConvertMetric(new BigDecimal("5500.00"),
                MagneticFluxDensityUnit.MICROTESLA));
    }

    /**
     * Checks that the available locales match those of the number format.
     */
    @Test
    void getAvailableLocales_whenCalled_returnsNumberFormatLocales() {
        final var locales = MagneticFluxDensityFormatter.getAvailableLocales();
        assertArrayEquals(locales, NumberFormat.getAvailableLocales());
    }

    /**
     * Checks that the default maximum fraction digits is the one of the number format.
     */
    @Test
    void getMaximumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new MagneticFluxDensityFormatter();

        assertEquals(formatter.getMaximumFractionDigits(), NumberFormat.getInstance().getMaximumFractionDigits());
    }

    /**
     * Checks that the maximum fraction digits can be changed.
     */
    @Test
    void setMaximumFractionDigits_whenValue_updatesValue() {
        final var formatter = new MagneticFluxDensityFormatter();

        formatter.setMaximumFractionDigits(2);

        assertEquals(2, formatter.getMaximumFractionDigits());
    }

    /**
     * Checks that the default maximum integer digits is the one of the number format.
     */
    @Test
    void getMaximumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new MagneticFluxDensityFormatter();

        assertEquals(formatter.getMaximumIntegerDigits(), NumberFormat.getInstance().getMaximumIntegerDigits());
    }

    /**
     * Checks that the maximum integer digits can be changed.
     */
    @Test
    void setMaximumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new MagneticFluxDensityFormatter();

        formatter.setMaximumIntegerDigits(2);

        assertEquals(2, formatter.getMaximumIntegerDigits());
    }

    /**
     * Checks that the default minimum fraction digits is the one of the number format.
     */
    @Test
    void getMinimumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new MagneticFluxDensityFormatter();

        assertEquals(formatter.getMinimumFractionDigits(), NumberFormat.getInstance().getMinimumFractionDigits());
    }

    /**
     * Checks that the minimum fraction digits can be changed.
     */
    @Test
    void setMinimumFractionDigits_whenValue_updatesValue() {
        final var formatter = new MagneticFluxDensityFormatter();

        formatter.setMinimumFractionDigits(2);

        assertEquals(2, formatter.getMinimumFractionDigits());
    }

    /**
     * Checks that the default minimum integer digits is the one of the number format.
     */
    @Test
    void getMinimumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new MagneticFluxDensityFormatter();

        assertEquals(formatter.getMinimumIntegerDigits(), NumberFormat.getInstance().getMinimumIntegerDigits());
    }

    /**
     * Checks that the minimum integer digits can be changed.
     */
    @Test
    void setMinimumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new MagneticFluxDensityFormatter();

        formatter.setMinimumIntegerDigits(2);

        assertEquals(2, formatter.getMinimumIntegerDigits());
    }

    /**
     * Checks that the default rounding mode is the one of the number format.
     */
    @Test
    void getRoundingMode_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new MagneticFluxDensityFormatter();

        assertEquals(formatter.getRoundingMode(), NumberFormat.getInstance().getRoundingMode());
    }

    /**
     * Checks that the rounding mode can be changed.
     */
    @Test
    void setRoundingMode_whenValue_updatesValue() {
        final var formatter = new MagneticFluxDensityFormatter();

        formatter.setRoundingMode(RoundingMode.UNNECESSARY);

        assertEquals(RoundingMode.UNNECESSARY, formatter.getRoundingMode());
    }

    /**
     * Checks that the default grouping flag is the one of the number format.
     */
    @Test
    void isGroupingUsed_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new MagneticFluxDensityFormatter();

        assertEquals(formatter.isGroupingUsed(), NumberFormat.getInstance().isGroupingUsed());
    }

    /**
     * Checks that the grouping flag can be toggled.
     */
    @Test
    void setGroupingUsed_whenToggled_updatesValue() {
        final var formatter = new MagneticFluxDensityFormatter();

        formatter.setGroupingUsed(!formatter.isGroupingUsed());

        assertEquals(formatter.isGroupingUsed(), !NumberFormat.getInstance().isGroupingUsed());
    }

    /**
     * Checks that the default parse integer only flag is the one of the number format.
     */
    @Test
    void isParseIntegerOnly_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new MagneticFluxDensityFormatter();

        assertEquals(formatter.isParseIntegerOnly(), NumberFormat.getInstance().isParseIntegerOnly());
    }

    /**
     * Checks that the parse integer only flag can be toggled.
     */
    @Test
    void setParseIntegerOnly_whenToggled_updatesValue() {
        final var formatter = new MagneticFluxDensityFormatter();

        formatter.setParseIntegerOnly(!formatter.isParseIntegerOnly());

        assertEquals(formatter.isParseIntegerOnly(), !NumberFormat.getInstance().isParseIntegerOnly());
    }

    /**
     * Checks that the default value and unit format pattern is returned.
     */
    @Test
    void getValueAndUnitFormatPattern_whenDefault_returnsDefaultPattern() {
        final var formatter = new MagneticFluxDensityFormatter();

        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that the value and unit format pattern can be changed.
     */
    @Test
    void setValueAndUnitFormatPattern_whenPattern_updatesPattern() {
        final var formatter = new MagneticFluxDensityFormatter();

        formatter.setValueAndUnitFormatPattern("{0}{1}");

        assertEquals("{0}{1}", formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null value and unit format pattern is rejected.
     */
    @Test
    void setValueAndUnitFormatPattern_whenNullPattern_throwsIllegalArgumentException() {
        final var formatter = new MagneticFluxDensityFormatter();

        assertThrows(IllegalArgumentException.class, () -> formatter.setValueAndUnitFormatPattern(null));
    }

    /**
     * Checks that a Spanish locale uses the metric unit system.
     */
    @Test
    void getUnitSystem_whenSpanishLocale_returnsMetric() {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem());
    }

    /**
     * Checks that a United States locale uses the metric unit system.
     */
    @Test
    void getUnitSystem_whenUnitedStatesLocale_returnsMetric() {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("en", "US"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem());
    }

    /**
     * Checks that known unit symbols, with or without trailing spaces, are valid.
     */
    @Test
    void isValidUnit_whenKnownSymbol_returnsTrue() {
        final var formatter = new MagneticFluxDensityFormatter();

        assertTrue(formatter.isValidUnit("nT"));
        assertTrue(formatter.isValidUnit("nT "));

        assertTrue(formatter.isValidUnit("µT"));
        assertTrue(formatter.isValidUnit("µT "));

        assertTrue(formatter.isValidUnit("mT"));
        assertTrue(formatter.isValidUnit("mT "));

        assertTrue(formatter.isValidUnit("T"));
        assertTrue(formatter.isValidUnit("T "));

        assertTrue(formatter.isValidUnit("KT"));
        assertTrue(formatter.isValidUnit("KT "));

        assertTrue(formatter.isValidUnit("MT"));
        assertTrue(formatter.isValidUnit("MT "));

        assertTrue(formatter.isValidUnit("GT"));
        assertTrue(formatter.isValidUnit("GT "));
    }

    /**
     * Checks that an unknown unit symbol is not valid.
     */
    @Test
    void isValidUnit_whenUnknownSymbol_returnsFalse() {
        final var formatter = new MagneticFluxDensityFormatter();

        assertFalse(formatter.isValidUnit("w"));
    }

    /**
     * Checks that texts with a value and a known unit are valid measurements.
     */
    @Test
    void isValidMeasurement_whenKnownUnit_returnsTrue() {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isValidMeasurement("5,5 nT"));

        assertTrue(formatter.isValidMeasurement("5,5 µT"));

        assertTrue(formatter.isValidMeasurement("5,5 mT"));

        assertTrue(formatter.isValidMeasurement("5,5 T"));

        assertTrue(formatter.isValidMeasurement("5,5 KT"));

        assertTrue(formatter.isValidMeasurement("5,5 MT"));

        assertTrue(formatter.isValidMeasurement("5,5 GT"));
    }

    /**
     * Checks that a text without a value is not a valid measurement.
     */
    @Test
    void isValidMeasurement_whenNoValue_returnsFalse() {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isValidMeasurement("m"));
    }

    /**
     * Checks that metric units are detected in a text.
     */
    @Test
    void isMetricUnit_whenText_detectsMetricUnits() {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isMetricUnit("5,5 nT"));

        assertTrue(formatter.isMetricUnit("5,5 µT"));

        assertTrue(formatter.isMetricUnit("5,5 mT"));

        assertTrue(formatter.isMetricUnit("5,5 T"));

        assertTrue(formatter.isMetricUnit("5,5 KT"));

        assertTrue(formatter.isMetricUnit("5,5 MT"));

        assertTrue(formatter.isMetricUnit("5,5 GT"));
    }

    /**
     * Checks that no imperial unit is detected in a text with metric units.
     */
    @Test
    void isImperialUnit_whenText_detectsNoImperialUnits() {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isImperialUnit("5,5 nT"));

        assertFalse(formatter.isImperialUnit("5,5 µT"));

        assertFalse(formatter.isImperialUnit("5,5 mT"));

        assertFalse(formatter.isImperialUnit("5,5 T"));

        assertFalse(formatter.isImperialUnit("5,5 KT"));

        assertFalse(formatter.isImperialUnit("5,5 MT"));

        assertFalse(formatter.isImperialUnit("5,5 GT"));
    }

    /**
     * Checks that the unit system is detected from the unit of a text.
     */
    @Test
    void getUnitSystem_whenKnownUnitText_returnsMetric() {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 nT"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 µT"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 mT"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 T"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 KT"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 MT"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 GT"));
    }

    /**
     * Checks that the metric unit system is returned for a text with an unknown unit.
     */
    @Test
    void getUnitSystem_whenUnknownUnitText_returnsMetric() {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 s"));
    }

    /**
     * Checks that texts with a value and a known unit are parsed.
     */
    @Test
    void parse_whenKnownUnitText_returnsMeasurement() throws ParseException, UnknownUnitException {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));

        final var b1 = formatter.parse("5,5 nT");
        assertEquals(VALUE, b1.getValue().doubleValue(), 0.0);
        assertEquals(MagneticFluxDensityUnit.NANOTESLA, b1.getUnit());

        final var b2 = formatter.parse("5,5 µT");
        assertEquals(VALUE, b2.getValue().doubleValue(), 0.0);
        assertEquals(MagneticFluxDensityUnit.MICROTESLA, b2.getUnit());

        final var b3 = formatter.parse("5,5 mT");
        assertEquals(VALUE, b3.getValue().doubleValue(), 0.0);
        assertEquals(MagneticFluxDensityUnit.MILLITESLA, b3.getUnit());

        final var b4 = formatter.parse("5,5 T");
        assertEquals(VALUE, b4.getValue().doubleValue(), 0.0);
        assertEquals(MagneticFluxDensityUnit.TESLA, b4.getUnit());

        final var b5 = formatter.parse("5,5 KT");
        assertEquals(VALUE, b5.getValue().doubleValue(), 0.0);
        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b5.getUnit());

        final var b6 = formatter.parse("5,5 MT");
        assertEquals(VALUE, b6.getValue().doubleValue(), 0.0);
        assertEquals(MagneticFluxDensityUnit.MEGATESLA, b6.getUnit());

        final var b7 = formatter.parse("5,5 GT");
        assertEquals(VALUE, b7.getValue().doubleValue(), 0.0);
        assertEquals(MagneticFluxDensityUnit.GIGATESLA, b7.getUnit());
    }

    /**
     * Checks that a text with an unknown unit is rejected.
     */
    @Test
    void parse_whenUnknownUnit_throwsUnknownUnitException() {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));

        assertThrows(UnknownUnitException.class, () -> formatter.parse("5,5 s"));
    }

    /**
     * Checks that a text without a value is rejected.
     */
    @Test
    void parse_whenNoValue_throwsParseException() {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));

        assertThrows(ParseException.class, () -> formatter.parse("m"));
    }

    /**
     * Checks that the unit is found from the text of a measurement.
     */
    @Test
    void findUnit_whenKnownUnitText_returnsUnit() {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));

        assertEquals(MagneticFluxDensityUnit.NANOTESLA, formatter.findUnit("5,5 nT"));

        assertEquals(MagneticFluxDensityUnit.MICROTESLA, formatter.findUnit("5,5 µT"));

        assertEquals(MagneticFluxDensityUnit.MILLITESLA, formatter.findUnit("5,5 mT"));

        assertEquals(MagneticFluxDensityUnit.TESLA, formatter.findUnit("5,5 T"));

        assertEquals(MagneticFluxDensityUnit.KILOTESLA, formatter.findUnit("5,5 KT"));

        assertEquals(MagneticFluxDensityUnit.MEGATESLA, formatter.findUnit("5,5 MT"));

        assertEquals(MagneticFluxDensityUnit.GIGATESLA, formatter.findUnit("5,5 GT"));
    }

    /**
     * Checks that no unit is found for a text with an unknown unit.
     */
    @Test
    void findUnit_whenUnknownUnitText_returnsNull() {
        final var formatter = new MagneticFluxDensityFormatter(new Locale("es", "ES"));

        assertNull(formatter.findUnit("5,5 s"));
    }

    /**
     * Checks that the symbol of every unit is returned.
     */
    @Test
    void getUnitSymbol_whenValidUnit_returnsSymbol() {
        final var formatter = new MagneticFluxDensityFormatter();

        assertEquals(MagneticFluxDensityFormatter.NANOTESLA,
                formatter.getUnitSymbol(MagneticFluxDensityUnit.NANOTESLA));
        assertEquals(MagneticFluxDensityFormatter.MICROTESLA,
                formatter.getUnitSymbol(MagneticFluxDensityUnit.MICROTESLA));
        assertEquals(MagneticFluxDensityFormatter.MILLITESLA,
                formatter.getUnitSymbol(MagneticFluxDensityUnit.MILLITESLA));
        assertEquals(MagneticFluxDensityFormatter.TESLA, formatter.getUnitSymbol(MagneticFluxDensityUnit.TESLA));
        assertEquals(MagneticFluxDensityFormatter.KILOTESLA,
                formatter.getUnitSymbol(MagneticFluxDensityUnit.KILOTESLA));
        assertEquals(MagneticFluxDensityFormatter.MEGATESLA,
                formatter.getUnitSymbol(MagneticFluxDensityUnit.MEGATESLA));
        assertEquals(MagneticFluxDensityFormatter.GIGATESLA,
                formatter.getUnitSymbol(MagneticFluxDensityUnit.GIGATESLA));
    }
}
