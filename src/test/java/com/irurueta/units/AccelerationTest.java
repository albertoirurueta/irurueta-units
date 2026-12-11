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
 * Unit tests for {@link Acceleration}.
 */
class AccelerationTest {

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Acceleration value used to build instances in constructor tests.
     */
    private static final int ACCELERATION_VALUE = 323;

    /**
     * Value used when replacing the value of an existing acceleration.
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
        final var a = new Acceleration();

        assertNull(a.getValue());
        assertNull(a.getUnit());
    }

    /**
     * Checks that the constructor stores the provided value and unit.
     */
    @Test
    void constructor_whenValueAndUnit_storesValueAndUnit() {
        final var a = new Acceleration(ACCELERATION_VALUE, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        assertEquals(ACCELERATION_VALUE, a.getValue());
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a.getUnit());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void constructor_whenNullValue_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Acceleration(null, AccelerationUnit.METERS_PER_SQUARED_SECOND));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void constructor_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Acceleration(ACCELERATION_VALUE, null));
    }

    /**
     * Checks that accelerations with the same value and unit are equal.
     */
    @Test
    void equals_whenSameValueAndUnit_returnsTrue() {
        final var value = new Random().nextDouble();
        final var a1 = new Acceleration(value, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a2 = new Acceleration(value, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        assertEquals(a1, a2);
    }

    /**
     * Checks that accelerations with a different value or unit are not equal.
     */
    @Test
    void equals_whenDifferentValueOrUnit_returnsFalse() {
        final var value = new Random().nextDouble();
        final var a1 = new Acceleration(value, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a3 = new Acceleration(value + 1.0, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a4 = new Acceleration(value, AccelerationUnit.FEET_PER_SQUARED_SECOND);

        assertNotEquals(a1, a3);
        assertNotEquals(a1, a4);
    }

    /**
     * Checks that an acceleration is not equal to null or to an object of a different type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var a1 = new Acceleration(new Random().nextDouble(), AccelerationUnit.METERS_PER_SQUARED_SECOND);

        assertNotEquals(null, a1);
        assertNotEquals(a1, new Object());
    }

    /**
     * Checks that equal accelerations have the same hash code.
     */
    @Test
    void hashCode_whenEqualAccelerations_returnsSameHashCode() {
        final var value = new Random().nextDouble();
        final var a1 = new Acceleration(value, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a2 = new Acceleration(value, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        assertEquals(a1.hashCode(), a1.hashCode());
        assertEquals(a1.hashCode(), a2.hashCode());
    }

    /**
     * Checks that accelerations with a different value or unit have different hash codes.
     */
    @Test
    void hashCode_whenDifferentValueOrUnit_returnsDifferentHashCode() {
        final var value = new Random().nextDouble();
        final var a1 = new Acceleration(value, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a3 = new Acceleration(value + 1.0, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a4 = new Acceleration(value, AccelerationUnit.FEET_PER_SQUARED_SECOND);

        assertNotEquals(a1.hashCode(), a3.hashCode());
        assertNotEquals(a1.hashCode(), a4.hashCode());
    }

    /**
     * Checks that accelerations are equal within a tolerance, including after unit conversion.
     */
    @Test
    void equals_whenWithinTolerance_returnsTrue() {
        final var value = new Random().nextDouble();
        final var a1 = new Acceleration(value, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a2 = new Acceleration(value, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a3 = new Acceleration(value + TOLERANCE_FRACTION * ERROR, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a5 = new Acceleration(AccelerationConverter.convert(value, AccelerationUnit.METERS_PER_SQUARED_SECOND,
                AccelerationUnit.FEET_PER_SQUARED_SECOND), AccelerationUnit.FEET_PER_SQUARED_SECOND);

        assertTrue(a1.equals(a1, 0.0));
        assertTrue(a1.equals(a2, 0.0));
        assertTrue(a1.equals(a3, ERROR));
        assertTrue(a1.equals(a5, ERROR));
    }

    /**
     * Checks that accelerations are not equal when they differ by more than the tolerance or have different units.
     */
    @Test
    void equals_whenOutsideTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var a1 = new Acceleration(value, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a3 = new Acceleration(value + TOLERANCE_FRACTION * ERROR, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a4 = new Acceleration(value, AccelerationUnit.FEET_PER_SQUARED_SECOND);

        assertFalse(a1.equals(a3, 0.0));
        assertFalse(a1.equals(a4, ERROR));
    }

    /**
     * Checks that an acceleration is not equal to null when using a tolerance.
     */
    @Test
    void equals_whenNullAndTolerance_returnsFalse() {
        final var a1 = new Acceleration(new Random().nextDouble(), AccelerationUnit.METERS_PER_SQUARED_SECOND);

        assertFalse(a1.equals(null, ERROR));
    }

    /**
     * Checks that the value provided at construction is returned.
     */
    @Test
    void getValue_whenCreated_returnsInitialValue() {
        final var a = new Acceleration(1, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        assertEquals(1, a.getValue());
    }

    /**
     * Checks that a new value replaces the previous one.
     */
    @Test
    void setValue_whenValidValue_updatesValue() {
        final var a = new Acceleration(1, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        a.setValue(NEW_VALUE);

        assertEquals(NEW_VALUE, a.getValue());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void setValue_whenNullValue_throwsIllegalArgumentException() {
        final var a = new Acceleration(1, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        assertThrows(IllegalArgumentException.class, () -> a.setValue(null));
    }

    /**
     * Checks that the unit provided at construction is returned.
     */
    @Test
    void getUnit_whenCreated_returnsInitialUnit() {
        final var a = new Acceleration(1, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a.getUnit());
    }

    /**
     * Checks that a new unit replaces the previous one.
     */
    @Test
    void setUnit_whenValidUnit_updatesUnit() {
        final var a = new Acceleration(1, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        a.setUnit(AccelerationUnit.FEET_PER_SQUARED_SECOND);

        assertEquals(AccelerationUnit.FEET_PER_SQUARED_SECOND, a.getUnit());
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void setUnit_whenNullUnit_throwsIllegalArgumentException() {
        final var a = new Acceleration(1, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        assertThrows(IllegalArgumentException.class, () -> a.setUnit(null));
    }

    /**
     * Checks that two primitive values are added and the sum is returned in the result unit.
     */
    @Test
    void add_whenTwoDoublesAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Acceleration.add(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND,
                value2, AccelerationUnit.METERS_PER_SQUARED_SECOND, AccelerationUnit.FEET_PER_SQUARED_SECOND);

        // check
        assertEquals(result, AccelerationConverter.convert(value1 + value2,
                        AccelerationUnit.METERS_PER_SQUARED_SECOND, AccelerationUnit.FEET_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that two BigDecimal values are added and the sum is returned in the result unit.
     */
    @Test
    void add_whenTwoBigDecimalsAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Acceleration.add(new BigDecimal(value1), AccelerationUnit.METERS_PER_SQUARED_SECOND,
                new BigDecimal(value2), AccelerationUnit.METERS_PER_SQUARED_SECOND,
                AccelerationUnit.FEET_PER_SQUARED_SECOND);

        // check
        assertEquals(result.doubleValue(), AccelerationConverter.convert(value1 + value2,
                        AccelerationUnit.METERS_PER_SQUARED_SECOND, AccelerationUnit.FEET_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that the sum of two accelerations is stored in the result and the operands are unchanged.
     */
    @Test
    void add_whenTwoAccelerationsAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Acceleration(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a2 = new Acceleration(value2, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        final var result = new Acceleration(0.0, AccelerationUnit.FEET_PER_SQUARED_SECOND);
        Acceleration.add(a1, a2, result);

        // check
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AccelerationUnit.FEET_PER_SQUARED_SECOND, result.getUnit());
        assertEquals(result.getValue().doubleValue(), AccelerationConverter.convert(value1 + value2,
                        AccelerationUnit.METERS_PER_SQUARED_SECOND, AccelerationUnit.FEET_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that a primitive value is added to the instance.
     */
    @Test
    void add_whenDoubleValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Acceleration(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        a1.add(value2, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        // check
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a1.getUnit());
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

        final var a1 = new Acceleration(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        a1.add(new BigDecimal(value2), AccelerationUnit.METERS_PER_SQUARED_SECOND);

        // check
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1 + value2, a1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that an acceleration is added to the instance and left unchanged.
     */
    @Test
    void add_whenAcceleration_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Acceleration(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a2 = new Acceleration(value2, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        a1.add(a2);

        // check
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1 + value2, a1.getValue().doubleValue(), ERROR);

        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that the instance and another acceleration are added into a result, leaving both unchanged.
     */
    @Test
    void add_whenAccelerationAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Acceleration(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a2 = new Acceleration(value2, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        final var result = new Acceleration(0.0, AccelerationUnit.FEET_PER_SQUARED_SECOND);
        a1.add(a2, result);

        // check
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AccelerationUnit.FEET_PER_SQUARED_SECOND, result.getUnit());
        assertEquals(result.getValue().doubleValue(), AccelerationConverter.convert(value1 + value2,
                        AccelerationUnit.METERS_PER_SQUARED_SECOND, AccelerationUnit.FEET_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that the static sum of two accelerations is returned as a new acceleration in the result unit.
     */
    @Test
    void addAndReturnNew_whenTwoAccelerationsAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Acceleration(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a2 = new Acceleration(value2, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        final var result = Acceleration.addAndReturnNew(a1, a2, AccelerationUnit.FEET_PER_SQUARED_SECOND);

        // check
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AccelerationUnit.FEET_PER_SQUARED_SECOND, result.getUnit());
        assertEquals(result.getValue().doubleValue(), AccelerationConverter.convert(value1 + value2,
                        AccelerationUnit.METERS_PER_SQUARED_SECOND, AccelerationUnit.FEET_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that a primitive value is added to the instance returning a new acceleration.
     */
    @Test
    void addAndReturnNew_whenDoubleValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Acceleration(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        final var result = a1.addAndReturnNew(value2, AccelerationUnit.METERS_PER_SQUARED_SECOND,
                AccelerationUnit.FEET_PER_SQUARED_SECOND);

        // check
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AccelerationUnit.FEET_PER_SQUARED_SECOND, result.getUnit());
        assertEquals(result.getValue().doubleValue(),
                AccelerationConverter.convert(value1 + value2, AccelerationUnit.METERS_PER_SQUARED_SECOND,
                        AccelerationUnit.FEET_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that a BigDecimal value is added to the instance returning a new acceleration.
     */
    @Test
    void addAndReturnNew_whenBigDecimalValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Acceleration(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        final var result = a1.addAndReturnNew(new BigDecimal(value2),
                AccelerationUnit.METERS_PER_SQUARED_SECOND, AccelerationUnit.FEET_PER_SQUARED_SECOND);

        // check
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AccelerationUnit.FEET_PER_SQUARED_SECOND, result.getUnit());
        assertEquals(result.getValue().doubleValue(), AccelerationConverter.convert(value1 + value2,
                        AccelerationUnit.METERS_PER_SQUARED_SECOND, AccelerationUnit.FEET_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that an acceleration is added to the instance returning a new acceleration in the result unit.
     */
    @Test
    void addAndReturnNew_whenAccelerationAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Acceleration(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a2 = new Acceleration(value2, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        final var result = a1.addAndReturnNew(a2, AccelerationUnit.FEET_PER_SQUARED_SECOND);

        // check
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AccelerationUnit.FEET_PER_SQUARED_SECOND, result.getUnit());
        assertEquals(result.getValue().doubleValue(), AccelerationConverter.convert(value1 + value2,
                        AccelerationUnit.METERS_PER_SQUARED_SECOND, AccelerationUnit.FEET_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that two primitive values are subtracted and the difference is returned in the result unit.
     */
    @Test
    void subtract_whenTwoDoublesAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Acceleration.subtract(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND, value2,
                AccelerationUnit.METERS_PER_SQUARED_SECOND, AccelerationUnit.FEET_PER_SQUARED_SECOND);

        // check
        assertEquals(result, AccelerationConverter.convert(value1 - value2,
                        AccelerationUnit.METERS_PER_SQUARED_SECOND, AccelerationUnit.FEET_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that two BigDecimal values are subtracted and the difference is returned in the result unit.
     */
    @Test
    void subtract_whenTwoBigDecimalsAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Acceleration.subtract(new BigDecimal(value1), AccelerationUnit.METERS_PER_SQUARED_SECOND,
                new BigDecimal(value2), AccelerationUnit.METERS_PER_SQUARED_SECOND,
                AccelerationUnit.FEET_PER_SQUARED_SECOND);

        // check
        assertEquals(result.doubleValue(), AccelerationConverter.convert(value1 - value2,
                        AccelerationUnit.METERS_PER_SQUARED_SECOND, AccelerationUnit.FEET_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that the difference of two accelerations is stored in the result and the operands are unchanged.
     */
    @Test
    void subtract_whenTwoAccelerationsAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Acceleration(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a2 = new Acceleration(value2, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        final var result = new Acceleration(0.0, AccelerationUnit.FEET_PER_SQUARED_SECOND);
        Acceleration.subtract(a1, a2, result);

        // check
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AccelerationUnit.FEET_PER_SQUARED_SECOND, result.getUnit());
        assertEquals(result.getValue().doubleValue(), AccelerationConverter.convert(value1 - value2,
                        AccelerationUnit.METERS_PER_SQUARED_SECOND, AccelerationUnit.FEET_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that a primitive value is subtracted from the instance.
     */
    @Test
    void subtract_whenDoubleValueAndUnit_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Acceleration(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        a1.subtract(value2, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        // check
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a1.getUnit());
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

        final var a1 = new Acceleration(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        a1.subtract(new BigDecimal(value2), AccelerationUnit.METERS_PER_SQUARED_SECOND);

        // check
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1 - value2, a1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that an acceleration is subtracted from the instance and left unchanged.
     */
    @Test
    void subtract_whenAcceleration_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Acceleration(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a2 = new Acceleration(value2, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        a1.subtract(a2);

        // check
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1 - value2, a1.getValue().doubleValue(), ERROR);

        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that another acceleration is subtracted from the instance into a result, leaving both unchanged.
     */
    @Test
    void subtract_whenAccelerationAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Acceleration(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a2 = new Acceleration(value2, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        final var result = new Acceleration(0.0, AccelerationUnit.FEET_PER_SQUARED_SECOND);
        a1.subtract(a2, result);

        // check
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(a2.getValue().doubleValue(), value2, 0.0);

        assertEquals(AccelerationUnit.FEET_PER_SQUARED_SECOND, result.getUnit());
        assertEquals(result.getValue().doubleValue(), AccelerationConverter.convert(value1 - value2,
                        AccelerationUnit.METERS_PER_SQUARED_SECOND, AccelerationUnit.FEET_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that the static difference of two accelerations is returned as a new acceleration in the result unit.
     */
    @Test
    void subtractAndReturnNew_whenTwoAccelerationsAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Acceleration(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a2 = new Acceleration(value2, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        final var result = Acceleration.subtractAndReturnNew(a1, a2, AccelerationUnit.FEET_PER_SQUARED_SECOND);

        // check
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AccelerationUnit.FEET_PER_SQUARED_SECOND, result.getUnit());
        assertEquals(result.getValue().doubleValue(), AccelerationConverter.convert(value1 - value2,
                        AccelerationUnit.METERS_PER_SQUARED_SECOND, AccelerationUnit.FEET_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that a primitive value is subtracted from the instance returning a new acceleration.
     */
    @Test
    void subtractAndReturnNew_whenDoubleValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Acceleration(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        final var result = a1.subtractAndReturnNew(value2, AccelerationUnit.METERS_PER_SQUARED_SECOND,
                AccelerationUnit.FEET_PER_SQUARED_SECOND);

        // check
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AccelerationUnit.FEET_PER_SQUARED_SECOND, result.getUnit());
        assertEquals(result.getValue().doubleValue(), AccelerationConverter.convert(value1 - value2,
                        AccelerationUnit.METERS_PER_SQUARED_SECOND, AccelerationUnit.FEET_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that a BigDecimal value is subtracted from the instance returning a new acceleration.
     */
    @Test
    void subtractAndReturnNew_whenBigDecimalValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Acceleration(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        final var result = a1.subtractAndReturnNew(new BigDecimal(value2), AccelerationUnit.METERS_PER_SQUARED_SECOND,
                AccelerationUnit.FEET_PER_SQUARED_SECOND);

        // check
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AccelerationUnit.FEET_PER_SQUARED_SECOND, result.getUnit());
        assertEquals(result.getValue().doubleValue(), AccelerationConverter.convert(value1 - value2,
                        AccelerationUnit.METERS_PER_SQUARED_SECOND, AccelerationUnit.FEET_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that an acceleration is subtracted from the instance returning a new acceleration in the result unit.
     */
    @Test
    void subtractAndReturnNew_whenAccelerationAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Acceleration(value1, AccelerationUnit.METERS_PER_SQUARED_SECOND);
        final var a2 = new Acceleration(value2, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        final var result = a1.subtractAndReturnNew(a2, AccelerationUnit.FEET_PER_SQUARED_SECOND);

        // check
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AccelerationUnit.FEET_PER_SQUARED_SECOND, result.getUnit());
        assertEquals(result.getValue().doubleValue(), AccelerationConverter.convert(value1 - value2,
                        AccelerationUnit.METERS_PER_SQUARED_SECOND, AccelerationUnit.FEET_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that a serialized and deserialized acceleration is equal to but not the same as the original.
     */
    @Test
    void serializeDeserialize_whenSerialized_returnsEqualInstance() throws IOException, ClassNotFoundException {
        final var value = new Random().nextDouble();
        final var a1 = new Acceleration(value, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        final var bytes = SerializationHelper.serialize(a1);
        final var a2 = SerializationHelper.deserialize(bytes);

        assertEquals(a1, a2);
        assertNotSame(a1, a2);
    }
}
