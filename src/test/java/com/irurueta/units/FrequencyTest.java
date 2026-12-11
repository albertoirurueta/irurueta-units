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
 * Unit tests for {@link Frequency}.
 */
class FrequencyTest {

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Number of hertz in one kilohertz.
     */
    private static final double HERTZ_PER_KILOHERTZ = 1000.0;

    /**
     * Frequency value used to build instances in constructor and setter tests.
     */
    private static final int FREQUENCY_VALUE = 1000;

    /**
     * Value used when replacing the value of an existing frequency.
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
        final var f = new Frequency();

        assertNull(f.getValue());
        assertNull(f.getUnit());
    }

    /**
     * Checks that the constructor stores the provided value and unit.
     */
    @Test
    void constructor_whenValueAndUnit_storesValueAndUnit() {
        final var f = new Frequency(FREQUENCY_VALUE, FrequencyUnit.HERTZ);

        assertEquals(FREQUENCY_VALUE, f.getValue());
        assertEquals(FrequencyUnit.HERTZ, f.getUnit());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void constructor_whenNullValue_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Frequency(null, FrequencyUnit.GIGAHERTZ));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void constructor_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Frequency(FREQUENCY_VALUE, null));
    }

    /**
     * Checks that frequencies with the same value and unit are equal.
     */
    @Test
    void equals_whenSameValueAndUnit_returnsTrue() {
        final var value = new Random().nextDouble();
        final var f1 = new Frequency(value, FrequencyUnit.HERTZ);
        final var f2 = new Frequency(value, FrequencyUnit.HERTZ);

        assertEquals(f1, f2);
    }

    /**
     * Checks that frequencies with a different value or unit are not equal.
     */
    @Test
    void equals_whenDifferentValueOrUnit_returnsFalse() {
        final var value = new Random().nextDouble();
        final var f1 = new Frequency(value, FrequencyUnit.HERTZ);
        final var f3 = new Frequency(value + 1.0, FrequencyUnit.HERTZ);
        final var f4 = new Frequency(value, FrequencyUnit.KILOHERTZ);

        assertNotEquals(f1, f3);
        assertNotEquals(f1, f4);
    }

    /**
     * Checks that a frequency is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var value = new Random().nextDouble();
        final var f1 = new Frequency(value, FrequencyUnit.HERTZ);

        assertNotEquals(null, f1);
        assertNotEquals(f1, new Object());
    }

    /**
     * Checks that equal frequencies have the same hash code.
     */
    @Test
    void hashCode_whenEqualFrequencies_returnsSameHashCode() {
        final var value = new Random().nextDouble();
        final var f1 = new Frequency(value, FrequencyUnit.HERTZ);
        final var f2 = new Frequency(value, FrequencyUnit.HERTZ);

        assertEquals(f1.hashCode(), f1.hashCode());
        assertEquals(f1.hashCode(), f2.hashCode());
    }

    /**
     * Checks that frequencies with a different value or unit have different hash codes.
     */
    @Test
    void hashCode_whenDifferentValueOrUnit_returnsDifferentHashCode() {
        final var value = new Random().nextDouble();
        final var f1 = new Frequency(value, FrequencyUnit.HERTZ);
        final var f3 = new Frequency(value + 1.0, FrequencyUnit.HERTZ);
        final var f4 = new Frequency(value, FrequencyUnit.KILOHERTZ);

        assertNotEquals(f1.hashCode(), f3.hashCode());
        assertNotEquals(f1.hashCode(), f4.hashCode());
    }

    /**
     * Checks that equality with tolerance holds for equivalent frequencies within the tolerance.
     */
    @Test
    void equals_whenWithinTolerance_returnsTrue() {
        final var value = new Random().nextDouble();
        final var f1 = new Frequency(value, FrequencyUnit.KILOHERTZ);
        final var f2 = new Frequency(value, FrequencyUnit.KILOHERTZ);
        final var f3 = new Frequency(value + TOLERANCE_FRACTION * ERROR, FrequencyUnit.KILOHERTZ);
        final var f5 = new Frequency(value * HERTZ_PER_KILOHERTZ, FrequencyUnit.HERTZ);

        assertTrue(f1.equals(f1, 0.0));
        assertTrue(f1.equals(f2, 0.0));
        assertTrue(f1.equals(f3, ERROR));
        assertTrue(f1.equals(f5, ERROR));
    }

    /**
     * Checks that equality with tolerance fails when values differ more than the tolerance or units differ.
     */
    @Test
    void equals_whenOutsideTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var f1 = new Frequency(value, FrequencyUnit.KILOHERTZ);
        final var f3 = new Frequency(value + TOLERANCE_FRACTION * ERROR, FrequencyUnit.KILOHERTZ);
        final var f4 = new Frequency(value, FrequencyUnit.HERTZ);

        assertFalse(f1.equals(f3, 0.0));
        assertFalse(f1.equals(f4, ERROR));
    }

    /**
     * Checks that equality with tolerance returns false for a null frequency.
     */
    @Test
    void equals_whenNullAndTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var f1 = new Frequency(value, FrequencyUnit.KILOHERTZ);

        assertFalse(f1.equals(null, ERROR));
    }

    /**
     * Checks that the value provided at construction is returned.
     */
    @Test
    void getValue_whenCreated_returnsInitialValue() {
        final var f = new Frequency(1, FrequencyUnit.HERTZ);

        assertEquals(1, f.getValue());
    }

    /**
     * Checks that a new value replaces the previous one.
     */
    @Test
    void setValue_whenValidValue_updatesValue() {
        final var f = new Frequency(1, FrequencyUnit.HERTZ);

        f.setValue(NEW_VALUE);

        assertEquals(NEW_VALUE, f.getValue());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void setValue_whenNullValue_throwsIllegalArgumentException() {
        final var f = new Frequency(1, FrequencyUnit.HERTZ);

        assertThrows(IllegalArgumentException.class, () -> f.setValue(null));
    }

    /**
     * Checks that the unit provided at construction is returned.
     */
    @Test
    void getUnit_whenCreated_returnsInitialUnit() {
        final var f = new Frequency(1, FrequencyUnit.HERTZ);

        assertEquals(FrequencyUnit.HERTZ, f.getUnit());
    }

    /**
     * Checks that a new unit replaces the previous one.
     */
    @Test
    void setUnit_whenValidUnit_updatesUnit() {
        final var f = new Frequency(1, FrequencyUnit.HERTZ);

        f.setUnit(FrequencyUnit.KILOHERTZ);

        assertEquals(FrequencyUnit.KILOHERTZ, f.getUnit());
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void setUnit_whenNullUnit_throwsIllegalArgumentException() {
        final var f = new Frequency(1, FrequencyUnit.HERTZ);

        assertThrows(IllegalArgumentException.class, () -> f.setUnit(null));
    }

    /**
     * Checks that two primitive values are added and returned in the result unit.
     */
    @Test
    void add_whenTwoDoublesAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Frequency.add(value1, FrequencyUnit.KILOHERTZ, value2, FrequencyUnit.KILOHERTZ,
                FrequencyUnit.HERTZ);

        // check
        assertEquals((value1 + value2) * HERTZ_PER_KILOHERTZ, result, ERROR);
    }

    /**
     * Checks that two BigDecimal values are added and returned in the result unit.
     */
    @Test
    void add_whenTwoBigDecimalsAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Frequency.add(new BigDecimal(value1), FrequencyUnit.KILOHERTZ, new BigDecimal(value2),
                FrequencyUnit.KILOHERTZ, FrequencyUnit.HERTZ);

        // check
        assertEquals((value1 + value2) * HERTZ_PER_KILOHERTZ, result.doubleValue(), ERROR);
    }

    /**
     * Checks that two frequencies are added into a result frequency leaving the operands untouched.
     */
    @Test
    void add_whenTwoFrequenciesAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var f1 = new Frequency(value1, FrequencyUnit.KILOHERTZ);
        final var f2 = new Frequency(value2, FrequencyUnit.KILOHERTZ);

        final var result = new Frequency(0.0, FrequencyUnit.HERTZ);
        Frequency.add(f1, f2, result);

        // check
        assertEquals(FrequencyUnit.KILOHERTZ, f1.getUnit());
        assertEquals(value1, f1.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.KILOHERTZ, f2.getUnit());
        assertEquals(value2, f2.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.HERTZ, result.getUnit());
        assertEquals((value1 + value2) * HERTZ_PER_KILOHERTZ, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a primitive value is added to the instance.
     */
    @Test
    void add_whenDoubleValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var f1 = new Frequency(value1, FrequencyUnit.HERTZ);

        f1.add(value2, FrequencyUnit.HERTZ);

        // check
        assertEquals(FrequencyUnit.HERTZ, f1.getUnit());
        assertEquals(value1 + value2, f1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is added to the instance.
     */
    @Test
    void add_whenBigDecimalValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var f1 = new Frequency(value1, FrequencyUnit.HERTZ);

        f1.add(new BigDecimal(value2), FrequencyUnit.HERTZ);

        // check
        assertEquals(FrequencyUnit.HERTZ, f1.getUnit());
        assertEquals(value1 + value2, f1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a frequency is added to the instance leaving the operand untouched.
     */
    @Test
    void add_whenFrequency_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var f1 = new Frequency(value1, FrequencyUnit.HERTZ);
        final var f2 = new Frequency(value2, FrequencyUnit.HERTZ);

        f1.add(f2);

        // check
        assertEquals(FrequencyUnit.HERTZ, f1.getUnit());
        assertEquals(value1 + value2, f1.getValue().doubleValue(), ERROR);

        assertEquals(FrequencyUnit.HERTZ, f2.getUnit());
        assertEquals(value2, f2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that the instance and a frequency are added into a result frequency leaving both untouched.
     */
    @Test
    void add_whenFrequencyAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var f1 = new Frequency(value1, FrequencyUnit.KILOHERTZ);
        final var f2 = new Frequency(value2, FrequencyUnit.KILOHERTZ);

        final var result = new Frequency(0.0, FrequencyUnit.HERTZ);
        f1.add(f2, result);

        // check
        assertEquals(FrequencyUnit.KILOHERTZ, f1.getUnit());
        assertEquals(value1, f1.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.KILOHERTZ, f2.getUnit());
        assertEquals(value2, f2.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.HERTZ, result.getUnit());
        assertEquals((value1 + value2) * HERTZ_PER_KILOHERTZ, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that two frequencies are added into a new frequency leaving the operands untouched.
     */
    @Test
    void addAndReturnNew_whenTwoFrequenciesAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var f1 = new Frequency(value1, FrequencyUnit.KILOHERTZ);
        final var f2 = new Frequency(value2, FrequencyUnit.KILOHERTZ);

        final var result = Frequency.addAndReturnNew(f1, f2, FrequencyUnit.HERTZ);

        // check
        assertEquals(FrequencyUnit.KILOHERTZ, f1.getUnit());
        assertEquals(value1, f1.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.KILOHERTZ, f2.getUnit());
        assertEquals(value2, f2.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.HERTZ, result.getUnit());
        assertEquals((value1 + value2) * HERTZ_PER_KILOHERTZ, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a primitive value is added to the instance returning a new frequency.
     */
    @Test
    void addAndReturnNew_whenDoubleValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var f1 = new Frequency(value1, FrequencyUnit.KILOHERTZ);

        final var result = f1.addAndReturnNew(value2, FrequencyUnit.KILOHERTZ, FrequencyUnit.HERTZ);

        // check
        assertEquals(FrequencyUnit.KILOHERTZ, f1.getUnit());
        assertEquals(value1, f1.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.HERTZ, result.getUnit());
        assertEquals((value1 + value2) * HERTZ_PER_KILOHERTZ, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is added to the instance returning a new frequency.
     */
    @Test
    void addAndReturnNew_whenBigDecimalValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var f1 = new Frequency(value1, FrequencyUnit.KILOHERTZ);

        final var result = f1.addAndReturnNew(new BigDecimal(value2), FrequencyUnit.KILOHERTZ, FrequencyUnit.HERTZ);

        // check
        assertEquals(FrequencyUnit.KILOHERTZ, f1.getUnit());
        assertEquals(value1, f1.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.HERTZ, result.getUnit());
        assertEquals((value1 + value2) * HERTZ_PER_KILOHERTZ, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a frequency is added to the instance returning a new frequency.
     */
    @Test
    void addAndReturnNew_whenFrequencyAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var f1 = new Frequency(value1, FrequencyUnit.KILOHERTZ);
        final var f2 = new Frequency(value2, FrequencyUnit.KILOHERTZ);

        final var result = f1.addAndReturnNew(f2, FrequencyUnit.HERTZ);

        // check
        assertEquals(FrequencyUnit.KILOHERTZ, f1.getUnit());
        assertEquals(value1, f1.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.KILOHERTZ, f2.getUnit());
        assertEquals(value2, f2.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.HERTZ, result.getUnit());
        assertEquals((value1 + value2) * HERTZ_PER_KILOHERTZ, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that two primitive values are subtracted and returned in the result unit.
     */
    @Test
    void subtract_whenTwoDoublesAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Frequency.subtract(value1, FrequencyUnit.KILOHERTZ, value2, FrequencyUnit.KILOHERTZ,
                FrequencyUnit.HERTZ);

        // check
        assertEquals((value1 - value2) * HERTZ_PER_KILOHERTZ, result, ERROR);
    }

    /**
     * Checks that two BigDecimal values are subtracted and returned in the result unit.
     */
    @Test
    void subtract_whenTwoBigDecimalsAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Frequency.subtract(new BigDecimal(value1), FrequencyUnit.KILOHERTZ, new BigDecimal(value2),
                FrequencyUnit.KILOHERTZ, FrequencyUnit.HERTZ);

        // check
        assertEquals((value1 - value2) * HERTZ_PER_KILOHERTZ, result.doubleValue(), ERROR);
    }

    /**
     * Checks that two frequencies are subtracted into a result frequency leaving the operands untouched.
     */
    @Test
    void subtract_whenTwoFrequenciesAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var f1 = new Frequency(value1, FrequencyUnit.KILOHERTZ);
        final var f2 = new Frequency(value2, FrequencyUnit.KILOHERTZ);

        final var result = new Frequency(0.0, FrequencyUnit.HERTZ);
        Frequency.subtract(f1, f2, result);

        // check
        assertEquals(FrequencyUnit.KILOHERTZ, f1.getUnit());
        assertEquals(value1, f1.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.KILOHERTZ, f2.getUnit());
        assertEquals(value2, f2.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.HERTZ, result.getUnit());
        assertEquals((value1 - value2) * HERTZ_PER_KILOHERTZ, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a primitive value is subtracted from the instance.
     */
    @Test
    void subtract_whenDoubleValueAndUnit_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var f1 = new Frequency(value1, FrequencyUnit.HERTZ);

        f1.subtract(value2, FrequencyUnit.HERTZ);

        // check
        assertEquals(FrequencyUnit.HERTZ, f1.getUnit());
        assertEquals(value1 - value2, f1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is subtracted from the instance.
     */
    @Test
    void subtract_whenBigDecimalValueAndUnit_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var f1 = new Frequency(value1, FrequencyUnit.HERTZ);

        f1.subtract(new BigDecimal(value2), FrequencyUnit.HERTZ);

        // check
        assertEquals(FrequencyUnit.HERTZ, f1.getUnit());
        assertEquals(value1 - value2, f1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a frequency is subtracted from the instance leaving the operand untouched.
     */
    @Test
    void subtract_whenFrequency_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var f1 = new Frequency(value1, FrequencyUnit.HERTZ);
        final var f2 = new Frequency(value2, FrequencyUnit.HERTZ);

        f1.subtract(f2);

        // check
        assertEquals(FrequencyUnit.HERTZ, f1.getUnit());
        assertEquals(value1 - value2, f1.getValue().doubleValue(), ERROR);

        assertEquals(FrequencyUnit.HERTZ, f2.getUnit());
        assertEquals(value2, f2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that a frequency is subtracted from the instance into a result frequency leaving both untouched.
     */
    @Test
    void subtract_whenFrequencyAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var f1 = new Frequency(value1, FrequencyUnit.KILOHERTZ);
        final var f2 = new Frequency(value2, FrequencyUnit.KILOHERTZ);

        final var result = new Frequency(0.0, FrequencyUnit.HERTZ);
        f1.subtract(f2, result);

        // check
        assertEquals(FrequencyUnit.KILOHERTZ, f1.getUnit());
        assertEquals(value1, f1.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.KILOHERTZ, f2.getUnit());
        assertEquals(value2, f2.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.HERTZ, result.getUnit());
        assertEquals((value1 - value2) * HERTZ_PER_KILOHERTZ, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that two frequencies are subtracted into a new frequency leaving the operands untouched.
     */
    @Test
    void subtractAndReturnNew_whenTwoFrequenciesAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var f1 = new Frequency(value1, FrequencyUnit.KILOHERTZ);
        final var f2 = new Frequency(value2, FrequencyUnit.KILOHERTZ);

        final var result = Frequency.subtractAndReturnNew(f1, f2, FrequencyUnit.HERTZ);

        // check
        assertEquals(FrequencyUnit.KILOHERTZ, f1.getUnit());
        assertEquals(value1, f1.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.KILOHERTZ, f2.getUnit());
        assertEquals(value2, f2.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.HERTZ, result.getUnit());
        assertEquals((value1 - value2) * HERTZ_PER_KILOHERTZ, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a primitive value is subtracted from the instance returning a new frequency.
     */
    @Test
    void subtractAndReturnNew_whenDoubleValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var f1 = new Frequency(value1, FrequencyUnit.KILOHERTZ);

        final var result = f1.subtractAndReturnNew(value2, FrequencyUnit.KILOHERTZ, FrequencyUnit.HERTZ);

        // check
        assertEquals(FrequencyUnit.KILOHERTZ, f1.getUnit());
        assertEquals(value1, f1.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.HERTZ, result.getUnit());
        assertEquals((value1 - value2) * HERTZ_PER_KILOHERTZ, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is subtracted from the instance returning a new frequency.
     */
    @Test
    void subtractAndReturnNew_whenBigDecimalValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var f1 = new Frequency(value1, FrequencyUnit.KILOHERTZ);

        final var result = f1.subtractAndReturnNew(new BigDecimal(value2), FrequencyUnit.KILOHERTZ,
                FrequencyUnit.HERTZ);

        // check
        assertEquals(FrequencyUnit.KILOHERTZ, f1.getUnit());
        assertEquals(value1, f1.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.HERTZ, result.getUnit());
        assertEquals((value1 - value2) * HERTZ_PER_KILOHERTZ, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a frequency is subtracted from the instance returning a new frequency.
     */
    @Test
    void subtractAndReturnNew_whenFrequencyAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var f1 = new Frequency(value1, FrequencyUnit.KILOHERTZ);
        final var f2 = new Frequency(value2, FrequencyUnit.KILOHERTZ);

        final var result = f1.subtractAndReturnNew(f2, FrequencyUnit.HERTZ);

        // check
        assertEquals(FrequencyUnit.KILOHERTZ, f1.getUnit());
        assertEquals(value1, f1.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.KILOHERTZ, f2.getUnit());
        assertEquals(value2, f2.getValue().doubleValue(), 0.0);

        assertEquals(FrequencyUnit.HERTZ, result.getUnit());
        assertEquals((value1 - value2) * HERTZ_PER_KILOHERTZ, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a serialized and deserialized frequency equals the original but is a different instance.
     */
    @Test
    void serializeDeserialize_whenSerialized_returnsEqualInstance() throws IOException, ClassNotFoundException {
        final var value = new Random().nextDouble();
        final var f1 = new Frequency(value, FrequencyUnit.HERTZ);

        final var bytes = SerializationHelper.serialize(f1);
        final var f2 = SerializationHelper.deserialize(bytes);

        assertEquals(f1, f2);
        assertNotSame(f1, f2);
    }
}
