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
 * Unit tests for {@link DistanceFormatter}.
 */
class DistanceFormatterTest {

    /**
     * Value used when formatting and parsing distances.
     */
    private static final double VALUE = 5.5;

    /**
     * Value in millimeters that is converted to centimeters.
     */
    private static final double MILLIMETERS_AS_CENTIMETERS = 50.50;

    /**
     * Value in millimeters that is converted to meters.
     */
    private static final double MILLIMETERS_AS_METERS = 5000.50;

    /**
     * Value in millimeters that is converted to kilometers.
     */
    private static final double MILLIMETERS_AS_KILOMETERS = 5000000.50;

    /**
     * Value in inches that is converted to feet.
     */
    private static final double INCHES_AS_FEET = 18.0;

    /**
     * Value in feet that is converted to yards.
     */
    private static final double FEET_AS_YARDS = 16.50;

    /**
     * Value in inches that is converted to miles.
     */
    private static final double INCHES_AS_MILES = 348480.0;

    /**
     * Arbitrary value to be formatted.
     */
    private static final double SAMPLE_VALUE = 0.5;

    /**
     * Number of digits used when limiting or setting digit counts.
     */
    private static final int DIGITS = 2;

    /**
     * Checks that the empty constructor uses the default locale.
     */
    @Test
    void constructor_whenEmpty_usesDefaultLocale() {
        final var formatter = new DistanceFormatter();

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
        final var formatter = new DistanceFormatter(locale);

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
        assertThrows(IllegalArgumentException.class, () -> new DistanceFormatter((Locale) null));
    }

    /**
     * Checks that the copy constructor copies the configuration of the source formatter.
     */
    @Test
    void constructor_whenFormatter_copiesFormatter() {
        final var locale = new Locale("es", "ES");
        final var formatter = new DistanceFormatter(locale);
        final var formatter2 = new DistanceFormatter(formatter);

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
        assertThrows(NullPointerException.class, () -> new DistanceFormatter((DistanceFormatter) null));
    }

    /**
     * Checks that a clone is an equal but different instance.
     */
    @Test
    void clone_whenNewFormatter_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new DistanceFormatter();
        final var formatter2 = (DistanceFormatter) formatter1.clone();

        assertNotSame(formatter1, formatter2);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that a clone made after initializing the internal number format is an equal but different instance.
     */
    @Test
    void clone_whenNumberFormatInitialized_returnsEqualCopy() throws CloneNotSupportedException {
        final var formatter1 = new DistanceFormatter();

        assertNotNull(formatter1.format(SAMPLE_VALUE, DistanceUnit.METER, new StringBuffer(), new FieldPosition(0)));
        final var formatter3 = (DistanceFormatter) formatter1.clone();

        assertNotSame(formatter1, formatter3);
        assertEquals(formatter1, formatter3);
    }

    /**
     * Checks that formatters with the same locale are equal.
     */
    @Test
    void equals_whenSameLocale_returnsTrue() {
        final var formatter1 = new DistanceFormatter(Locale.ENGLISH);
        final var formatter2 = new DistanceFormatter(Locale.ENGLISH);

        //noinspection EqualsWithItself
        assertEquals(formatter1, formatter1);
        assertEquals(formatter1, formatter2);
    }

    /**
     * Checks that formatters with different locales are not equal.
     */
    @Test
    void equals_whenDifferentLocale_returnsFalse() {
        final var formatter1 = new DistanceFormatter(Locale.ENGLISH);
        final var formatter3 = new DistanceFormatter(Locale.FRENCH);

        assertNotEquals(formatter1, formatter3);
    }

    /**
     * Checks that a formatter is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var formatter1 = new DistanceFormatter(Locale.ENGLISH);

        assertNotEquals(formatter1, new Object());

        assertNotEquals(null, formatter1);
    }

    /**
     * Checks that equal formatters have the same hash code.
     */
    @Test
    void hashCode_whenSameLocale_returnsSameHashCode() {
        final var formatter1 = new DistanceFormatter(Locale.ENGLISH);
        final var formatter2 = new DistanceFormatter(Locale.ENGLISH);

        assertEquals(formatter1.hashCode(), formatter1.hashCode());
        assertEquals(formatter1.hashCode(), formatter2.hashCode());
    }

    /**
     * Checks that formatters with different locales have different hash codes.
     */
    @Test
    void hashCode_whenDifferentLocale_returnsDifferentHashCode() {
        final var formatter1 = new DistanceFormatter(Locale.ENGLISH);
        final var formatter3 = new DistanceFormatter(Locale.FRENCH);

        assertNotEquals(formatter1.hashCode(), formatter3.hashCode());
    }

    /**
     * Checks that a BigDecimal value is formatted with every unit symbol.
     */
    @Test
    void format_whenBigDecimalAndUnit_returnsValueAndSymbol() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));

        assertEquals("5,5 mm", formatter.format(new BigDecimal(VALUE), DistanceUnit.MILLIMETER));
        assertEquals("5,5 cm", formatter.format(new BigDecimal(VALUE), DistanceUnit.CENTIMETER));
        assertEquals("5,5 m", formatter.format(new BigDecimal(VALUE), DistanceUnit.METER));
        assertEquals("5,5 Km", formatter.format(new BigDecimal(VALUE), DistanceUnit.KILOMETER));
        assertEquals("5,5 in", formatter.format(new BigDecimal(VALUE), DistanceUnit.INCH));
        assertEquals("5,5 ft", formatter.format(new BigDecimal(VALUE), DistanceUnit.FOOT));
        assertEquals("5,5 yd", formatter.format(new BigDecimal(VALUE), DistanceUnit.YARD));
        assertEquals("5,5 mi", formatter.format(new BigDecimal(VALUE), DistanceUnit.MILE));
    }

    /**
     * Checks that a BigDecimal value is formatted into a buffer with every unit symbol.
     */
    @Test
    void format_whenBigDecimalUnitAndBuffer_appendsValueAndSymbol() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));

        assertEquals("5,5 mm", formatter.format(new BigDecimal(VALUE), DistanceUnit.MILLIMETER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 cm", formatter.format(new BigDecimal(VALUE), DistanceUnit.CENTIMETER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 m", formatter.format(new BigDecimal(VALUE), DistanceUnit.METER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 Km", formatter.format(new BigDecimal(VALUE), DistanceUnit.KILOMETER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 in", formatter.format(new BigDecimal(VALUE), DistanceUnit.INCH, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ft", formatter.format(new BigDecimal(VALUE), DistanceUnit.FOOT, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 yd", formatter.format(new BigDecimal(VALUE), DistanceUnit.YARD, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 mi", formatter.format(new BigDecimal(VALUE), DistanceUnit.MILE, new StringBuffer(),
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a primitive value is formatted with every unit symbol.
     */
    @Test
    void format_whenDoubleAndUnit_returnsValueAndSymbol() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));

        assertEquals("5,5 mm", formatter.format(VALUE, DistanceUnit.MILLIMETER));
        assertEquals("5,5 cm", formatter.format(VALUE, DistanceUnit.CENTIMETER));
        assertEquals("5,5 m", formatter.format(VALUE, DistanceUnit.METER));
        assertEquals("5,5 Km", formatter.format(VALUE, DistanceUnit.KILOMETER));
        assertEquals("5,5 in", formatter.format(VALUE, DistanceUnit.INCH));
        assertEquals("5,5 ft", formatter.format(VALUE, DistanceUnit.FOOT));
        assertEquals("5,5 yd", formatter.format(VALUE, DistanceUnit.YARD));
        assertEquals("5,5 mi", formatter.format(VALUE, DistanceUnit.MILE));
    }

    /**
     * Checks that a primitive value is formatted into a buffer with every unit symbol.
     */
    @Test
    void format_whenDoubleUnitAndBuffer_appendsValueAndSymbol() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));

        assertEquals("5,5 mm", formatter.format(VALUE, DistanceUnit.MILLIMETER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 cm", formatter.format(VALUE, DistanceUnit.CENTIMETER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 m", formatter.format(VALUE, DistanceUnit.METER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 Km", formatter.format(VALUE, DistanceUnit.KILOMETER, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 in", formatter.format(VALUE, DistanceUnit.INCH, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ft", formatter.format(VALUE, DistanceUnit.FOOT, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 yd", formatter.format(VALUE, DistanceUnit.YARD, new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 mi", formatter.format(VALUE, DistanceUnit.MILE, new StringBuffer(),
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a distance is formatted with every unit symbol.
     */
    @Test
    void format_whenDistance_returnsValueAndSymbol() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));

        assertEquals("5,5 mm", formatter.format(new Distance(VALUE, DistanceUnit.MILLIMETER)));
        assertEquals("5,5 cm", formatter.format(new Distance(VALUE, DistanceUnit.CENTIMETER)));
        assertEquals("5,5 m", formatter.format(new Distance(VALUE, DistanceUnit.METER)));
        assertEquals("5,5 Km", formatter.format(new Distance(VALUE, DistanceUnit.KILOMETER)));
        assertEquals("5,5 in", formatter.format(new Distance(VALUE, DistanceUnit.INCH)));
        assertEquals("5,5 ft", formatter.format(new Distance(VALUE, DistanceUnit.FOOT)));
        assertEquals("5,5 yd", formatter.format(new Distance(VALUE, DistanceUnit.YARD)));
        assertEquals("5,5 mi", formatter.format(new Distance(VALUE, DistanceUnit.MILE)));
    }

    /**
     * Checks that a distance is formatted into a buffer with every unit symbol.
     */
    @Test
    void format_whenDistanceAndBuffer_appendsValueAndSymbol() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));

        assertEquals("5,5 mm", formatter.format(new Distance(VALUE, DistanceUnit.MILLIMETER), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 cm", formatter.format(new Distance(VALUE, DistanceUnit.CENTIMETER), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 m", formatter.format(new Distance(VALUE, DistanceUnit.METER), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 Km", formatter.format(new Distance(VALUE, DistanceUnit.KILOMETER), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 in", formatter.format(new Distance(VALUE, DistanceUnit.INCH), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 ft", formatter.format(new Distance(VALUE, DistanceUnit.FOOT), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 yd", formatter.format(new Distance(VALUE, DistanceUnit.YARD), new StringBuffer(),
                new FieldPosition(0)).toString());
        assertEquals("5,5 mi", formatter.format(new Distance(VALUE, DistanceUnit.MILE), new StringBuffer(),
                new FieldPosition(0)).toString());
    }

    /**
     * Checks that a BigDecimal measurement is converted to the best metric unit for a metric locale.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndMetricLocale_returnsMetricValue() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 mm", formatter.formatAndConvert(new BigDecimal("5.50"), DistanceUnit.MILLIMETER));
        assertEquals("5,05 cm", formatter.formatAndConvert(new BigDecimal("50.50"), DistanceUnit.MILLIMETER));
        assertEquals("5 m", formatter.formatAndConvert(new BigDecimal("5000.50"), DistanceUnit.MILLIMETER));
        assertEquals("5 Km", formatter.formatAndConvert(new BigDecimal("5000000.50"), DistanceUnit.MILLIMETER));
        assertEquals("2,54 cm", formatter.formatAndConvert(new BigDecimal("1.0"), DistanceUnit.INCH));
        assertEquals("30,48 cm", formatter.formatAndConvert(new BigDecimal("1.0"), DistanceUnit.FOOT));
        assertEquals("91,44 cm", formatter.formatAndConvert(new BigDecimal("1.0"), DistanceUnit.YARD));
        assertEquals("1,61 Km", formatter.formatAndConvert(new BigDecimal("1.0"), DistanceUnit.MILE));
    }

    /**
     * Checks that a BigDecimal measurement is converted to the best imperial unit for an imperial locale.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndImperialLocale_returnsImperialValue() {
        final var formatter = new DistanceFormatter(new Locale("en", "US"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5.5 in", formatter.formatAndConvert(new BigDecimal("5.50"), DistanceUnit.INCH));
        assertEquals("1.5 ft", formatter.formatAndConvert(new BigDecimal("18.0"), DistanceUnit.INCH));
        assertEquals("5.5 yd", formatter.formatAndConvert(new BigDecimal("16.50"), DistanceUnit.FOOT));
        assertEquals("5.5 mi", formatter.formatAndConvert(new BigDecimal("348480.0"), DistanceUnit.INCH));
    }

    /**
     * Checks that a Double measurement is converted to the best metric unit for a metric locale.
     */
    @Test
    void formatAndConvert_whenDoubleAndMetricLocale_returnsMetricValue() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 mm", formatter.formatAndConvert(VALUE, DistanceUnit.MILLIMETER));
        assertEquals("5,05 cm", formatter.formatAndConvert(MILLIMETERS_AS_CENTIMETERS, DistanceUnit.MILLIMETER));
        assertEquals("5 m", formatter.formatAndConvert(MILLIMETERS_AS_METERS, DistanceUnit.MILLIMETER));
        assertEquals("5 Km", formatter.formatAndConvert(MILLIMETERS_AS_KILOMETERS, DistanceUnit.MILLIMETER));
        assertEquals("2,54 cm", formatter.formatAndConvert(1.0, DistanceUnit.INCH));
        assertEquals("30,48 cm", formatter.formatAndConvert(1.0, DistanceUnit.FOOT));
        assertEquals("91,44 cm", formatter.formatAndConvert(1.0, DistanceUnit.YARD));
        assertEquals("1,61 Km", formatter.formatAndConvert(1.0, DistanceUnit.MILE));
    }

    /**
     * Checks that a Double measurement is converted to the best imperial unit for an imperial locale.
     */
    @Test
    void formatAndConvert_whenDoubleAndImperialLocale_returnsImperialValue() {
        final var formatter = new DistanceFormatter(new Locale("en", "US"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5.5 in", formatter.formatAndConvert(VALUE, DistanceUnit.INCH));
        assertEquals("1.5 ft", formatter.formatAndConvert(INCHES_AS_FEET, DistanceUnit.INCH));
        assertEquals("5.5 yd", formatter.formatAndConvert(FEET_AS_YARDS, DistanceUnit.FOOT));
        assertEquals("5.5 mi", formatter.formatAndConvert(INCHES_AS_MILES, DistanceUnit.INCH));
    }

    /**
     * Checks that a Distance measurement is converted to the best metric unit for a metric locale.
     */
    @Test
    void formatAndConvert_whenDistanceAndMetricLocale_returnsMetricValue() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 mm", formatter.formatAndConvert(new Distance(VALUE, DistanceUnit.MILLIMETER)));
        assertEquals("5,05 cm",
                formatter.formatAndConvert(new Distance(MILLIMETERS_AS_CENTIMETERS, DistanceUnit.MILLIMETER)));
        assertEquals("5 m", formatter.formatAndConvert(new Distance(MILLIMETERS_AS_METERS, DistanceUnit.MILLIMETER)));
        assertEquals("5 Km",
                formatter.formatAndConvert(new Distance(MILLIMETERS_AS_KILOMETERS, DistanceUnit.MILLIMETER)));
        assertEquals("2,54 cm", formatter.formatAndConvert(new Distance(1.0, DistanceUnit.INCH)));
        assertEquals("30,48 cm", formatter.formatAndConvert(new Distance(1.0, DistanceUnit.FOOT)));
        assertEquals("91,44 cm", formatter.formatAndConvert(new Distance(1.0, DistanceUnit.YARD)));
        assertEquals("1,61 Km", formatter.formatAndConvert(new Distance(1.0, DistanceUnit.MILE)));
    }

    /**
     * Checks that a Distance measurement is converted to the best imperial unit for an imperial locale.
     */
    @Test
    void formatAndConvert_whenDistanceAndImperialLocale_returnsImperialValue() {
        final var formatter = new DistanceFormatter(new Locale("en", "US"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5.5 in", formatter.formatAndConvert(new Distance(VALUE, DistanceUnit.INCH)));
        assertEquals("1.5 ft", formatter.formatAndConvert(new Distance(INCHES_AS_FEET, DistanceUnit.INCH)));
        assertEquals("5.5 yd", formatter.formatAndConvert(new Distance(FEET_AS_YARDS, DistanceUnit.FOOT)));
        assertEquals("5.5 mi", formatter.formatAndConvert(new Distance(INCHES_AS_MILES, DistanceUnit.INCH)));
    }

    /**
     * Checks that a BigDecimal measurement is converted to the requested metric system.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndMetricUnitSystem_returnsMetricValue() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 mm",
                formatter.formatAndConvert(new BigDecimal("5.50"), DistanceUnit.MILLIMETER, UnitSystem.METRIC));
        assertEquals("5,05 cm",
                formatter.formatAndConvert(new BigDecimal("50.50"), DistanceUnit.MILLIMETER, UnitSystem.METRIC));
        assertEquals("5 m",
                formatter.formatAndConvert(new BigDecimal("5000.50"), DistanceUnit.MILLIMETER, UnitSystem.METRIC));
        assertEquals("5 Km",
                formatter.formatAndConvert(new BigDecimal("5000000.50"), DistanceUnit.MILLIMETER, UnitSystem.METRIC));
    }

    /**
     * Checks that a BigDecimal measurement is converted to the requested imperial system.
     */
    @Test
    void formatAndConvert_whenBigDecimalAndImperialUnitSystem_returnsImperialValue() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("1 in", formatter.formatAndConvert(new BigDecimal("1.0"), DistanceUnit.INCH, UnitSystem.IMPERIAL));
        assertEquals("1 ft", formatter.formatAndConvert(new BigDecimal("1.0"), DistanceUnit.FOOT, UnitSystem.IMPERIAL));
        assertEquals("1 yd", formatter.formatAndConvert(new BigDecimal("1.0"), DistanceUnit.YARD, UnitSystem.IMPERIAL));
        assertEquals("1 mi", formatter.formatAndConvert(new BigDecimal("1.0"), DistanceUnit.MILE, UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a Double measurement is converted to the requested metric system.
     */
    @Test
    void formatAndConvert_whenDoubleAndMetricUnitSystem_returnsMetricValue() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 mm", formatter.formatAndConvert(VALUE, DistanceUnit.MILLIMETER, UnitSystem.METRIC));
        assertEquals("5,05 cm",
                formatter.formatAndConvert(MILLIMETERS_AS_CENTIMETERS, DistanceUnit.MILLIMETER, UnitSystem.METRIC));
        assertEquals("5 m",
                formatter.formatAndConvert(MILLIMETERS_AS_METERS, DistanceUnit.MILLIMETER, UnitSystem.METRIC));
        assertEquals("5 Km",
                formatter.formatAndConvert(MILLIMETERS_AS_KILOMETERS, DistanceUnit.MILLIMETER, UnitSystem.METRIC));
    }

    /**
     * Checks that a Double measurement is converted to the requested imperial system.
     */
    @Test
    void formatAndConvert_whenDoubleAndImperialUnitSystem_returnsImperialValue() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("1 in", formatter.formatAndConvert(1.0, DistanceUnit.INCH, UnitSystem.IMPERIAL));
        assertEquals("1 ft", formatter.formatAndConvert(1.0, DistanceUnit.FOOT, UnitSystem.IMPERIAL));
        assertEquals("1 yd", formatter.formatAndConvert(1.0, DistanceUnit.YARD, UnitSystem.IMPERIAL));
        assertEquals("1 mi", formatter.formatAndConvert(1.0, DistanceUnit.MILE, UnitSystem.IMPERIAL));
    }

    /**
     * Checks that a Distance measurement is converted to the requested metric system.
     */
    @Test
    void formatAndConvert_whenDistanceAndMetricUnitSystem_returnsMetricValue() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 mm",
                formatter.formatAndConvert(new Distance(VALUE, DistanceUnit.MILLIMETER), UnitSystem.METRIC));
        assertEquals("5,05 cm",
                formatter.formatAndConvert(new Distance(MILLIMETERS_AS_CENTIMETERS, DistanceUnit.MILLIMETER),
                        UnitSystem.METRIC));
        assertEquals("5 m",
                formatter.formatAndConvert(new Distance(MILLIMETERS_AS_METERS, DistanceUnit.MILLIMETER),
                        UnitSystem.METRIC));
        assertEquals("5 Km",
                formatter.formatAndConvert(new Distance(MILLIMETERS_AS_KILOMETERS, DistanceUnit.MILLIMETER),
                        UnitSystem.METRIC));
    }

    /**
     * Checks that a Distance measurement is converted to the requested imperial system.
     */
    @Test
    void formatAndConvert_whenDistanceAndImperialUnitSystem_returnsImperialValue() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("1 in", formatter.formatAndConvert(new Distance(1.0, DistanceUnit.INCH), UnitSystem.IMPERIAL));
        assertEquals("1 ft", formatter.formatAndConvert(new Distance(1.0, DistanceUnit.FOOT), UnitSystem.IMPERIAL));
        assertEquals("1 yd", formatter.formatAndConvert(new Distance(1.0, DistanceUnit.YARD), UnitSystem.IMPERIAL));
        assertEquals("1 mi", formatter.formatAndConvert(new Distance(1.0, DistanceUnit.MILE), UnitSystem.IMPERIAL));
    }

    /**
     * Checks that BigDecimal measurements are converted to the best metric unit.
     */
    @Test
    void formatAndConvertMetric_whenBigDecimalAndUnit_returnsMetricValue() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 mm", formatter.formatAndConvertMetric(new BigDecimal("5.50"),
                DistanceUnit.MILLIMETER));
        assertEquals("5,05 cm", formatter.formatAndConvertMetric(new BigDecimal("50.50"),
                DistanceUnit.MILLIMETER));
        assertEquals("5 m", formatter.formatAndConvertMetric(new BigDecimal("5000.50"),
                DistanceUnit.MILLIMETER));
        assertEquals("5 Km", formatter.formatAndConvertMetric(new BigDecimal("5000000.50"),
                DistanceUnit.MILLIMETER));
        assertEquals("2,54 cm", formatter.formatAndConvertMetric(new BigDecimal("1.0"),
                DistanceUnit.INCH));
        assertEquals("30,48 cm", formatter.formatAndConvertMetric(new BigDecimal("1.0"),
                DistanceUnit.FOOT));
        assertEquals("91,44 cm", formatter.formatAndConvertMetric(new BigDecimal("1.0"),
                DistanceUnit.YARD));
        assertEquals("1,61 Km", formatter.formatAndConvertMetric(new BigDecimal("1.0"),
                DistanceUnit.MILE));
    }

    /**
     * Checks that BigDecimal measurements are converted to the best imperial unit.
     */
    @Test
    void formatAndConvertImperial_whenBigDecimalAndUnit_returnsImperialValue() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));
        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals("5,5 in", formatter.formatAndConvertImperial(new BigDecimal("5.50"),
                DistanceUnit.INCH));
        assertEquals("1,5 ft", formatter.formatAndConvertImperial(new BigDecimal("18.0"),
                DistanceUnit.INCH));
        assertEquals("5,5 yd", formatter.formatAndConvertImperial(new BigDecimal("16.50"),
                DistanceUnit.FOOT));
        assertEquals("5,5 mi", formatter.formatAndConvertImperial(new BigDecimal("348480.0"),
                DistanceUnit.INCH));
    }

    /**
     * Checks that the available locales are those of the number format.
     */
    @Test
    void getAvailableLocales_whenCalled_returnsNumberFormatLocales() {
        final var locales = DistanceFormatter.getAvailableLocales();
        assertArrayEquals(NumberFormat.getAvailableLocales(), locales);
    }

    /**
     * Checks that the default maximum fraction digits are those of the number format.
     */
    @Test
    void getMaximumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new DistanceFormatter();

        assertEquals(NumberFormat.getInstance().getMaximumFractionDigits(), formatter.getMaximumFractionDigits());
    }

    /**
     * Checks that the maximum fraction digits can be set.
     */
    @Test
    void setMaximumFractionDigits_whenValue_updatesValue() {
        final var formatter = new DistanceFormatter();

        formatter.setMaximumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumFractionDigits());
    }

    /**
     * Checks that the default maximum integer digits are those of the number format.
     */
    @Test
    void getMaximumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new DistanceFormatter();

        assertEquals(NumberFormat.getInstance().getMaximumIntegerDigits(), formatter.getMaximumIntegerDigits());
    }

    /**
     * Checks that the maximum integer digits can be set.
     */
    @Test
    void setMaximumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new DistanceFormatter();

        formatter.setMaximumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMaximumIntegerDigits());
    }

    /**
     * Checks that the default minimum fraction digits are those of the number format.
     */
    @Test
    void getMinimumFractionDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new DistanceFormatter();

        assertEquals(NumberFormat.getInstance().getMinimumFractionDigits(), formatter.getMinimumFractionDigits());
    }

    /**
     * Checks that the minimum fraction digits can be set.
     */
    @Test
    void setMinimumFractionDigits_whenValue_updatesValue() {
        final var formatter = new DistanceFormatter();

        formatter.setMinimumFractionDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumFractionDigits());
    }

    /**
     * Checks that the default minimum integer digits are those of the number format.
     */
    @Test
    void getMinimumIntegerDigits_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new DistanceFormatter();

        assertEquals(NumberFormat.getInstance().getMinimumIntegerDigits(), formatter.getMinimumIntegerDigits());
    }

    /**
     * Checks that the minimum integer digits can be set.
     */
    @Test
    void setMinimumIntegerDigits_whenValue_updatesValue() {
        final var formatter = new DistanceFormatter();

        formatter.setMinimumIntegerDigits(DIGITS);

        assertEquals(DIGITS, formatter.getMinimumIntegerDigits());
    }

    /**
     * Checks that the default rounding mode is that of the number format.
     */
    @Test
    void getRoundingMode_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new DistanceFormatter();

        assertEquals(NumberFormat.getInstance().getRoundingMode(), formatter.getRoundingMode());
    }

    /**
     * Checks that the rounding mode can be set.
     */
    @Test
    void setRoundingMode_whenValue_updatesValue() {
        final var formatter = new DistanceFormatter();

        formatter.setRoundingMode(RoundingMode.UNNECESSARY);

        assertEquals(RoundingMode.UNNECESSARY, formatter.getRoundingMode());
    }

    /**
     * Checks that grouping is used by default as in the number format.
     */
    @Test
    void isGroupingUsed_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new DistanceFormatter();

        assertEquals(NumberFormat.getInstance().isGroupingUsed(), formatter.isGroupingUsed());
    }

    /**
     * Checks that grouping use can be toggled.
     */
    @Test
    void setGroupingUsed_whenToggled_updatesValue() {
        final var formatter = new DistanceFormatter();

        formatter.setGroupingUsed(!formatter.isGroupingUsed());

        assertEquals(formatter.isGroupingUsed(), !NumberFormat.getInstance().isGroupingUsed());
    }

    /**
     * Checks that integer-only parsing is disabled by default as in the number format.
     */
    @Test
    void isParseIntegerOnly_whenDefault_returnsNumberFormatDefault() {
        final var formatter = new DistanceFormatter();

        assertEquals(NumberFormat.getInstance().isParseIntegerOnly(), formatter.isParseIntegerOnly());
    }

    /**
     * Checks that integer-only parsing can be toggled.
     */
    @Test
    void setParseIntegerOnly_whenToggled_updatesValue() {
        final var formatter = new DistanceFormatter();

        formatter.setParseIntegerOnly(!formatter.isParseIntegerOnly());

        assertEquals(formatter.isParseIntegerOnly(), !NumberFormat.getInstance().isParseIntegerOnly());
    }

    /**
     * Checks that the default value and unit format pattern is returned.
     */
    @Test
    void getValueAndUnitFormatPattern_whenDefault_returnsDefaultPattern() {
        final var formatter = new DistanceFormatter();

        assertEquals(MeasureFormatter.DEFAULT_VALUE_AND_UNIT_FORMAT_PATTERN, formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that the value and unit format pattern can be set.
     */
    @Test
    void setValueAndUnitFormatPattern_whenPattern_updatesPattern() {
        final var formatter = new DistanceFormatter();

        formatter.setValueAndUnitFormatPattern("{0}{1}");

        assertEquals("{0}{1}", formatter.getValueAndUnitFormatPattern());
    }

    /**
     * Checks that a null pattern is rejected.
     */
    @Test
    void setValueAndUnitFormatPattern_whenNullPattern_throwsIllegalArgumentException() {
        final var formatter = new DistanceFormatter();

        assertThrows(IllegalArgumentException.class, () -> formatter.setValueAndUnitFormatPattern(null));
    }

    /**
     * Checks that a metric locale yields the metric unit system.
     */
    @Test
    void getUnitSystem_whenMetricLocale_returnsMetric() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem());
    }

    /**
     * Checks that an imperial locale yields the imperial unit system.
     */
    @Test
    void getUnitSystem_whenImperialLocale_returnsImperial() {
        final var formatter = new DistanceFormatter(new Locale("en", "US"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem());
    }

    /**
     * Checks that every unit symbol, with or without trailing space, is a valid unit.
     */
    @Test
    void isValidUnit_whenKnownSymbol_returnsTrue() {
        final var formatter = new DistanceFormatter();

        assertTrue(formatter.isValidUnit("mm"));
        assertTrue(formatter.isValidUnit("mm "));

        assertTrue(formatter.isValidUnit("cm"));
        assertTrue(formatter.isValidUnit("cm "));

        assertTrue(formatter.isValidUnit("m"));
        assertTrue(formatter.isValidUnit("m "));

        assertTrue(formatter.isValidUnit("Km"));
        assertTrue(formatter.isValidUnit("Km "));

        assertTrue(formatter.isValidUnit("in"));
        assertTrue(formatter.isValidUnit("in "));

        assertTrue(formatter.isValidUnit("ft"));
        assertTrue(formatter.isValidUnit("ft "));

        assertTrue(formatter.isValidUnit("yd"));
        assertTrue(formatter.isValidUnit("yd "));

        assertTrue(formatter.isValidUnit("mi"));
        assertTrue(formatter.isValidUnit("mi "));
    }

    /**
     * Checks that an unknown symbol is not a valid unit.
     */
    @Test
    void isValidUnit_whenUnknownSymbol_returnsFalse() {
        final var formatter = new DistanceFormatter();

        assertFalse(formatter.isValidUnit("w"));
    }

    /**
     * Checks that texts with a value and a known unit are valid measurements.
     */
    @Test
    void isValidMeasurement_whenKnownUnit_returnsTrue() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isValidMeasurement("5,5 mm"));
        assertTrue(formatter.isValidMeasurement("5,5 cm"));
        assertTrue(formatter.isValidMeasurement("5,5 m"));
        assertTrue(formatter.isValidMeasurement("5,5 Km"));
        assertTrue(formatter.isValidMeasurement("5,5 in"));
        assertTrue(formatter.isValidMeasurement("5,5 ft"));
        assertTrue(formatter.isValidMeasurement("5,5 yd"));
        assertTrue(formatter.isValidMeasurement("5,5 mi"));
    }

    /**
     * Checks that texts with an unknown unit or without a value are not valid measurements.
     */
    @Test
    void isValidMeasurement_whenUnknownUnitOrNoValue_returnsFalse() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isValidMeasurement("5,5 s"));
        assertFalse(formatter.isValidMeasurement("m"));
    }

    /**
     * Checks that metric units are detected and imperial or unknown units are not.
     */
    @Test
    void isMetricUnit_whenText_detectsMetricUnits() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));

        assertTrue(formatter.isMetricUnit("5,5 mm"));
        assertTrue(formatter.isMetricUnit("5,5 cm"));
        assertTrue(formatter.isMetricUnit("5,5 m"));
        assertTrue(formatter.isMetricUnit("5,5 Km"));
        assertFalse(formatter.isMetricUnit("5,5 in"));
        assertFalse(formatter.isMetricUnit("5,5 ft"));
        assertFalse(formatter.isMetricUnit("5,5 yd"));
        assertFalse(formatter.isMetricUnit("5,5 mi"));
        assertFalse(formatter.isMetricUnit("5,5 s"));
    }

    /**
     * Checks that imperial units are detected and metric or unknown units are not.
     */
    @Test
    void isImperialUnit_whenText_detectsImperialUnits() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));

        assertFalse(formatter.isImperialUnit("5,5 mm"));
        assertFalse(formatter.isImperialUnit("5,5 cm"));
        assertFalse(formatter.isImperialUnit("5,5 m"));
        assertFalse(formatter.isImperialUnit("5,5 Km"));
        assertTrue(formatter.isImperialUnit("5,5 in"));
        assertTrue(formatter.isImperialUnit("5,5 ft"));
        assertTrue(formatter.isImperialUnit("5,5 yd"));
        assertTrue(formatter.isImperialUnit("5,5 mi"));
        assertFalse(formatter.isImperialUnit("5,5 s"));
    }

    /**
     * Checks that the unit system is detected from the unit of a text.
     */
    @Test
    void getUnitSystem_whenKnownUnitText_returnsUnitSystem() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));

        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 mm"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 cm"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 m"));
        assertEquals(UnitSystem.METRIC, formatter.getUnitSystem("5,5 Km"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 in"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 ft"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 yd"));
        assertEquals(UnitSystem.IMPERIAL, formatter.getUnitSystem("5,5 mi"));
    }

    /**
     * Checks that no unit system is found for a text with an unknown unit.
     */
    @Test
    void getUnitSystem_whenUnknownUnitText_returnsNull() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));

        assertNull(formatter.getUnitSystem("5,5 s"));
    }

    /**
     * Checks that texts with a value and a known unit are parsed.
     */
    @Test
    void parse_whenKnownUnitText_returnsDistance() throws ParseException, UnknownUnitException {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));

        final var dMillimeter = formatter.parse("5,5 mm");
        assertEquals(VALUE, dMillimeter.getValue().doubleValue(), 0.0);
        assertEquals(DistanceUnit.MILLIMETER, dMillimeter.getUnit());

        final var dCentimeter = formatter.parse("5,5 cm");
        assertEquals(VALUE, dCentimeter.getValue().doubleValue(), 0.0);
        assertEquals(DistanceUnit.CENTIMETER, dCentimeter.getUnit());

        final var dMeter = formatter.parse("5,5 m");
        assertEquals(VALUE, dMeter.getValue().doubleValue(), 0.0);
        assertEquals(DistanceUnit.METER, dMeter.getUnit());

        final var dKilometer = formatter.parse("5,5 Km");
        assertEquals(VALUE, dKilometer.getValue().doubleValue(), 0.0);
        assertEquals(DistanceUnit.KILOMETER, dKilometer.getUnit());

        final var dInch = formatter.parse("5,5 in");
        assertEquals(VALUE, dInch.getValue().doubleValue(), 0.0);
        assertEquals(DistanceUnit.INCH, dInch.getUnit());

        final var dFoot = formatter.parse("5,5 ft");
        assertEquals(VALUE, dFoot.getValue().doubleValue(), 0.0);
        assertEquals(DistanceUnit.FOOT, dFoot.getUnit());

        final var dYard = formatter.parse("5,5 yd");
        assertEquals(VALUE, dYard.getValue().doubleValue(), 0.0);
        assertEquals(DistanceUnit.YARD, dYard.getUnit());

        final var dMile = formatter.parse("5,5 mi");
        assertEquals(VALUE, dMile.getValue().doubleValue(), 0.0);
        assertEquals(DistanceUnit.MILE, dMile.getUnit());
    }

    /**
     * Checks that a text with an unknown unit is rejected.
     */
    @Test
    void parse_whenUnknownUnit_throwsUnknownUnitException() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));

        assertThrows(UnknownUnitException.class, () -> formatter.parse("5,5 s"));
    }

    /**
     * Checks that a text without a value is rejected.
     */
    @Test
    void parse_whenNoValue_throwsParseException() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));

        assertThrows(ParseException.class, () -> formatter.parse("m"));
    }

    /**
     * Checks that the unit is found from the text of a measurement.
     */
    @Test
    void findUnit_whenKnownUnitText_returnsUnit() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));

        assertEquals(DistanceUnit.MILLIMETER, formatter.findUnit("5,5 mm"));
        assertEquals(DistanceUnit.CENTIMETER, formatter.findUnit("5,5 cm"));
        assertEquals(DistanceUnit.METER, formatter.findUnit("5,5 m"));
        assertEquals(DistanceUnit.KILOMETER, formatter.findUnit("5,5 Km"));
        assertEquals(DistanceUnit.INCH, formatter.findUnit("5,5 in"));
        assertEquals(DistanceUnit.FOOT, formatter.findUnit("5,5 ft"));
        assertEquals(DistanceUnit.YARD, formatter.findUnit("5,5 yd"));
        assertEquals(DistanceUnit.MILE, formatter.findUnit("5,5 mi"));
    }

    /**
     * Checks that no unit is found for a text with an unknown unit.
     */
    @Test
    void findUnit_whenUnknownUnitText_returnsNull() {
        final var formatter = new DistanceFormatter(new Locale("es", "ES"));

        assertNull(formatter.findUnit("5,5 s"));
    }

    /**
     * Checks the symbol of every unit.
     */
    @Test
    void getUnitSymbol_whenValidUnit_returnsSymbol() {
        final var formatter = new DistanceFormatter();

        assertEquals(DistanceFormatter.MILLIMETER, formatter.getUnitSymbol(DistanceUnit.MILLIMETER));
        assertEquals(DistanceFormatter.CENTIMETER, formatter.getUnitSymbol(DistanceUnit.CENTIMETER));
        assertEquals(DistanceFormatter.METER, formatter.getUnitSymbol(DistanceUnit.METER));
        assertEquals(DistanceFormatter.KILOMETER, formatter.getUnitSymbol(DistanceUnit.KILOMETER));
        assertEquals(DistanceFormatter.INCH, formatter.getUnitSymbol(DistanceUnit.INCH));
        assertEquals(DistanceFormatter.FOOT, formatter.getUnitSymbol(DistanceUnit.FOOT));
        assertEquals(DistanceFormatter.YARD, formatter.getUnitSymbol(DistanceUnit.YARD));
        assertEquals(DistanceFormatter.MILE, formatter.getUnitSymbol(DistanceUnit.MILE));
    }

    /**
     * Checks that a new pattern is also used when appending to a buffer after another pattern was already used.
     */
    @Test
    void setValueAndUnitFormatPattern_whenBufferAlreadyFormatted_usesNewPattern() {
        final var formatter = new DistanceFormatter(Locale.ENGLISH);
        formatter.format(1, DistanceUnit.METER, new StringBuffer(), new FieldPosition(0));

        formatter.setValueAndUnitFormatPattern("{1} {0}");

        final var buffer = formatter.format(1, DistanceUnit.METER, new StringBuffer(), new FieldPosition(0));
        assertEquals("m 1", buffer.toString());
    }

    /**
     * Checks that equal formatters have the same hash code even if only one of them has formatted into a buffer.
     */
    @Test
    void hashCode_whenBufferAlreadyFormatted_returnsSameHashCodeAsEqualFormatter() {
        final var formatter1 = new DistanceFormatter(Locale.ENGLISH);
        final var formatter2 = new DistanceFormatter(Locale.ENGLISH);

        formatter1.format(1, DistanceUnit.METER, new StringBuffer(), new FieldPosition(0));

        assertEquals(formatter1, formatter2);
        assertEquals(formatter1.hashCode(), formatter2.hashCode());
    }
}
