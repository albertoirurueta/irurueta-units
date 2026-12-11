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
 * Unit tests for {@link AngularAcceleration}.
 */
class AngularAccelerationTest {

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Number of degrees in half a turn, used to convert degrees to radians.
     */
    private static final double DEGREES_PER_HALF_TURN = 180.0;

    /**
     * Value used to build instances in constructor tests.
     */
    private static final int VALUE = 323;

    /**
     * Value used when replacing the value of an existing angular acceleration.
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
        final var a = new AngularAcceleration();

        assertNull(a.getValue());
        assertNull(a.getUnit());
    }

    /**
     * Checks that the constructor stores the provided value and unit.
     */
    @Test
    void constructor_whenValueAndUnit_storesValueAndUnit() {
        final var a = new AngularAcceleration(VALUE, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        assertEquals(VALUE, a.getValue());
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a.getUnit());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void constructor_whenNullValue_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new AngularAcceleration(null,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void constructor_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new AngularAcceleration(VALUE, null));
    }

    /**
     * Checks that angular accelerations with the same value and unit are equal.
     */
    @Test
    void equals_whenSameValueAndUnit_returnsTrue() {
        final var value = new Random().nextDouble();
        final var a1 = new AngularAcceleration(value, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a2 = new AngularAcceleration(value, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        assertEquals(a1, a2);
    }

    /**
     * Checks that angular accelerations with a different value or unit are not equal.
     */
    @Test
    void equals_whenDifferentValueOrUnit_returnsFalse() {
        final var value = new Random().nextDouble();
        final var a1 = new AngularAcceleration(value, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a3 = new AngularAcceleration(value + 1.0, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a4 = new AngularAcceleration(value, AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);

        assertNotEquals(a1, a3);
        assertNotEquals(a1, a4);
    }

    /**
     * Checks that an angular acceleration is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var value = new Random().nextDouble();
        final var a1 = new AngularAcceleration(value, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        assertNotEquals(null, a1);
        assertNotEquals(a1, new Object());
    }

    /**
     * Checks that equal angular accelerations have the same hash code and different ones do not.
     */
    @Test
    void hashCode_whenEqualAngularAccelerations_returnsSameHashCode() {
        final var value = new Random().nextDouble();
        final var a1 = new AngularAcceleration(value, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a2 = new AngularAcceleration(value, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        assertEquals(a1.hashCode(), a1.hashCode());
        assertEquals(a1.hashCode(), a2.hashCode());
    }

    /**
     * Checks that angular accelerations with a different value or unit have different hash codes.
     */
    @Test
    void hashCode_whenDifferentValueOrUnit_returnsDifferentHashCode() {
        final var value = new Random().nextDouble();
        final var a1 = new AngularAcceleration(value, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a3 = new AngularAcceleration(value + 1.0, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a4 = new AngularAcceleration(value, AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);

        assertNotEquals(a1.hashCode(), a3.hashCode());
        assertNotEquals(a1.hashCode(), a4.hashCode());
    }

    /**
     * Checks equality with tolerance for equivalent angular accelerations.
     */
    @Test
    void equals_whenWithinTolerance_returnsTrue() {
        final var value = new Random().nextDouble();
        final var a1 = new AngularAcceleration(value, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a2 = new AngularAcceleration(value, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a3 = new AngularAcceleration(value + TOLERANCE_FRACTION * ERROR,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a5 = new AngularAcceleration(value * Math.PI / DEGREES_PER_HALF_TURN,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);

        assertTrue(a1.equals(a1, 0.0));
        assertTrue(a1.equals(a2, 0.0));
        assertTrue(a1.equals(a3, ERROR));
        assertTrue(a1.equals(a5, ERROR));
    }

    /**
     * Checks that equality with tolerance fails when values differ more than the tolerance or units differ.
     */
    @Test
    void equals_whenOutsideTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var a1 = new AngularAcceleration(value, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a3 = new AngularAcceleration(value + TOLERANCE_FRACTION * ERROR,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a4 = new AngularAcceleration(value, AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);

        assertFalse(a1.equals(a3, 0.0));
        assertFalse(a1.equals(a4, ERROR));
    }

    /**
     * Checks that equality with tolerance returns false for a null angular acceleration.
     */
    @Test
    void equals_whenNullAndTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var a1 = new AngularAcceleration(value, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        assertFalse(a1.equals(null, ERROR));
    }

    /**
     * Checks that the initial value is returned and a new value can be set.
     */
    @Test
    void setValue_whenValidValue_updatesValue() {
        final var a = new AngularAcceleration(1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        a.setValue(NEW_VALUE);

        assertEquals(NEW_VALUE, a.getValue());
    }

    /**
     * Checks that the initial value is returned.
     */
    @Test
    void getValue_whenCreated_returnsInitialValue() {
        final var a = new AngularAcceleration(1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        assertEquals(1, a.getValue());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void setValue_whenNullValue_throwsIllegalArgumentException() {
        final var a = new AngularAcceleration(1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        assertThrows(IllegalArgumentException.class, () -> a.setValue(null));
    }

    /**
     * Checks that the initial unit is returned and a new unit can be set.
     */
    @Test
    void setUnit_whenValidUnit_updatesUnit() {
        final var a = new AngularAcceleration(1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        a.setUnit(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);

        assertEquals(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, a.getUnit());
    }

    /**
     * Checks that the initial unit is returned.
     */
    @Test
    void getUnit_whenCreated_returnsInitialUnit() {
        final var a = new AngularAcceleration(1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a.getUnit());
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void setUnit_whenNullUnit_throwsIllegalArgumentException() {
        final var a = new AngularAcceleration(1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        assertThrows(IllegalArgumentException.class, () -> a.setUnit(null));
    }

    /**
     * Checks that two double values are added and returned in the result unit.
     */
    @Test
    void add_whenTwoDoublesAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = AngularAcceleration.add(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND,
                value2, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);

        // check
        assertEquals((value1 + value2) * Math.PI / DEGREES_PER_HALF_TURN, result, ERROR);
    }

    /**
     * Checks that two BigDecimal values are added and returned in the result unit.
     */
    @Test
    void add_whenTwoBigDecimalsAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = AngularAcceleration.add(
                new BigDecimal(value1), AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND,
                new BigDecimal(value2), AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);

        // check
        assertEquals((value1 + value2) * Math.PI / DEGREES_PER_HALF_TURN, result.doubleValue(), ERROR);
    }

    /**
     * Checks that two angular accelerations are added and the sum is stored in the result.
     */
    @Test
    void add_whenTwoAngularAccelerationsAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new AngularAcceleration(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a2 = new AngularAcceleration(value2, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        final var result = new AngularAcceleration(0.0, AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);
        AngularAcceleration.add(a1, a2, result);

        // check
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, result.getUnit());
        assertEquals((value1 + value2) * Math.PI / DEGREES_PER_HALF_TURN, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that two angular accelerations are added into a new instance with the result unit.
     */
    @Test
    void addAndReturnNew_whenTwoAngularAccelerationsAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new AngularAcceleration(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a2 = new AngularAcceleration(value2, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        final var result = AngularAcceleration.addAndReturnNew(a1, a2,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);

        // check
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, result.getUnit());
        assertEquals((value1 + value2) * Math.PI / DEGREES_PER_HALF_TURN, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a double value is added to an instance into a new instance.
     */
    @Test
    void addAndReturnNew_whenDoubleValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new AngularAcceleration(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        final var result = a1.addAndReturnNew(value2, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);

        // check
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, result.getUnit());
        assertEquals((value1 + value2) * Math.PI / DEGREES_PER_HALF_TURN, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is added to an instance into a new instance.
     */
    @Test
    void addAndReturnNew_whenBigDecimalValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new AngularAcceleration(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        final var result = a1.addAndReturnNew(new BigDecimal(value2),
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);

        // check
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, result.getUnit());
        assertEquals((value1 + value2) * Math.PI / DEGREES_PER_HALF_TURN, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that an angular acceleration is added to an instance into a new instance.
     */
    @Test
    void addAndReturnNew_whenAngularAccelerationAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new AngularAcceleration(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a2 = new AngularAcceleration(value2, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        final var result = a1.addAndReturnNew(a2, AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);

        // check
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, result.getUnit());
        assertEquals((value1 + value2) * Math.PI / DEGREES_PER_HALF_TURN, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a double value is added to the instance.
     */
    @Test
    void add_whenDoubleValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new AngularAcceleration(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        a1.add(value2, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        // check
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1 + value2, a1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is added to the instance.
     */
    @Test
    void add_whenBigDecimalValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new AngularAcceleration(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        a1.add(new BigDecimal(value2), AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        // check
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1 + value2, a1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that an angular acceleration is added to the instance.
     */
    @Test
    void add_whenAngularAcceleration_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new AngularAcceleration(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a2 = new AngularAcceleration(value2, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        a1.add(a2);

        // check
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1 + value2, a1.getValue().doubleValue(), ERROR);

        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that the sum of the instance and another angular acceleration is stored in the result.
     */
    @Test
    void add_whenAngularAccelerationAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new AngularAcceleration(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a2 = new AngularAcceleration(value2, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        final var result = new AngularAcceleration(0.0, AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);
        a1.add(a2, result);

        // check
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, result.getUnit());
        assertEquals((value1 + value2) * Math.PI / DEGREES_PER_HALF_TURN, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that two double values are subtracted and returned in the result unit.
     */
    @Test
    void subtract_whenTwoDoublesAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = AngularAcceleration.subtract(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND,
                value2, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);

        // check
        assertEquals((value1 - value2) * Math.PI / DEGREES_PER_HALF_TURN, result, ERROR);
    }

    /**
     * Checks that two BigDecimal values are subtracted and returned in the result unit.
     */
    @Test
    void subtract_whenTwoBigDecimalsAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = AngularAcceleration.subtract(
                new BigDecimal(value1), AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND,
                new BigDecimal(value2), AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);

        // check
        assertEquals((value1 - value2) * Math.PI / DEGREES_PER_HALF_TURN, result.doubleValue(), ERROR);
    }

    /**
     * Checks that two angular accelerations are subtracted and the difference is stored in the result.
     */
    @Test
    void subtract_whenTwoAngularAccelerationsAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new AngularAcceleration(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a2 = new AngularAcceleration(value2, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        final var result = new AngularAcceleration(0.0, AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);
        AngularAcceleration.subtract(a1, a2, result);

        // check
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, result.getUnit());
        assertEquals((value1 - value2) * Math.PI / DEGREES_PER_HALF_TURN, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that two angular accelerations are subtracted into a new instance with the result unit.
     */
    @Test
    void subtractAndReturnNew_whenTwoAngularAccelerationsAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new AngularAcceleration(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a2 = new AngularAcceleration(value2, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        final var result = AngularAcceleration.subtractAndReturnNew(a1, a2,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);

        // check
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, result.getUnit());
        assertEquals((value1 - value2) * Math.PI / DEGREES_PER_HALF_TURN, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a double value is subtracted from an instance into a new instance.
     */
    @Test
    void subtractAndReturnNew_whenDoubleValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new AngularAcceleration(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        final var result = a1.subtractAndReturnNew(value2, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);

        // check
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, result.getUnit());
        assertEquals((value1 - value2) * Math.PI / DEGREES_PER_HALF_TURN, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is subtracted from an instance into a new instance.
     */
    @Test
    void subtractAndReturnNew_whenBigDecimalValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new AngularAcceleration(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        final var result = a1.subtractAndReturnNew(new BigDecimal(value2),
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);

        // check
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, result.getUnit());
        assertEquals((value1 - value2) * Math.PI / DEGREES_PER_HALF_TURN, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that an angular acceleration is subtracted from an instance into a new instance.
     */
    @Test
    void subtractAndReturnNew_whenAngularAccelerationAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new AngularAcceleration(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a2 = new AngularAcceleration(value2, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        final var result = a1.subtractAndReturnNew(a2, AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);

        // check
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, result.getUnit());
        assertEquals((value1 - value2) * Math.PI / DEGREES_PER_HALF_TURN, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a double value is subtracted from the instance.
     */
    @Test
    void subtract_whenDoubleValueAndUnit_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new AngularAcceleration(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        a1.subtract(value2, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        // check
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1 - value2, a1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is subtracted from the instance.
     */
    @Test
    void subtract_whenBigDecimalValueAndUnit_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new AngularAcceleration(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        a1.subtract(new BigDecimal(value2), AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        // check
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1 - value2, a1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that an angular acceleration is subtracted from the instance.
     */
    @Test
    void subtract_whenAngularAcceleration_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new AngularAcceleration(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a2 = new AngularAcceleration(value2, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        a1.subtract(a2);

        // check
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1 - value2, a1.getValue().doubleValue(), ERROR);

        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that the difference of the instance and another angular acceleration is stored in the result.
     */
    @Test
    void subtract_whenAngularAccelerationAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new AngularAcceleration(value1, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);
        final var a2 = new AngularAcceleration(value2, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        final var result = new AngularAcceleration(0.0, AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);
        a1.subtract(a2, result);

        // check
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, result.getUnit());
        assertEquals((value1 - value2) * Math.PI / DEGREES_PER_HALF_TURN, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that an angular acceleration is equal to its deserialized copy.
     */
    @Test
    void serializeDeserialize_whenSerialized_returnsEqualInstance() throws IOException, ClassNotFoundException {
        final var value = new Random().nextDouble();
        final var a1 = new AngularAcceleration(value, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        final var bytes = SerializationHelper.serialize(a1);
        final var a2 = SerializationHelper.deserialize(bytes);

        assertEquals(a1, a2);
        assertNotSame(a1, a2);
    }
}
