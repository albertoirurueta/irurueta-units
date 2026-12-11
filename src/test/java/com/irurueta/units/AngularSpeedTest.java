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

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link AngularSpeed}.
 */
class AngularSpeedTest {

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Radians in one degree.
     */
    private static final double RADIANS_PER_DEGREE = Math.PI / 180.0;

    /**
     * Angular speed value used to build instances in constructor and setter tests.
     */
    private static final int SPEED_VALUE = 323;

    /**
     * Value used when replacing the value of an existing angular speed.
     */
    private static final double NEW_VALUE = 2.5;

    /**
     * Fraction of the tolerance by which two values considered equal differ.
     */
    private static final double TOLERANCE_FRACTION = 0.5;

    /**
     * Checks that the empty constructor leaves value and unit unset.
     */
    @Test
    void constructor_whenEmpty_hasNullValueAndUnit() {
        final var s = new AngularSpeed();

        assertNull(s.getValue());
        assertNull(s.getUnit());
    }

    /**
     * Checks that the constructor stores the provided value and unit.
     */
    @Test
    void constructor_whenValueAndUnit_storesValueAndUnit() {
        final var s = new AngularSpeed(SPEED_VALUE, AngularSpeedUnit.DEGREES_PER_SECOND);

        assertEquals(SPEED_VALUE, s.getValue());
        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s.getUnit());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void constructor_whenNullValue_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> new AngularSpeed(null, AngularSpeedUnit.DEGREES_PER_SECOND));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void constructor_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new AngularSpeed(SPEED_VALUE, null));
    }

    /**
     * Checks that angular speeds with the same value and unit are equal.
     */
    @Test
    void equals_whenSameValueAndUnit_returnsTrue() {
        final var value = new Random().nextDouble();
        final var s1 = new AngularSpeed(value, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s2 = new AngularSpeed(value, AngularSpeedUnit.DEGREES_PER_SECOND);

        assertEquals(s1, s2);
    }

    /**
     * Checks that angular speeds with a different value or unit are not equal.
     */
    @Test
    void equals_whenDifferentValueOrUnit_returnsFalse() {
        final var value = new Random().nextDouble();
        final var s1 = new AngularSpeed(value, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s3 = new AngularSpeed(value + 1.0, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s4 = new AngularSpeed(value, AngularSpeedUnit.RADIANS_PER_SECOND);

        assertNotEquals(s1, s3);
        assertNotEquals(s1, s4);
    }

    /**
     * Checks that an angular speed is not equal to null or to an object of a different type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var value = new Random().nextDouble();
        final var s1 = new AngularSpeed(value, AngularSpeedUnit.DEGREES_PER_SECOND);

        assertNotEquals(null, s1);
        assertNotEquals(s1, new Object());
    }

    /**
     * Checks that equal angular speeds have the same hash code.
     */
    @Test
    void hashCode_whenEqualAngularSpeeds_returnsSameHashCode() {
        final var value = new Random().nextDouble();
        final var s1 = new AngularSpeed(value, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s2 = new AngularSpeed(value, AngularSpeedUnit.DEGREES_PER_SECOND);

        assertEquals(s1.hashCode(), s1.hashCode());
        assertEquals(s1.hashCode(), s2.hashCode());
    }

    /**
     * Checks that angular speeds with a different value or unit have different hash codes.
     */
    @Test
    void hashCode_whenDifferentValueOrUnit_returnsDifferentHashCode() {
        final var value = new Random().nextDouble();
        final var s1 = new AngularSpeed(value, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s3 = new AngularSpeed(value + 1.0, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s4 = new AngularSpeed(value, AngularSpeedUnit.RADIANS_PER_SECOND);

        assertNotEquals(s1.hashCode(), s3.hashCode());
        assertNotEquals(s1.hashCode(), s4.hashCode());
    }

    /**
     * Checks that angular speeds that differ less than the tolerance are equal, including after unit conversion.
     */
    @Test
    void equals_whenWithinTolerance_returnsTrue() {
        final var value = new Random().nextDouble();
        final var s1 = new AngularSpeed(value, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s2 = new AngularSpeed(value, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s3 = new AngularSpeed(value + TOLERANCE_FRACTION * ERROR, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s5 = new AngularSpeed(value * RADIANS_PER_DEGREE, AngularSpeedUnit.RADIANS_PER_SECOND);

        assertTrue(s1.equals(s1, 0.0));
        assertTrue(s1.equals(s2, 0.0));
        assertTrue(s1.equals(s3, ERROR));
        assertTrue(s1.equals(s5, ERROR));
    }

    /**
     * Checks that angular speeds that differ more than the tolerance are not equal.
     */
    @Test
    void equals_whenOutsideTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var s1 = new AngularSpeed(value, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s3 = new AngularSpeed(value + TOLERANCE_FRACTION * ERROR, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s4 = new AngularSpeed(value, AngularSpeedUnit.RADIANS_PER_SECOND);

        assertFalse(s1.equals(s3, 0.0));
        assertFalse(s1.equals(s4, ERROR));
    }

    /**
     * Checks that comparing with a null angular speed using a tolerance returns false.
     */
    @Test
    void equals_whenNullAndTolerance_returnsFalse() {
        final var s1 = new AngularSpeed(new Random().nextDouble(), AngularSpeedUnit.DEGREES_PER_SECOND);

        assertFalse(s1.equals(null, ERROR));
    }

    /**
     * Checks that the value provided at construction is returned.
     */
    @Test
    void getValue_whenCreated_returnsInitialValue() {
        final var s = new AngularSpeed(1, AngularSpeedUnit.DEGREES_PER_SECOND);

        assertEquals(1, s.getValue());
    }

    /**
     * Checks that a valid value replaces the current one.
     */
    @Test
    void setValue_whenValidValue_updatesValue() {
        final var s = new AngularSpeed(1, AngularSpeedUnit.DEGREES_PER_SECOND);

        s.setValue(NEW_VALUE);

        assertEquals(NEW_VALUE, s.getValue());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void setValue_whenNullValue_throwsIllegalArgumentException() {
        final var s = new AngularSpeed(1, AngularSpeedUnit.DEGREES_PER_SECOND);

        assertThrows(IllegalArgumentException.class, () -> s.setValue(null));
    }

    /**
     * Checks that the unit provided at construction is returned.
     */
    @Test
    void getUnit_whenCreated_returnsInitialUnit() {
        final var s = new AngularSpeed(1, AngularSpeedUnit.DEGREES_PER_SECOND);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s.getUnit());
    }

    /**
     * Checks that a valid unit replaces the current one.
     */
    @Test
    void setUnit_whenValidUnit_updatesUnit() {
        final var s = new AngularSpeed(1, AngularSpeedUnit.DEGREES_PER_SECOND);

        s.setUnit(AngularSpeedUnit.RADIANS_PER_SECOND);

        assertEquals(AngularSpeedUnit.RADIANS_PER_SECOND, s.getUnit());
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void setUnit_whenNullUnit_throwsIllegalArgumentException() {
        final var s = new AngularSpeed(1, AngularSpeedUnit.DEGREES_PER_SECOND);

        assertThrows(IllegalArgumentException.class, () -> s.setUnit(null));
    }

    /**
     * Checks that two double values are added and the sum is returned in the result unit.
     */
    @Test
    void add_whenTwoDoublesAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = AngularSpeed.add(value1, AngularSpeedUnit.DEGREES_PER_SECOND,
                value2, AngularSpeedUnit.DEGREES_PER_SECOND, AngularSpeedUnit.RADIANS_PER_SECOND);

        assertEquals((value1 + value2) * RADIANS_PER_DEGREE, result, ERROR);
    }

    /**
     * Checks that two BigDecimal values are added and the sum is returned in the result unit.
     */
    @Test
    void add_whenTwoBigDecimalsAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = AngularSpeed.add(new BigDecimal(value1), AngularSpeedUnit.DEGREES_PER_SECOND,
                new BigDecimal(value2), AngularSpeedUnit.DEGREES_PER_SECOND, AngularSpeedUnit.RADIANS_PER_SECOND);

        assertEquals((value1 + value2) * RADIANS_PER_DEGREE, result.doubleValue(), ERROR);
    }

    /**
     * Checks that the sum of two angular speeds is stored in the result without modifying the operands.
     */
    @Test
    void add_whenTwoAngularSpeedsAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new AngularSpeed(value1, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s2 = new AngularSpeed(value2, AngularSpeedUnit.DEGREES_PER_SECOND);

        final var result = new AngularSpeed(0.0, AngularSpeedUnit.RADIANS_PER_SECOND);
        AngularSpeed.add(s1, s2, result);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.RADIANS_PER_SECOND, result.getUnit());
        assertEquals((value1 + value2) * RADIANS_PER_DEGREE, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Adds a double value to this instance in its own unit.
     */
    @Test
    void add_whenDoubleValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new AngularSpeed(value1, AngularSpeedUnit.DEGREES_PER_SECOND);

        s1.add(value2, AngularSpeedUnit.DEGREES_PER_SECOND);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s1.getUnit());
        assertEquals(value1 + value2, s1.getValue().doubleValue(), ERROR);
    }

    /**
     * Adds a BigDecimal value to this instance in its own unit.
     */
    @Test
    void add_whenBigDecimalValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new AngularSpeed(value1, AngularSpeedUnit.DEGREES_PER_SECOND);

        s1.add(new BigDecimal(value2), AngularSpeedUnit.DEGREES_PER_SECOND);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s1.getUnit());
        assertEquals(value1 + value2, s1.getValue().doubleValue(), ERROR);
    }

    /**
     * Adds another angular speed to this instance without modifying the operand.
     */
    @Test
    void add_whenAngularSpeed_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new AngularSpeed(value1, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s2 = new AngularSpeed(value2, AngularSpeedUnit.DEGREES_PER_SECOND);

        s1.add(s2);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s1.getUnit());
        assertEquals(value1 + value2, s1.getValue().doubleValue(), ERROR);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that the sum of this instance and another angular speed is stored in the result without modifying the
     * operands.
     */
    @Test
    void add_whenAngularSpeedAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new AngularSpeed(value1, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s2 = new AngularSpeed(value2, AngularSpeedUnit.DEGREES_PER_SECOND);

        final var result = new AngularSpeed(0.0, AngularSpeedUnit.RADIANS_PER_SECOND);
        s1.add(s2, result);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.RADIANS_PER_SECOND, result.getUnit());
        assertEquals((value1 + value2) * RADIANS_PER_DEGREE, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a new angular speed with the sum of two angular speeds in the result unit is returned.
     */
    @Test
    void addAndReturnNew_whenTwoAngularSpeedsAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new AngularSpeed(value1, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s2 = new AngularSpeed(value2, AngularSpeedUnit.DEGREES_PER_SECOND);

        final var result = AngularSpeed.addAndReturnNew(s1, s2, AngularSpeedUnit.RADIANS_PER_SECOND);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.RADIANS_PER_SECOND, result.getUnit());
        assertEquals((value1 + value2) * RADIANS_PER_DEGREE, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a new angular speed with the sum of this instance and a double value is returned.
     */
    @Test
    void addAndReturnNew_whenDoubleValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new AngularSpeed(value1, AngularSpeedUnit.DEGREES_PER_SECOND);

        final var result = s1.addAndReturnNew(value2, AngularSpeedUnit.DEGREES_PER_SECOND,
                AngularSpeedUnit.RADIANS_PER_SECOND);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.RADIANS_PER_SECOND, result.getUnit());
        assertEquals((value1 + value2) * RADIANS_PER_DEGREE, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a new angular speed with the sum of this instance and a BigDecimal value is returned.
     */
    @Test
    void addAndReturnNew_whenBigDecimalValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new AngularSpeed(value1, AngularSpeedUnit.DEGREES_PER_SECOND);

        final var result = s1.addAndReturnNew(new BigDecimal(value2), AngularSpeedUnit.DEGREES_PER_SECOND,
                AngularSpeedUnit.RADIANS_PER_SECOND);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.RADIANS_PER_SECOND, result.getUnit());
        assertEquals((value1 + value2) * RADIANS_PER_DEGREE, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a new angular speed with the sum of this instance and another angular speed is returned.
     */
    @Test
    void addAndReturnNew_whenAngularSpeedAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new AngularSpeed(value1, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s2 = new AngularSpeed(value2, AngularSpeedUnit.DEGREES_PER_SECOND);

        final var result = s1.addAndReturnNew(s2, AngularSpeedUnit.RADIANS_PER_SECOND);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.RADIANS_PER_SECOND, result.getUnit());
        assertEquals((value1 + value2) * RADIANS_PER_DEGREE, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that two double values are subtracted and the difference is returned in the result unit.
     */
    @Test
    void subtract_whenTwoDoublesAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = AngularSpeed.subtract(value1, AngularSpeedUnit.DEGREES_PER_SECOND,
                value2, AngularSpeedUnit.DEGREES_PER_SECOND, AngularSpeedUnit.RADIANS_PER_SECOND);

        assertEquals((value1 - value2) * RADIANS_PER_DEGREE, result, ERROR);
    }

    /**
     * Checks that two BigDecimal values are subtracted and the difference is returned in the result unit.
     */
    @Test
    void subtract_whenTwoBigDecimalsAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = AngularSpeed.subtract(new BigDecimal(value1), AngularSpeedUnit.DEGREES_PER_SECOND,
                new BigDecimal(value2), AngularSpeedUnit.DEGREES_PER_SECOND, AngularSpeedUnit.RADIANS_PER_SECOND);

        assertEquals((value1 - value2) * RADIANS_PER_DEGREE, result.doubleValue(), ERROR);
    }

    /**
     * Checks that the difference of two angular speeds is stored in the result without modifying the operands.
     */
    @Test
    void subtract_whenTwoAngularSpeedsAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new AngularSpeed(value1, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s2 = new AngularSpeed(value2, AngularSpeedUnit.DEGREES_PER_SECOND);

        final var result = new AngularSpeed(0.0, AngularSpeedUnit.RADIANS_PER_SECOND);
        AngularSpeed.subtract(s1, s2, result);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.RADIANS_PER_SECOND, result.getUnit());
        assertEquals((value1 - value2) * RADIANS_PER_DEGREE, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Subtracts a double value from this instance in its own unit.
     */
    @Test
    void subtract_whenDoubleValueAndUnit_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new AngularSpeed(value1, AngularSpeedUnit.DEGREES_PER_SECOND);

        s1.subtract(value2, AngularSpeedUnit.DEGREES_PER_SECOND);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s1.getUnit());
        assertEquals(value1 - value2, s1.getValue().doubleValue(), ERROR);
    }

    /**
     * Subtracts a BigDecimal value from this instance in its own unit.
     */
    @Test
    void subtract_whenBigDecimalValueAndUnit_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new AngularSpeed(value1, AngularSpeedUnit.DEGREES_PER_SECOND);

        s1.subtract(new BigDecimal(value2), AngularSpeedUnit.DEGREES_PER_SECOND);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s1.getUnit());
        assertEquals(value1 - value2, s1.getValue().doubleValue(), ERROR);
    }

    /**
     * Subtracts another angular speed from this instance without modifying the operand.
     */
    @Test
    void subtract_whenAngularSpeed_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new AngularSpeed(value1, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s2 = new AngularSpeed(value2, AngularSpeedUnit.DEGREES_PER_SECOND);

        s1.subtract(s2);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s1.getUnit());
        assertEquals(value1 - value2, s1.getValue().doubleValue(), ERROR);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that the difference of this instance and another angular speed is stored in the result without modifying
     * the operands.
     */
    @Test
    void subtract_whenAngularSpeedAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new AngularSpeed(value1, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s2 = new AngularSpeed(value2, AngularSpeedUnit.DEGREES_PER_SECOND);

        final var result = new AngularSpeed(0.0, AngularSpeedUnit.RADIANS_PER_SECOND);
        s1.subtract(s2, result);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.RADIANS_PER_SECOND, result.getUnit());
        assertEquals((value1 - value2) * RADIANS_PER_DEGREE, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a new angular speed with the difference of two angular speeds in the result unit is returned.
     */
    @Test
    void subtractAndReturnNew_whenTwoAngularSpeedsAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new AngularSpeed(value1, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s2 = new AngularSpeed(value2, AngularSpeedUnit.DEGREES_PER_SECOND);

        final var result = AngularSpeed.subtractAndReturnNew(s1, s2, AngularSpeedUnit.RADIANS_PER_SECOND);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.RADIANS_PER_SECOND, result.getUnit());
        assertEquals((value1 - value2) * RADIANS_PER_DEGREE, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a new angular speed with the difference of this instance and a double value is returned.
     */
    @Test
    void subtractAndReturnNew_whenDoubleValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new AngularSpeed(value1, AngularSpeedUnit.DEGREES_PER_SECOND);

        final var result = s1.subtractAndReturnNew(value2, AngularSpeedUnit.DEGREES_PER_SECOND,
                AngularSpeedUnit.RADIANS_PER_SECOND);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.RADIANS_PER_SECOND, result.getUnit());
        assertEquals((value1 - value2) * RADIANS_PER_DEGREE, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a new angular speed with the difference of this instance and a BigDecimal value is returned.
     */
    @Test
    void subtractAndReturnNew_whenBigDecimalValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new AngularSpeed(value1, AngularSpeedUnit.DEGREES_PER_SECOND);

        final var result = s1.subtractAndReturnNew(new BigDecimal(value2), AngularSpeedUnit.DEGREES_PER_SECOND,
                AngularSpeedUnit.RADIANS_PER_SECOND);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.RADIANS_PER_SECOND, result.getUnit());
        assertEquals((value1 - value2) * RADIANS_PER_DEGREE, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a new angular speed with the difference of this instance and another angular speed is returned.
     */
    @Test
    void subtractAndReturnNew_whenAngularSpeedAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new AngularSpeed(value1, AngularSpeedUnit.DEGREES_PER_SECOND);
        final var s2 = new AngularSpeed(value2, AngularSpeedUnit.DEGREES_PER_SECOND);

        final var result = s1.subtractAndReturnNew(s2, AngularSpeedUnit.RADIANS_PER_SECOND);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(AngularSpeedUnit.RADIANS_PER_SECOND, result.getUnit());
        assertEquals((value1 - value2) * RADIANS_PER_DEGREE, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a serialized and deserialized angular speed equals the original but is a different instance.
     *
     * @throws IOException            if serialization fails.
     * @throws ClassNotFoundException if deserialization fails.
     */
    @Test
    void serializeDeserialize_whenSerialized_returnsEqualInstance() throws IOException, ClassNotFoundException {
        final var value = new Random().nextDouble();
        final var s1 = new AngularSpeed(value, AngularSpeedUnit.DEGREES_PER_SECOND);

        final var bytes = SerializationHelper.serialize(s1);
        final var s2 = SerializationHelper.deserialize(bytes);

        assertEquals(s1, s2);
        assertNotSame(s1, s2);
    }
}
