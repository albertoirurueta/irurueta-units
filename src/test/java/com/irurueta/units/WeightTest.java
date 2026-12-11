/*
 * Copyright (C) 2020 Alberto Irurueta Carro (alberto@irurueta.com)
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
 * Unit tests for {@link Weight}.
 */
class WeightTest {

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Number of milligrams in one gram.
     */
    private static final double MILLIGRAMS_PER_GRAM = 1000.0;

    /**
     * Weight value used to build instances in constructor tests.
     */
    private static final int WEIGHT_VALUE = 123;

    /**
     * Value used when replacing the value of an existing weight.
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
        final var w = new Weight();

        assertNull(w.getValue());
        assertNull(w.getUnit());
    }

    /**
     * Checks that the constructor stores the provided value and unit.
     */
    @Test
    void constructor_whenValueAndUnit_storesValueAndUnit() {
        final var w = new Weight(WEIGHT_VALUE, WeightUnit.GRAM);

        assertEquals(WEIGHT_VALUE, w.getValue());
        assertEquals(WeightUnit.GRAM, w.getUnit());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void constructor_whenNullValue_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Weight(null, WeightUnit.GRAM));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void constructor_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Weight(WEIGHT_VALUE, null));
    }

    /**
     * Checks that weights with the same value and unit are equal.
     */
    @Test
    void equals_whenSameValueAndUnit_returnsTrue() {
        final var value = new Random().nextDouble();
        final var w1 = new Weight(value, WeightUnit.GRAM);
        final var w2 = new Weight(value, WeightUnit.GRAM);

        //noinspection EqualsWithItself
        assertEquals(w1, w1);
        assertEquals(w1, w2);
    }

    /**
     * Checks that weights with a different value or unit are not equal.
     */
    @Test
    void equals_whenDifferentValueOrUnit_returnsFalse() {
        final var value = new Random().nextDouble();
        final var w1 = new Weight(value, WeightUnit.GRAM);
        final var w3 = new Weight(value + 1.0, WeightUnit.GRAM);
        final var w4 = new Weight(value, WeightUnit.KILOGRAM);

        assertNotEquals(w1, w3);
        assertNotEquals(w1, w4);
    }

    /**
     * Checks that a weight is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var value = new Random().nextDouble();
        final var w1 = new Weight(value, WeightUnit.GRAM);

        assertNotEquals(null, w1);
        assertNotEquals(w1, new Object());
    }

    /**
     * Checks that equal weights have the same hash code.
     */
    @Test
    void hashCode_whenEqualWeights_returnsSameHashCode() {
        final var value = new Random().nextDouble();
        final var w1 = new Weight(value, WeightUnit.GRAM);
        final var w2 = new Weight(value, WeightUnit.GRAM);

        assertEquals(w1.hashCode(), w1.hashCode());
        assertEquals(w1.hashCode(), w2.hashCode());
    }

    /**
     * Checks that weights with a different value or unit have different hash codes.
     */
    @Test
    void hashCode_whenDifferentValueOrUnit_returnsDifferentHashCode() {
        final var value = new Random().nextDouble();
        final var w1 = new Weight(value, WeightUnit.GRAM);
        final var w3 = new Weight(value + 1.0, WeightUnit.GRAM);
        final var w4 = new Weight(value, WeightUnit.KILOGRAM);

        assertNotEquals(w1.hashCode(), w3.hashCode());
        assertNotEquals(w1.hashCode(), w4.hashCode());
    }

    /**
     * Checks that equality with tolerance holds for equivalent weights within the tolerance.
     */
    @Test
    void equals_whenWithinTolerance_returnsTrue() {
        final var value = new Random().nextDouble();
        final var w1 = new Weight(value, WeightUnit.GRAM);
        final var w2 = new Weight(value, WeightUnit.GRAM);
        final var w3 = new Weight(value + TOLERANCE_FRACTION * ERROR, WeightUnit.GRAM);
        final var w5 = new Weight(value * MILLIGRAMS_PER_GRAM, WeightUnit.MILLIGRAM);

        assertTrue(w1.equals(w1, 0.0));
        assertTrue(w1.equals(w2, 0.0));
        assertTrue(w1.equals(w3, ERROR));
        assertTrue(w1.equals(w5, ERROR));
    }

    /**
     * Checks that equality with tolerance fails when values differ more than the tolerance or units differ.
     */
    @Test
    void equals_whenOutsideTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var w1 = new Weight(value, WeightUnit.GRAM);
        final var w3 = new Weight(value + TOLERANCE_FRACTION * ERROR, WeightUnit.GRAM);
        final var w4 = new Weight(value, WeightUnit.MILLIGRAM);

        assertFalse(w1.equals(w3, 0.0));
        assertFalse(w1.equals(w4, ERROR));
    }

    /**
     * Checks that equality with tolerance returns false for a null weight.
     */
    @Test
    void equals_whenNullAndTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var w1 = new Weight(value, WeightUnit.GRAM);

        assertFalse(w1.equals(null, ERROR));
    }

    /**
     * Checks that the initial value is returned.
     */
    @Test
    void getValue_whenCreated_returnsInitialValue() {
        final var w = new Weight(1.0, WeightUnit.GRAM);

        assertEquals(1.0, w.getValue());
    }

    /**
     * Checks that a new value can be set.
     */
    @Test
    void setValue_whenValidValue_updatesValue() {
        final var w = new Weight(1.0, WeightUnit.GRAM);

        w.setValue(NEW_VALUE);

        assertEquals(NEW_VALUE, w.getValue());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void setValue_whenNullValue_throwsIllegalArgumentException() {
        final var w = new Weight(1.0, WeightUnit.GRAM);

        assertThrows(IllegalArgumentException.class, () -> w.setValue(null));
    }

    /**
     * Checks that the initial unit is returned.
     */
    @Test
    void getUnit_whenCreated_returnsInitialUnit() {
        final var w = new Weight(1.0, WeightUnit.GRAM);

        assertEquals(WeightUnit.GRAM, w.getUnit());
    }

    /**
     * Checks that a new unit can be set.
     */
    @Test
    void setUnit_whenValidUnit_updatesUnit() {
        final var w = new Weight(1.0, WeightUnit.GRAM);

        w.setUnit(WeightUnit.KILOGRAM);

        assertEquals(WeightUnit.KILOGRAM, w.getUnit());
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void setUnit_whenNullUnit_throwsIllegalArgumentException() {
        final var w = new Weight(1.0, WeightUnit.GRAM);

        assertThrows(IllegalArgumentException.class, () -> w.setUnit(null));
    }

    /**
     * Checks that adding two primitive values returns the sum in the result unit.
     */
    @Test
    void add_whenTwoDoublesAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Weight.add(value1, WeightUnit.GRAM, value2, WeightUnit.GRAM, WeightUnit.MILLIGRAM);

        // check
        assertEquals((value1 + value2) * MILLIGRAMS_PER_GRAM, result, ERROR);
    }

    /**
     * Checks that adding two BigDecimal values returns the sum in the result unit.
     */
    @Test
    void add_whenTwoBigDecimalsAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Weight.add(new BigDecimal(value1), WeightUnit.GRAM, new BigDecimal(value2), WeightUnit.GRAM,
                WeightUnit.MILLIGRAM);

        // check
        assertEquals((value1 + value2) * MILLIGRAMS_PER_GRAM, result.doubleValue(), ERROR);
    }

    /**
     * Checks that adding two weights stores the sum in the result and leaves the operands unchanged.
     */
    @Test
    void add_whenTwoWeightsAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var w1 = new Weight(value1, WeightUnit.GRAM);
        final var w2 = new Weight(value2, WeightUnit.GRAM);

        final var result = new Weight(0.0, WeightUnit.MILLIGRAM);
        Weight.add(w1, w2, result);

        // check
        assertEquals(WeightUnit.GRAM, w1.getUnit());
        assertEquals(value1, w1.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.GRAM, w2.getUnit());
        assertEquals(value2, w2.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.MILLIGRAM, result.getUnit());
        assertEquals((value1 + value2) * MILLIGRAMS_PER_GRAM, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a primitive value updates the instance.
     */
    @Test
    void add_whenDoubleValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var w1 = new Weight(value1, WeightUnit.GRAM);

        w1.add(value2, WeightUnit.GRAM);

        // check
        assertEquals(WeightUnit.GRAM, w1.getUnit());
        assertEquals(value1 + value2, w1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a BigDecimal value updates the instance.
     */
    @Test
    void add_whenBigDecimalValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var w1 = new Weight(value1, WeightUnit.GRAM);

        w1.add(new BigDecimal(value2), WeightUnit.GRAM);

        // check
        assertEquals(WeightUnit.GRAM, w1.getUnit());
        assertEquals(value1 + value2, w1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a weight updates the instance and leaves the operand unchanged.
     */
    @Test
    void add_whenWeight_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var w1 = new Weight(value1, WeightUnit.GRAM);
        final var w2 = new Weight(value2, WeightUnit.GRAM);

        w1.add(w2);

        // check
        assertEquals(WeightUnit.GRAM, w1.getUnit());
        assertEquals(value1 + value2, w1.getValue().doubleValue(), ERROR);

        assertEquals(WeightUnit.GRAM, w2.getUnit());
        assertEquals(value2, w2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that adding a weight stores the sum in the result and leaves both operands unchanged.
     */
    @Test
    void add_whenWeightAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var w1 = new Weight(value1, WeightUnit.GRAM);
        final var w2 = new Weight(value2, WeightUnit.GRAM);

        final var result = new Weight(0.0, WeightUnit.MILLIGRAM);
        w1.add(w2, result);

        // check
        assertEquals(WeightUnit.GRAM, w1.getUnit());
        assertEquals(value1, w1.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.GRAM, w2.getUnit());
        assertEquals(value2, w2.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.MILLIGRAM, result.getUnit());
        assertEquals((value1 + value2) * MILLIGRAMS_PER_GRAM, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a new weight with the sum of two weights is returned in the result unit.
     */
    @Test
    void addAndReturnNew_whenTwoWeightsAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var w1 = new Weight(value1, WeightUnit.GRAM);
        final var w2 = new Weight(value2, WeightUnit.GRAM);

        final var result = Weight.addAndReturnNew(w1, w2, WeightUnit.MILLIGRAM);

        // check
        assertEquals(WeightUnit.GRAM, w1.getUnit());
        assertEquals(value1, w1.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.GRAM, w2.getUnit());
        assertEquals(value2, w2.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.MILLIGRAM, result.getUnit());
        assertEquals((value1 + value2) * MILLIGRAMS_PER_GRAM, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a primitive value returns a new weight in the result unit.
     */
    @Test
    void addAndReturnNew_whenDoubleValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var w1 = new Weight(value1, WeightUnit.GRAM);

        final var result = w1.addAndReturnNew(value2, WeightUnit.GRAM, WeightUnit.MILLIGRAM);

        // check
        assertEquals(WeightUnit.GRAM, w1.getUnit());
        assertEquals(value1, w1.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.MILLIGRAM, result.getUnit());
        assertEquals((value1 + value2) * MILLIGRAMS_PER_GRAM, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a BigDecimal value returns a new weight in the result unit.
     */
    @Test
    void addAndReturnNew_whenBigDecimalValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var w1 = new Weight(value1, WeightUnit.GRAM);

        final var result = w1.addAndReturnNew(new BigDecimal(value2), WeightUnit.GRAM, WeightUnit.MILLIGRAM);

        // check
        assertEquals(WeightUnit.GRAM, w1.getUnit());
        assertEquals(value1, w1.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.MILLIGRAM, result.getUnit());
        assertEquals((value1 + value2) * MILLIGRAMS_PER_GRAM, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a weight returns a new weight in the result unit.
     */
    @Test
    void addAndReturnNew_whenWeightAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var w1 = new Weight(value1, WeightUnit.GRAM);
        final var w2 = new Weight(value2, WeightUnit.GRAM);

        final var result = w1.addAndReturnNew(w2, WeightUnit.MILLIGRAM);

        // check
        assertEquals(WeightUnit.GRAM, w1.getUnit());
        assertEquals(value1, w1.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.GRAM, w2.getUnit());
        assertEquals(value2, w2.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.MILLIGRAM, result.getUnit());
        assertEquals((value1 + value2) * MILLIGRAMS_PER_GRAM, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting two primitive values returns the difference in the result unit.
     */
    @Test
    void subtract_whenTwoDoublesAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Weight.subtract(value1, WeightUnit.GRAM, value2, WeightUnit.GRAM, WeightUnit.MILLIGRAM);

        // check
        assertEquals((value1 - value2) * MILLIGRAMS_PER_GRAM, result, ERROR);
    }

    /**
     * Checks that subtracting two BigDecimal values returns the difference in the result unit.
     */
    @Test
    void subtract_whenTwoBigDecimalsAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Weight.subtract(new BigDecimal(value1), WeightUnit.GRAM, new BigDecimal(value2),
                WeightUnit.GRAM, WeightUnit.MILLIGRAM);

        // check
        assertEquals((value1 - value2) * MILLIGRAMS_PER_GRAM, result.doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting two weights stores the difference in the result and leaves the operands unchanged.
     */
    @Test
    void subtract_whenTwoWeightsAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var w1 = new Weight(value1, WeightUnit.GRAM);
        final var w2 = new Weight(value2, WeightUnit.GRAM);

        final var result = new Weight(0.0, WeightUnit.MILLIGRAM);
        Weight.subtract(w1, w2, result);

        // check
        assertEquals(WeightUnit.GRAM, w1.getUnit());
        assertEquals(value1, w1.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.GRAM, w2.getUnit());
        assertEquals(value2, w2.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.MILLIGRAM, result.getUnit());
        assertEquals((value1 - value2) * MILLIGRAMS_PER_GRAM, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a primitive value updates the instance.
     */
    @Test
    void subtract_whenDoubleValueAndUnit_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var w1 = new Weight(value1, WeightUnit.GRAM);

        w1.subtract(value2, WeightUnit.GRAM);

        // check
        assertEquals(WeightUnit.GRAM, w1.getUnit());
        assertEquals(value1 - value2, w1.getValue().doubleValue(),  ERROR);
    }

    /**
     * Checks that subtracting a BigDecimal value updates the instance.
     */
    @Test
    void subtract_whenBigDecimalValueAndUnit_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var w1 = new Weight(value1, WeightUnit.GRAM);

        w1.subtract(new BigDecimal(value2), WeightUnit.GRAM);

        // check
        assertEquals(WeightUnit.GRAM, w1.getUnit());
        assertEquals(value1 - value2, w1.getValue().doubleValue(),  ERROR);
    }

    /**
     * Checks that subtracting a weight updates the instance and leaves the operand unchanged.
     */
    @Test
    void subtract_whenWeight_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var w1 = new Weight(value1, WeightUnit.GRAM);
        final var w2 = new Weight(value2, WeightUnit.GRAM);

        w1.subtract(w2);

        // check
        assertEquals(WeightUnit.GRAM, w1.getUnit());
        assertEquals(value1 - value2, w1.getValue().doubleValue(),  ERROR);

        assertEquals(WeightUnit.GRAM, w2.getUnit());
        assertEquals(value2, w2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that subtracting a weight stores the difference in the result and leaves both operands unchanged.
     */
    @Test
    void subtract_whenWeightAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var w1 = new Weight(value1, WeightUnit.GRAM);
        final var w2 = new Weight(value2, WeightUnit.GRAM);

        final var result = new Weight(0.0, WeightUnit.MILLIGRAM);
        w1.subtract(w2, result);

        // check
        assertEquals(WeightUnit.GRAM, w1.getUnit());
        assertEquals(value1, w1.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.GRAM, w2.getUnit());
        assertEquals(value2, w2.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.MILLIGRAM, result.getUnit());
        assertEquals((value1 - value2) * MILLIGRAMS_PER_GRAM, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a new weight with the difference of two weights is returned in the result unit.
     */
    @Test
    void subtractAndReturnNew_whenTwoWeightsAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var w1 = new Weight(value1, WeightUnit.GRAM);
        final var w2 = new Weight(value2, WeightUnit.GRAM);

        final var result = Weight.subtractAndReturnNew(w1, w2, WeightUnit.MILLIGRAM);

        // check
        assertEquals(WeightUnit.GRAM, w1.getUnit());
        assertEquals(value1, w1.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.GRAM, w2.getUnit());
        assertEquals(value2, w2.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.MILLIGRAM, result.getUnit());
        assertEquals((value1 - value2) * MILLIGRAMS_PER_GRAM, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a primitive value returns a new weight in the result unit.
     */
    @Test
    void subtractAndReturnNew_whenDoubleValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var w1 = new Weight(value1, WeightUnit.GRAM);

        final var result = w1.subtractAndReturnNew(value2, WeightUnit.GRAM, WeightUnit.MILLIGRAM);

        // check
        assertEquals(WeightUnit.GRAM, w1.getUnit());
        assertEquals(value1, w1.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.MILLIGRAM, result.getUnit());
        assertEquals((value1 - value2) * MILLIGRAMS_PER_GRAM, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a BigDecimal value returns a new weight in the result unit.
     */
    @Test
    void subtractAndReturnNew_whenBigDecimalValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var w1 = new Weight(value1, WeightUnit.GRAM);

        final var result = w1.subtractAndReturnNew(new BigDecimal(value2),
                WeightUnit.GRAM, WeightUnit.MILLIGRAM);

        // check
        assertEquals(WeightUnit.GRAM, w1.getUnit());
        assertEquals(value1, w1.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.MILLIGRAM, result.getUnit());
        assertEquals((value1 - value2) * MILLIGRAMS_PER_GRAM, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a weight returns a new weight in the result unit.
     */
    @Test
    void subtractAndReturnNew_whenWeightAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var w1 = new Weight(value1, WeightUnit.GRAM);
        final var w2 = new Weight(value2, WeightUnit.GRAM);

        final var result = w1.subtractAndReturnNew(w2, WeightUnit.MILLIGRAM);

        // check
        assertEquals(WeightUnit.GRAM, w1.getUnit());
        assertEquals(value1, w1.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.GRAM, w2.getUnit());
        assertEquals(value2, w2.getValue().doubleValue(), 0.0);

        assertEquals(WeightUnit.MILLIGRAM, result.getUnit());
        assertEquals((value1 - value2) * MILLIGRAMS_PER_GRAM, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a weight is equal to its deserialized copy.
     */
    @Test
    void serializeDeserialize_whenSerialized_returnsEqualInstance() throws IOException, ClassNotFoundException {
        final var value = new Random().nextDouble();
        final var w1 = new Weight(value, WeightUnit.GRAM);

        final var bytes = SerializationHelper.serialize(w1);
        final var w2 = SerializationHelper.deserialize(bytes);

        assertEquals(w1, w2);
        assertNotSame(w1, w2);
    }
}
