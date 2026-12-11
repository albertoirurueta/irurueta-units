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
 * Unit tests for {@link Volume}.
 */
class VolumeTest {

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Number of liters in one cubic meter.
     */
    private static final double LITERS_PER_CUBIC_METER = 1000.0;

    /**
     * Number of cubic centimeters in one liter.
     */
    private static final double CUBIC_CENTIMETERS_PER_LITER = 1000.0;

    /**
     * Volume value used to build instances in constructor tests.
     */
    private static final int VOLUME_VALUE = 123;

    /**
     * Value used when replacing the value of an existing volume.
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
        final var v = new Volume();

        assertNull(v.getValue());
        assertNull(v.getUnit());
    }

    /**
     * Checks that the constructor stores the provided value and unit.
     */
    @Test
    void constructor_whenValueAndUnit_storesValueAndUnit() {
        final var v = new Volume(VOLUME_VALUE, VolumeUnit.CUBIC_METER);

        assertEquals(VOLUME_VALUE, v.getValue());
        assertEquals(VolumeUnit.CUBIC_METER, v.getUnit());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void constructor_whenNullValue_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Volume(null, VolumeUnit.CUBIC_METER));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void constructor_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Volume(VOLUME_VALUE, null));
    }

    /**
     * Checks that volumes with the same value and unit are equal.
     */
    @Test
    void equals_whenSameValueAndUnit_returnsTrue() {
        final var value = new Random().nextDouble();
        final var v1 = new Volume(value, VolumeUnit.LITER);
        final var v2 = new Volume(value, VolumeUnit.LITER);

        //noinspection EqualsWithItself
        assertEquals(v1, v1);
        assertEquals(v1, v2);
    }

    /**
     * Checks that volumes with a different value or unit are not equal.
     */
    @Test
    void equals_whenDifferentValueOrUnit_returnsFalse() {
        final var value = new Random().nextDouble();
        final var v1 = new Volume(value, VolumeUnit.LITER);
        final var v3 = new Volume(value + 1.0, VolumeUnit.LITER);
        final var v4 = new Volume(value, VolumeUnit.CUBIC_METER);

        assertNotEquals(v1, v3);
        assertNotEquals(v1, v4);
    }

    /**
     * Checks that a volume is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var value = new Random().nextDouble();
        final var v1 = new Volume(value, VolumeUnit.LITER);

        assertNotEquals(null, v1);
        assertNotEquals(v1, new Object());
    }

    /**
     * Checks that equal volumes have the same hash code.
     */
    @Test
    void hashCode_whenEqualVolumes_returnsSameHashCode() {
        final var value = new Random().nextDouble();
        final var v1 = new Volume(value, VolumeUnit.LITER);
        final var v2 = new Volume(value, VolumeUnit.LITER);

        assertEquals(v1.hashCode(), v1.hashCode());
        assertEquals(v1.hashCode(), v2.hashCode());
    }

    /**
     * Checks that volumes with a different value or unit have different hash codes.
     */
    @Test
    void hashCode_whenDifferentValueOrUnit_returnsDifferentHashCode() {
        final var value = new Random().nextDouble();
        final var v1 = new Volume(value, VolumeUnit.LITER);
        final var v3 = new Volume(value + 1.0, VolumeUnit.LITER);
        final var v4 = new Volume(value, VolumeUnit.CUBIC_METER);

        assertNotEquals(v1.hashCode(), v3.hashCode());
        assertNotEquals(v1.hashCode(), v4.hashCode());
    }

    /**
     * Checks that equality with tolerance holds for equivalent volumes within the tolerance.
     */
    @Test
    void equals_whenWithinTolerance_returnsTrue() {
        final var value = new Random().nextDouble();
        final var v1 = new Volume(value, VolumeUnit.LITER);
        final var v2 = new Volume(value, VolumeUnit.LITER);
        final var v3 = new Volume(value + TOLERANCE_FRACTION * ERROR, VolumeUnit.LITER);
        final var v5 = new Volume(value * CUBIC_CENTIMETERS_PER_LITER, VolumeUnit.CUBIC_CENTIMETER);

        assertTrue(v1.equals(v1, 0.0));
        assertTrue(v1.equals(v2, 0.0));
        assertTrue(v1.equals(v3, ERROR));
        assertTrue(v1.equals(v5, ERROR));
    }

    /**
     * Checks that equality with tolerance fails when values differ more than the tolerance or units differ.
     */
    @Test
    void equals_whenOutsideTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var v1 = new Volume(value, VolumeUnit.LITER);
        final var v3 = new Volume(value + TOLERANCE_FRACTION * ERROR, VolumeUnit.LITER);
        final var v4 = new Volume(value, VolumeUnit.CUBIC_CENTIMETER);

        assertFalse(v1.equals(v3, 0.0));
        assertFalse(v1.equals(v4, ERROR));
    }

    /**
     * Checks that equality with tolerance returns false for a null volume.
     */
    @Test
    void equals_whenNullAndTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var v1 = new Volume(value, VolumeUnit.LITER);

        assertFalse(v1.equals(null, ERROR));
    }

    /**
     * Checks that the value provided at construction is returned.
     */
    @Test
    void getValue_whenCreated_returnsInitialValue() {
        final var v = new Volume(1.0, VolumeUnit.LITER);

        assertEquals(1.0, v.getValue());
    }

    /**
     * Checks that a valid value replaces the current one.
     */
    @Test
    void setValue_whenValidValue_updatesValue() {
        final var v = new Volume(1.0, VolumeUnit.LITER);

        v.setValue(NEW_VALUE);

        assertEquals(NEW_VALUE, v.getValue());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void setValue_whenNullValue_throwsIllegalArgumentException() {
        final var v = new Volume(1.0, VolumeUnit.LITER);

        assertThrows(IllegalArgumentException.class, () -> v.setValue(null));
    }

    /**
     * Checks that the unit provided at construction is returned.
     */
    @Test
    void getUnit_whenCreated_returnsInitialUnit() {
        final var v = new Volume(1.0, VolumeUnit.LITER);

        assertEquals(VolumeUnit.LITER, v.getUnit());
    }

    /**
     * Checks that a valid unit replaces the current one.
     */
    @Test
    void setUnit_whenValidUnit_updatesUnit() {
        final var v = new Volume(1.0, VolumeUnit.LITER);

        v.setUnit(VolumeUnit.CUBIC_METER);

        assertEquals(VolumeUnit.CUBIC_METER, v.getUnit());
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void setUnit_whenNullUnit_throwsIllegalArgumentException() {
        final var v = new Volume(1.0, VolumeUnit.LITER);

        assertThrows(IllegalArgumentException.class, () -> v.setUnit(null));
    }

    /**
     * Checks that two double values are added and expressed in the result unit.
     */
    @Test
    void add_whenTwoDoublesAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Volume.add(value1, VolumeUnit.CUBIC_METER, value2, VolumeUnit.CUBIC_METER, VolumeUnit.LITER);

        // check
        assertEquals((value1 + value2) * LITERS_PER_CUBIC_METER, result, ERROR);
    }

    /**
     * Checks that two BigDecimal values are added and expressed in the result unit.
     */
    @Test
    void add_whenTwoBigDecimalsAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Volume.add(new BigDecimal(value1), VolumeUnit.CUBIC_METER, new BigDecimal(value2),
                VolumeUnit.CUBIC_METER, VolumeUnit.LITER);

        // check
        assertEquals((value1 + value2) * LITERS_PER_CUBIC_METER, result.doubleValue(), ERROR);
    }

    /**
     * Checks that two volumes are added into a result volume leaving the operands unchanged.
     */
    @Test
    void add_whenTwoVolumesAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var v1 = new Volume(value1, VolumeUnit.CUBIC_METER);
        final var v2 = new Volume(value2, VolumeUnit.CUBIC_METER);

        final var result = new Volume(0.0, VolumeUnit.LITER);
        Volume.add(v1, v2, result);

        // check
        assertEquals(VolumeUnit.CUBIC_METER, v1.getUnit());
        assertEquals(value1, v1.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.CUBIC_METER, v2.getUnit());
        assertEquals(value2, v2.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.LITER, result.getUnit());
        assertEquals((value1 + value2) * LITERS_PER_CUBIC_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that two volumes are added into a new volume in the result unit.
     */
    @Test
    void addAndReturnNew_whenTwoVolumesAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var v1 = new Volume(value1, VolumeUnit.CUBIC_METER);
        final var v2 = new Volume(value2, VolumeUnit.CUBIC_METER);

        final var result = Volume.addAndReturnNew(v1, v2, VolumeUnit.LITER);

        // check
        assertEquals(VolumeUnit.CUBIC_METER, v1.getUnit());
        assertEquals(value1, v1.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.CUBIC_METER, v2.getUnit());
        assertEquals(value2, v2.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.LITER, result.getUnit());
        assertEquals((value1 + value2) * LITERS_PER_CUBIC_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a double value is added to the instance returning a new volume.
     */
    @Test
    void addAndReturnNew_whenDoubleValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var v1 = new Volume(value1, VolumeUnit.CUBIC_METER);

        final var result = v1.addAndReturnNew(value2, VolumeUnit.CUBIC_METER, VolumeUnit.LITER);

        // check
        assertEquals(VolumeUnit.CUBIC_METER, v1.getUnit());
        assertEquals(value1, v1.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.LITER, result.getUnit());
        assertEquals((value1 + value2) * LITERS_PER_CUBIC_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is added to the instance returning a new volume.
     */
    @Test
    void addAndReturnNew_whenBigDecimalValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var v1 = new Volume(value1, VolumeUnit.CUBIC_METER);

        final var result = v1.addAndReturnNew(new BigDecimal(value2), VolumeUnit.CUBIC_METER, VolumeUnit.LITER);

        // check
        assertEquals(VolumeUnit.CUBIC_METER, v1.getUnit());
        assertEquals(value1, v1.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.LITER, result.getUnit());
        assertEquals((value1 + value2) * LITERS_PER_CUBIC_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a volume is added to the instance returning a new volume in the result unit.
     */
    @Test
    void addAndReturnNew_whenVolumeAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var v1 = new Volume(value1, VolumeUnit.CUBIC_METER);
        final var v2 = new Volume(value2, VolumeUnit.CUBIC_METER);

        final var result = v1.addAndReturnNew(v2, VolumeUnit.LITER);

        // check
        assertEquals(VolumeUnit.CUBIC_METER, v1.getUnit());
        assertEquals(value1, v1.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.CUBIC_METER, v2.getUnit());
        assertEquals(value2, v2.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.LITER, result.getUnit());
        assertEquals((value1 + value2) * LITERS_PER_CUBIC_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a double value is added to the instance.
     */
    @Test
    void add_whenDoubleValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var v1 = new Volume(value1, VolumeUnit.CUBIC_METER);

        v1.add(value2, VolumeUnit.CUBIC_METER);

        // check
        assertEquals(VolumeUnit.CUBIC_METER, v1.getUnit());
        assertEquals(value1 + value2, v1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is added to the instance.
     */
    @Test
    void add_whenBigDecimalValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var v1 = new Volume(value1, VolumeUnit.LITER);

        v1.add(new BigDecimal(value2), VolumeUnit.LITER);

        // check
        assertEquals(VolumeUnit.LITER, v1.getUnit());
        assertEquals(value1 + value2, v1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a volume is added to the instance leaving the operand unchanged.
     */
    @Test
    void add_whenVolume_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var v1 = new Volume(value1, VolumeUnit.CUBIC_METER);
        final var v2 = new Volume(value2, VolumeUnit.CUBIC_METER);

        v1.add(v2);

        // check
        assertEquals(VolumeUnit.CUBIC_METER, v1.getUnit());
        assertEquals(value1 + value2, v1.getValue().doubleValue(), ERROR);

        assertEquals(VolumeUnit.CUBIC_METER, v2.getUnit());
        assertEquals(value2, v2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that a volume is added to the instance and the sum stored in a result volume.
     */
    @Test
    void add_whenVolumeAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var v1 = new Volume(value1, VolumeUnit.CUBIC_METER);
        final var v2 = new Volume(value2, VolumeUnit.CUBIC_METER);

        final var result = new Volume(0.0, VolumeUnit.LITER);
        v1.add(v2, result);

        // check
        assertEquals(VolumeUnit.CUBIC_METER, v1.getUnit());
        assertEquals(value1, v1.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.CUBIC_METER, v2.getUnit());
        assertEquals(value2, v2.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.LITER, result.getUnit());
        assertEquals((value1 + value2) * LITERS_PER_CUBIC_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that two double values are subtracted and expressed in the result unit.
     */
    @Test
    void subtract_whenTwoDoublesAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Volume.subtract(value1, VolumeUnit.CUBIC_METER, value2, VolumeUnit.CUBIC_METER,
                VolumeUnit.LITER);

        // check
        assertEquals((value1 - value2) * LITERS_PER_CUBIC_METER, result, ERROR);
    }

    /**
     * Checks that two BigDecimal values are subtracted and expressed in the result unit.
     */
    @Test
    void subtract_whenTwoBigDecimalsAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Volume.subtract(new BigDecimal(value1), VolumeUnit.CUBIC_METER, new BigDecimal(value2),
                VolumeUnit.CUBIC_METER, VolumeUnit.LITER);

        // check
        assertEquals((value1 - value2) * LITERS_PER_CUBIC_METER, result.doubleValue(), ERROR);
    }

    /**
     * Checks that two volumes are subtracted into a result volume leaving the operands unchanged.
     */
    @Test
    void subtract_whenTwoVolumesAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var v1 = new Volume(value1, VolumeUnit.CUBIC_METER);
        final var v2 = new Volume(value2, VolumeUnit.CUBIC_METER);

        final var result = new Volume(0.0, VolumeUnit.LITER);
        Volume.subtract(v1, v2, result);

        // check
        assertEquals(VolumeUnit.CUBIC_METER, v1.getUnit());
        assertEquals(value1, v1.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.CUBIC_METER, v2.getUnit());
        assertEquals(value2, v2.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.LITER, result.getUnit());
        assertEquals((value1 - value2) * LITERS_PER_CUBIC_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that two volumes are subtracted into a new volume in the result unit.
     */
    @Test
    void subtractAndReturnNew_whenTwoVolumesAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var v1 = new Volume(value1, VolumeUnit.CUBIC_METER);
        final var v2 = new Volume(value2, VolumeUnit.CUBIC_METER);

        final var result = Volume.subtractAndReturnNew(v1, v2, VolumeUnit.LITER);

        // check
        assertEquals(VolumeUnit.CUBIC_METER, v1.getUnit());
        assertEquals(value1, v1.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.CUBIC_METER, v2.getUnit());
        assertEquals(value2, v2.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.LITER, result.getUnit());
        assertEquals((value1 - value2) * LITERS_PER_CUBIC_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a double value is subtracted from the instance returning a new volume.
     */
    @Test
    void subtractAndReturnNew_whenDoubleValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var v1 = new Volume(value1, VolumeUnit.CUBIC_METER);

        final var result = v1.subtractAndReturnNew(value2, VolumeUnit.CUBIC_METER, VolumeUnit.LITER);

        // check
        assertEquals(VolumeUnit.CUBIC_METER, v1.getUnit());
        assertEquals(value1, v1.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.LITER, result.getUnit());
        assertEquals((value1 - value2) * LITERS_PER_CUBIC_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is subtracted from the instance returning a new volume.
     */
    @Test
    void subtractAndReturnNew_whenBigDecimalValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var v1 = new Volume(value1, VolumeUnit.CUBIC_METER);

        final var result = v1.subtractAndReturnNew(new BigDecimal(value2), VolumeUnit.CUBIC_METER, VolumeUnit.LITER);

        // check
        assertEquals(VolumeUnit.CUBIC_METER, v1.getUnit());
        assertEquals(value1, v1.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.LITER, result.getUnit());
        assertEquals((value1 - value2) * LITERS_PER_CUBIC_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a volume is subtracted from the instance returning a new volume in the result unit.
     */
    @Test
    void subtractAndReturnNew_whenVolumeAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var v1 = new Volume(value1, VolumeUnit.CUBIC_METER);
        final var v2 = new Volume(value2, VolumeUnit.CUBIC_METER);

        final var result = v1.subtractAndReturnNew(v2, VolumeUnit.LITER);

        // check
        assertEquals(VolumeUnit.CUBIC_METER, v1.getUnit());
        assertEquals(value1, v1.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.CUBIC_METER, v2.getUnit());
        assertEquals(value2, v2.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.LITER, result.getUnit());
        assertEquals((value1 - value2) * LITERS_PER_CUBIC_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a double value is subtracted from the instance.
     */
    @Test
    void subtract_whenDoubleValueAndUnit_subtractsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var v1 = new Volume(value1, VolumeUnit.CUBIC_METER);

        v1.subtract(value2, VolumeUnit.CUBIC_METER);

        // check
        assertEquals(VolumeUnit.CUBIC_METER, v1.getUnit());
        assertEquals(value1 - value2, v1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is subtracted from the instance.
     */
    @Test
    void subtract_whenBigDecimalValueAndUnit_subtractsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var v1 = new Volume(value1, VolumeUnit.LITER);

        v1.subtract(new BigDecimal(value2), VolumeUnit.LITER);

        // check
        assertEquals(VolumeUnit.LITER, v1.getUnit());
        assertEquals(value1 - value2, v1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a volume is subtracted from the instance leaving the operand unchanged.
     */
    @Test
    void subtract_whenVolume_subtractsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var v1 = new Volume(value1, VolumeUnit.CUBIC_METER);
        final var v2 = new Volume(value2, VolumeUnit.CUBIC_METER);

        v1.subtract(v2);

        // check
        assertEquals(VolumeUnit.CUBIC_METER, v1.getUnit());
        assertEquals(value1 - value2, v1.getValue().doubleValue(), ERROR);

        assertEquals(VolumeUnit.CUBIC_METER, v2.getUnit());
        assertEquals(value2, v2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that a volume is subtracted from the instance and the difference stored in a result volume.
     */
    @Test
    void subtract_whenVolumeAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var v1 = new Volume(value1, VolumeUnit.CUBIC_METER);
        final var v2 = new Volume(value2, VolumeUnit.CUBIC_METER);

        final var result = new Volume(0.0, VolumeUnit.LITER);
        v1.subtract(v2, result);

        // check
        assertEquals(VolumeUnit.CUBIC_METER, v1.getUnit());
        assertEquals(value1, v1.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.CUBIC_METER, v2.getUnit());
        assertEquals(value2, v2.getValue().doubleValue(), 0.0);

        assertEquals(VolumeUnit.LITER, result.getUnit());
        assertEquals((value1 - value2) * LITERS_PER_CUBIC_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a volume survives a serialization round trip.
     */
    @Test
    void serializeDeserialize_whenSerialized_returnsEqualInstance() throws IOException, ClassNotFoundException {
        final var value = new Random().nextDouble();
        final var v1 = new Volume(value, VolumeUnit.LITER);

        final var bytes = SerializationHelper.serialize(v1);
        final var v2 = SerializationHelper.deserialize(bytes);

        assertEquals(v1, v2);
        assertNotSame(v1, v2);
    }
}
