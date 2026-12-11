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
 * Unit tests for {@link Speed}.
 */
class SpeedTest {

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Speed value used to build instances in constructor tests.
     */
    private static final int SPEED_VALUE = 323;

    /**
     * Value used when replacing the value of an existing speed.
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
        final var s = new Speed();

        assertNull(s.getValue());
        assertNull(s.getUnit());
    }

    /**
     * Checks that the constructor stores the provided value and unit.
     */
    @Test
    void constructor_whenValueAndUnit_storesValueAndUnit() {
        final var s = new Speed(SPEED_VALUE, SpeedUnit.METERS_PER_SECOND);

        assertEquals(SPEED_VALUE, s.getValue());
        assertEquals(SpeedUnit.METERS_PER_SECOND, s.getUnit());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void constructor_whenNullValue_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Speed(null, SpeedUnit.METERS_PER_SECOND));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void constructor_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Speed(SPEED_VALUE, null));
    }

    /**
     * Checks that speeds with the same value and unit are equal, including to themselves.
     */
    @Test
    void equals_whenSameValueAndUnit_returnsTrue() {
        final var value = new Random().nextDouble();
        final var s1 = new Speed(value, SpeedUnit.METERS_PER_SECOND);
        final var s2 = new Speed(value, SpeedUnit.METERS_PER_SECOND);

        //noinspection EqualsWithItself
        assertEquals(s1, s1);
        assertEquals(s1, s2);
    }

    /**
     * Checks that speeds with a different value or unit are not equal.
     */
    @Test
    void equals_whenDifferentValueOrUnit_returnsFalse() {
        final var value = new Random().nextDouble();
        final var s1 = new Speed(value, SpeedUnit.METERS_PER_SECOND);
        final var s3 = new Speed(value + 1.0, SpeedUnit.METERS_PER_SECOND);
        final var s4 = new Speed(value, SpeedUnit.KILOMETERS_PER_HOUR);

        assertNotEquals(s1, s3);
        assertNotEquals(s1, s4);
    }

    /**
     * Checks that a speed is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var value = new Random().nextDouble();
        final var s1 = new Speed(value, SpeedUnit.METERS_PER_SECOND);

        assertNotEquals(null, s1);
        assertNotEquals(s1, new Object());
    }

    /**
     * Checks that equal speeds have the same hash code.
     */
    @Test
    void hashCode_whenEqualSpeeds_returnsSameHashCode() {
        final var value = new Random().nextDouble();
        final var s1 = new Speed(value, SpeedUnit.METERS_PER_SECOND);
        final var s2 = new Speed(value, SpeedUnit.METERS_PER_SECOND);

        assertEquals(s1.hashCode(), s1.hashCode());
        assertEquals(s1.hashCode(), s2.hashCode());
    }

    /**
     * Checks that speeds with a different value or unit have different hash codes.
     */
    @Test
    void hashCode_whenDifferentValueOrUnit_returnsDifferentHashCode() {
        final var value = new Random().nextDouble();
        final var s1 = new Speed(value, SpeedUnit.METERS_PER_SECOND);
        final var s3 = new Speed(value + 1.0, SpeedUnit.METERS_PER_SECOND);
        final var s4 = new Speed(value, SpeedUnit.KILOMETERS_PER_HOUR);

        assertNotEquals(s1.hashCode(), s3.hashCode());
        assertNotEquals(s1.hashCode(), s4.hashCode());
    }

    /**
     * Checks that equality with tolerance holds for equivalent speeds within the tolerance.
     */
    @Test
    void equals_whenWithinTolerance_returnsTrue() {
        final var value = new Random().nextDouble();
        final var s1 = new Speed(value, SpeedUnit.METERS_PER_SECOND);
        final var s2 = new Speed(value, SpeedUnit.METERS_PER_SECOND);
        final var s3 = new Speed(value + TOLERANCE_FRACTION * ERROR, SpeedUnit.METERS_PER_SECOND);
        final var s5 = new Speed(SpeedConverter.convert(value, SpeedUnit.METERS_PER_SECOND,
                SpeedUnit.KILOMETERS_PER_HOUR), SpeedUnit.KILOMETERS_PER_HOUR);

        assertTrue(s1.equals(s1, 0.0));
        assertTrue(s1.equals(s2, 0.0));
        assertTrue(s1.equals(s3, ERROR));
        assertTrue(s1.equals(s5, ERROR));
    }

    /**
     * Checks that equality with tolerance fails when values differ more than the tolerance or units differ.
     */
    @Test
    void equals_whenOutsideTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var s1 = new Speed(value, SpeedUnit.METERS_PER_SECOND);
        final var s3 = new Speed(value + TOLERANCE_FRACTION * ERROR, SpeedUnit.METERS_PER_SECOND);
        final var s4 = new Speed(value, SpeedUnit.KILOMETERS_PER_HOUR);

        assertFalse(s1.equals(s3, 0.0));
        assertFalse(s1.equals(s4, ERROR));
    }

    /**
     * Checks that equality with tolerance returns false for a null speed.
     */
    @Test
    void equals_whenNullAndTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var s1 = new Speed(value, SpeedUnit.METERS_PER_SECOND);

        assertFalse(s1.equals(null, ERROR));
    }

    /**
     * Checks that the initial value is returned.
     */
    @Test
    void getValue_whenCreated_returnsInitialValue() {
        final var s = new Speed(1, SpeedUnit.METERS_PER_SECOND);

        assertEquals(1, s.getValue());
    }

    /**
     * Checks that a new value can be set.
     */
    @Test
    void setValue_whenValidValue_updatesValue() {
        final var s = new Speed(1, SpeedUnit.METERS_PER_SECOND);

        s.setValue(NEW_VALUE);

        assertEquals(NEW_VALUE, s.getValue());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void setValue_whenNullValue_throwsIllegalArgumentException() {
        final var s = new Speed(1, SpeedUnit.METERS_PER_SECOND);

        assertThrows(IllegalArgumentException.class, () -> s.setValue(null));
    }

    /**
     * Checks that the initial unit is returned.
     */
    @Test
    void getUnit_whenCreated_returnsInitialUnit() {
        final var s = new Speed(1, SpeedUnit.METERS_PER_SECOND);

        assertEquals(SpeedUnit.METERS_PER_SECOND, s.getUnit());
    }

    /**
     * Checks that a new unit can be set.
     */
    @Test
    void setUnit_whenValidUnit_updatesUnit() {
        final var s = new Speed(1, SpeedUnit.METERS_PER_SECOND);

        s.setUnit(SpeedUnit.KILOMETERS_PER_HOUR);

        assertEquals(SpeedUnit.KILOMETERS_PER_HOUR, s.getUnit());
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void setUnit_whenNullUnit_throwsIllegalArgumentException() {
        final var s = new Speed(1, SpeedUnit.METERS_PER_SECOND);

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

        final var result = Speed.add(value1, SpeedUnit.METERS_PER_SECOND, value2,
                SpeedUnit.METERS_PER_SECOND, SpeedUnit.KILOMETERS_PER_HOUR);

        // check
        assertEquals(SpeedConverter.convert(value1 + value2, SpeedUnit.METERS_PER_SECOND,
                        SpeedUnit.KILOMETERS_PER_HOUR), result, ERROR);
    }

    /**
     * Checks that two BigDecimal values are added and the sum is returned in the result unit.
     */
    @Test
    void add_whenTwoBigDecimalsAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Speed.add(new BigDecimal(value1), SpeedUnit.METERS_PER_SECOND,
                new BigDecimal(value2), SpeedUnit.METERS_PER_SECOND, SpeedUnit.KILOMETERS_PER_HOUR);

        // check
        assertEquals(SpeedConverter.convert(value1 + value2, SpeedUnit.METERS_PER_SECOND,
                        SpeedUnit.KILOMETERS_PER_HOUR), result.doubleValue(), ERROR);
    }

    /**
     * Checks that two speeds are added into a result speed leaving the operands unchanged.
     */
    @Test
    void add_whenTwoSpeedsAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Speed(value1, SpeedUnit.METERS_PER_SECOND);
        final var s2 = new Speed(value2, SpeedUnit.METERS_PER_SECOND);

        final var result = new Speed(0.0, SpeedUnit.KILOMETERS_PER_HOUR);
        Speed.add(s1, s2, result);

        // check
        assertEquals(SpeedUnit.METERS_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SpeedUnit.METERS_PER_SECOND, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(SpeedUnit.KILOMETERS_PER_HOUR, result.getUnit());
        assertEquals(SpeedConverter.convert(value1 + value2, SpeedUnit.METERS_PER_SECOND,
                SpeedUnit.KILOMETERS_PER_HOUR), result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a double value is added to the instance.
     */
    @Test
    void add_whenDoubleValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Speed(value1, SpeedUnit.METERS_PER_SECOND);

        s1.add(value2, SpeedUnit.METERS_PER_SECOND);

        // check
        assertEquals(SpeedUnit.METERS_PER_SECOND, s1.getUnit());
        assertEquals(value1 + value2, s1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is added to the instance.
     */
    @Test
    void add_whenBigDecimalValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Speed(value1, SpeedUnit.METERS_PER_SECOND);

        s1.add(new BigDecimal(value2), SpeedUnit.METERS_PER_SECOND);

        // check
        assertEquals(SpeedUnit.METERS_PER_SECOND, s1.getUnit());
        assertEquals(value1 + value2, s1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a speed is added to the instance leaving the operand unchanged.
     */
    @Test
    void add_whenSpeed_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Speed(value1, SpeedUnit.METERS_PER_SECOND);
        final var s2 = new Speed(value2, SpeedUnit.METERS_PER_SECOND);

        s1.add(s2);

        // check
        assertEquals(SpeedUnit.METERS_PER_SECOND, s1.getUnit());
        assertEquals(value1 + value2, s1.getValue().doubleValue(), ERROR);

        assertEquals(SpeedUnit.METERS_PER_SECOND, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that the instance and a speed are added into a result speed leaving both unchanged.
     */
    @Test
    void add_whenSpeedAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Speed(value1, SpeedUnit.METERS_PER_SECOND);
        final var s2 = new Speed(value2, SpeedUnit.METERS_PER_SECOND);

        final var result = new Speed(0.0, SpeedUnit.KILOMETERS_PER_HOUR);
        s1.add(s2, result);

        // check
        assertEquals(SpeedUnit.METERS_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SpeedUnit.METERS_PER_SECOND, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(SpeedUnit.KILOMETERS_PER_HOUR, result.getUnit());
        assertEquals(SpeedConverter.convert(value1 + value2, SpeedUnit.METERS_PER_SECOND,
                SpeedUnit.KILOMETERS_PER_HOUR), result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding two speeds returns a new sum in the result unit leaving the operands unchanged.
     */
    @Test
    void addAndReturnNew_whenTwoSpeedsAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Speed(value1, SpeedUnit.METERS_PER_SECOND);
        final var s2 = new Speed(value2, SpeedUnit.METERS_PER_SECOND);

        final var result = Speed.addAndReturnNew(s1, s2, SpeedUnit.KILOMETERS_PER_HOUR);

        // check
        assertEquals(SpeedUnit.METERS_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SpeedUnit.METERS_PER_SECOND, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(SpeedUnit.KILOMETERS_PER_HOUR, result.getUnit());
        assertEquals(SpeedConverter.convert(value1 + value2, SpeedUnit.METERS_PER_SECOND,
                SpeedUnit.KILOMETERS_PER_HOUR), result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a double value returns a new sum leaving the instance unchanged.
     */
    @Test
    void addAndReturnNew_whenDoubleValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Speed(value1, SpeedUnit.METERS_PER_SECOND);

        final var result = s1.addAndReturnNew(value2, SpeedUnit.METERS_PER_SECOND, SpeedUnit.KILOMETERS_PER_HOUR);

        // check
        assertEquals(SpeedUnit.METERS_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SpeedUnit.KILOMETERS_PER_HOUR, result.getUnit());
        assertEquals(SpeedConverter.convert(value1 + value2, SpeedUnit.METERS_PER_SECOND,
                SpeedUnit.KILOMETERS_PER_HOUR), result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a BigDecimal value returns a new sum leaving the instance unchanged.
     */
    @Test
    void addAndReturnNew_whenBigDecimalValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Speed(value1, SpeedUnit.METERS_PER_SECOND);

        final var result = s1.addAndReturnNew(new BigDecimal(value2), SpeedUnit.METERS_PER_SECOND,
                SpeedUnit.KILOMETERS_PER_HOUR);

        // check
        assertEquals(SpeedUnit.METERS_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SpeedUnit.KILOMETERS_PER_HOUR, result.getUnit());
        assertEquals(SpeedConverter.convert(value1 + value2, SpeedUnit.METERS_PER_SECOND,
                SpeedUnit.KILOMETERS_PER_HOUR), result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a speed returns a new sum leaving both operands unchanged.
     */
    @Test
    void addAndReturnNew_whenSpeedAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Speed(value1, SpeedUnit.METERS_PER_SECOND);
        final var s2 = new Speed(value2, SpeedUnit.METERS_PER_SECOND);

        final var result = s1.addAndReturnNew(s2, SpeedUnit.KILOMETERS_PER_HOUR);

        // check
        assertEquals(SpeedUnit.METERS_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SpeedUnit.METERS_PER_SECOND, s2.getUnit());
        assertEquals(s2.getValue().doubleValue(), value2, 0.0);

        assertEquals(SpeedUnit.KILOMETERS_PER_HOUR, result.getUnit());
        assertEquals(SpeedConverter.convert(value1 + value2, SpeedUnit.METERS_PER_SECOND,
                SpeedUnit.KILOMETERS_PER_HOUR), result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that two double values are subtracted and the difference is returned in the result unit.
     */
    @Test
    void subtract_whenTwoDoublesAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Speed.subtract(value1, SpeedUnit.METERS_PER_SECOND, value2, SpeedUnit.METERS_PER_SECOND,
                SpeedUnit.KILOMETERS_PER_HOUR);

        // check
        assertEquals(SpeedConverter.convert(value1 - value2, SpeedUnit.METERS_PER_SECOND,
                SpeedUnit.KILOMETERS_PER_HOUR), result, ERROR);
    }

    /**
     * Checks that two BigDecimal values are subtracted and the difference is returned in the result unit.
     */
    @Test
    void subtract_whenTwoBigDecimalsAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Speed.subtract(new BigDecimal(value1), SpeedUnit.METERS_PER_SECOND, new BigDecimal(value2),
                SpeedUnit.METERS_PER_SECOND, SpeedUnit.KILOMETERS_PER_HOUR);

        // check
        assertEquals(SpeedConverter.convert(value1 - value2, SpeedUnit.METERS_PER_SECOND,
                SpeedUnit.KILOMETERS_PER_HOUR), result.doubleValue(), ERROR);
    }

    /**
     * Checks that two speeds are subtracted into a result speed leaving the operands unchanged.
     */
    @Test
    void subtract_whenTwoSpeedsAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Speed(value1, SpeedUnit.METERS_PER_SECOND);
        final var s2 = new Speed(value2, SpeedUnit.METERS_PER_SECOND);

        final var result = new Speed(0.0, SpeedUnit.KILOMETERS_PER_HOUR);
        Speed.subtract(s1, s2, result);

        // check
        assertEquals(SpeedUnit.METERS_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SpeedUnit.METERS_PER_SECOND, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(SpeedUnit.KILOMETERS_PER_HOUR, result.getUnit());
        assertEquals(SpeedConverter.convert(value1 - value2, SpeedUnit.METERS_PER_SECOND,
                SpeedUnit.KILOMETERS_PER_HOUR), result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a double value is subtracted from the instance.
     */
    @Test
    void subtract_whenDoubleValueAndUnit_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Speed(value1, SpeedUnit.METERS_PER_SECOND);

        s1.subtract(value2, SpeedUnit.METERS_PER_SECOND);

        // check
        assertEquals(SpeedUnit.METERS_PER_SECOND, s1.getUnit());
        assertEquals(value1 - value2, s1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is subtracted from the instance.
     */
    @Test
    void subtract_whenBigDecimalValueAndUnit_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Speed(value1, SpeedUnit.METERS_PER_SECOND);

        s1.subtract(new BigDecimal(value2), SpeedUnit.METERS_PER_SECOND);

        // check
        assertEquals(SpeedUnit.METERS_PER_SECOND, s1.getUnit());
        assertEquals(value1 - value2, s1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a speed is subtracted from the instance leaving the operand unchanged.
     */
    @Test
    void subtract_whenSpeed_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Speed(value1, SpeedUnit.METERS_PER_SECOND);
        final var s2 = new Speed(value2, SpeedUnit.METERS_PER_SECOND);

        s1.subtract(s2);

        // check
        assertEquals(SpeedUnit.METERS_PER_SECOND, s1.getUnit());
        assertEquals(value1 - value2, s1.getValue().doubleValue(), ERROR);

        assertEquals(SpeedUnit.METERS_PER_SECOND, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that a speed is subtracted from the instance into a result speed leaving both unchanged.
     */
    @Test
    void subtract_whenSpeedAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Speed(value1, SpeedUnit.METERS_PER_SECOND);
        final var s2 = new Speed(value2, SpeedUnit.METERS_PER_SECOND);

        final var result = new Speed(0.0, SpeedUnit.KILOMETERS_PER_HOUR);
        s1.subtract(s2, result);

        // check
        assertEquals(SpeedUnit.METERS_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SpeedUnit.METERS_PER_SECOND, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(SpeedUnit.KILOMETERS_PER_HOUR, result.getUnit());
        assertEquals(SpeedConverter.convert(value1 - value2, SpeedUnit.METERS_PER_SECOND,
                SpeedUnit.KILOMETERS_PER_HOUR), result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting two speeds returns a new difference in the result unit leaving the operands unchanged.
     */
    @Test
    void subtractAndReturnNew_whenTwoSpeedsAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Speed(value1, SpeedUnit.METERS_PER_SECOND);
        final var s2 = new Speed(value2, SpeedUnit.METERS_PER_SECOND);

        final var result = Speed.subtractAndReturnNew(s1, s2, SpeedUnit.KILOMETERS_PER_HOUR);

        // check
        assertEquals(SpeedUnit.METERS_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SpeedUnit.METERS_PER_SECOND, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(SpeedUnit.KILOMETERS_PER_HOUR, result.getUnit());
        assertEquals(SpeedConverter.convert(value1 - value2, SpeedUnit.METERS_PER_SECOND,
                SpeedUnit.KILOMETERS_PER_HOUR), result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a double value returns a new difference leaving the instance unchanged.
     */
    @Test
    void subtractAndReturnNew_whenDoubleValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Speed(value1, SpeedUnit.METERS_PER_SECOND);

        final var result = s1.subtractAndReturnNew(value2, SpeedUnit.METERS_PER_SECOND, SpeedUnit.KILOMETERS_PER_HOUR);

        // check
        assertEquals(SpeedUnit.METERS_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SpeedUnit.KILOMETERS_PER_HOUR, result.getUnit());
        assertEquals(SpeedConverter.convert(value1 - value2, SpeedUnit.METERS_PER_SECOND,
                SpeedUnit.KILOMETERS_PER_HOUR), result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a BigDecimal value returns a new difference leaving the instance unchanged.
     */
    @Test
    void subtractAndReturnNew_whenBigDecimalValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Speed(value1, SpeedUnit.METERS_PER_SECOND);

        final var result = s1.subtractAndReturnNew(new BigDecimal(value2), SpeedUnit.METERS_PER_SECOND,
                SpeedUnit.KILOMETERS_PER_HOUR);

        // check
        assertEquals(SpeedUnit.METERS_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SpeedUnit.KILOMETERS_PER_HOUR, result.getUnit());
        assertEquals(SpeedConverter.convert(value1 - value2, SpeedUnit.METERS_PER_SECOND,
                SpeedUnit.KILOMETERS_PER_HOUR), result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a speed returns a new difference leaving both operands unchanged.
     */
    @Test
    void subtractAndReturnNew_whenSpeedAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Speed(value1, SpeedUnit.METERS_PER_SECOND);
        final var s2 = new Speed(value2, SpeedUnit.METERS_PER_SECOND);

        final var result = s1.subtractAndReturnNew(s2, SpeedUnit.KILOMETERS_PER_HOUR);

        // check
        assertEquals(SpeedUnit.METERS_PER_SECOND, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SpeedUnit.METERS_PER_SECOND, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(SpeedUnit.KILOMETERS_PER_HOUR, result.getUnit());
        assertEquals(SpeedConverter.convert(value1 - value2, SpeedUnit.METERS_PER_SECOND,
                SpeedUnit.KILOMETERS_PER_HOUR), result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a speed is equal to its deserialized copy.
     */
    @Test
    void serializeDeserialize_whenSerialized_returnsEqualInstance() throws IOException, ClassNotFoundException {
        final var value = new Random().nextDouble();
        final var s1 = new Speed(value, SpeedUnit.METERS_PER_SECOND);

        final var bytes = SerializationHelper.serialize(s1);
        final var s2 = SerializationHelper.deserialize(bytes);

        assertEquals(s1, s2);
        assertNotSame(s1, s2);
    }
}
