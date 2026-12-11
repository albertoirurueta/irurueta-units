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
 * Unit tests for {@link Time}.
 */
class TimeTest {

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Number of milliseconds in one second.
     */
    private static final double MILLISECONDS_PER_SECOND = 1000.0;

    /**
     * Time value used to build instances in constructor tests.
     */
    private static final int TIME_VALUE = 332;

    /**
     * Value used when replacing the value of an existing time.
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
        final var t = new Time();

        assertNull(t.getValue());
        assertNull(t.getUnit());
    }

    /**
     * Checks that the constructor stores the provided value and unit.
     */
    @Test
    void constructor_whenValueAndUnit_storesValueAndUnit() {
        final var t = new Time(TIME_VALUE, TimeUnit.SECOND);

        assertEquals(TIME_VALUE, t.getValue());
        assertEquals(TimeUnit.SECOND, t.getUnit());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void constructor_whenNullValue_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Time(null, TimeUnit.SECOND));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void constructor_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Time(TIME_VALUE, null));
    }

    /**
     * Checks that a time equals itself and times with the same value and unit.
     */
    @Test
    void equals_whenSameInstanceOrSameValueAndUnit_returnsTrue() {
        final var value = new Random().nextDouble();
        final var t1 = new Time(value, TimeUnit.SECOND);
        final var t2 = new Time(value, TimeUnit.SECOND);

        //noinspection EqualsWithItself
        assertEquals(t1, t1);
        assertEquals(t1, t2);
    }

    /**
     * Checks that times with a different value or unit are not equal.
     */
    @Test
    void equals_whenDifferentValueOrUnit_returnsFalse() {
        final var value = new Random().nextDouble();
        final var t1 = new Time(value, TimeUnit.SECOND);
        final var t3 = new Time(value + 1.0, TimeUnit.SECOND);
        final var t4 = new Time(value, TimeUnit.MILLISECOND);

        assertNotEquals(t1, t3);
        assertNotEquals(t1, t4);
    }

    /**
     * Checks that a time is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var value = new Random().nextDouble();
        final var t1 = new Time(value, TimeUnit.SECOND);

        assertNotEquals(null, t1);
        assertNotEquals(t1, new Object());
    }

    /**
     * Checks that equal times have the same hash code.
     */
    @Test
    void hashCode_whenEqualTimes_returnsSameHashCode() {
        final var value = new Random().nextDouble();
        final var t1 = new Time(value, TimeUnit.SECOND);
        final var t2 = new Time(value, TimeUnit.SECOND);

        assertEquals(t1.hashCode(), t1.hashCode());
        assertEquals(t1.hashCode(), t2.hashCode());
    }

    /**
     * Checks that times with a different value or unit have different hash codes.
     */
    @Test
    void hashCode_whenDifferentValueOrUnit_returnsDifferentHashCode() {
        final var value = new Random().nextDouble();
        final var t1 = new Time(value, TimeUnit.SECOND);
        final var t3 = new Time(value + 1.0, TimeUnit.SECOND);
        final var t4 = new Time(value, TimeUnit.MILLISECOND);

        assertNotEquals(t1.hashCode(), t3.hashCode());
        assertNotEquals(t1.hashCode(), t4.hashCode());
    }

    /**
     * Checks that equality with tolerance holds for equivalent times within the tolerance.
     */
    @Test
    void equals_whenWithinTolerance_returnsTrue() {
        final var value = new Random().nextDouble();
        final var t1 = new Time(value, TimeUnit.SECOND);
        final var t2 = new Time(value, TimeUnit.SECOND);
        final var t3 = new Time(value + TOLERANCE_FRACTION * ERROR, TimeUnit.SECOND);
        final var t5 = new Time(value * MILLISECONDS_PER_SECOND, TimeUnit.MILLISECOND);

        assertTrue(t1.equals(t1, 0.0));
        assertTrue(t1.equals(t2, 0.0));
        assertTrue(t1.equals(t3, ERROR));
        assertTrue(t1.equals(t5, ERROR));
    }

    /**
     * Checks that equality with tolerance fails when values differ more than the tolerance or units differ.
     */
    @Test
    void equals_whenOutsideTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var t1 = new Time(value, TimeUnit.SECOND);
        final var t3 = new Time(value + TOLERANCE_FRACTION * ERROR, TimeUnit.SECOND);
        final var t4 = new Time(value, TimeUnit.MILLISECOND);

        assertFalse(t1.equals(t3, 0.0));
        assertFalse(t1.equals(t4, ERROR));
    }

    /**
     * Checks that equality with tolerance returns false for a null time.
     */
    @Test
    void equals_whenNullAndTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var t1 = new Time(value, TimeUnit.SECOND);

        assertFalse(t1.equals(null, ERROR));
    }

    /**
     * Checks that the initial value is returned.
     */
    @Test
    void getValue_whenCreated_returnsInitialValue() {
        final var t = new Time(1, TimeUnit.SECOND);

        assertEquals(1, t.getValue());
    }

    /**
     * Checks that a new value can be set.
     */
    @Test
    void setValue_whenValidValue_updatesValue() {
        final var t = new Time(1, TimeUnit.SECOND);

        t.setValue(NEW_VALUE);

        assertEquals(NEW_VALUE, t.getValue());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void setValue_whenNullValue_throwsIllegalArgumentException() {
        final var t = new Time(1, TimeUnit.SECOND);

        assertThrows(IllegalArgumentException.class, () -> t.setValue(null));
    }

    /**
     * Checks that the initial unit is returned.
     */
    @Test
    void getUnit_whenCreated_returnsInitialUnit() {
        final var t = new Time(1, TimeUnit.SECOND);

        assertEquals(TimeUnit.SECOND, t.getUnit());
    }

    /**
     * Checks that a new unit can be set.
     */
    @Test
    void setUnit_whenValidUnit_updatesUnit() {
        final var t = new Time(1, TimeUnit.SECOND);

        t.setUnit(TimeUnit.DAY);

        assertEquals(TimeUnit.DAY, t.getUnit());
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void setUnit_whenNullUnit_throwsIllegalArgumentException() {
        final var t = new Time(1, TimeUnit.SECOND);

        assertThrows(IllegalArgumentException.class, () -> t.setUnit(null));
    }

    /**
     * Checks that adding two primitive values returns the sum in the result unit.
     */
    @Test
    void add_whenTwoDoublesAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Time.add(value1, TimeUnit.SECOND, value2, TimeUnit.SECOND, TimeUnit.MILLISECOND);

        // check
        assertEquals((value1 + value2) * MILLISECONDS_PER_SECOND, result, ERROR);
    }

    /**
     * Checks that adding two BigDecimal values returns the sum in the result unit.
     */
    @Test
    void add_whenTwoBigDecimalsAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Time.add(new BigDecimal(value1), TimeUnit.SECOND, new BigDecimal(value2), TimeUnit.SECOND,
                TimeUnit.MILLISECOND);

        // check
        assertEquals((value1 + value2) * MILLISECONDS_PER_SECOND, result.doubleValue(), ERROR);
    }

    /**
     * Checks that adding two times stores the sum in the result and leaves the operands unchanged.
     */
    @Test
    void add_whenTwoTimesAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Time(value1, TimeUnit.SECOND);
        final var t2 = new Time(value2, TimeUnit.SECOND);

        final var result = new Time(0.0, TimeUnit.MILLISECOND);
        Time.add(t1, t2, result);

        // check
        assertEquals(TimeUnit.SECOND, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.SECOND, t2.getUnit());
        assertEquals(value2, t2.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.MILLISECOND, result.getUnit());
        assertEquals((value1 + value2) * MILLISECONDS_PER_SECOND, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a primitive value updates the instance in place.
     */
    @Test
    void add_whenDoubleValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Time(value1, TimeUnit.SECOND);

        t1.add(value2, TimeUnit.SECOND);

        // check
        assertEquals(TimeUnit.SECOND, t1.getUnit());
        assertEquals(value1 + value2, t1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a BigDecimal value updates the instance in place.
     */
    @Test
    void add_whenBigDecimalValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Time(value1, TimeUnit.SECOND);

        t1.add(new BigDecimal(value2), TimeUnit.SECOND);

        // check
        assertEquals(TimeUnit.SECOND, t1.getUnit());
        assertEquals(value1 + value2, t1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a time updates the instance in place and leaves the operand unchanged.
     */
    @Test
    void add_whenTime_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Time(value1, TimeUnit.SECOND);
        final var t2 = new Time(value2, TimeUnit.SECOND);

        t1.add(t2);

        // check
        assertEquals(TimeUnit.SECOND, t1.getUnit());
        assertEquals(value1 + value2, t1.getValue().doubleValue(), ERROR);

        assertEquals(TimeUnit.SECOND, t2.getUnit());
        assertEquals(value2, t2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that adding a time stores the sum in the result and leaves the operands unchanged.
     */
    @Test
    void add_whenTimeAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Time(value1, TimeUnit.SECOND);
        final var t2 = new Time(value2, TimeUnit.SECOND);

        final var result = new Time(0.0, TimeUnit.MILLISECOND);
        t1.add(t2, result);

        // check
        assertEquals(TimeUnit.SECOND, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.SECOND, t2.getUnit());
        assertEquals(value2, t2.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.MILLISECOND, result.getUnit());
        assertEquals((value1 + value2) * MILLISECONDS_PER_SECOND, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding two times returns a new time with the sum in the result unit.
     */
    @Test
    void addAndReturnNew_whenTwoTimesAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Time(value1, TimeUnit.SECOND);
        final var t2 = new Time(value2, TimeUnit.SECOND);

        final var result = Time.addAndReturnNew(t1, t2, TimeUnit.MILLISECOND);

        // check
        assertEquals(TimeUnit.SECOND, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.SECOND, t2.getUnit());
        assertEquals(value2, t2.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.MILLISECOND, result.getUnit());
        assertEquals((value1 + value2) * MILLISECONDS_PER_SECOND, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a primitive value returns a new time and leaves the instance unchanged.
     */
    @Test
    void addAndReturnNew_whenDoubleValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Time(value1, TimeUnit.SECOND);

        final var result = t1.addAndReturnNew(value2, TimeUnit.SECOND, TimeUnit.MILLISECOND);

        // check
        assertEquals(TimeUnit.SECOND, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.MILLISECOND, result.getUnit());
        assertEquals((value1 + value2) * MILLISECONDS_PER_SECOND, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a BigDecimal value returns a new time and leaves the instance unchanged.
     */
    @Test
    void addAndReturnNew_whenBigDecimalValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Time(value1, TimeUnit.SECOND);

        final var result = t1.addAndReturnNew(new BigDecimal(value2), TimeUnit.SECOND, TimeUnit.MILLISECOND);

        // check
        assertEquals(TimeUnit.SECOND, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.MILLISECOND, result.getUnit());
        assertEquals((value1 + value2) * MILLISECONDS_PER_SECOND, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a time returns a new time and leaves the operands unchanged.
     */
    @Test
    void addAndReturnNew_whenTimeAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Time(value1, TimeUnit.SECOND);
        final var t2 = new Time(value2, TimeUnit.SECOND);

        final var result = t1.addAndReturnNew(t2, TimeUnit.MILLISECOND);

        // check
        assertEquals(TimeUnit.SECOND, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.SECOND, t2.getUnit());
        assertEquals(value2, t2.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.MILLISECOND, result.getUnit());
        assertEquals((value1 + value2) * MILLISECONDS_PER_SECOND, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting two primitive values returns the difference in the result unit.
     */
    @Test
    void subtract_whenTwoDoublesAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Time.subtract(value1, TimeUnit.SECOND, value2, TimeUnit.SECOND, TimeUnit.MILLISECOND);

        // check
        assertEquals((value1 - value2) * MILLISECONDS_PER_SECOND, result, ERROR);
    }

    /**
     * Checks that subtracting two BigDecimal values returns the difference in the result unit.
     */
    @Test
    void subtract_whenTwoBigDecimalsAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Time.subtract(new BigDecimal(value1), TimeUnit.SECOND, new BigDecimal(value2),
                TimeUnit.SECOND, TimeUnit.MILLISECOND);

        // check
        assertEquals((value1 - value2) * MILLISECONDS_PER_SECOND, result.doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting two times stores the difference in the result and leaves the operands unchanged.
     */
    @Test
    void subtract_whenTwoTimesAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Time(value1, TimeUnit.SECOND);
        final var t2 = new Time(value2, TimeUnit.SECOND);

        final var result = new Time(0.0, TimeUnit.MILLISECOND);
        Time.subtract(t1, t2, result);

        // check
        assertEquals(TimeUnit.SECOND, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.SECOND, t2.getUnit());
        assertEquals(value2, t2.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.MILLISECOND, result.getUnit());
        assertEquals((value1 - value2) * MILLISECONDS_PER_SECOND, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a primitive value updates the instance in place.
     */
    @Test
    void subtract_whenDoubleValueAndUnit_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Time(value1, TimeUnit.SECOND);

        t1.subtract(value2, TimeUnit.SECOND);

        // check
        assertEquals(TimeUnit.SECOND, t1.getUnit());
        assertEquals(value1 - value2, t1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a BigDecimal value updates the instance in place.
     */
    @Test
    void subtract_whenBigDecimalValueAndUnit_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Time(value1, TimeUnit.SECOND);

        t1.subtract(new BigDecimal(value2), TimeUnit.SECOND);

        // check
        assertEquals(TimeUnit.SECOND, t1.getUnit());
        assertEquals(value1 - value2, t1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a time updates the instance in place and leaves the operand unchanged.
     */
    @Test
    void subtract_whenTime_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Time(value1, TimeUnit.SECOND);
        final var t2 = new Time(value2, TimeUnit.SECOND);

        t1.subtract(t2);

        // check
        assertEquals(TimeUnit.SECOND, t1.getUnit());
        assertEquals(value1 - value2, t1.getValue().doubleValue(), ERROR);

        assertEquals(TimeUnit.SECOND, t2.getUnit());
        assertEquals(t2.getValue().doubleValue(), value2, 0.0);
    }

    /**
     * Checks that subtracting a time stores the difference in the result and leaves the operands unchanged.
     */
    @Test
    void subtract_whenTimeAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Time(value1, TimeUnit.SECOND);
        final var t2 = new Time(value2, TimeUnit.SECOND);

        final var result = new Time(0.0, TimeUnit.MILLISECOND);
        t1.subtract(t2, result);

        // check
        assertEquals(TimeUnit.SECOND, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.SECOND, t2.getUnit());
        assertEquals(value2, t2.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.MILLISECOND, result.getUnit());
        assertEquals((value1 - value2) * MILLISECONDS_PER_SECOND, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting two times returns a new time with the difference in the result unit.
     */
    @Test
    void subtractAndReturnNew_whenTwoTimesAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Time(value1, TimeUnit.SECOND);
        final var t2 = new Time(value2, TimeUnit.SECOND);

        final var result = Time.subtractAndReturnNew(t1, t2, TimeUnit.MILLISECOND);

        // check
        assertEquals(TimeUnit.SECOND, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.SECOND, t2.getUnit());
        assertEquals(value2, t2.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.MILLISECOND, result.getUnit());
        assertEquals((value1 - value2) * MILLISECONDS_PER_SECOND, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a primitive value returns a new time and leaves the instance unchanged.
     */
    @Test
    void subtractAndReturnNew_whenDoubleValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Time(value1, TimeUnit.SECOND);

        final var result = t1.subtractAndReturnNew(value2, TimeUnit.SECOND, TimeUnit.MILLISECOND);

        // check
        assertEquals(TimeUnit.SECOND, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.MILLISECOND, result.getUnit());
        assertEquals((value1 - value2) * MILLISECONDS_PER_SECOND, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a BigDecimal value returns a new time and leaves the instance unchanged.
     */
    @Test
    void subtractAndReturnNew_whenBigDecimalValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Time(value1, TimeUnit.SECOND);

        final var result = t1.subtractAndReturnNew(new BigDecimal(value2), TimeUnit.SECOND, TimeUnit.MILLISECOND);

        // check
        assertEquals(TimeUnit.SECOND, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.MILLISECOND, result.getUnit());
        assertEquals((value1 - value2) * MILLISECONDS_PER_SECOND, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a time returns a new time and leaves the operands unchanged.
     */
    @Test
    void subtractAndReturnNew_whenTimeAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Time(value1, TimeUnit.SECOND);
        final var t2 = new Time(value2, TimeUnit.SECOND);

        final var result = t1.subtractAndReturnNew(t2, TimeUnit.MILLISECOND);

        // check
        assertEquals(TimeUnit.SECOND, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.SECOND, t2.getUnit());
        assertEquals(value2, t2.getValue().doubleValue(), 0.0);

        assertEquals(TimeUnit.MILLISECOND, result.getUnit());
        assertEquals((value1 - value2) * MILLISECONDS_PER_SECOND, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a time is equal to its deserialized copy.
     */
    @Test
    void serializeDeserialize_whenSerialized_returnsEqualInstance() throws IOException, ClassNotFoundException {
        final var value = new Random().nextDouble();
        final var t1 = new Time(value, TimeUnit.SECOND);

        final var bytes = SerializationHelper.serialize(t1);
        final var t2 = SerializationHelper.deserialize(bytes);

        assertEquals(t1, t2);
        assertNotSame(t1, t2);
    }
}
