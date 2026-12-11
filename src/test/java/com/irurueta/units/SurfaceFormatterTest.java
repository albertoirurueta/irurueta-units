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
 * Unit tests for {@link SurfaceFormatter}.
 */
class SurfaceFormatterTest {

    /**
     * Value used when formatting and parsing surfaces.
     */
    private static final double VALUE = 5.5;

    /**
     * Value in square millimeters that is converted to square centimeters.
     */
    private static final double MILLIMETERS_AS_CENTIMETERS = 505.00;

    /**
     * Value in square millimeters that is converted to square meters.
     */
    private static final double MILLIMETERS_AS_METERS = 5000005.00;

    /**
     * Value in square millimeters that is converted to square kilometers.
     */
    private static final double MILLIMETERS_AS_KILOMETERS = 5000000000000.50;

    /**
     * Value in square inches that is converted to square feet.
     */
    private static final double INCHES_AS_FEET = 180.0;

    /**
     * Value in square feet that is converted to square yards.
     */
    private static final double FEET_AS_YARDS = 16.50;

    /**
     * Value in acres that is converted to square miles.
     */
    private static final double ACRES_AS_SQUARE_MILES = 3520.0;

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
        final var formatter = new SurfaceFormatter();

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
        final var formatter = new SurfaceFormatter(locale);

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
        assertThrows(IllegalArgumentException.class, () -> new SurfaceFormatter((Locale) null));
    }

    /**
     * Checks that the copy constructor copies the configuration of the formatter.
     */
    @Test
    void constructor_whenFormatter_copiesFormatter() {
        final var locale = new Locale("es", "ES");
        final var formatter = new SurfaceFormatter(locale);
        final var formatter2 = new SurfaceFormatter(formatter);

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
        assertThrows(NullPointerException.class, () -> new SurfaceFormatter((SurfaceFormatter) null));
    }

    /**
     * Checks that a clone of a new formatter is an equal but different instance.
     */
    @Test
    void clone_whenNewFormatter_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new SurfaceFormatter();
        final var formatter2 = (SurfaceFormatter) formatter1.clone();

        assertNotSame(formatter1, formatter2);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that a clone made after initializing the internal number format is an equal but different instance.
     */
    @Test
    void clone_whenNumberFormatInitialized_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new SurfaceFormatter();
        assertNotNull(formatter1.format(SAMPLE_VALUE, SurfaceUnit.SQUARE_METER, new StringBuffer(),
                new FieldPosition(0)));
        final var formatter3 = (SurfaceFormatter) formatter1.clone();

        assertNotSame(formatter1, formatter3);
        assertEquals(formatter1, formatter3);
    }

    /**
     * Checks that formatters with the same locale are equal.
     */
    @Test
    void equals_whenSameLocale_returnsTrue() {
        final var formatter1 = new SurfaceFormatter(Locale.ENGLISH);
        final var formatter2 = new SurfaceFormatter(Locale.ENGLISH);

        //noinspection EqualsWithItself
        assertEquals(formatter1, formatter1);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that formatters with different locales are not equal.
     */
    @Test
    void equals_whenDifferentLocale_returnsFalse() {
        final var formatter1 = new SurfaceFormatter(Locale.ENGLISH);
        final var formatter3 = new SurfaceFormatter(Locale.FRENCH);

        assertNotEquals(formatter1, formatter3);
    }

    /**
     * Checks that a formatter is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var formatter1 = new SurfaceFormatter(Locale.ENGLISH);

        assertNotEquals(formatter1, new Object());
        assertNotEquals(null, formatter1);
    }

    /**
     * Checks that formatters with the same locale have the same hash code.
     */
    @Test
    void hashCode_whenSameLocale_returnsSameHashCode() {
        final var formatter1 = new SurfaceFormatter(Locale.ENGLISH);
        final var formatter2 = new SurfaceFormatter(Locale.ENGLISH);

        assertEquals(formatter1.hashCode(), formatter1.hashCode());
        assertEquals(formatter1.hashCode(), formatter2.hashCode());
    }

    /**
     * Checks that formatters with different locales have different hash codes.
     */
    @Test
    void hashCode_whenDifferentLocale_returnsDifferentHashCode() {
        final var formatter1 = new SurfaceFormatter(Locale.ENGLISH);
        final var formatter3 = new SurfaceFormatter(Locale.FRENCH);

        assertNotEquals(formatter1.hashCode(), formatter3.hashCode());
    }

    /**
     * Checks that a BigDecimal value is formatted with every unit symbol.
     */
    @Test
    void format_whenBigDecimalAndUnit_returnsValueAndSymbol() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));

        assertEquals("5,5 mm²", formatter.format(new BigDecimal(VALUE), SurfaceUnit.SQUARE_MILLIMETER));
        assertEquals("5,5 cm²", formatter.format(new BigDecimal(VALUE), SurfaceUnit.SQUARE_CENTIMETER));
        assertEquals("5,5 m²", formatter.format(new BigDecimal(VALUE), SurfaceUnit.SQUARE_METER));
        assertEquals("5,5 Km²", formatter.format(new BigDecimal(VALUE), SurfaceUnit.SQUARE_KILOMETER));
        assertEquals("5,5 sq in", formatter.format(new BigDecimal(VALUE), SurfaceUnit.SQUARE_INCH));
        assertEquals("5,5 sq ft", formatter.format(new BigDecimal(VALUE), SurfaceUnit.SQUARE_FOOT));
        assertEquals("5,5 sq yd", formatter.format(new BigDecimal(VALUE), SurfaceUnit.SQUARE_YARD));
        assertEquals("5,5 sq mi", formatter.format(new BigDecimal(VALUE), SurfaceUnit.SQUARE_MILE));
        assertEquals("5,5 ca", formatter.format(new BigDecimal(VALUE), SurfaceUnit.CENTIARE));
        assertEquals("5,5 a", formatter.format(new BigDecimal(VALUE), SurfaceUnit.ARE));
        assertEquals("5,5 daa", formatter.format(new BigDecimal(VALUE), SurfaceUnit.DECARE));
        assertEquals("5,5 ha", formatter.format(new BigDecimal(VALUE), SurfaceUnit.HECTARE));
        assertEquals("5,5 acre", formatter.format(new BigDecimal(VALUE), SurfaceUnit.ACRE));
    }

    /**
     * Checks that a BigDecimal value is formatted into a buffer with every unit symbol.
     */
    @Test
    void format_whenBigDecimalUnitAndBuffer_appendsValueAndSymbol() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));
        assertEquals("5,5 mm²",
                formatter.format(new BigDecimal(VALUE), SurfaceUnit.SQUARE_MILLIMETER, new StringBuffer(),
                    new FieldPosition(0)).toString());
        assertEquals("5,5 cm²",
                formatter.format(new BigDecimal(VALUE), SurfaceUnit.SQUARE_CENTIMETER, new StringBuffer(),
                    new FieldPosition(0)).toString());
        assertEquals("5,5 m²", formatter.format(new BigDecimal(VALUE), SurfaceUnit.SQUARE_METER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 Km²",
                formatter.format(new BigDecimal(VALUE), SurfaceUnit.SQUARE_KILOMETER, new StringBuffer(),
                    new FieldPosition(0)).toString());
        assertEquals("5,5 sq in", formatter.format(new BigDecimal(VALUE), SurfaceUnit.SQUARE_INCH, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 sq ft", formatter.format(new BigDecimal(VALUE), SurfaceUnit.SQUARE_FOOT, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 sq yd", formatter.format(new BigDecimal(VALUE), SurfaceUnit.SQUARE_YARD, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 sq mi", formatter.format(new BigDecimal(VALUE), SurfaceUnit.SQUARE_MILE, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ca", formatter.format(new BigDecimal(VALUE), SurfaceUnit.CENTIARE, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 a", formatter.format(new BigDecimal(VALUE), SurfaceUnit.ARE, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 daa", formatter.format(new BigDecimal(VALUE), SurfaceUnit.DECARE, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ha", formatter.format(new BigDecimal(VALUE), SurfaceUnit.HECTARE, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 acre", formatter.format(new BigDecimal(VALUE), SurfaceUnit.ACRE, new StringBuffer(),
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a primitive value is formatted with every unit symbol.
     */
    @Test
    void format_whenDoubleAndUnit_returnsValueAndSymbol() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));

        assertEquals("5,5 mm²", formatter.format(VALUE, SurfaceUnit.SQUARE_MILLIMETER));
        assertEquals("5,5 cm²", formatter.format(VALUE, SurfaceUnit.SQUARE_CENTIMETER));
        assertEquals("5,5 m²", formatter.format(VALUE, SurfaceUnit.SQUARE_METER));
        assertEquals("5,5 Km²", formatter.format(VALUE, SurfaceUnit.SQUARE_KILOMETER));
        assertEquals("5,5 sq in", formatter.format(VALUE, SurfaceUnit.SQUARE_INCH));
        assertEquals("5,5 sq ft", formatter.format(VALUE, SurfaceUnit.SQUARE_FOOT));
        assertEquals("5,5 sq yd", formatter.format(VALUE, SurfaceUnit.SQUARE_YARD));
        assertEquals("5,5 sq mi", formatter.format(VALUE, SurfaceUnit.SQUARE_MILE));
        assertEquals("5,5 ca", formatter.format(VALUE, SurfaceUnit.CENTIARE));
        assertEquals("5,5 a", formatter.format(VALUE, SurfaceUnit.ARE));
        assertEquals("5,5 daa", formatter.format(VALUE, SurfaceUnit.DECARE));
        assertEquals("5,5 ha", formatter.format(VALUE, SurfaceUnit.HECTARE));
        assertEquals("5,5 acre", formatter.format(VALUE, SurfaceUnit.ACRE));
    }

    /**
     * Checks that a primitive value is formatted into a buffer with every unit symbol.
     */
    @Test
    void format_whenDoubleUnitAndBuffer_appendsValueAndSymbol() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));
        assertEquals("5,5 mm²", formatter.format(VALUE, SurfaceUnit.SQUARE_MILLIMETER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 cm²", formatter.format(VALUE, SurfaceUnit.SQUARE_CENTIMETER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 m²", formatter.format(VALUE, SurfaceUnit.SQUARE_METER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 Km²", formatter.format(VALUE, SurfaceUnit.SQUARE_KILOMETER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 sq in", formatter.format(VALUE, SurfaceUnit.SQUARE_INCH, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 sq ft", formatter.format(VALUE, SurfaceUnit.SQUARE_FOOT, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 sq yd", formatter.format(VALUE, SurfaceUnit.SQUARE_YARD, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 sq mi", formatter.format(VALUE, SurfaceUnit.SQUARE_MILE, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ca", formatter.format(VALUE, SurfaceUnit.CENTIARE, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 a", formatter.format(VALUE, SurfaceUnit.ARE, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 daa", formatter.format(VALUE, SurfaceUnit.DECARE, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ha", formatter.format(VALUE, SurfaceUnit.HECTARE, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 acre", formatter.format(VALUE, SurfaceUnit.ACRE, new StringBuffer(),
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a surface is formatted with every unit symbol.
     */
    @Test
    void format_whenSurface_returnsValueAndSymbol() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));

        assertEquals("5,5 mm²", formatter.format(new Surface(VALUE, SurfaceUnit.SQUARE_MILLIMETER)));
        assertEquals("5,5 cm²", formatter.format(new Surface(VALUE, SurfaceUnit.SQUARE_CENTIMETER)));
        assertEquals("5,5 m²", formatter.format(new Surface(VALUE, SurfaceUnit.SQUARE_METER)));
        assertEquals("5,5 Km²", formatter.format(new Surface(VALUE, SurfaceUnit.SQUARE_KILOMETER)));
        assertEquals("5,5 sq in", formatter.format(new Surface(VALUE, SurfaceUnit.SQUARE_INCH)));
        assertEquals("5,5 sq ft", formatter.format(new Surface(VALUE, SurfaceUnit.SQUARE_FOOT)));
        assertEquals("5,5 sq yd", formatter.format(new Surface(VALUE, SurfaceUnit.SQUARE_YARD)));
        assertEquals("5,5 sq mi", formatter.format(new Surface(VALUE, SurfaceUnit.SQUARE_MILE)));
        assertEquals("5,5 ca", formatter.format(new Surface(VALUE, SurfaceUnit.CENTIARE)));
        assertEquals("5,5 a", formatter.format(new Surface(VALUE, SurfaceUnit.ARE)));
        assertEquals("5,5 daa", formatter.format(new Surface(VALUE, SurfaceUnit.DECARE)));
        assertEquals("5,5 ha", formatter.format(new Surface(VALUE, SurfaceUnit.HECTARE)));
        assertEquals("5,5 acre", formatter.format(new Surface(VALUE, SurfaceUnit.ACRE)));
    }

    /**
     * Checks that a surface is formatted into a buffer with every unit symbol.
     */
    @Test
    void format_whenSurfaceAndBuffer_appendsValueAndSymbol() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));
        assertEquals("5,5 mm²", formatter.format(new Surface(VALUE, SurfaceUnit.SQUARE_MILLIMETER), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 cm²", formatter.format(new Surface(VALUE, SurfaceUnit.SQUARE_CENTIMETER), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 m²", formatter.format(new Surface(VALUE, SurfaceUnit.SQUARE_METER), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 Km²", formatter.format(new Surface(VALUE, SurfaceUnit.SQUARE_KILOMETER), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 sq in", formatter.format(new Surface(VALUE, SurfaceUnit.SQUARE_INCH), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 sq ft", formatter.format(new Surface(VALUE, SurfaceUnit.SQUARE_FOOT), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 sq yd", formatter.format(new Surface(VALUE, SurfaceUnit.SQUARE_YARD), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 sq mi", formatter.format(new Surface(VALUE, SurfaceUnit.SQUARE_MILE), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ca", formatter.format(new Surface(VALUE, SurfaceUnit.CENTIARE), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 a", formatter.format(new Surface(VALUE, SurfaceUnit.ARE), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 daa", formatter.format(new Surface(VALUE, SurfaceUnit.DECARE), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ha", formatter.format(new Surface(VALUE, SurfaceUnit.HECTARE), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 acre", formatter.format(new Surface(VALUE, SurfaceUnit.ACRE), new StringBuffer(),
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a BigDecimal measurement is converted to the best metric unit for a metric locale.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndMetricLocale_returnsMetricValue() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 mm²", formatter.formatAndConvert(new BigDecimal("5.50"),
                SurfaceUnit.SQUARE_MILLIMETER));
        assertEquals("5,05 cm²", formatter.formatAndConvert(new BigDecimal("505.00"),
                SurfaceUnit.SQUARE_MILLIMETER));
        assertEquals("5 m²", formatter.formatAndConvert(new BigDecimal("5000005.00"),
                SurfaceUnit.SQUARE_MILLIMETER));
        assertEquals("5 Km²", formatter.formatAndConvert(new BigDecimal("5000000000000.50"),
                SurfaceUnit.SQUARE_MILLIMETER));

        assertEquals("6,45 cm²", formatter.formatAndConvert(new BigDecimal("1.0"),
                SurfaceUnit.SQUARE_INCH));
        assertEquals("929,03 cm²", formatter.formatAndConvert(new BigDecimal("1.0"),
                SurfaceUnit.SQUARE_FOOT));
        assertEquals("8.361,27 cm²", formatter.formatAndConvert(new BigDecimal("1.0"),
                SurfaceUnit.SQUARE_YARD));
        assertEquals("2,59 Km²", formatter.formatAndConvert(new BigDecimal("1.0"),
                SurfaceUnit.SQUARE_MILE));

        assertEquals("1 m²", formatter.formatAndConvert(new BigDecimal("1.0"), SurfaceUnit.CENTIARE));
        assertEquals("100 m²", formatter.formatAndConvert(new BigDecimal("1.0"), SurfaceUnit.ARE));
        assertEquals("1.000 m²", formatter.formatAndConvert(new BigDecimal("1.0"), SurfaceUnit.DECARE));
        assertEquals("10.000 m²", formatter.formatAndConvert(new BigDecimal("1.0"), SurfaceUnit.HECTARE));
        assertEquals("4.046,86 m²", formatter.formatAndConvert(new BigDecimal("1.0"), SurfaceUnit.ACRE));
    }

    /**
     * Checks that a BigDecimal measurement is converted to the best imperial unit for an imperial locale.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndImperialLocale_returnsImperialValue() {
        final var formatter = new SurfaceFormatter(new Locale("en", "US"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5.5 sq in", formatter.formatAndConvert(new BigDecimal("5.50"),
                SurfaceUnit.SQUARE_INCH));
        assertEquals("1.25 sq ft", formatter.formatAndConvert(new BigDecimal("180.0"),
                SurfaceUnit.SQUARE_INCH));
        assertEquals("1.83 sq yd", formatter.formatAndConvert(new BigDecimal("16.50"),
                SurfaceUnit.SQUARE_FOOT));
        assertEquals("5.5 sq mi", formatter.formatAndConvert(new BigDecimal("3520.0"), SurfaceUnit.ACRE));
    }

    /**
     * Checks that a primitive measurement is converted to the best metric unit for a metric locale.
     */
    @Test
    void formatAndConvert_whenDoubleAndMetricLocale_returnsMetricValue() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 mm²", formatter.formatAndConvert(VALUE, SurfaceUnit.SQUARE_MILLIMETER));
        assertEquals("5,05 cm²", formatter.formatAndConvert(MILLIMETERS_AS_CENTIMETERS, SurfaceUnit.SQUARE_MILLIMETER));
        assertEquals("5 m²", formatter.formatAndConvert(MILLIMETERS_AS_METERS, SurfaceUnit.SQUARE_MILLIMETER));
        assertEquals("5 Km²", formatter.formatAndConvert(MILLIMETERS_AS_KILOMETERS,
                SurfaceUnit.SQUARE_MILLIMETER));

        assertEquals("6,45 cm²", formatter.formatAndConvert(1.0, SurfaceUnit.SQUARE_INCH));
        assertEquals("929,03 cm²", formatter.formatAndConvert(1.0, SurfaceUnit.SQUARE_FOOT));
        assertEquals("8.361,27 cm²", formatter.formatAndConvert(1.0, SurfaceUnit.SQUARE_YARD));
        assertEquals("2,59 Km²", formatter.formatAndConvert(1.0, SurfaceUnit.SQUARE_MILE));

        assertEquals("1 m²", formatter.formatAndConvert(1.0, SurfaceUnit.CENTIARE));
        assertEquals("100 m²", formatter.formatAndConvert(1.0, SurfaceUnit.ARE));
        assertEquals("1.000 m²", formatter.formatAndConvert(1.0, SurfaceUnit.DECARE));
        assertEquals("10.000 m²", formatter.formatAndConvert(1.0, SurfaceUnit.HECTARE));
        assertEquals("4.046,86 m²", formatter.formatAndConvert(1.0, SurfaceUnit.ACRE));
    }

    /**
     * Checks that a primitive measurement is converted to the best imperial unit for an imperial locale.
     */
    @Test
    void formatAndConvert_whenDoubleAndImperialLocale_returnsImperialValue() {
        final var formatter = new SurfaceFormatter(new Locale("en", "US"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5.5 sq in", formatter.formatAndConvert(VALUE, SurfaceUnit.SQUARE_INCH));
        assertEquals("1.25 sq ft", formatter.formatAndConvert(INCHES_AS_FEET, SurfaceUnit.SQUARE_INCH));
        assertEquals("1.83 sq yd", formatter.formatAndConvert(FEET_AS_YARDS, SurfaceUnit.SQUARE_FOOT));
        assertEquals("5.5 sq mi", formatter.formatAndConvert(ACRES_AS_SQUARE_MILES, SurfaceUnit.ACRE));
    }

    /**
     * Checks that a surface is converted to the best metric unit for a metric locale.
     */
    @Test
    void formatAndConvert_whenSurfaceAndMetricLocale_returnsMetricValue() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 mm²", formatter.formatAndConvert(new Surface(VALUE,
                SurfaceUnit.SQUARE_MILLIMETER)));
        assertEquals("5,05 cm²", formatter.formatAndConvert(new Surface(MILLIMETERS_AS_CENTIMETERS,
                SurfaceUnit.SQUARE_MILLIMETER)));
        assertEquals("5 m²", formatter.formatAndConvert(new Surface(MILLIMETERS_AS_METERS,
                SurfaceUnit.SQUARE_MILLIMETER)));
        assertEquals("5 Km²", formatter.formatAndConvert(new Surface(MILLIMETERS_AS_KILOMETERS,
                SurfaceUnit.SQUARE_MILLIMETER)));

        assertEquals("6,45 cm²", formatter.formatAndConvert(new Surface(1.0, SurfaceUnit.SQUARE_INCH)));
        assertEquals("929,03 cm²", formatter.formatAndConvert(new Surface(1.0,
                SurfaceUnit.SQUARE_FOOT)));
        assertEquals("8.361,27 cm²", formatter.formatAndConvert(new Surface(1.0,
                SurfaceUnit.SQUARE_YARD)));
        assertEquals("2,59 Km²", formatter.formatAndConvert(new Surface(1.0, SurfaceUnit.SQUARE_MILE)));

        assertEquals("1 m²", formatter.formatAndConvert(new Surface(1.0, SurfaceUnit.CENTIARE)));
        assertEquals("100 m²", formatter.formatAndConvert(new Surface(1.0, SurfaceUnit.ARE)));
        assertEquals("1.000 m²", formatter.formatAndConvert(new Surface(1.0, SurfaceUnit.DECARE)));
        assertEquals("10.000 m²", formatter.formatAndConvert(new Surface(1.0, SurfaceUnit.HECTARE)));
        assertEquals("4.046,86 m²", formatter.formatAndConvert(new Surface(1.0, SurfaceUnit.ACRE)));
    }

    /**
     * Checks that a surface is converted to the best imperial unit for an imperial locale.
     */
    @Test
    void formatAndConvert_whenSurfaceAndImperialLocale_returnsImperialValue() {
        final var formatter = new SurfaceFormatter(new Locale("en", "US"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5.5 sq in", formatter.formatAndConvert(new Surface(VALUE,
                SurfaceUnit.SQUARE_INCH)));
        assertEquals("1.25 sq ft", formatter.formatAndConvert(new Surface(INCHES_AS_FEET,
                SurfaceUnit.SQUARE_INCH)));
        assertEquals("1.83 sq yd", formatter.formatAndConvert(new Surface(FEET_AS_YARDS,
                SurfaceUnit.SQUARE_FOOT)));
        assertEquals("5.5 sq mi", formatter.formatAndConvert(new Surface(ACRES_AS_SQUARE_MILES,
                SurfaceUnit.ACRE)));
    }

    /**
     * Checks that a BigDecimal measurement is converted to the best unit of the metric system.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndMetricUnitSystem_returnsMetricValue() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 mm²", formatter.formatAndConvert(new BigDecimal("5.50"),
                SurfaceUnit.SQUARE_MILLIMETER, UnitSystem.METRIC));
        assertEquals("5,05 cm²", formatter.formatAndConvert(new BigDecimal("505.00"),
                SurfaceUnit.SQUARE_MILLIMETER, UnitSystem.METRIC));
        assertEquals("5 m²", formatter.formatAndConvert(new BigDecimal("5000005.00"),
                SurfaceUnit.SQUARE_MILLIMETER, UnitSystem.METRIC));
        assertEquals("5 Km²", formatter.formatAndConvert(new BigDecimal("5000000000000.50"),
                SurfaceUnit.SQUARE_MILLIMETER, UnitSystem.METRIC));
    }

    /**
     * Checks that a BigDecimal measurement is converted to the best unit of the imperial system.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndImperialUnitSystem_returnsImperialValue() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("1 sq in", formatter.formatAndConvert(new BigDecimal("1.0"),
                SurfaceUnit.SQUARE_INCH, UnitSystem.IMPERIAL));
        assertEquals("1 sq ft", formatter.formatAndConvert(new BigDecimal("1.0"),
                SurfaceUnit.SQUARE_FOOT, UnitSystem.IMPERIAL));
        assertEquals("1 sq yd", formatter.formatAndConvert(new BigDecimal("1.0"),
                SurfaceUnit.SQUARE_YARD, UnitSystem.IMPERIAL));
        assertEquals("1 sq mi", formatter.formatAndConvert(new BigDecimal("1.0"),
                SurfaceUnit.SQUARE_MILE, UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a primitive measurement is converted to the best unit of the metric system.
     */
    @Test
    void formatAndConvert_whenDoubleAndMetricUnitSystem_returnsMetricValue() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 mm²",
                formatter.formatAndConvert(VALUE, SurfaceUnit.SQUARE_MILLIMETER, UnitSystem.METRIC));
        assertEquals("5,05 cm²",
                formatter.formatAndConvert(MILLIMETERS_AS_CENTIMETERS, SurfaceUnit.SQUARE_MILLIMETER,
                        UnitSystem.METRIC));
        assertEquals("5 m²",
                formatter.formatAndConvert(MILLIMETERS_AS_METERS, SurfaceUnit.SQUARE_MILLIMETER, UnitSystem.METRIC));
        assertEquals("5 Km²",
                formatter.formatAndConvert(MILLIMETERS_AS_KILOMETERS, SurfaceUnit.SQUARE_MILLIMETER,
                        UnitSystem.METRIC));
    }

    /**
     * Checks that a primitive measurement is converted to the best unit of the imperial system.
     */
    @Test
    void formatAndConvert_whenDoubleAndImperialUnitSystem_returnsImperialValue() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("1 sq in",
                formatter.formatAndConvert(1.0, SurfaceUnit.SQUARE_INCH, UnitSystem.IMPERIAL));
        assertEquals("1 sq ft",
                formatter.formatAndConvert(1.0, SurfaceUnit.SQUARE_FOOT, UnitSystem.IMPERIAL));
        assertEquals("1 sq yd",
                formatter.formatAndConvert(1.0, SurfaceUnit.SQUARE_YARD, UnitSystem.IMPERIAL));
        assertEquals("1 sq mi",
                formatter.formatAndConvert(1.0, SurfaceUnit.SQUARE_MILE, UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a surface is converted to the best unit of the metric system.
     */
    @Test
    void formatAndConvert_whenSurfaceAndMetricUnitSystem_returnsMetricValue() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 mm²", formatter.formatAndConvert(new Surface(VALUE,
                SurfaceUnit.SQUARE_MILLIMETER), UnitSystem.METRIC));
        assertEquals("5,05 cm²", formatter.formatAndConvert(new Surface(MILLIMETERS_AS_CENTIMETERS,
                SurfaceUnit.SQUARE_MILLIMETER), UnitSystem.METRIC));
        assertEquals("5 m²", formatter.formatAndConvert(new Surface(MILLIMETERS_AS_METERS,
                SurfaceUnit.SQUARE_MILLIMETER), UnitSystem.METRIC));
        assertEquals("5 Km²", formatter.formatAndConvert(new Surface(MILLIMETERS_AS_KILOMETERS,
                SurfaceUnit.SQUARE_MILLIMETER), UnitSystem.METRIC));
    }

    /**
     * Checks that a surface is converted to the best unit of the imperial system.
     */
    @Test
    void formatAndConvert_whenSurfaceAndImperialUnitSystem_returnsImperialValue() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("1 sq in", formatter.formatAndConvert(new Surface(1.0, SurfaceUnit.SQUARE_INCH),
                UnitSystem.IMPERIAL));
        assertEquals("1 sq ft", formatter.formatAndConvert(new Surface(1.0, SurfaceUnit.SQUARE_FOOT),
                UnitSystem.IMPERIAL));
        assertEquals("1 sq yd", formatter.formatAndConvert(new Surface(1.0, SurfaceUnit.SQUARE_YARD),
                UnitSystem.IMPERIAL));
        assertEquals("1 sq mi", formatter.formatAndConvert(new Surface(1.0, SurfaceUnit.SQUARE_MILE),
                UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a BigDecimal measurement is converted to the best metric unit.
     */
    @Test
    void formatAndConvertMetric_whenBigDecimalAndUnit_returnsMetricValue() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(2);

        assertEquals("5,5 mm²", formatter.formatAndConvertMetric(new BigDecimal("5.50"),
                SurfaceUnit.SQUARE_MILLIMETER));
        assertEquals("5,05 cm²", formatter.formatAndConvertMetric(new BigDecimal("505.00"),
                SurfaceUnit.SQUARE_MILLIMETER));
        assertEquals("5 m²", formatter.formatAndConvertMetric(new BigDecimal("5000005.00"),
                SurfaceUnit.SQUARE_MILLIMETER));
        assertEquals("5 Km²", formatter.formatAndConvertMetric(new BigDecimal("5000000000000.50"),
                SurfaceUnit.SQUARE_MILLIMETER));

        assertEquals("6,45 cm²", formatter.formatAndConvertMetric(new BigDecimal("1.0"),
                SurfaceUnit.SQUARE_INCH));
        assertEquals("929,03 cm²", formatter.formatAndConvertMetric(new BigDecimal("1.0"),
                SurfaceUnit.SQUARE_FOOT));
        assertEquals("8.361,27 cm²", formatter.formatAndConvertMetric(new BigDecimal("1.0"),
                SurfaceUnit.SQUARE_YARD));
        assertEquals("2,59 Km²", formatter.formatAndConvertMetric(new BigDecimal("1.0"),
                SurfaceUnit.SQUARE_MILE));

        assertEquals("1 m²", formatter.formatAndConvertMetric(new BigDecimal("1.0"),
                SurfaceUnit.CENTIARE));
        assertEquals("100 m²", formatter.formatAndConvertMetric(new BigDecimal("1.0"), SurfaceUnit.ARE));
        assertEquals("1.000 m²", formatter.formatAndConvertMetric(new BigDecimal("1.0"),
                SurfaceUnit.DECARE));
        assertEquals("10.000 m²", formatter.formatAndConvertMetric(new BigDecimal("1.0"),
                SurfaceUnit.HECTARE));
        assertEquals("4.046,86 m²", formatter.formatAndConvertMetric(new BigDecimal("1.0"),
                SurfaceUnit.ACRE));
    }

    /**
     * Checks that a BigDecimal measurement is converted to the best imperial unit.
     */
    @Test
    void formatAndConvertImperial_whenBigDecimalAndUnit_returnsImperialValue() {
        final var l = new Locale("en", "US");

        final var formatter = new SurfaceFormatter(l);
        formatter.setMaximumFractionDigits(2);

        assertEquals("5.5 sq in", formatter.formatAndConvertImperial(new BigDecimal("5.50"),
                SurfaceUnit.SQUARE_INCH));
        assertEquals("1.25 sq ft", formatter.formatAndConvertImperial(new BigDecimal("180.0"),
                SurfaceUnit.SQUARE_INCH));
        assertEquals("1.83 sq yd", formatter.formatAndConvertImperial(new BigDecimal("16.50"),
                SurfaceUnit.SQUARE_FOOT));
        assertEquals("5.5 sq mi", formatter.formatAndConvertImperial(new BigDecimal("3520.0"),
                SurfaceUnit.ACRE));
    }

    /**
     * Checks that the available locales are those of the number format.
     */
    @Test
    void getAvailableLocales_whenCalled_returnsNumberFormatLocales() {
        final var locales = SurfaceFormatter.getAvailableLocales();
        assertArrayEquals(locales, NumberFormat.getAvailableLocales());
    }

    /**
     * Checks that the default MaximumFractionDigits is the one of the number format.
     */
    @Test
    void getMaximumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new SurfaceFormatter();

        assertEquals(formatter.getMaximumFractionDigits(), NumberFormat.getInstance().getMaximumFractionDigits());
    }

    /**
     * Checks that the MaximumFractionDigits can be updated.
     */
    @Test
    void setMaximumFractionDigits_whenValue_updatesValue() {
        final var formatter = new SurfaceFormatter();

        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumFractionDigits());
    }

    /**
     * Checks that the default MaximumIntegerDigits is the one of the number format.
     */
    @Test
    void getMaximumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new SurfaceFormatter();

        assertEquals(formatter.getMaximumIntegerDigits(), NumberFormat.getInstance().getMaximumIntegerDigits());
    }

    /**
     * Checks that the MaximumIntegerDigits can be updated.
     */
    @Test
    void setMaximumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new SurfaceFormatter();

        formatter.setMaximumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumIntegerDigits());
    }

    /**
     * Checks that the default MinimumFractionDigits is the one of the number format.
     */
    @Test
    void getMinimumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new SurfaceFormatter();

        assertEquals(formatter.getMinimumFractionDigits(), NumberFormat.getInstance().getMinimumFractionDigits());
    }

    /**
     * Checks that the MinimumFractionDigits can be updated.
     */
    @Test
    void setMinimumFractionDigits_whenValue_updatesValue() {
        final var formatter = new SurfaceFormatter();

        formatter.setMinimumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumFractionDigits());
    }

    /**
     * Checks that the default MinimumIntegerDigits is the one of the number format.
     */
    @Test
    void getMinimumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new SurfaceFormatter();

        assertEquals(formatter.getMinimumIntegerDigits(), NumberFormat.getInstance().getMinimumIntegerDigits());
    }

    /**
     * Checks that the MinimumIntegerDigits can be updated.
     */
    @Test
    void setMinimumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new SurfaceFormatter();

        formatter.setMinimumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumIntegerDigits());
    }

    /**
     * Checks that the default rounding mode is the one of the number format.
     */
    @Test
    void getRoundingMode_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new SurfaceFormatter();

        assertEquals(formatter.getRoundingMode(), NumberFormat.getInstance().getRoundingMode());
    }

    /**
     * Checks that the rounding mode can be updated.
     */
    @Test
    void setRoundingMode_whenValue_updatesValue() {
        final var formatter = new SurfaceFormatter();

        formatter.setRoundingMode(RoundingMode.UNNECESSARY);

        assertEquals(RoundingMode.UNNECESSARY, formatter.getRoundingMode());
    }

    /**
     * Checks that the default grouping usage is the one of the number format.
     */
    @Test
    void isGroupingUsed_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new SurfaceFormatter();

        assertEquals(formatter.isGroupingUsed(), NumberFormat.getInstance().isGroupingUsed());
    }

    /**
     * Checks that the grouping usage can be toggled.
     */
    @Test
    void setGroupingUsed_whenToggled_updatesValue() {
        final var formatter = new SurfaceFormatter();

        formatter.setGroupingUsed(!formatter.isGroupingUsed());

        assertEquals(!NumberFormat.getInstance().isGroupingUsed(), formatter.isGroupingUsed());
    }

    /**
     * Checks that the default integer-only parsing is the one of the number format.
     */
    @Test
    void isParseIntegerOnly_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new SurfaceFormatter();

        assertEquals(formatter.isParseIntegerOnly(), NumberFormat.getInstance().isParseIntegerOnly());
    }

    /**
     * Checks that integer-only parsing can be toggled.
     */
    @Test
    void setParseIntegerOnly_whenToggled_updatesValue() {
        final var formatter = new SurfaceFormatter();

        formatter.setParseIntegerOnly(!formatter.isParseIntegerOnly());

        assertEquals(!NumberFormat.getInstance().isParseIntegerOnly(), formatter.isParseIntegerOnly());
    }

    /**
     * Checks that the default pattern is the default value and unit pattern.
     */
    @Test
    void getValueAndUnitFormatPattern_whenDefault_returnsDefaultPattern() {
        final var formatter = new SurfaceFormatter();

        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that the value and unit pattern can be updated.
     */
    @Test
    void setValueAndUnitFormatPattern_whenPattern_updatesPattern() {
        final var formatter = new SurfaceFormatter();

        formatter.setValueAndUnitFormatPattern(CUSTOM_PATTERN);

        assertEquals(CUSTOM_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null pattern is rejected.
     */
    @Test
    void setValueAndUnitFormatPattern_whenNullPattern_throwsIllegalArgumentException() {
        final var formatter = new SurfaceFormatter();

        assertThrows(IllegalArgumentException.class, () -> formatter.setValueAndUnitFormatPattern(null));
    }

    /**
     * Checks that a metric locale yields the metric unit system.
     */
    @Test
    void getUnitSystem_whenMetricLocale_returnsMetric() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem());
    }

    /**
     * Checks that an imperial locale yields the imperial unit system.
     */
    @Test
    void getUnitSystem_whenImperialLocale_returnsImperial() {
        final var formatter = new SurfaceFormatter(new Locale("en", "US"));

        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem());
    }

    /**
     * Checks that known unit symbols are valid, with and without trailing spaces.
     */
    @Test
    void isValidUnit_whenKnownSymbol_returnsTrue() {
        final var formatter = new SurfaceFormatter();

        assertTrue(formatter.isValidUnit("mm²"));
        assertTrue(formatter.isValidUnit("mm² "));

        assertTrue(formatter.isValidUnit("cm²"));
        assertTrue(formatter.isValidUnit("cm² "));

        assertTrue(formatter.isValidUnit("m²"));
        assertTrue(formatter.isValidUnit("m² "));

        assertTrue(formatter.isValidUnit("Km²"));
        assertTrue(formatter.isValidUnit("Km² "));

        assertTrue(formatter.isValidUnit("sq ft"));
        assertTrue(formatter.isValidUnit("sq ft "));

        assertTrue(formatter.isValidUnit("sq mi"));
        assertTrue(formatter.isValidUnit("sq mi "));

        assertTrue(formatter.isValidUnit("ca"));
        assertTrue(formatter.isValidUnit("ca "));

        assertTrue(formatter.isValidUnit("a"));
        assertTrue(formatter.isValidUnit("a "));

        assertTrue(formatter.isValidUnit("daa"));
        assertTrue(formatter.isValidUnit("daa "));

        assertTrue(formatter.isValidUnit("ha"));
        assertTrue(formatter.isValidUnit("ha "));

        assertTrue(formatter.isValidUnit("acre"));
        assertTrue(formatter.isValidUnit("acre "));
    }

    /**
     * Checks that an unknown unit symbol is not valid.
     */
    @Test
    void isValidUnit_whenUnknownSymbol_returnsFalse() {
        final var formatter = new SurfaceFormatter();

        assertFalse(formatter.isValidUnit("w"));
    }

    /**
     * Checks that measurements with a known unit are valid.
     */
    @Test
    void isValidMeasurement_whenKnownUnit_returnsTrue() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isValidMeasurement("5,5 mm²"));

        assertTrue(formatter.isValidMeasurement("5,5 cm²"));

        assertTrue(formatter.isValidMeasurement("5,5 m²"));

        assertTrue(formatter.isValidMeasurement("5,5 Km²"));

        assertTrue(formatter.isValidMeasurement("5,5 sq in"));

        assertTrue(formatter.isValidMeasurement("5,5 sq ft"));

        assertTrue(formatter.isValidMeasurement("5,5 sq yd"));

        assertTrue(formatter.isValidMeasurement("5,5 sq mi"));

        assertTrue(formatter.isValidMeasurement("5,5 ca"));

        assertTrue(formatter.isValidMeasurement("5,5 a"));

        assertTrue(formatter.isValidMeasurement("5,5 daa"));

        assertTrue(formatter.isValidMeasurement("5,5 ha"));

        assertTrue(formatter.isValidMeasurement("5,5 acre"));
    }

    /**
     * Checks that measurements with an unknown unit or without a value are not valid.
     */
    @Test
    void isValidMeasurement_whenUnknownUnitOrNoValue_returnsFalse() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isValidMeasurement("5,5 s"));

        assertFalse(formatter.isValidMeasurement("m"));
    }

    /**
     * Checks metric detection from the text of a measurement.
     */
    @Test
    void isMetricUnit_whenText_detectsMetricUnits() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isMetricUnit("5,5 mm²"));
        assertTrue(formatter.isMetricUnit("5,5 cm²"));
        assertTrue(formatter.isMetricUnit("5,5 m²"));
        assertTrue(formatter.isMetricUnit("5,5 Km²"));
        assertFalse(formatter.isMetricUnit("5,5 sq in"));
        assertFalse(formatter.isMetricUnit("5,5 sq ft"));
        assertFalse(formatter.isMetricUnit("5,5 sq yd"));
        assertFalse(formatter.isMetricUnit("5,5 sq mi"));
        assertTrue(formatter.isMetricUnit("5,5 ca"));
        assertTrue(formatter.isMetricUnit("5,5 a"));
        assertTrue(formatter.isMetricUnit("5,5 daa"));
        assertTrue(formatter.isMetricUnit("5,5 ha"));
        assertFalse(formatter.isMetricUnit("5,5 acre"));
        assertFalse(formatter.isMetricUnit("5,5 s"));
    }

    /**
     * Checks imperial detection from the text of a measurement.
     */
    @Test
    void isImperialUnit_whenText_detectsImperialUnits() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isImperialUnit("5,5 mm²"));
        assertFalse(formatter.isImperialUnit("5,5 cm²"));
        assertFalse(formatter.isImperialUnit("5,5 m²"));
        assertFalse(formatter.isImperialUnit("5,5 Km²"));
        assertTrue(formatter.isImperialUnit("5,5 sq in"));
        assertTrue(formatter.isImperialUnit("5,5 sq ft"));
        assertTrue(formatter.isImperialUnit("5,5 sq yd"));
        assertTrue(formatter.isImperialUnit("5,5 sq mi"));
        assertFalse(formatter.isImperialUnit("5,5 ca"));
        assertFalse(formatter.isImperialUnit("5,5 a"));
        assertFalse(formatter.isImperialUnit("5,5 daa"));
        assertFalse(formatter.isImperialUnit("5,5 ha"));
        assertTrue(formatter.isImperialUnit("5,5 acre"));
        assertFalse(formatter.isImperialUnit("5,5 s"));
    }

    /**
     * Checks that the unit system is detected from the text of a measurement.
     */
    @Test
    void getUnitSystem_whenKnownUnitText_returnsUnitSystem() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 mm²"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 cm²"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 m²"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 Km²"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 sq in"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 sq ft"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 sq yd"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 sq mi"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 ca"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 a"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 daa"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 ha"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 acre"));
    }

    /**
     * Checks that no unit system is returned for an unknown unit.
     */
    @Test
    void getUnitSystem_whenUnknownUnitText_returnsNull() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));

        assertNull(formatter.getUnitSystem("5,5 s"));
    }

    /**
     * Checks that texts with a value and a known unit are parsed.
     */
    @Test
    void parse_whenKnownUnitText_returnsSurface() throws ParseException, UnknownUnitException {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));

        final var sMillimeter = formatter.parse("5,5 mm²");
        assertEquals(VALUE, sMillimeter.getValue().doubleValue(), 0.0);
        assertEquals(SurfaceUnit.SQUARE_MILLIMETER, sMillimeter.getUnit());

        final var sCentimeter = formatter.parse("5,5 cm²");
        assertEquals(VALUE, sCentimeter.getValue().doubleValue(), 0.0);
        assertEquals(SurfaceUnit.SQUARE_CENTIMETER, sCentimeter.getUnit());

        final var sMeter = formatter.parse("5,5 m²");
        assertEquals(VALUE, sMeter.getValue().doubleValue(), 0.0);
        assertEquals(SurfaceUnit.SQUARE_METER, sMeter.getUnit());

        final var sKilometer = formatter.parse("5,5 Km²");
        assertEquals(VALUE, sKilometer.getValue().doubleValue(), 0.0);
        assertEquals(SurfaceUnit.SQUARE_KILOMETER, sKilometer.getUnit());

        final var sInch = formatter.parse("5,5 sq in");
        assertEquals(VALUE, sInch.getValue().doubleValue(), 0.0);
        assertEquals(SurfaceUnit.SQUARE_INCH, sInch.getUnit());

        final var sFoot = formatter.parse("5,5 sq ft");
        assertEquals(VALUE, sFoot.getValue().doubleValue(), 0.0);
        assertEquals(SurfaceUnit.SQUARE_FOOT, sFoot.getUnit());

        final var sYard = formatter.parse("5,5 sq yd");
        assertEquals(VALUE, sYard.getValue().doubleValue(), 0.0);
        assertEquals(SurfaceUnit.SQUARE_YARD, sYard.getUnit());

        final var sMile = formatter.parse("5,5 sq mi");
        assertEquals(VALUE, sMile.getValue().doubleValue(), 0.0);
        assertEquals(SurfaceUnit.SQUARE_MILE, sMile.getUnit());

        final var sCentiare = formatter.parse("5,5 ca");
        assertEquals(VALUE, sCentiare.getValue().doubleValue(), 0.0);
        assertEquals(SurfaceUnit.CENTIARE, sCentiare.getUnit());

        final var sAre = formatter.parse("5,5 a");
        assertEquals(VALUE, sAre.getValue().doubleValue(), 0.0);
        assertEquals(SurfaceUnit.ARE, sAre.getUnit());

        final var sDecare = formatter.parse("5,5 daa");
        assertEquals(VALUE, sDecare.getValue().doubleValue(), 0.0);
        assertEquals(SurfaceUnit.DECARE, sDecare.getUnit());

        final var sHectare = formatter.parse("5,5 ha");
        assertEquals(VALUE, sHectare.getValue().doubleValue(), 0.0);
        assertEquals(SurfaceUnit.HECTARE, sHectare.getUnit());

        final var sAcre = formatter.parse("5,5 acre");
        assertEquals(VALUE, sAcre.getValue().doubleValue(), 0.0);
        assertEquals(SurfaceUnit.ACRE, sAcre.getUnit());
    }

    /**
     * Checks that a text with an unknown unit is rejected.
     */
    @Test
    void parse_whenUnknownUnit_throwsUnknownUnitException() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));

        assertThrows(UnknownUnitException.class, () -> formatter.parse("5,5 s"));
    }

    /**
     * Checks that a text without a value is rejected.
     */
    @Test
    void parse_whenNoValue_throwsParseException() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));

        assertThrows(ParseException.class, () -> formatter.parse("m"));
    }

    /**
     * Checks that the unit is found from the text of a measurement.
     */
    @Test
    void findUnit_whenKnownUnitText_returnsUnit() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));

        assertEquals(SurfaceUnit.SQUARE_MILLIMETER, formatter.findUnit("5,5 mm²"));
        assertEquals(SurfaceUnit.SQUARE_CENTIMETER, formatter.findUnit("5,5 cm²"));
        assertEquals(SurfaceUnit.SQUARE_METER, formatter.findUnit("5,5 m²"));
        assertEquals(SurfaceUnit.SQUARE_KILOMETER, formatter.findUnit("5,5 Km²"));
        assertEquals(SurfaceUnit.SQUARE_INCH, formatter.findUnit("5,5 sq in"));
        assertEquals(SurfaceUnit.SQUARE_FOOT, formatter.findUnit("5,5 sq ft"));
        assertEquals(SurfaceUnit.SQUARE_YARD, formatter.findUnit("5,5 sq yd"));
        assertEquals(SurfaceUnit.SQUARE_MILE, formatter.findUnit("5,5 sq mi"));
        assertEquals(SurfaceUnit.CENTIARE, formatter.findUnit("5,5 ca"));
        assertEquals(SurfaceUnit.ARE, formatter.findUnit("5,5 a"));
        assertEquals(SurfaceUnit.DECARE, formatter.findUnit("5,5 daa"));
        assertEquals(SurfaceUnit.HECTARE, formatter.findUnit("5,5 ha"));
        assertEquals(SurfaceUnit.ACRE, formatter.findUnit("5,5 acre"));
    }

    /**
     * Checks that no unit is found for an unknown unit.
     */
    @Test
    void findUnit_whenUnknownUnitText_returnsNull() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));

        assertNull(formatter.findUnit("5,5 s"));
    }

    /**
     * Checks the symbol of every unit.
     */
    @Test
    void getUnitSymbol_whenValidUnit_returnsSymbol() {
        final var formatter = new SurfaceFormatter(new Locale("es", "ES"));

        assertEquals(SurfaceFormatter.SQUARE_MILLIMETER, formatter.getUnitSymbol(SurfaceUnit.SQUARE_MILLIMETER));
        assertEquals(SurfaceFormatter.SQUARE_CENTIMETER, formatter.getUnitSymbol(SurfaceUnit.SQUARE_CENTIMETER));
        assertEquals(SurfaceFormatter.SQUARE_METER, formatter.getUnitSymbol(SurfaceUnit.SQUARE_METER));
        assertEquals(SurfaceFormatter.SQUARE_KILOMETER, formatter.getUnitSymbol(SurfaceUnit.SQUARE_KILOMETER));
        assertEquals(SurfaceFormatter.SQUARE_INCH, formatter.getUnitSymbol(SurfaceUnit.SQUARE_INCH));
        assertEquals(SurfaceFormatter.SQUARE_FOOT, formatter.getUnitSymbol(SurfaceUnit.SQUARE_FOOT));
        assertEquals(SurfaceFormatter.SQUARE_YARD, formatter.getUnitSymbol(SurfaceUnit.SQUARE_YARD));
        assertEquals(SurfaceFormatter.SQUARE_MILE, formatter.getUnitSymbol(SurfaceUnit.SQUARE_MILE));
        assertEquals(SurfaceFormatter.CENTIARE, formatter.getUnitSymbol(SurfaceUnit.CENTIARE));
        assertEquals(SurfaceFormatter.ARE, formatter.getUnitSymbol(SurfaceUnit.ARE));
        assertEquals(SurfaceFormatter.DECARE, formatter.getUnitSymbol(SurfaceUnit.DECARE));
        assertEquals(SurfaceFormatter.HECTARE, formatter.getUnitSymbol(SurfaceUnit.HECTARE));
        assertEquals(SurfaceFormatter.ACRE, formatter.getUnitSymbol(SurfaceUnit.ACRE));
    }
}
