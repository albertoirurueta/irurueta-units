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
 * Unit tests for {@link MagneticFluxDensity}.
 */
class MagneticFluxDensityTest {

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Number of teslas in one kilotesla.
     */
    private static final double TESLAS_PER_KILOTESLA = 1000.0;

    /**
     * Magnetic flux density value used to build instances in constructor tests.
     */
    private static final int FLUX_DENSITY_VALUE = 1000;

    /**
     * Value used when replacing the value of an existing magnetic flux density.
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
        final var b = new MagneticFluxDensity();

        assertNull(b.getValue());
        assertNull(b.getUnit());
    }

    /**
     * Checks that the constructor stores the provided value and unit.
     */
    @Test
    void constructor_whenValueAndUnit_storesValueAndUnit() {
        final var b = new MagneticFluxDensity(FLUX_DENSITY_VALUE, MagneticFluxDensityUnit.TESLA);

        assertEquals(FLUX_DENSITY_VALUE, b.getValue());
        assertEquals(MagneticFluxDensityUnit.TESLA, b.getUnit());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void constructor_whenNullValue_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new MagneticFluxDensity(null,
                MagneticFluxDensityUnit.GIGATESLA));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void constructor_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new MagneticFluxDensity(FLUX_DENSITY_VALUE, null));
    }

    /**
     * Checks that instances with the same value and unit are equal.
     */
    @Test
    void equals_whenSameValueAndUnit_returnsTrue() {
        final var value = new Random().nextDouble();
        final var b1 = new MagneticFluxDensity(value, MagneticFluxDensityUnit.TESLA);
        final var b2 = new MagneticFluxDensity(value, MagneticFluxDensityUnit.TESLA);

        assertEquals(b1, b2);
    }

    /**
     * Checks that instances with a different value or unit are not equal.
     */
    @Test
    void equals_whenDifferentValueOrUnit_returnsFalse() {
        final var value = new Random().nextDouble();
        final var b1 = new MagneticFluxDensity(value, MagneticFluxDensityUnit.TESLA);
        final var b3 = new MagneticFluxDensity(value + 1.0, MagneticFluxDensityUnit.TESLA);
        final var b4 = new MagneticFluxDensity(value, MagneticFluxDensityUnit.NANOTESLA);

        assertNotEquals(b1, b3);
        assertNotEquals(b1, b4);
    }

    /**
     * Checks that an instance is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var value = new Random().nextDouble();
        final var b1 = new MagneticFluxDensity(value, MagneticFluxDensityUnit.TESLA);

        assertNotEquals(null, b1);
        assertNotEquals(b1, new Object());
    }

    /**
     * Checks that equal instances have the same hash code.
     */
    @Test
    void hashCode_whenEqualInstances_returnsSameHashCode() {
        final var value = new Random().nextDouble();
        final var b1 = new MagneticFluxDensity(value, MagneticFluxDensityUnit.TESLA);
        final var b2 = new MagneticFluxDensity(value, MagneticFluxDensityUnit.TESLA);

        assertEquals(b1.hashCode(), b1.hashCode());
        assertEquals(b1.hashCode(), b2.hashCode());
    }

    /**
     * Checks that instances with a different value or unit have different hash codes.
     */
    @Test
    void hashCode_whenDifferentValueOrUnit_returnsDifferentHashCode() {
        final var value = new Random().nextDouble();
        final var b1 = new MagneticFluxDensity(value, MagneticFluxDensityUnit.TESLA);
        final var b3 = new MagneticFluxDensity(value + 1.0, MagneticFluxDensityUnit.TESLA);
        final var b4 = new MagneticFluxDensity(value, MagneticFluxDensityUnit.NANOTESLA);

        assertNotEquals(b1.hashCode(), b3.hashCode());
        assertNotEquals(b1.hashCode(), b4.hashCode());
    }

    /**
     * Checks that instances within the tolerance are equal.
     */
    @Test
    void equals_whenWithinTolerance_returnsTrue() {
        final var value = new Random().nextDouble();
        final var b1 = new MagneticFluxDensity(value, MagneticFluxDensityUnit.KILOTESLA);
        final var b2 = new MagneticFluxDensity(value, MagneticFluxDensityUnit.KILOTESLA);
        final var b3 = new MagneticFluxDensity(value + TOLERANCE_FRACTION * ERROR, MagneticFluxDensityUnit.KILOTESLA);
        final var b5 = new MagneticFluxDensity(value * TESLAS_PER_KILOTESLA, MagneticFluxDensityUnit.TESLA);

        assertTrue(b1.equals(b1, 0.0));
        assertTrue(b1.equals(b2, 0.0));
        assertTrue(b1.equals(b3, ERROR));
        assertTrue(b1.equals(b5, ERROR));
    }

    /**
     * Checks that instances outside the tolerance or with different units are not equal.
     */
    @Test
    void equals_whenOutsideTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var b1 = new MagneticFluxDensity(value, MagneticFluxDensityUnit.KILOTESLA);
        final var b3 = new MagneticFluxDensity(value + TOLERANCE_FRACTION * ERROR, MagneticFluxDensityUnit.KILOTESLA);
        final var b4 = new MagneticFluxDensity(value, MagneticFluxDensityUnit.TESLA);

        assertFalse(b1.equals(b3, 0.0));
        assertFalse(b1.equals(b4, ERROR));
    }

    /**
     * Checks that a null instance is never equal within a tolerance.
     */
    @Test
    void equals_whenNullAndTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var b1 = new MagneticFluxDensity(value, MagneticFluxDensityUnit.KILOTESLA);

        assertFalse(b1.equals(null, ERROR));
    }

    /**
     * Checks that the value provided at creation is returned.
     */
    @Test
    void getValue_whenCreated_returnsInitialValue() {
        final var b = new MagneticFluxDensity(1, MagneticFluxDensityUnit.TESLA);

        assertEquals(1, b.getValue());
    }

    /**
     * Checks that a valid value replaces the current one.
     */
    @Test
    void setValue_whenValidValue_updatesValue() {
        final var b = new MagneticFluxDensity(1, MagneticFluxDensityUnit.TESLA);

        b.setValue(NEW_VALUE);

        assertEquals(NEW_VALUE, b.getValue());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void setValue_whenNullValue_throwsIllegalArgumentException() {
        final var b = new MagneticFluxDensity(1, MagneticFluxDensityUnit.TESLA);

        assertThrows(IllegalArgumentException.class, () -> b.setValue(null));
    }

    /**
     * Checks that the unit provided at creation is returned.
     */
    @Test
    void getUnit_whenCreated_returnsInitialUnit() {
        final var b = new MagneticFluxDensity(1, MagneticFluxDensityUnit.TESLA);

        assertEquals(MagneticFluxDensityUnit.TESLA, b.getUnit());
    }

    /**
     * Checks that a valid unit replaces the current one.
     */
    @Test
    void setUnit_whenValidUnit_updatesUnit() {
        final var b = new MagneticFluxDensity(1, MagneticFluxDensityUnit.TESLA);

        b.setUnit(MagneticFluxDensityUnit.TESLA);

        assertEquals(MagneticFluxDensityUnit.TESLA, b.getUnit());
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void setUnit_whenNullUnit_throwsIllegalArgumentException() {
        final var b = new MagneticFluxDensity(1, MagneticFluxDensityUnit.TESLA);

        assertThrows(IllegalArgumentException.class, () -> b.setUnit(null));
    }

    /**
     * Checks that two primitive values are added and returned in the result unit.
     */
    @Test
    void add_whenTwoDoublesAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = MagneticFluxDensity.add(
                value1, MagneticFluxDensityUnit.KILOTESLA,
                value2, MagneticFluxDensityUnit.KILOTESLA,
                MagneticFluxDensityUnit.TESLA);

        // check
        assertEquals((value1 + value2) * TESLAS_PER_KILOTESLA, result, ERROR);
    }

    /**
     * Checks that two BigDecimal values are added and returned in the result unit.
     */
    @Test
    void add_whenTwoBigDecimalsAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = MagneticFluxDensity.add(new BigDecimal(value1), MagneticFluxDensityUnit.KILOTESLA,
                new BigDecimal(value2), MagneticFluxDensityUnit.KILOTESLA, MagneticFluxDensityUnit.TESLA);

        // check
        assertEquals((value1 + value2) * TESLAS_PER_KILOTESLA, result.doubleValue(), ERROR);
    }

    /**
     * Checks that two measurements are added and the sum is stored in the result.
     */
    @Test
    void add_whenTwoMeasurementsAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var b1 = new MagneticFluxDensity(value1, MagneticFluxDensityUnit.KILOTESLA);
        final var b2 = new MagneticFluxDensity(value2, MagneticFluxDensityUnit.KILOTESLA);

        final var result = new MagneticFluxDensity(0.0, MagneticFluxDensityUnit.TESLA);
        MagneticFluxDensity.add(b1, b2, result);

        // check
        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b1.getUnit());
        assertEquals(value1, b1.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b2.getUnit());
        assertEquals(value2, b2.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.TESLA, result.getUnit());
        assertEquals((value1 + value2) * TESLAS_PER_KILOTESLA, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a primitive value is added to the instance.
     */
    @Test
    void add_whenDoubleValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var b1 = new MagneticFluxDensity(value1, MagneticFluxDensityUnit.TESLA);

        b1.add(value2, MagneticFluxDensityUnit.TESLA);

        // check
        assertEquals(MagneticFluxDensityUnit.TESLA, b1.getUnit());
        assertEquals(value1 + value2, b1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is added to the instance.
     */
    @Test
    void add_whenBigDecimalValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var b1 = new MagneticFluxDensity(value1, MagneticFluxDensityUnit.TESLA);

        b1.add(new BigDecimal(value2), MagneticFluxDensityUnit.TESLA);

        // check
        assertEquals(MagneticFluxDensityUnit.TESLA, b1.getUnit());
        assertEquals(value1 + value2, b1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a measurement is added to the instance.
     */
    @Test
    void add_whenMeasurement_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var b1 = new MagneticFluxDensity(value1, MagneticFluxDensityUnit.TESLA);
        final var b2 = new MagneticFluxDensity(value2, MagneticFluxDensityUnit.TESLA);

        b1.add(b2);

        // check
        assertEquals(MagneticFluxDensityUnit.TESLA, b1.getUnit());
        assertEquals(value1 + value2, b1.getValue().doubleValue(), ERROR);

        assertEquals(MagneticFluxDensityUnit.TESLA, b2.getUnit());
        assertEquals(value2, b2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that the instance and a measurement are added and the sum is stored in the result.
     */
    @Test
    void add_whenMeasurementAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var b1 = new MagneticFluxDensity(value1, MagneticFluxDensityUnit.KILOTESLA);
        final var b2 = new MagneticFluxDensity(value2, MagneticFluxDensityUnit.KILOTESLA);

        final var result = new MagneticFluxDensity(0.0, MagneticFluxDensityUnit.TESLA);
        b1.add(b2, result);

        // check
        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b1.getUnit());
        assertEquals(value1, b1.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b2.getUnit());
        assertEquals(value2, b2.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.TESLA, result.getUnit());
        assertEquals((value1 + value2) * TESLAS_PER_KILOTESLA, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that two measurements are added into a new measurement in the result unit.
     */
    @Test
    void addAndReturnNew_whenTwoMeasurementsAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var b1 = new MagneticFluxDensity(value1, MagneticFluxDensityUnit.KILOTESLA);
        final var b2 = new MagneticFluxDensity(value2, MagneticFluxDensityUnit.KILOTESLA);

        final var result = MagneticFluxDensity.addAndReturnNew(b1, b2, MagneticFluxDensityUnit.TESLA);

        // check
        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b1.getUnit());
        assertEquals(value1, b1.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b2.getUnit());
        assertEquals(value2, b2.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.TESLA, result.getUnit());
        assertEquals((value1 + value2) * TESLAS_PER_KILOTESLA, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a primitive value is added to the instance into a new measurement.
     */
    @Test
    void addAndReturnNew_whenDoubleValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var b1 = new MagneticFluxDensity(value1, MagneticFluxDensityUnit.KILOTESLA);

        final var result = b1.addAndReturnNew(value2, MagneticFluxDensityUnit.KILOTESLA, MagneticFluxDensityUnit.TESLA);

        // check
        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b1.getUnit());
        assertEquals(value1, b1.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.TESLA, result.getUnit());
        assertEquals((value1 + value2) * TESLAS_PER_KILOTESLA, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is added to the instance into a new measurement.
     */
    @Test
    void addAndReturnNew_whenBigDecimalValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var b1 = new MagneticFluxDensity(value1, MagneticFluxDensityUnit.KILOTESLA);

        final var result = b1.addAndReturnNew(new BigDecimal(value2), MagneticFluxDensityUnit.KILOTESLA,
                MagneticFluxDensityUnit.TESLA);

        // check
        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b1.getUnit());
        assertEquals(value1, b1.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.TESLA, result.getUnit());
        assertEquals((value1 + value2) * TESLAS_PER_KILOTESLA, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a measurement is added to the instance into a new measurement.
     */
    @Test
    void addAndReturnNew_whenMeasurementAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var b1 = new MagneticFluxDensity(value1, MagneticFluxDensityUnit.KILOTESLA);
        final var b2 = new MagneticFluxDensity(value2, MagneticFluxDensityUnit.KILOTESLA);

        final var result = b1.addAndReturnNew(b2, MagneticFluxDensityUnit.TESLA);

        // check
        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b1.getUnit());
        assertEquals(value1, b1.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b2.getUnit());
        assertEquals(value2, b2.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.TESLA, result.getUnit());
        assertEquals((value1 + value2) * TESLAS_PER_KILOTESLA, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that two primitive values are subtracted and returned in the result unit.
     */
    @Test
    void subtract_whenTwoDoublesAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = MagneticFluxDensity.subtract(value1, MagneticFluxDensityUnit.KILOTESLA,
                value2, MagneticFluxDensityUnit.KILOTESLA, MagneticFluxDensityUnit.TESLA);

        // check
        assertEquals((value1 - value2) * TESLAS_PER_KILOTESLA, result, ERROR);
    }

    /**
     * Checks that two BigDecimal values are subtracted and returned in the result unit.
     */
    @Test
    void subtract_whenTwoBigDecimalsAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = MagneticFluxDensity.subtract(new BigDecimal(value1), MagneticFluxDensityUnit.KILOTESLA,
                new BigDecimal(value2), MagneticFluxDensityUnit.KILOTESLA, MagneticFluxDensityUnit.TESLA);

        // check
        assertEquals((value1 - value2) * TESLAS_PER_KILOTESLA, result.doubleValue(), ERROR);
    }

    /**
     * Checks that two measurements are subtracted and the difference is stored in the result.
     */
    @Test
    void subtract_whenTwoMeasurementsAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var b1 = new MagneticFluxDensity(value1, MagneticFluxDensityUnit.KILOTESLA);
        final var b2 = new MagneticFluxDensity(value2, MagneticFluxDensityUnit.KILOTESLA);

        final var result = new MagneticFluxDensity(0.0, MagneticFluxDensityUnit.TESLA);
        MagneticFluxDensity.subtract(b1, b2, result);

        // check
        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b1.getUnit());
        assertEquals(value1, b1.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b2.getUnit());
        assertEquals(value2, b2.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.TESLA, result.getUnit());
        assertEquals((value1 - value2) * TESLAS_PER_KILOTESLA, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a primitive value is subtracted from the instance.
     */
    @Test
    void subtract_whenDoubleValueAndUnit_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var b1 = new MagneticFluxDensity(value1, MagneticFluxDensityUnit.TESLA);

        b1.subtract(value2, MagneticFluxDensityUnit.TESLA);

        // check
        assertEquals(MagneticFluxDensityUnit.TESLA, b1.getUnit());
        assertEquals(value1 - value2, b1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is subtracted from the instance.
     */
    @Test
    void subtract_whenBigDecimalValueAndUnit_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var b1 = new MagneticFluxDensity(value1, MagneticFluxDensityUnit.TESLA);

        b1.subtract(new BigDecimal(value2), MagneticFluxDensityUnit.TESLA);

        // check
        assertEquals(MagneticFluxDensityUnit.TESLA, b1.getUnit());
        assertEquals(value1 - value2, b1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a measurement is subtracted from the instance.
     */
    @Test
    void subtract_whenMeasurement_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var b1 = new MagneticFluxDensity(value1, MagneticFluxDensityUnit.TESLA);
        final var b2 = new MagneticFluxDensity(value2, MagneticFluxDensityUnit.TESLA);

        b1.subtract(b2);

        // check
        assertEquals(MagneticFluxDensityUnit.TESLA, b1.getUnit());
        assertEquals(value1 - value2, b1.getValue().doubleValue(), ERROR);

        assertEquals(MagneticFluxDensityUnit.TESLA, b2.getUnit());
        assertEquals(value2, b2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that a measurement is subtracted from the instance and the difference is stored in the result.
     */
    @Test
    void subtract_whenMeasurementAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var b1 = new MagneticFluxDensity(value1, MagneticFluxDensityUnit.KILOTESLA);
        final var b2 = new MagneticFluxDensity(value2, MagneticFluxDensityUnit.KILOTESLA);

        final var result = new MagneticFluxDensity(0.0, MagneticFluxDensityUnit.TESLA);
        b1.subtract(b2, result);

        // check
        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b1.getUnit());
        assertEquals(value1, b1.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b2.getUnit());
        assertEquals(value2, b2.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.TESLA, result.getUnit());
        assertEquals((value1 - value2) * TESLAS_PER_KILOTESLA, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that two measurements are subtracted into a new measurement in the result unit.
     */
    @Test
    void subtractAndReturnNew_whenTwoMeasurementsAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var b1 = new MagneticFluxDensity(value1, MagneticFluxDensityUnit.KILOTESLA);
        final var b2 = new MagneticFluxDensity(value2, MagneticFluxDensityUnit.KILOTESLA);

        final var result = MagneticFluxDensity.subtractAndReturnNew(b1, b2, MagneticFluxDensityUnit.TESLA);

        // check
        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b1.getUnit());
        assertEquals(value1, b1.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b2.getUnit());
        assertEquals(value2, b2.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.TESLA, result.getUnit());
        assertEquals((value1 - value2) * TESLAS_PER_KILOTESLA, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a primitive value is subtracted from the instance into a new measurement.
     */
    @Test
    void subtractAndReturnNew_whenDoubleValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var b1 = new MagneticFluxDensity(value1, MagneticFluxDensityUnit.KILOTESLA);

        final var result = b1.subtractAndReturnNew(value2, MagneticFluxDensityUnit.KILOTESLA,
                MagneticFluxDensityUnit.TESLA);

        // check
        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b1.getUnit());
        assertEquals(value1, b1.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.TESLA, result.getUnit());
        assertEquals((value1 - value2) * TESLAS_PER_KILOTESLA, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is subtracted from the instance into a new measurement.
     */
    @Test
    void subtractAndReturnNew_whenBigDecimalValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var b1 = new MagneticFluxDensity(value1, MagneticFluxDensityUnit.KILOTESLA);

        final var result = b1.subtractAndReturnNew(new BigDecimal(value2), MagneticFluxDensityUnit.KILOTESLA,
                MagneticFluxDensityUnit.TESLA);

        // check
        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b1.getUnit());
        assertEquals(value1, b1.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.TESLA, result.getUnit());
        assertEquals((value1 - value2) * TESLAS_PER_KILOTESLA, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a measurement is subtracted from the instance into a new measurement.
     */
    @Test
    void subtractAndReturnNew_whenMeasurementAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var b1 = new MagneticFluxDensity(value1, MagneticFluxDensityUnit.KILOTESLA);
        final var b2 = new MagneticFluxDensity(value2, MagneticFluxDensityUnit.KILOTESLA);

        final var result = b1.subtractAndReturnNew(b2, MagneticFluxDensityUnit.TESLA);

        // check
        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b1.getUnit());
        assertEquals(value1, b1.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.KILOTESLA, b2.getUnit());
        assertEquals(value2, b2.getValue().doubleValue(), 0.0);

        assertEquals(MagneticFluxDensityUnit.TESLA, result.getUnit());
        assertEquals((value1 - value2) * TESLAS_PER_KILOTESLA, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a serialized and deserialized instance equals the original.
     */
    @Test
    void serializeDeserialize_whenSerialized_returnsEqualInstance() throws IOException, ClassNotFoundException {
        final var value = new Random().nextDouble();
        final var b1 = new MagneticFluxDensity(value, MagneticFluxDensityUnit.TESLA);

        final var bytes = SerializationHelper.serialize(b1);
        final var b2 = SerializationHelper.deserialize(bytes);

        assertEquals(b1, b2);
        assertNotSame(b1, b2);
    }
}
