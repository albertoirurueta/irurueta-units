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
 * Unit tests for {@link Angle}.
 */
class AngleTest {

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Half turn expressed in degrees, used to convert degrees to radians.
     */
    private static final double HALF_TURN_DEGREES = 180.0;

    /**
     * Angle value used to build instances in constructor tests.
     */
    private static final int ANGLE_VALUE = 323;

    /**
     * Value used when replacing the value of an existing angle.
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
        final var a = new Angle();

        assertNull(a.getValue());
        assertNull(a.getUnit());
    }

    /**
     * Checks that the constructor stores the provided value and unit.
     */
    @Test
    void constructor_whenValueAndUnit_storesValueAndUnit() {
        final var a = new Angle(ANGLE_VALUE, AngleUnit.DEGREES);

        assertEquals(ANGLE_VALUE, a.getValue());
        assertEquals(AngleUnit.DEGREES, a.getUnit());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void constructor_whenNullValue_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Angle(null, AngleUnit.DEGREES));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void constructor_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Angle(ANGLE_VALUE, null));
    }

    /**
     * Checks that angles with the same value and unit are equal.
     */
    @Test
    void equals_whenSameValueAndUnit_returnsTrue() {
        final var value = new Random().nextDouble();
        final var a1 = new Angle(value, AngleUnit.DEGREES);
        final var a2 = new Angle(value, AngleUnit.DEGREES);

        assertEquals(a1, a2);
    }

    /**
     * Checks that angles with a different value or unit are not equal.
     */
    @Test
    void equals_whenDifferentValueOrUnit_returnsFalse() {
        final var value = new Random().nextDouble();
        final var a1 = new Angle(value, AngleUnit.DEGREES);
        final var a3 = new Angle(value + 1.0, AngleUnit.DEGREES);
        final var a4 = new Angle(value, AngleUnit.RADIANS);

        assertNotEquals(a1, a3);
        assertNotEquals(a1, a4);
    }

    /**
     * Checks that an angle is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var value = new Random().nextDouble();
        final var a1 = new Angle(value, AngleUnit.DEGREES);

        assertNotEquals(null, a1);
        assertNotEquals(a1, new Object());
    }

    /**
     * Checks that equal angles have the same hash code.
     */
    @Test
    void hashCode_whenEqualAngles_returnsSameHashCode() {
        final var value = new Random().nextDouble();
        final var a1 = new Angle(value, AngleUnit.DEGREES);
        final var a2 = new Angle(value, AngleUnit.DEGREES);

        assertEquals(a1.hashCode(), a1.hashCode());
        assertEquals(a1.hashCode(), a2.hashCode());
    }

    /**
     * Checks that angles with a different value or unit have different hash codes.
     */
    @Test
    void hashCode_whenDifferentValueOrUnit_returnsDifferentHashCode() {
        final var value = new Random().nextDouble();
        final var a1 = new Angle(value, AngleUnit.DEGREES);
        final var a3 = new Angle(value + 1.0, AngleUnit.DEGREES);
        final var a4 = new Angle(value, AngleUnit.RADIANS);

        assertNotEquals(a1.hashCode(), a3.hashCode());
        assertNotEquals(a1.hashCode(), a4.hashCode());
    }

    /**
     * Checks that equality with tolerance holds for equivalent angles within the tolerance.
     */
    @Test
    void equals_whenWithinTolerance_returnsTrue() {
        final var value = new Random().nextDouble();
        final var a1 = new Angle(value, AngleUnit.DEGREES);
        final var a2 = new Angle(value, AngleUnit.DEGREES);
        final var a3 = new Angle(value + TOLERANCE_FRACTION * ERROR, AngleUnit.DEGREES);
        final var a5 = new Angle(value * Math.PI / HALF_TURN_DEGREES, AngleUnit.RADIANS);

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
        final var a1 = new Angle(value, AngleUnit.DEGREES);
        final var a3 = new Angle(value + TOLERANCE_FRACTION * ERROR, AngleUnit.DEGREES);
        final var a4 = new Angle(value, AngleUnit.RADIANS);

        assertFalse(a1.equals(a3, 0.0));
        assertFalse(a1.equals(a4, ERROR));
    }

    /**
     * Checks that equality with tolerance returns false for a null angle.
     */
    @Test
    void equals_whenNullAndTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var a1 = new Angle(value, AngleUnit.DEGREES);

        assertFalse(a1.equals(null, ERROR));
    }

    /**
     * Checks that the initial value is returned.
     */
    @Test
    void getValue_whenCreated_returnsInitialValue() {
        final var a = new Angle(1, AngleUnit.DEGREES);

        assertEquals(1, a.getValue());
    }

    /**
     * Checks that a new value can be set.
     */
    @Test
    void setValue_whenValidValue_updatesValue() {
        final var a = new Angle(1, AngleUnit.DEGREES);

        a.setValue(NEW_VALUE);

        assertEquals(NEW_VALUE, a.getValue());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void setValue_whenNullValue_throwsIllegalArgumentException() {
        final var a = new Angle(1, AngleUnit.DEGREES);

        assertThrows(IllegalArgumentException.class, () -> a.setValue(null));
    }

    /**
     * Checks that the initial unit is returned.
     */
    @Test
    void getUnit_whenCreated_returnsInitialUnit() {
        final var a = new Angle(1, AngleUnit.DEGREES);

        assertEquals(AngleUnit.DEGREES, a.getUnit());
    }

    /**
     * Checks that a new unit can be set.
     */
    @Test
    void setUnit_whenValidUnit_updatesUnit() {
        final var a = new Angle(1, AngleUnit.DEGREES);

        a.setUnit(AngleUnit.RADIANS);

        assertEquals(AngleUnit.RADIANS, a.getUnit());
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void setUnit_whenNullUnit_throwsIllegalArgumentException() {
        final var a = new Angle(1, AngleUnit.DEGREES);

        assertThrows(IllegalArgumentException.class, () -> a.setUnit(null));
    }

    /**
     * Checks that adding two primitive values returns the sum in the result unit.
     */
    @Test
    void add_whenTwoDoublesAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Angle.add(value1, AngleUnit.DEGREES, value2, AngleUnit.DEGREES, AngleUnit.RADIANS);

        // check
        assertEquals((value1 + value2) * Math.PI / HALF_TURN_DEGREES, result, ERROR);
    }

    /**
     * Checks that adding two BigDecimal values returns the sum in the result unit.
     */
    @Test
    void add_whenTwoBigDecimalsAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Angle.add(new BigDecimal(value1), AngleUnit.DEGREES, new BigDecimal(value2),
                AngleUnit.DEGREES, AngleUnit.RADIANS);

        // check
        assertEquals((value1 + value2) * Math.PI / HALF_TURN_DEGREES, result.doubleValue(), ERROR);
    }

    /**
     * Checks that adding two angles stores the sum in the result and leaves the operands unchanged.
     */
    @Test
    void add_whenTwoAnglesAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Angle(value1, AngleUnit.DEGREES);
        final var a2 = new Angle(value2, AngleUnit.DEGREES);

        final var result = new Angle(0.0, AngleUnit.RADIANS);
        Angle.add(a1, a2, result);

        // check
        assertEquals(AngleUnit.DEGREES, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.DEGREES, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.RADIANS, result.getUnit());
        assertEquals((value1 + value2) * Math.PI / HALF_TURN_DEGREES, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that the static addition of two angles returns a new angle with the sum in the result unit.
     */
    @Test
    void addAndReturnNew_whenTwoAnglesAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Angle(value1, AngleUnit.DEGREES);
        final var a2 = new Angle(value2, AngleUnit.DEGREES);

        final var result = Angle.addAndReturnNew(a1, a2, AngleUnit.RADIANS);

        // check
        assertEquals(AngleUnit.DEGREES, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.DEGREES, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.RADIANS, result.getUnit());
        assertEquals((value1 + value2) * Math.PI / HALF_TURN_DEGREES, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a primitive value returns a new angle and leaves the instance unchanged.
     */
    @Test
    void addAndReturnNew_whenDoubleValueAndUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Angle(value1, AngleUnit.DEGREES);

        final var result = a1.addAndReturnNew(value2, AngleUnit.DEGREES, AngleUnit.RADIANS);

        // check
        assertEquals(AngleUnit.DEGREES, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.RADIANS, result.getUnit());
        assertEquals((value1 + value2) * Math.PI / HALF_TURN_DEGREES, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a BigDecimal value returns a new angle and leaves the instance unchanged.
     */
    @Test
    void addAndReturnNew_whenBigDecimalValueAndUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Angle(value1, AngleUnit.DEGREES);

        final var result = a1.addAndReturnNew(new BigDecimal(value2), AngleUnit.DEGREES, AngleUnit.RADIANS);

        // check
        assertEquals(AngleUnit.DEGREES, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.RADIANS, result.getUnit());
        assertEquals((value1 + value2) * Math.PI / HALF_TURN_DEGREES, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding an angle returns a new angle and leaves the operands unchanged.
     */
    @Test
    void addAndReturnNew_whenAngleAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Angle(value1, AngleUnit.DEGREES);
        final var a2 = new Angle(value2, AngleUnit.DEGREES);

        final var result = a1.addAndReturnNew(a2, AngleUnit.RADIANS);

        // check
        assertEquals(AngleUnit.DEGREES, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.DEGREES, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.RADIANS, result.getUnit());
        assertEquals((value1 + value2) * Math.PI / HALF_TURN_DEGREES, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a primitive value updates the instance.
     */
    @Test
    void add_whenDoubleValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Angle(value1, AngleUnit.DEGREES);

        a1.add(value2, AngleUnit.DEGREES);

        // check
        assertEquals(AngleUnit.DEGREES, a1.getUnit());
        assertEquals(value1 + value2, a1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a BigDecimal value updates the instance.
     */
    @Test
    void add_whenBigDecimalValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Angle(value1, AngleUnit.DEGREES);

        a1.add(new BigDecimal(value2), AngleUnit.DEGREES);

        // check
        assertEquals(AngleUnit.DEGREES, a1.getUnit());
        assertEquals(value1 + value2, a1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding an angle updates the instance and leaves the operand unchanged.
     */
    @Test
    void add_whenAngle_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Angle(value1, AngleUnit.DEGREES);
        final var a2 = new Angle(value2, AngleUnit.DEGREES);

        a1.add(a2);

        // check
        assertEquals(AngleUnit.DEGREES, a1.getUnit());
        assertEquals(value1 + value2, a1.getValue().doubleValue(), ERROR);

        assertEquals(AngleUnit.DEGREES, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that adding an angle stores the sum in the result and leaves the operands unchanged.
     */
    @Test
    void add_whenAngleAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Angle(value1, AngleUnit.DEGREES);
        final var a2 = new Angle(value2, AngleUnit.DEGREES);

        final var result = new Angle(0.0, AngleUnit.RADIANS);
        a1.add(a2, result);

        // check
        assertEquals(AngleUnit.DEGREES, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.DEGREES, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.RADIANS, result.getUnit());
        assertEquals((value1 + value2) * Math.PI / HALF_TURN_DEGREES, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting two primitive values returns the difference in the result unit.
     */
    @Test
    void subtract_whenTwoDoublesAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Angle.subtract(value1, AngleUnit.DEGREES, value2, AngleUnit.DEGREES, AngleUnit.RADIANS);

        // check
        assertEquals((value1 - value2) * Math.PI / HALF_TURN_DEGREES, result, ERROR);
    }

    /**
     * Checks that subtracting two BigDecimal values returns the difference in the result unit.
     */
    @Test
    void subtract_whenTwoBigDecimalsAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Angle.subtract(new BigDecimal(value1), AngleUnit.DEGREES, new BigDecimal(value2),
                AngleUnit.DEGREES, AngleUnit.RADIANS);

        // check
        assertEquals((value1 - value2) * Math.PI / HALF_TURN_DEGREES, result.doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting two angles stores the difference in the result and leaves the operands unchanged.
     */
    @Test
    void subtract_whenTwoAnglesAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Angle(value1, AngleUnit.DEGREES);
        final var a2 = new Angle(value2, AngleUnit.DEGREES);

        final var result = new Angle(0.0, AngleUnit.RADIANS);
        Angle.subtract(a1, a2, result);

        // check
        assertEquals(AngleUnit.DEGREES, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.DEGREES, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.RADIANS, result.getUnit());
        assertEquals((value1 - value2) * Math.PI / HALF_TURN_DEGREES, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that the static subtraction of two angles returns a new angle with the difference in the result unit.
     */
    @Test
    void subtractAndReturnNew_whenTwoAnglesAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Angle(value1, AngleUnit.DEGREES);
        final var a2 = new Angle(value2, AngleUnit.DEGREES);

        final var result = Angle.subtractAndReturnNew(a1, a2, AngleUnit.RADIANS);

        // check
        assertEquals(AngleUnit.DEGREES, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.DEGREES, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.RADIANS, result.getUnit());
        assertEquals((value1 - value2) * Math.PI / HALF_TURN_DEGREES, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a primitive value returns a new angle and leaves the instance unchanged.
     */
    @Test
    void subtractAndReturnNew_whenDoubleValueAndUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Angle(value1, AngleUnit.DEGREES);

        final var result = a1.subtractAndReturnNew(value2, AngleUnit.DEGREES, AngleUnit.RADIANS);

        // check
        assertEquals(AngleUnit.DEGREES, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.RADIANS, result.getUnit());
        assertEquals((value1 - value2) * Math.PI / HALF_TURN_DEGREES, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a BigDecimal value returns a new angle and leaves the instance unchanged.
     */
    @Test
    void subtractAndReturnNew_whenBigDecimalValueAndUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Angle(value1, AngleUnit.DEGREES);

        final var result = a1.subtractAndReturnNew(new BigDecimal(value2), AngleUnit.DEGREES, AngleUnit.RADIANS);

        // check
        assertEquals(AngleUnit.DEGREES, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.RADIANS, result.getUnit());
        assertEquals((value1 - value2) * Math.PI / HALF_TURN_DEGREES, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting an angle returns a new angle and leaves the operands unchanged.
     */
    @Test
    void subtractAndReturnNew_whenAngleAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Angle(value1, AngleUnit.DEGREES);
        final var a2 = new Angle(value2, AngleUnit.DEGREES);

        final var result = a1.subtractAndReturnNew(a2, AngleUnit.RADIANS);

        // check
        assertEquals(AngleUnit.DEGREES, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.DEGREES, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.RADIANS, result.getUnit());
        assertEquals((value1 - value2) * Math.PI / HALF_TURN_DEGREES, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a primitive value updates the instance.
     */
    @Test
    void subtract_whenDoubleValueAndUnit_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Angle(value1, AngleUnit.DEGREES);

        a1.subtract(value2, AngleUnit.DEGREES);

        // check
        assertEquals(AngleUnit.DEGREES, a1.getUnit());
        assertEquals(value1 - value2, a1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a BigDecimal value updates the instance.
     */
    @Test
    void subtract_whenBigDecimalValueAndUnit_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Angle(value1, AngleUnit.DEGREES);

        a1.subtract(new BigDecimal(value2), AngleUnit.DEGREES);

        // check
        assertEquals(AngleUnit.DEGREES, a1.getUnit());
        assertEquals(value1 - value2, a1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting an angle updates the instance and leaves the operand unchanged.
     */
    @Test
    void subtract_whenAngle_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Angle(value1, AngleUnit.DEGREES);
        final var a2 = new Angle(value2, AngleUnit.DEGREES);

        a1.subtract(a2);

        // check
        assertEquals(AngleUnit.DEGREES, a1.getUnit());
        assertEquals(value1 - value2, a1.getValue().doubleValue(), ERROR);

        assertEquals(AngleUnit.DEGREES, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that subtracting an angle stores the difference in the result and leaves the operands unchanged.
     */
    @Test
    void subtract_whenAngleAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var a1 = new Angle(value1, AngleUnit.DEGREES);
        final var a2 = new Angle(value2, AngleUnit.DEGREES);

        final var result = new Angle(0.0, AngleUnit.RADIANS);
        a1.subtract(a2, result);

        // check
        assertEquals(AngleUnit.DEGREES, a1.getUnit());
        assertEquals(value1, a1.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.DEGREES, a2.getUnit());
        assertEquals(value2, a2.getValue().doubleValue(), 0.0);

        assertEquals(AngleUnit.RADIANS, result.getUnit());
        assertEquals((value1 - value2) * Math.PI / HALF_TURN_DEGREES, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that an angle is equal to its deserialized copy.
     */
    @Test
    void serializeDeserialize_whenSerialized_returnsEqualInstance() throws IOException, ClassNotFoundException {
        final var value = new Random().nextDouble();
        final var a1 = new Angle(value, AngleUnit.DEGREES);

        final var bytes = SerializationHelper.serialize(a1);
        final var a2 = SerializationHelper.deserialize(bytes);

        assertEquals(a1, a2);
        assertNotSame(a1, a2);
    }
}
