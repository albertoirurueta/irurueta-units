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
 * Unit tests for {@link Distance}.
 */
class DistanceTest {

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Number of centimeters in one meter.
     */
    private static final double CENTIMETERS_PER_METER = 100.0;

    /**
     * Distance value used to build instances in constructor and setter tests.
     */
    private static final int DISTANCE_VALUE = 323;

    /**
     * Value used when replacing the value of an existing distance.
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
        final var d = new Distance();

        assertNull(d.getValue());
        assertNull(d.getUnit());
    }

    /**
     * Checks that the constructor stores the provided value and unit.
     */
    @Test
    void constructor_whenValueAndUnit_storesValueAndUnit() {
        final var d = new Distance(DISTANCE_VALUE, DistanceUnit.METER);

        assertEquals(DISTANCE_VALUE, d.getValue());
        assertEquals(DistanceUnit.METER, d.getUnit());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void constructor_whenNullValue_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Distance(null, DistanceUnit.METER));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void constructor_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Distance(DISTANCE_VALUE, null));
    }

    /**
     * Checks that distances with the same value and unit are equal.
     */
    @Test
    void equals_whenSameValueAndUnit_returnsTrue() {
        final var value = new Random().nextDouble();
        final var d1 = new Distance(value, DistanceUnit.METER);
        final var d2 = new Distance(value, DistanceUnit.METER);

        assertEquals(d1, d2);
    }

    /**
     * Checks that distances with a different value or unit are not equal.
     */
    @Test
    void equals_whenDifferentValueOrUnit_returnsFalse() {
        final var value = new Random().nextDouble();
        final var d1 = new Distance(value, DistanceUnit.METER);
        final var d3 = new Distance(value + 1.0, DistanceUnit.METER);
        final var d4 = new Distance(value, DistanceUnit.CENTIMETER);

        assertNotEquals(d1, d3);
        assertNotEquals(d1, d4);
    }

    /**
     * Checks that a distance is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var value = new Random().nextDouble();
        final var d1 = new Distance(value, DistanceUnit.METER);

        assertNotEquals(null, d1);
        assertNotEquals(d1, new Object());
    }

    /**
     * Checks that equal distances have the same hash code.
     */
    @Test
    void hashCode_whenEqualDistances_returnsSameHashCode() {
        final var value = new Random().nextDouble();
        final var d1 = new Distance(value, DistanceUnit.METER);
        final var d2 = new Distance(value, DistanceUnit.METER);

        assertEquals(d1.hashCode(), d1.hashCode());
        assertEquals(d1.hashCode(), d2.hashCode());
    }

    /**
     * Checks that distances with a different value or unit have different hash codes.
     */
    @Test
    void hashCode_whenDifferentValueOrUnit_returnsDifferentHashCode() {
        final var value = new Random().nextDouble();
        final var d1 = new Distance(value, DistanceUnit.METER);
        final var d3 = new Distance(value + 1.0, DistanceUnit.METER);
        final var d4 = new Distance(value, DistanceUnit.CENTIMETER);

        assertNotEquals(d1.hashCode(), d3.hashCode());
        assertNotEquals(d1.hashCode(), d4.hashCode());
    }

    /**
     * Checks that equality with tolerance holds for equivalent distances within the tolerance.
     */
    @Test
    void equals_whenWithinTolerance_returnsTrue() {
        final var value = new Random().nextDouble();
        final var d1 = new Distance(value, DistanceUnit.METER);
        final var d2 = new Distance(value, DistanceUnit.METER);
        final var d3 = new Distance(value + TOLERANCE_FRACTION * ERROR, DistanceUnit.METER);
        final var d5 = new Distance(value * CENTIMETERS_PER_METER, DistanceUnit.CENTIMETER);

        assertTrue(d1.equals(d1, 0.0));
        assertTrue(d1.equals(d2, 0.0));
        assertTrue(d1.equals(d3, ERROR));
        assertTrue(d1.equals(d5, ERROR));
    }

    /**
     * Checks that equality with tolerance fails when values differ more than the tolerance or units differ.
     */
    @Test
    void equals_whenOutsideTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var d1 = new Distance(value, DistanceUnit.METER);
        final var d3 = new Distance(value + TOLERANCE_FRACTION * ERROR, DistanceUnit.METER);
        final var d4 = new Distance(value, DistanceUnit.CENTIMETER);

        assertFalse(d1.equals(d3, 0.0));
        assertFalse(d1.equals(d4, ERROR));
    }

    /**
     * Checks that equality with tolerance returns false for a null distance.
     */
    @Test
    void equals_whenNullAndTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var d1 = new Distance(value, DistanceUnit.METER);

        assertFalse(d1.equals(null, ERROR));
    }

    /**
     * Checks that the initial value is returned.
     */
    @Test
    void getValue_whenCreated_returnsInitialValue() {
        final var d = new Distance(1, DistanceUnit.METER);

        assertEquals(1, d.getValue());
    }

    /**
     * Checks that a new value can be set.
     */
    @Test
    void setValue_whenValidValue_updatesValue() {
        final var d = new Distance(1, DistanceUnit.METER);

        d.setValue(NEW_VALUE);

        assertEquals(NEW_VALUE, d.getValue());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void setValue_whenNullValue_throwsIllegalArgumentException() {
        final var d = new Distance(1, DistanceUnit.METER);

        assertThrows(IllegalArgumentException.class, () -> d.setValue(null));
    }

    /**
     * Checks that the initial unit is returned.
     */
    @Test
    void getUnit_whenCreated_returnsInitialUnit() {
        final var d = new Distance(1, DistanceUnit.METER);

        assertEquals(DistanceUnit.METER, d.getUnit());
    }

    /**
     * Checks that a new unit can be set.
     */
    @Test
    void setUnit_whenValidUnit_updatesUnit() {
        final var d = new Distance(1, DistanceUnit.METER);

        d.setUnit(DistanceUnit.INCH);

        assertEquals(DistanceUnit.INCH, d.getUnit());
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void setUnit_whenNullUnit_throwsIllegalArgumentException() {
        final var d = new Distance(1, DistanceUnit.METER);

        assertThrows(IllegalArgumentException.class, () -> d.setUnit(null));
    }

    /**
     * Checks that adding two primitive values returns the sum in the result unit.
     */
    @Test
    void add_whenTwoDoublesAndResultUnit_returnsSum() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Distance.add(value1, DistanceUnit.METER, value2, DistanceUnit.METER,
                DistanceUnit.CENTIMETER);

        // check
        assertEquals((value1 + value2) * CENTIMETERS_PER_METER, result, ERROR);
    }

    /**
     * Checks that adding two BigDecimal values returns the sum in the result unit.
     */
    @Test
    void add_whenTwoBigDecimalsAndResultUnit_returnsSum() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Distance.add(new BigDecimal(value1), DistanceUnit.METER, new BigDecimal(value2),
                DistanceUnit.METER, DistanceUnit.CENTIMETER);

        // check
        assertEquals((value1 + value2) * CENTIMETERS_PER_METER, result.doubleValue(), ERROR);
    }

    /**
     * Checks that adding two distances stores the sum in the result and leaves the operands unchanged.
     */
    @Test
    void add_whenTwoDistancesAndResult_storesSumInResult() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var d1 = new Distance(value1, DistanceUnit.METER);
        final var d2 = new Distance(value2, DistanceUnit.METER);

        final var result = new Distance(0.0, DistanceUnit.CENTIMETER);
        Distance.add(d1, d2, result);

        // check
        assertEquals(DistanceUnit.METER, d1.getUnit());
        assertEquals(value1, d1.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.METER, d2.getUnit());
        assertEquals(value2, d2.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.CENTIMETER, result.getUnit());
        assertEquals((value1 + value2) * CENTIMETERS_PER_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a primitive value updates the instance.
     */
    @Test
    void add_whenDoubleValueAndUnit_addsToInstance() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var d1 = new Distance(value1, DistanceUnit.METER);

        d1.add(value2, DistanceUnit.METER);

        // check
        assertEquals(DistanceUnit.METER, d1.getUnit());
        assertEquals(value1 + value2, d1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a BigDecimal value updates the instance.
     */
    @Test
    void add_whenBigDecimalValueAndUnit_addsToInstance() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var d1 = new Distance(value1, DistanceUnit.METER);

        d1.add(new BigDecimal(value2), DistanceUnit.METER);

        // check
        assertEquals(DistanceUnit.METER, d1.getUnit());
        assertEquals(value1 + value2, d1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a distance updates the instance and leaves the operand unchanged.
     */
    @Test
    void add_whenDistance_addsToInstance() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var d1 = new Distance(value1, DistanceUnit.METER);
        final var d2 = new Distance(value2, DistanceUnit.METER);

        d1.add(d2);

        // check
        assertEquals(DistanceUnit.METER, d1.getUnit());
        assertEquals(value1 + value2, d1.getValue().doubleValue(), ERROR);

        assertEquals(DistanceUnit.METER, d2.getUnit());
        assertEquals(value2, d2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that adding a distance stores the sum in the result and leaves both operands unchanged.
     */
    @Test
    void add_whenDistanceAndResult_storesSumInResult() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var d1 = new Distance(value1, DistanceUnit.METER);
        final var d2 = new Distance(value2, DistanceUnit.METER);

        final var result = new Distance(0.0, DistanceUnit.CENTIMETER);
        d1.add(d2, result);

        // check
        assertEquals(DistanceUnit.METER, d1.getUnit());
        assertEquals(value1, d1.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.METER, d2.getUnit());
        assertEquals(value2, d2.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.CENTIMETER, result.getUnit());
        assertEquals((value1 + value2) * CENTIMETERS_PER_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a new distance with the sum of two distances is returned in the result unit.
     */
    @Test
    void addAndReturnNew_whenTwoDistancesAndResultUnit_returnsNewSum() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var d1 = new Distance(value1, DistanceUnit.METER);
        final var d2 = new Distance(value2, DistanceUnit.METER);

        final var result = Distance.addAndReturnNew(d1, d2, DistanceUnit.CENTIMETER);

        // check
        assertEquals(DistanceUnit.METER, d1.getUnit());
        assertEquals(value1, d1.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.METER, d2.getUnit());
        assertEquals(value2, d2.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.CENTIMETER, result.getUnit());
        assertEquals((value1 + value2) * CENTIMETERS_PER_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a primitive value returns a new distance in the result unit.
     */
    @Test
    void addAndReturnNew_whenDoubleValueAndUnits_returnsNewSum() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var d1 = new Distance(value1, DistanceUnit.METER);

        final var result = d1.addAndReturnNew(value2, DistanceUnit.METER, DistanceUnit.CENTIMETER);

        // check
        assertEquals(DistanceUnit.METER, d1.getUnit());
        assertEquals(value1, d1.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.CENTIMETER, result.getUnit());
        assertEquals(result.getValue().doubleValue(), (value1 + value2) * CENTIMETERS_PER_METER, ERROR);
    }

    /**
     * Checks that adding a BigDecimal value returns a new distance in the result unit.
     */
    @Test
    void addAndReturnNew_whenBigDecimalValueAndUnits_returnsNewSum() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var d1 = new Distance(value1, DistanceUnit.METER);

        final var result = d1.addAndReturnNew(new BigDecimal(value2), DistanceUnit.METER, DistanceUnit.CENTIMETER);

        // check
        assertEquals(DistanceUnit.METER, d1.getUnit());
        assertEquals(value1, d1.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.CENTIMETER, result.getUnit());
        assertEquals((value1 + value2) * CENTIMETERS_PER_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a distance returns a new distance in the result unit.
     */
    @Test
    void addAndReturnNew_whenDistanceAndResultUnit_returnsNewSum() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var d1 = new Distance(value1, DistanceUnit.METER);
        final var d2 = new Distance(value2, DistanceUnit.METER);

        final var result = d1.addAndReturnNew(d2, DistanceUnit.CENTIMETER);

        // check
        assertEquals(DistanceUnit.METER, d1.getUnit());
        assertEquals(value1, d1.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.METER, d2.getUnit());
        assertEquals(value2, d2.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.CENTIMETER, result.getUnit());
        assertEquals((value1 + value2) * CENTIMETERS_PER_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting two primitive values returns the difference in the result unit.
     */
    @Test
    void subtract_whenTwoDoublesAndResultUnit_returnsDifference() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Distance.subtract(value1, DistanceUnit.METER, value2, DistanceUnit.METER,
                DistanceUnit.CENTIMETER);

        // check
        assertEquals((value1 - value2) * CENTIMETERS_PER_METER, result, ERROR);
    }

    /**
     * Checks that subtracting two BigDecimal values returns the difference in the result unit.
     */
    @Test
    void subtract_whenTwoBigDecimalsAndResultUnit_returnsDifference() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Distance.subtract(new BigDecimal(value1), DistanceUnit.METER, new BigDecimal(value2),
                DistanceUnit.METER, DistanceUnit.CENTIMETER);

        // check
        assertEquals((value1 - value2) * CENTIMETERS_PER_METER, result.doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting two distances stores the difference in the result and leaves the operands unchanged.
     */
    @Test
    void subtract_whenTwoDistancesAndResult_storesDifferenceInResult() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var d1 = new Distance(value1, DistanceUnit.METER);
        final var d2 = new Distance(value2, DistanceUnit.METER);

        final var result = new Distance(0.0, DistanceUnit.CENTIMETER);
        Distance.subtract(d1, d2, result);

        // check
        assertEquals(DistanceUnit.METER, d1.getUnit());
        assertEquals(value1, d1.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.METER, d2.getUnit());
        assertEquals(value2, d2.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.CENTIMETER, result.getUnit());
        assertEquals((value1 - value2) * CENTIMETERS_PER_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a primitive value updates the instance.
     */
    @Test
    void subtract_whenDoubleValueAndUnit_subtractsFromInstance() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var d1 = new Distance(value1, DistanceUnit.METER);

        d1.subtract(value2, DistanceUnit.METER);

        // check
        assertEquals(DistanceUnit.METER, d1.getUnit());
        assertEquals(value1 - value2, d1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a BigDecimal value updates the instance.
     */
    @Test
    void subtract_whenBigDecimalValueAndUnit_subtractsFromInstance() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var d1 = new Distance(value1, DistanceUnit.METER);

        d1.subtract(new BigDecimal(value2), DistanceUnit.METER);

        // check
        assertEquals(DistanceUnit.METER, d1.getUnit());
        assertEquals(value1 - value2, d1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a distance updates the instance and leaves the operand unchanged.
     */
    @Test
    void subtract_whenDistance_subtractsFromInstance() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var d1 = new Distance(value1, DistanceUnit.METER);
        final var d2 = new Distance(value2, DistanceUnit.METER);

        d1.subtract(d2);

        // check
        assertEquals(DistanceUnit.METER, d1.getUnit());
        assertEquals(value1 - value2, d1.getValue().doubleValue(), ERROR);

        assertEquals(DistanceUnit.METER, d2.getUnit());
        assertEquals(value2, d2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that subtracting a distance stores the difference in the result and leaves both operands unchanged.
     */
    @Test
    void subtract_whenDistanceAndResult_storesDifferenceInResult() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var d1 = new Distance(value1, DistanceUnit.METER);
        final var d2 = new Distance(value2, DistanceUnit.METER);

        final var result = new Distance(0.0, DistanceUnit.CENTIMETER);
        d1.subtract(d2, result);

        // check
        assertEquals(DistanceUnit.METER, d1.getUnit());
        assertEquals(value1, d1.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.METER, d2.getUnit());
        assertEquals(value2, d2.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.CENTIMETER, result.getUnit());
        assertEquals((value1 - value2) * CENTIMETERS_PER_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a new distance with the difference of two distances is returned in the result unit.
     */
    @Test
    void subtractAndReturnNew_whenTwoDistancesAndResultUnit_returnsNewDifference() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var d1 = new Distance(value1, DistanceUnit.METER);
        final var d2 = new Distance(value2, DistanceUnit.METER);

        final var result = Distance.subtractAndReturnNew(d1, d2, DistanceUnit.CENTIMETER);

        // check
        assertEquals(DistanceUnit.METER, d1.getUnit());
        assertEquals(value1, d1.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.METER, d2.getUnit());
        assertEquals(value2, d2.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.CENTIMETER, result.getUnit());
        assertEquals((value1 - value2) * CENTIMETERS_PER_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a primitive value returns a new distance in the result unit.
     */
    @Test
    void subtractAndReturnNew_whenDoubleValueAndUnits_returnsNewDifference() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var d1 = new Distance(value1, DistanceUnit.METER);

        final var result = d1.subtractAndReturnNew(value2, DistanceUnit.METER, DistanceUnit.CENTIMETER);

        // check
        assertEquals(DistanceUnit.METER, d1.getUnit());
        assertEquals(value1, d1.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.CENTIMETER, result.getUnit());
        assertEquals((value1 - value2) * CENTIMETERS_PER_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a BigDecimal value returns a new distance in the result unit.
     */
    @Test
    void subtractAndReturnNew_whenBigDecimalValueAndUnits_returnsNewDifference() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var d1 = new Distance(value1, DistanceUnit.METER);

        final var result = d1.subtractAndReturnNew(new BigDecimal(value2), DistanceUnit.METER, DistanceUnit.CENTIMETER);

        // check
        assertEquals(DistanceUnit.METER, d1.getUnit());
        assertEquals(value1, d1.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.CENTIMETER, result.getUnit());
        assertEquals((value1 - value2) * CENTIMETERS_PER_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a distance returns a new distance in the result unit.
     */
    @Test
    void subtractAndReturnNew_whenDistanceAndResultUnit_returnsNewDifference() {
                final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var d1 = new Distance(value1, DistanceUnit.METER);
        final var d2 = new Distance(value2, DistanceUnit.METER);

        final var result = d1.subtractAndReturnNew(d2, DistanceUnit.CENTIMETER);

        // check
        assertEquals(DistanceUnit.METER, d1.getUnit());
        assertEquals(value1, d1.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.METER, d2.getUnit());
        assertEquals(value2, d2.getValue().doubleValue(), 0.0);

        assertEquals(DistanceUnit.CENTIMETER, result.getUnit());
        assertEquals((value1 - value2) * CENTIMETERS_PER_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a distance is equal to its deserialized copy.
     */
    @Test
    void serializeDeserialize_whenSerialized_returnsEqualInstance() throws IOException, ClassNotFoundException {
        final var value = new Random().nextDouble();
        final var d1 = new Distance(value, DistanceUnit.METER);

        final var bytes = SerializationHelper.serialize(d1);
        final var d2 = SerializationHelper.deserialize(bytes);

        assertEquals(d1, d2);
        assertNotSame(d1, d2);
    }
}
