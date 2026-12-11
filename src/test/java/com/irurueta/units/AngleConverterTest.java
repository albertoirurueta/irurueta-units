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
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link AngleConverter}.
 */
class AngleConverterTest {

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Half turn expressed in degrees.
     */
    private static final double HALF_TURN_DEGREES = 180.0;

    /**
     * Length of an array holding degrees and minutes.
     */
    private static final int DEGREES_AND_MINUTES_LENGTH = 2;

    /**
     * Length of an array holding degrees, minutes and seconds.
     */
    private static final int DEGREES_MINUTES_AND_SECONDS_LENGTH = 3;

    /**
     * Checks that radians are converted to degrees.
     */
    @Test
    void radianToDegree_whenCalled_returnsDegrees() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue * HALF_TURN_DEGREES / Math.PI, AngleConverter.radianToDegree(inputValue), ERROR);
    }

    /**
     * Checks that degrees are converted to radians.
     */
    @Test
    void degreeToRadian_whenCalled_returnsRadians() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue * Math.PI / HALF_TURN_DEGREES, AngleConverter.degreeToRadian(inputValue), ERROR);
    }

    /**
     * Checks that a primitive value in degrees converted to degrees and minutes into an array is recovered by the
     * inverse conversion.
     */
    @Test
    void toDegreesAndMinutes_whenDegreesValueAndArray_roundTripsValue() {
        final var inputValue = new Random().nextDouble();

        final var degreesAndMinutes = new double[DEGREES_AND_MINUTES_LENGTH];
        AngleConverter.toDegreesAndMinutes(inputValue, AngleUnit.DEGREES, degreesAndMinutes);

        final var outputValue = AngleConverter.fromDegreesAndMinutes((int) degreesAndMinutes[0], degreesAndMinutes[1],
                AngleUnit.DEGREES);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that a primitive value in radians converted to degrees and minutes into an array is recovered by the
     * inverse conversion.
     */
    @Test
    void toDegreesAndMinutes_whenRadiansValueAndArray_roundTripsValue() {
        final var inputValue = new Random().nextDouble();

        final var degreesAndMinutes = new double[DEGREES_AND_MINUTES_LENGTH];
        AngleConverter.toDegreesAndMinutes(inputValue, AngleUnit.RADIANS, degreesAndMinutes);

        final var outputValue = AngleConverter.fromDegreesAndMinutes((int) degreesAndMinutes[0], degreesAndMinutes[1],
                AngleUnit.RADIANS);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that a primitive value cannot be converted into an array that is too short.
     */
    @Test
    void toDegreesAndMinutes_whenValueAndShortArray_throwsIllegalArgumentException() {
        final var inputValue = new Random().nextDouble();

        assertThrows(IllegalArgumentException.class,
                () -> AngleConverter.toDegreesAndMinutes(inputValue, AngleUnit.DEGREES, new double[1]));
    }

    /**
     * Checks that a primitive value in degrees converted to a new degrees and minutes array is recovered by the inverse
     * conversion.
     */
    @Test
    void toDegreesAndMinutes_whenDegreesValue_returnsRoundTrippableArray() {
        final var inputValue = new Random().nextDouble();

        final var degreesAndMinutes = AngleConverter.toDegreesAndMinutes(inputValue, AngleUnit.DEGREES);

        final var outputValue = AngleConverter.fromDegreesAndMinutes((int) degreesAndMinutes[0], degreesAndMinutes[1],
                AngleUnit.DEGREES);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that a primitive value in radians converted to a new degrees and minutes array is recovered by the inverse
     * conversion.
     */
    @Test
    void toDegreesAndMinutes_whenRadiansValue_returnsRoundTrippableArray() {
        final var inputValue = new Random().nextDouble();

        final var degreesAndMinutes = AngleConverter.toDegreesAndMinutes(inputValue, AngleUnit.RADIANS);

        final var outputValue = AngleConverter.fromDegreesAndMinutes((int) degreesAndMinutes[0], degreesAndMinutes[1],
                AngleUnit.RADIANS);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that a BigDecimal value in degrees converted to degrees and minutes into an array is recovered by the
     * inverse conversion.
     */
    @Test
    void toDegreesAndMinutes_whenBigDecimalDegreesAndArray_roundTripsValue() {
        final var inputValue = new Random().nextDouble();

        final var degreesAndMinutes = new double[DEGREES_AND_MINUTES_LENGTH];
        AngleConverter.toDegreesAndMinutes(new BigDecimal(inputValue), AngleUnit.DEGREES, degreesAndMinutes);

        final var outputValue = AngleConverter.fromDegreesAndMinutes((int) degreesAndMinutes[0], degreesAndMinutes[1],
                AngleUnit.DEGREES);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that a primitive value in radians converted to degrees and minutes into an array is recovered by the
     * inverse conversion.
     */
    @Test
    void toDegreesAndMinutes_whenPrimitiveRadiansAndReusedArray_roundTripsValue() {
        final var inputValue = new Random().nextDouble();

        final var degreesAndMinutes = new double[DEGREES_AND_MINUTES_LENGTH];
        AngleConverter.toDegreesAndMinutes(inputValue, AngleUnit.RADIANS, degreesAndMinutes);

        final var outputValue = AngleConverter.fromDegreesAndMinutes((int) degreesAndMinutes[0], degreesAndMinutes[1],
                AngleUnit.RADIANS);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that a BigDecimal value cannot be converted into an array that is too short.
     */
    @Test
    void toDegreesAndMinutes_whenBigDecimalAndShortArray_throwsIllegalArgumentException() {
        final var inputValue = new Random().nextDouble();

        final var v = new BigDecimal(inputValue);
        assertThrows(IllegalArgumentException.class,
                () -> AngleConverter.toDegreesAndMinutes(v, AngleUnit.DEGREES, new double[1]));
    }

    /**
     * Checks that a BigDecimal value in degrees converted to a new degrees and minutes array is recovered by the
     * inverse conversion.
     */
    @Test
    void toDegreesAndMinutes_whenBigDecimalDegrees_returnsRoundTrippableArray() {
        final var inputValue = new Random().nextDouble();

        final var degreesAndMinutes = AngleConverter.toDegreesAndMinutes(new BigDecimal(inputValue), AngleUnit.DEGREES);

        final var outputValue = AngleConverter.fromDegreesAndMinutes((int) degreesAndMinutes[0], degreesAndMinutes[1],
                AngleUnit.DEGREES);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that a BigDecimal value in radians converted to a new degrees and minutes array is recovered by the
     * inverse conversion.
     */
    @Test
    void toDegreesAndMinutes_whenBigDecimalRadians_returnsRoundTrippableArray() {
        final var inputValue = new Random().nextDouble();

        final var degreesAndMinutes = AngleConverter.toDegreesAndMinutes(new BigDecimal(inputValue), AngleUnit.RADIANS);

        final var outputValue = AngleConverter.fromDegreesAndMinutes((int) degreesAndMinutes[0], degreesAndMinutes[1],
                AngleUnit.RADIANS);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that an angle in degrees converted to degrees and minutes into an array is recovered by the inverse
     * conversion.
     */
    @Test
    void toDegreesAndMinutes_whenAngleInDegreesAndArray_roundTripsValue() {
        final var inputValue = new Random().nextDouble();

        final var degreesAndMinutes = new double[DEGREES_AND_MINUTES_LENGTH];
        final var angle = new Angle(inputValue, AngleUnit.DEGREES);
        AngleConverter.toDegreesAndMinutes(angle, degreesAndMinutes);

        final var outputValue = AngleConverter.fromDegreesAndMinutes((int) degreesAndMinutes[0], degreesAndMinutes[1],
                AngleUnit.DEGREES);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that an angle in radians converted to degrees and minutes into an array is recovered by the inverse
     * conversion.
     */
    @Test
    void toDegreesAndMinutes_whenAngleInRadiansAndArray_roundTripsValue() {
        final var inputValue = new Random().nextDouble();

        final var degreesAndMinutes = new double[DEGREES_AND_MINUTES_LENGTH];
        final var angle = new Angle(inputValue, AngleUnit.RADIANS);
        AngleConverter.toDegreesAndMinutes(angle, degreesAndMinutes);

        final var outputValue = AngleConverter.fromDegreesAndMinutes((int) degreesAndMinutes[0], degreesAndMinutes[1],
                AngleUnit.RADIANS);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that an angle cannot be converted into an array that is too short.
     */
    @Test
    void toDegreesAndMinutes_whenAngleAndShortArray_throwsIllegalArgumentException() {
        final var inputValue = new Random().nextDouble();

        final var angleRadians = new Angle(inputValue, AngleUnit.RADIANS);
        assertThrows(IllegalArgumentException.class,
                () -> AngleConverter.toDegreesAndMinutes(angleRadians, new double[1]));
    }

    /**
     * Checks that an angle in degrees converted to a new degrees and minutes array is recovered by the inverse
     * conversion.
     */
    @Test
    void toDegreesAndMinutes_whenAngleInDegrees_returnsRoundTrippableArray() {
        final var inputValue = new Random().nextDouble();

        final var angle = new Angle(inputValue, AngleUnit.DEGREES);
        final var degreesAndMinutes = AngleConverter.toDegreesAndMinutes(angle);

        final var outputValue = AngleConverter.fromDegreesAndMinutes((int) degreesAndMinutes[0], degreesAndMinutes[1],
                AngleUnit.DEGREES);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that an angle in radians converted to a new degrees and minutes array is recovered by the inverse
     * conversion.
     */
    @Test
    void toDegreesAndMinutes_whenAngleInRadians_returnsRoundTrippableArray() {
        final var inputValue = new Random().nextDouble();

        final var angle = new Angle(inputValue, AngleUnit.RADIANS);
        final var degreesAndMinutes = AngleConverter.toDegreesAndMinutes(angle);

        final var outputValue = AngleConverter.fromDegreesAndMinutes((int) degreesAndMinutes[0], degreesAndMinutes[1],
                AngleUnit.RADIANS);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that degrees and minutes are converted back to a value in degrees.
     */
    @Test
    void fromDegreesAndMinutes_whenDegreesUnit_returnsValue() {
        final var inputValue = new Random().nextDouble();

        final var degreesAndMinutes = new double[DEGREES_AND_MINUTES_LENGTH];
        AngleConverter.toDegreesAndMinutes(inputValue, AngleUnit.DEGREES, degreesAndMinutes);

        final var outputValue = AngleConverter.fromDegreesAndMinutes((int) degreesAndMinutes[0], degreesAndMinutes[1],
                AngleUnit.DEGREES);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that degrees and minutes are converted back to a value in radians.
     */
    @Test
    void fromDegreesAndMinutes_whenRadiansUnit_returnsValue() {
        final var inputValue = new Random().nextDouble();

        final var degreesAndMinutes = new double[DEGREES_AND_MINUTES_LENGTH];
        AngleConverter.toDegreesAndMinutes(inputValue, AngleUnit.RADIANS, degreesAndMinutes);

        final var outputValue = AngleConverter.fromDegreesAndMinutes((int) degreesAndMinutes[0], degreesAndMinutes[1],
                AngleUnit.RADIANS);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that negative minutes are rejected.
     */
    @Test
    void fromDegreesAndMinutes_whenNegativeMinutes_throwsIllegalArgumentException() {
        final var inputValue = new Random().nextDouble();

        final var degreesAndMinutes = new double[DEGREES_AND_MINUTES_LENGTH];
        AngleConverter.toDegreesAndMinutes(inputValue, AngleUnit.RADIANS, degreesAndMinutes);

        assertThrows(IllegalArgumentException.class,
                () -> AngleConverter.fromDegreesAndMinutes((int) degreesAndMinutes[0], -degreesAndMinutes[1],
                        AngleUnit.DEGREES));
    }

    /**
     * Checks that degrees and minutes are stored in an angle in degrees.
     */
    @Test
    void fromDegreesAndMinutes_whenDegreesAngle_storesValueInAngle() {
        final var inputValue = new Random().nextDouble();

        final var degreesAndMinutes = new double[DEGREES_AND_MINUTES_LENGTH];
        AngleConverter.toDegreesAndMinutes(inputValue, AngleUnit.DEGREES, degreesAndMinutes);

        final var angle = new Angle(0.0, AngleUnit.DEGREES);
        AngleConverter.fromDegreesAndMinutes((int) degreesAndMinutes[0], degreesAndMinutes[1], angle);

        assertEquals(inputValue, angle.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that degrees and minutes are stored in an angle in radians.
     */
    @Test
    void fromDegreesAndMinutes_whenRadiansAngle_storesValueInAngle() {
        final var inputValue = new Random().nextDouble();

        final var degreesAndMinutes = new double[DEGREES_AND_MINUTES_LENGTH];
        AngleConverter.toDegreesAndMinutes(inputValue, AngleUnit.RADIANS, degreesAndMinutes);

        final var angle = new Angle(0.0, AngleUnit.RADIANS);
        AngleConverter.fromDegreesAndMinutes((int) degreesAndMinutes[0], degreesAndMinutes[1], angle);

        assertEquals(inputValue, angle.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that negative minutes are rejected when the result is stored in an angle.
     */
    @Test
    void fromDegreesAndMinutes_whenNegativeMinutesAndAngle_throwsIllegalArgumentException() {
        final var inputValue = new Random().nextDouble();

        final var degreesAndMinutes = new double[DEGREES_AND_MINUTES_LENGTH];
        AngleConverter.toDegreesAndMinutes(inputValue, AngleUnit.RADIANS, degreesAndMinutes);

        final var angleRadians = new Angle(0.0, AngleUnit.RADIANS);
        assertThrows(IllegalArgumentException.class,
                () -> AngleConverter.fromDegreesAndMinutes((int) degreesAndMinutes[0], -degreesAndMinutes[1],
                        angleRadians));
    }

    /**
     * Checks that degrees and minutes are converted to a new angle in degrees.
     */
    @Test
    void fromDegreesAndMinutesAndReturnNew_whenDegreesUnit_returnsNewAngle() {
        final var inputValue = new Random().nextDouble();

        final var degreesAndMinutes = new double[DEGREES_AND_MINUTES_LENGTH];
        AngleConverter.toDegreesAndMinutes(inputValue, AngleUnit.DEGREES, degreesAndMinutes);

        final var angle = AngleConverter.fromDegreesAndMinutesAndReturnNew((int) degreesAndMinutes[0],
                degreesAndMinutes[1], AngleUnit.DEGREES);

        assertEquals(inputValue, angle.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that degrees and minutes are converted to a new angle in radians.
     */
    @Test
    void fromDegreesAndMinutesAndReturnNew_whenRadiansUnit_returnsNewAngle() {
        final var inputValue = new Random().nextDouble();

        final var degreesAndMinutes = new double[DEGREES_AND_MINUTES_LENGTH];
        AngleConverter.toDegreesAndMinutes(inputValue, AngleUnit.RADIANS, degreesAndMinutes);

        final var angle = AngleConverter.fromDegreesAndMinutesAndReturnNew((int) degreesAndMinutes[0],
                degreesAndMinutes[1], AngleUnit.RADIANS);

        assertEquals(inputValue, angle.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that negative minutes are rejected when creating a new angle.
     */
    @Test
    void fromDegreesAndMinutesAndReturnNew_whenNegativeMinutes_throwsIllegalArgumentException() {
        final var inputValue = new Random().nextDouble();

        final var degreesAndMinutes = new double[DEGREES_AND_MINUTES_LENGTH];
        AngleConverter.toDegreesAndMinutes(inputValue, AngleUnit.RADIANS, degreesAndMinutes);

        assertThrows(IllegalArgumentException.class, () -> AngleConverter.fromDegreesAndMinutesAndReturnNew(
                (int) degreesAndMinutes[0], -degreesAndMinutes[1], AngleUnit.DEGREES));
    }

    /**
     * Checks that a primitive value in degrees converted to degrees, minutes and seconds into an array is recovered by
     * the inverse conversion.
     */
    @Test
    void toDegreesMinutesAndSeconds_whenDegreesValueAndArray_roundTripsValue() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = new double[DEGREES_MINUTES_AND_SECONDS_LENGTH];
        AngleConverter.toDegreesMinutesAndSeconds(inputValue, AngleUnit.DEGREES, degreesMinutesAndSeconds);

        final var outputValue = AngleConverter.fromDegreesMinutesAndSeconds((int) degreesMinutesAndSeconds[0],
                (int) degreesMinutesAndSeconds[1], degreesMinutesAndSeconds[2], AngleUnit.DEGREES);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that a primitive value in radians converted to degrees, minutes and seconds into an array is recovered by
     * the inverse conversion.
     */
    @Test
    void toDegreesMinutesAndSeconds_whenRadiansValueAndArray_roundTripsValue() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = new double[DEGREES_MINUTES_AND_SECONDS_LENGTH];
        AngleConverter.toDegreesMinutesAndSeconds(inputValue, AngleUnit.RADIANS, degreesMinutesAndSeconds);

        final var outputValue = AngleConverter.fromDegreesMinutesAndSeconds((int) degreesMinutesAndSeconds[0],
                (int) degreesMinutesAndSeconds[1], degreesMinutesAndSeconds[2], AngleUnit.RADIANS);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that a primitive value cannot be converted into an array that is too short.
     */
    @Test
    void toDegreesMinutesAndSeconds_whenValueAndShortArray_throwsIllegalArgumentException() {
        final var inputValue = new Random().nextDouble();

        assertThrows(IllegalArgumentException.class, () -> AngleConverter.toDegreesMinutesAndSeconds(inputValue,
                AngleUnit.DEGREES, new double[1]));
    }

    /**
     * Checks that a primitive value in degrees converted to a new degrees, minutes and seconds array is recovered by
     * the inverse conversion.
     */
    @Test
    void toDegreesMinutesAndSeconds_whenDegreesValue_returnsRoundTrippableArray() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = AngleConverter.toDegreesMinutesAndSeconds(inputValue, AngleUnit.DEGREES);

        final var outputValue = AngleConverter.fromDegreesMinutesAndSeconds((int) degreesMinutesAndSeconds[0],
                (int) degreesMinutesAndSeconds[1], degreesMinutesAndSeconds[2], AngleUnit.DEGREES);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that a primitive value in radians converted to a new degrees, minutes and seconds array is recovered by
     * the inverse conversion.
     */
    @Test
    void toDegreesMinutesAndSeconds_whenRadiansValue_returnsRoundTrippableArray() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = AngleConverter.toDegreesMinutesAndSeconds(inputValue, AngleUnit.RADIANS);

        final var outputValue = AngleConverter.fromDegreesMinutesAndSeconds((int) degreesMinutesAndSeconds[0],
                (int) degreesMinutesAndSeconds[1], degreesMinutesAndSeconds[2], AngleUnit.RADIANS);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that a BigDecimal value in degrees converted to degrees, minutes and seconds into an array is recovered by
     * the inverse conversion.
     */
    @Test
    void toDegreesMinutesAndSeconds_whenBigDecimalDegreesAndArray_roundTripsValue() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = new double[DEGREES_MINUTES_AND_SECONDS_LENGTH];
        AngleConverter.toDegreesMinutesAndSeconds(new BigDecimal(inputValue), AngleUnit.DEGREES,
                degreesMinutesAndSeconds);

        final var outputValue = AngleConverter.fromDegreesMinutesAndSeconds((int) degreesMinutesAndSeconds[0],
                (int) degreesMinutesAndSeconds[1], degreesMinutesAndSeconds[2], AngleUnit.DEGREES);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that a BigDecimal value in radians converted to degrees, minutes and seconds into an array is recovered by
     * the inverse conversion.
     */
    @Test
    void toDegreesMinutesAndSeconds_whenBigDecimalRadiansAndArray_roundTripsValue() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = new double[DEGREES_MINUTES_AND_SECONDS_LENGTH];
        AngleConverter.toDegreesMinutesAndSeconds(new BigDecimal(inputValue), AngleUnit.RADIANS,
                degreesMinutesAndSeconds);

        final var outputValue = AngleConverter.fromDegreesMinutesAndSeconds((int) degreesMinutesAndSeconds[0],
                (int) degreesMinutesAndSeconds[1], degreesMinutesAndSeconds[2], AngleUnit.RADIANS);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that a BigDecimal value cannot be converted into an array that is too short.
     */
    @Test
    void toDegreesMinutesAndSeconds_whenBigDecimalAndShortArray_throwsIllegalArgumentException() {
        final var inputValue = new Random().nextDouble();

        final var v = new BigDecimal(inputValue);
        assertThrows(IllegalArgumentException.class, () -> AngleConverter.toDegreesMinutesAndSeconds(
                v, AngleUnit.DEGREES, new double[1]));
    }

    /**
     * Checks that a BigDecimal value in degrees converted to a new degrees, minutes and seconds array is recovered by
     * the inverse conversion.
     */
    @Test
    void toDegreesMinutesAndSeconds_whenBigDecimalDegrees_returnsRoundTrippableArray() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = AngleConverter.toDegreesMinutesAndSeconds(new BigDecimal(inputValue),
                AngleUnit.DEGREES);

        final var outputValue = AngleConverter.fromDegreesMinutesAndSeconds((int) degreesMinutesAndSeconds[0],
                (int) degreesMinutesAndSeconds[1], degreesMinutesAndSeconds[2], AngleUnit.DEGREES);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that a BigDecimal value in radians converted to a new degrees, minutes and seconds array is recovered by
     * the inverse conversion.
     */
    @Test
    void toDegreesMinutesAndSeconds_whenBigDecimalRadians_returnsRoundTrippableArray() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = AngleConverter.toDegreesMinutesAndSeconds(new BigDecimal(inputValue),
                AngleUnit.RADIANS);

        final var outputValue = AngleConverter.fromDegreesMinutesAndSeconds((int) degreesMinutesAndSeconds[0],
                (int) degreesMinutesAndSeconds[1], degreesMinutesAndSeconds[2], AngleUnit.RADIANS);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that an angle in degrees converted to degrees, minutes and seconds into an array is recovered by the
     * inverse conversion.
     */
    @Test
    void toDegreesMinutesAndSeconds_whenAngleInDegreesAndArray_roundTripsValue() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = new double[DEGREES_MINUTES_AND_SECONDS_LENGTH];
        final var angle = new Angle(inputValue, AngleUnit.DEGREES);
        AngleConverter.toDegreesMinutesAndSeconds(angle, degreesMinutesAndSeconds);

        final var outputValue = AngleConverter.fromDegreesMinutesAndSeconds((int) degreesMinutesAndSeconds[0],
                (int) degreesMinutesAndSeconds[1], degreesMinutesAndSeconds[2], AngleUnit.DEGREES);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that an angle in radians converted to degrees, minutes and seconds into an array is recovered by the
     * inverse conversion.
     */
    @Test
    void toDegreesMinutesAndSeconds_whenAngleInRadiansAndArray_roundTripsValue() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = new double[DEGREES_MINUTES_AND_SECONDS_LENGTH];
        final var angle = new Angle(inputValue, AngleUnit.RADIANS);
        AngleConverter.toDegreesMinutesAndSeconds(angle, degreesMinutesAndSeconds);

        final var outputValue = AngleConverter.fromDegreesMinutesAndSeconds((int) degreesMinutesAndSeconds[0],
                (int) degreesMinutesAndSeconds[1], degreesMinutesAndSeconds[2], AngleUnit.RADIANS);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that an angle cannot be converted into an array that is too short.
     */
    @Test
    void toDegreesMinutesAndSeconds_whenAngleAndShortArray_throwsIllegalArgumentException() {
        final var inputValue = new Random().nextDouble();

        final var angleRadians = new Angle(inputValue, AngleUnit.RADIANS);
        assertThrows(IllegalArgumentException.class,
                () -> AngleConverter.toDegreesMinutesAndSeconds(angleRadians, new double[1]));
    }

    /**
     * Checks that an angle in degrees converted to a new degrees, minutes and seconds array is recovered by the inverse
     * conversion.
     */
    @Test
    void toDegreesMinutesAndSeconds_whenAngleInDegrees_returnsRoundTrippableArray() {
        final var inputValue = new Random().nextDouble();

        final var angle = new Angle(inputValue, AngleUnit.DEGREES);
        final var degreesMinutesAndSeconds = AngleConverter.toDegreesMinutesAndSeconds(angle);

        final var outputValue = AngleConverter.fromDegreesMinutesAndSeconds((int) degreesMinutesAndSeconds[0],
                (int) degreesMinutesAndSeconds[1], degreesMinutesAndSeconds[2], AngleUnit.DEGREES);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that an angle in radians converted to a new degrees, minutes and seconds array is recovered by the inverse
     * conversion.
     */
    @Test
    void toDegreesMinutesAndSeconds_whenAngleInRadians_returnsRoundTrippableArray() {
        final var inputValue = new Random().nextDouble();

        final var angle = new Angle(inputValue, AngleUnit.RADIANS);
        final var degreesMinutesAndSeconds = AngleConverter.toDegreesMinutesAndSeconds(angle);

        final var outputValue = AngleConverter.fromDegreesMinutesAndSeconds((int) degreesMinutesAndSeconds[0],
                (int) degreesMinutesAndSeconds[1], degreesMinutesAndSeconds[2], AngleUnit.RADIANS);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that degrees, minutes and seconds are converted back to a value in degrees.
     */
    @Test
    void fromDegreesMinutesAndSeconds_whenDegreesUnit_returnsValue() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = new double[DEGREES_MINUTES_AND_SECONDS_LENGTH];
        AngleConverter.toDegreesMinutesAndSeconds(inputValue, AngleUnit.DEGREES, degreesMinutesAndSeconds);

        final var outputValue = AngleConverter.fromDegreesMinutesAndSeconds((int) degreesMinutesAndSeconds[0],
                (int) degreesMinutesAndSeconds[1], degreesMinutesAndSeconds[2], AngleUnit.DEGREES);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that degrees, minutes and seconds are converted back to a value in radians.
     */
    @Test
    void fromDegreesMinutesAndSeconds_whenRadiansUnit_returnsValue() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = new double[DEGREES_MINUTES_AND_SECONDS_LENGTH];
        AngleConverter.toDegreesMinutesAndSeconds(inputValue, AngleUnit.RADIANS, degreesMinutesAndSeconds);

        final var outputValue = AngleConverter.fromDegreesMinutesAndSeconds((int) degreesMinutesAndSeconds[0],
                (int) degreesMinutesAndSeconds[1], degreesMinutesAndSeconds[2], AngleUnit.RADIANS);

        assertEquals(inputValue, outputValue, ERROR);
    }

    /**
     * Checks that negative minutes are rejected.
     */
    @Test
    void fromDegreesMinutesAndSeconds_whenNegativeMinutes_throwsIllegalArgumentException() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = new double[DEGREES_MINUTES_AND_SECONDS_LENGTH];
        AngleConverter.toDegreesMinutesAndSeconds(inputValue, AngleUnit.RADIANS, degreesMinutesAndSeconds);

        assertThrows(IllegalArgumentException.class, () -> AngleConverter.fromDegreesMinutesAndSeconds(
                (int) degreesMinutesAndSeconds[0], -1, degreesMinutesAndSeconds[2], AngleUnit.DEGREES));
    }

    /**
     * Checks that negative seconds are rejected.
     */
    @Test
    void fromDegreesMinutesAndSeconds_whenNegativeSeconds_throwsIllegalArgumentException() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = new double[DEGREES_MINUTES_AND_SECONDS_LENGTH];
        AngleConverter.toDegreesMinutesAndSeconds(inputValue, AngleUnit.RADIANS, degreesMinutesAndSeconds);

        assertThrows(IllegalArgumentException.class, () -> AngleConverter.fromDegreesMinutesAndSeconds(
                (int) degreesMinutesAndSeconds[0], (int) degreesMinutesAndSeconds[1], -1.0,
                AngleUnit.DEGREES));
    }

    /**
     * Checks that degrees, minutes and seconds are stored in an angle in degrees.
     */
    @Test
    void fromDegreesMinutesAndSeconds_whenDegreesAngle_storesValueInAngle() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = new double[DEGREES_MINUTES_AND_SECONDS_LENGTH];
        AngleConverter.toDegreesMinutesAndSeconds(inputValue, AngleUnit.DEGREES, degreesMinutesAndSeconds);

        final var angle = new Angle(0.0, AngleUnit.DEGREES);
        AngleConverter.fromDegreesMinutesAndSeconds((int) degreesMinutesAndSeconds[0],
                (int) degreesMinutesAndSeconds[1], degreesMinutesAndSeconds[2], angle);

        assertEquals(inputValue, angle.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that degrees, minutes and seconds are stored in an angle in radians.
     */
    @Test
    void fromDegreesMinutesAndSeconds_whenRadiansAngle_storesValueInAngle() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = new double[DEGREES_MINUTES_AND_SECONDS_LENGTH];
        AngleConverter.toDegreesMinutesAndSeconds(inputValue, AngleUnit.RADIANS, degreesMinutesAndSeconds);

        final var angle = new Angle(0.0, AngleUnit.RADIANS);
        AngleConverter.fromDegreesMinutesAndSeconds((int) degreesMinutesAndSeconds[0],
                (int) degreesMinutesAndSeconds[1], degreesMinutesAndSeconds[2], angle);

        assertEquals(inputValue, angle.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that negative minutes are rejected when the result is stored in an angle.
     */
    @Test
    void fromDegreesMinutesAndSeconds_whenNegativeMinutesAndAngle_throwsIllegalArgumentException() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = new double[DEGREES_MINUTES_AND_SECONDS_LENGTH];
        AngleConverter.toDegreesMinutesAndSeconds(inputValue, AngleUnit.RADIANS, degreesMinutesAndSeconds);

        final var angleRadians = new Angle(0.0, AngleUnit.RADIANS);
        assertThrows(IllegalArgumentException.class, () -> AngleConverter.fromDegreesMinutesAndSeconds(
                (int) degreesMinutesAndSeconds[0], -1, degreesMinutesAndSeconds[2], angleRadians));
    }

    /**
     * Checks that negative seconds are rejected when the result is stored in an angle.
     */
    @Test
    void fromDegreesMinutesAndSeconds_whenNegativeSecondsAndAngle_throwsIllegalArgumentException() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = new double[DEGREES_MINUTES_AND_SECONDS_LENGTH];
        AngleConverter.toDegreesMinutesAndSeconds(inputValue, AngleUnit.RADIANS, degreesMinutesAndSeconds);

        final var angleRadians = new Angle(0.0, AngleUnit.RADIANS);
        assertThrows(IllegalArgumentException.class, () -> AngleConverter.fromDegreesMinutesAndSeconds(
                (int) degreesMinutesAndSeconds[0], (int) degreesMinutesAndSeconds[1], -1.0, angleRadians));
    }

    /**
     * Checks that degrees, minutes and seconds are converted to a new angle in degrees.
     */
    @Test
    void fromDegreesMinutesAndSecondsAndReturnNew_whenDegreesUnit_returnsNewAngle() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = new double[DEGREES_MINUTES_AND_SECONDS_LENGTH];
        AngleConverter.toDegreesMinutesAndSeconds(inputValue, AngleUnit.DEGREES, degreesMinutesAndSeconds);

        final var angle = AngleConverter.fromDegreesMinutesAndSecondsAndReturnNew((int) degreesMinutesAndSeconds[0],
                (int) degreesMinutesAndSeconds[1], degreesMinutesAndSeconds[2], AngleUnit.DEGREES);

        assertEquals(inputValue, angle.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that degrees, minutes and seconds are converted to a new angle in radians.
     */
    @Test
    void fromDegreesMinutesAndSecondsAndReturnNew_whenRadiansUnit_returnsNewAngle() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = new double[DEGREES_MINUTES_AND_SECONDS_LENGTH];
        AngleConverter.toDegreesMinutesAndSeconds(inputValue, AngleUnit.RADIANS, degreesMinutesAndSeconds);

        final var angle = AngleConverter.fromDegreesMinutesAndSecondsAndReturnNew((int) degreesMinutesAndSeconds[0],
                (int) degreesMinutesAndSeconds[1], degreesMinutesAndSeconds[2], AngleUnit.RADIANS);

        assertEquals(inputValue, angle.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that negative minutes are rejected when creating a new angle.
     */
    @Test
    void fromDegreesMinutesAndSecondsAndReturnNew_whenNegativeMinutes_throwsIllegalArgumentException() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = new double[DEGREES_MINUTES_AND_SECONDS_LENGTH];
        AngleConverter.toDegreesMinutesAndSeconds(inputValue, AngleUnit.RADIANS, degreesMinutesAndSeconds);

        assertThrows(IllegalArgumentException.class, () -> AngleConverter.fromDegreesMinutesAndSecondsAndReturnNew(
                (int) degreesMinutesAndSeconds[0], -1, degreesMinutesAndSeconds[2], AngleUnit.DEGREES));
    }

    /**
     * Checks that negative seconds are rejected when creating a new angle.
     */
    @Test
    void fromDegreesMinutesAndSecondsAndReturnNew_whenNegativeSeconds_throwsIllegalArgumentException() {
        final var inputValue = new Random().nextDouble();

        final var degreesMinutesAndSeconds = new double[DEGREES_MINUTES_AND_SECONDS_LENGTH];
        AngleConverter.toDegreesMinutesAndSeconds(inputValue, AngleUnit.RADIANS, degreesMinutesAndSeconds);

        assertThrows(IllegalArgumentException.class, () -> AngleConverter.fromDegreesMinutesAndSecondsAndReturnNew(
                (int) degreesMinutesAndSeconds[0], (int) degreesMinutesAndSeconds[1], -1.0, AngleUnit.DEGREES));
    }

    /**
     * Checks that converting degrees to degrees keeps the value.
     */
    @Test
    void convert_whenDegreesToDegrees_returnsSameValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue, AngleConverter.convert(inputValue, AngleUnit.DEGREES, AngleUnit.DEGREES), ERROR);
    }

    /**
     * Checks that degrees are converted to radians.
     */
    @Test
    void convert_whenDegreesToRadians_returnsRadians() {
        final var inputValue = new Random().nextDouble();

        assertEquals(AngleConverter.degreeToRadian(inputValue),
                AngleConverter.convert(inputValue, AngleUnit.DEGREES, AngleUnit.RADIANS), ERROR);
    }

    /**
     * Checks that radians are converted to degrees.
     */
    @Test
    void convert_whenRadiansToDegrees_returnsDegrees() {
        final var inputValue = new Random().nextDouble();

        assertEquals(AngleConverter.radianToDegree(inputValue),
                AngleConverter.convert(inputValue, AngleUnit.RADIANS, AngleUnit.DEGREES), ERROR);
    }

    /**
     * Checks that converting radians to radians keeps the value.
     */
    @Test
    void convert_whenRadiansToRadians_returnsSameValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue, AngleConverter.convert(inputValue, AngleUnit.RADIANS, AngleUnit.RADIANS), ERROR);
    }

    /**
     * Checks that converting a number in degrees to degrees keeps the value.
     */
    @Test
    void convert_whenNumberDegreesToDegrees_returnsSameValue() {
        final var inputValue = BigDecimal.valueOf(new Random().nextDouble());

        assertEquals(inputValue.doubleValue(),
                AngleConverter.convert(inputValue, AngleUnit.DEGREES, AngleUnit.DEGREES).doubleValue(), ERROR);
    }

    /**
     * Checks that a number in degrees is converted to radians.
     */
    @Test
    void convert_whenNumberDegreesToRadians_returnsRadians() {
        final var inputValue = BigDecimal.valueOf(new Random().nextDouble());

        assertEquals(AngleConverter.degreeToRadian(inputValue.doubleValue()),
                AngleConverter.convert(inputValue, AngleUnit.DEGREES, AngleUnit.RADIANS).doubleValue(), ERROR);
    }

    /**
     * Checks that a number in radians is converted to degrees.
     */
    @Test
    void convert_whenNumberRadiansToDegrees_returnsDegrees() {
        final var inputValue = BigDecimal.valueOf(new Random().nextDouble());

        assertEquals(AngleConverter.radianToDegree(inputValue.doubleValue()),
                AngleConverter.convert(inputValue, AngleUnit.RADIANS, AngleUnit.DEGREES).doubleValue(), ERROR);
    }

    /**
     * Checks that converting a number in radians to radians keeps the value.
     */
    @Test
    void convert_whenNumberRadiansToRadians_returnsSameValue() {
        final var inputValue = BigDecimal.valueOf(new Random().nextDouble());

        assertEquals(inputValue.doubleValue(),
                AngleConverter.convert(inputValue, AngleUnit.RADIANS, AngleUnit.RADIANS).doubleValue(), ERROR);
    }

    /**
     * Checks that an angle is converted to the output unit and stored in the output angle, leaving the input unchanged.
     */
    @Test
    void convert_whenAngleAndOutputUnit_storesConvertedAngleInOutput() {
        final var value = new Random().nextDouble();
        final var inputAngle = new Angle(value, AngleUnit.DEGREES);

        final var outputAngle = new Angle();
        AngleConverter.convert(inputAngle, AngleUnit.RADIANS, outputAngle);

        // check
        assertEquals(value, inputAngle.getValue().doubleValue(), 0.0);
        assertEquals(AngleUnit.DEGREES, inputAngle.getUnit());

        assertEquals(AngleUnit.RADIANS, outputAngle.getUnit());
        assertEquals(AngleConverter.convert(value, inputAngle.getUnit(), outputAngle.getUnit()),
                outputAngle.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that an angle is converted in place to the provided unit.
     */
    @Test
    void convert_whenAngleAndOutputUnit_updatesAngle() {
        final var value = new Random().nextDouble();
        final var angle = new Angle(value, AngleUnit.DEGREES);

        AngleConverter.convert(angle, AngleUnit.RADIANS);

        // check
        assertEquals(AngleUnit.RADIANS, angle.getUnit());
        assertEquals(AngleConverter.convert(value, AngleUnit.DEGREES, AngleUnit.RADIANS),
                angle.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that an angle is converted to a new angle in the output unit, leaving the input unchanged.
     */
    @Test
    void convertAndReturnNew_whenAngleAndOutputUnit_returnsNewAngle() {
        final var value = new Random().nextDouble();
        final var inputAngle = new Angle(value, AngleUnit.DEGREES);

        final var outputAngle = AngleConverter.convertAndReturnNew(inputAngle, AngleUnit.RADIANS);

        // check
        assertEquals(value, inputAngle.getValue().doubleValue(), 0.0);
        assertEquals(AngleUnit.DEGREES, inputAngle.getUnit());

        assertEquals(AngleUnit.RADIANS, outputAngle.getUnit());
        assertEquals(AngleConverter.convert(value, inputAngle.getUnit(), outputAngle.getUnit()),
                outputAngle.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that an angle is converted to the unit of the output angle, leaving the input unchanged.
     */
    @Test
    void convert_whenAngleAndOutputAngle_convertsToOutputAngleUnit() {
        final var value = new Random().nextDouble();
        final var inputAngle = new Angle(value, AngleUnit.DEGREES);

        final var outputAngle = new Angle();
        outputAngle.setUnit(AngleUnit.RADIANS);
        AngleConverter.convert(inputAngle, outputAngle);

        // check
        assertEquals(value, inputAngle.getValue().doubleValue(), 0.0);
        assertEquals(AngleUnit.DEGREES, inputAngle.getUnit());

        assertEquals(AngleUnit.RADIANS, outputAngle.getUnit());
        assertEquals(AngleConverter.convert(value, inputAngle.getUnit(), outputAngle.getUnit()),
                outputAngle.getValue().doubleValue(), 0.0);
    }
}
