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
 * Unit tests for {@link Surface}.
 */
class SurfaceTest {

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Number of hectares in one square meter.
     */
    private static final double HECTARES_PER_SQUARE_METER = 1e-4;

    /**
     * Number of square centimeters in one square meter.
     */
    private static final double SQUARE_CENTIMETERS_PER_SQUARE_METER = 10000.0;

    /**
     * Surface value used to build instances in constructor tests.
     */
    private static final int SURFACE_VALUE = 323;

    /**
     * Value used when replacing the value of an existing surface.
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
        final var s = new Surface();

        assertNull(s.getValue());
        assertNull(s.getUnit());
    }

    /**
     * Checks that the constructor stores the provided value and unit.
     */
    @Test
    void constructor_whenValueAndUnit_storesValueAndUnit() {
        final var s = new Surface(SURFACE_VALUE, SurfaceUnit.SQUARE_METER);

        assertEquals(SURFACE_VALUE, s.getValue());
        assertEquals(SurfaceUnit.SQUARE_METER, s.getUnit());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void constructor_whenNullValue_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Surface(null, SurfaceUnit.SQUARE_METER));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void constructor_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Surface(SURFACE_VALUE, null));
    }

    /**
     * Checks that surfaces with the same value and unit are equal.
     */
    @Test
    void equals_whenSameValueAndUnit_returnsTrue() {
        final var value = new Random().nextDouble();
        final var s1 = new Surface(value, SurfaceUnit.SQUARE_METER);
        final var s2 = new Surface(value, SurfaceUnit.SQUARE_METER);

        //noinspection EqualsWithItself
        assertEquals(s1, s1);
        assertEquals(s1, s2);
    }

    /**
     * Checks that surfaces with a different value or unit are not equal.
     */
    @Test
    void equals_whenDifferentValueOrUnit_returnsFalse() {
        final var value = new Random().nextDouble();
        final var s1 = new Surface(value, SurfaceUnit.SQUARE_METER);
        final var s3 = new Surface(value + 1.0, SurfaceUnit.SQUARE_METER);
        final var s4 = new Surface(value, SurfaceUnit.SQUARE_CENTIMETER);

        assertNotEquals(s1, s3);
        assertNotEquals(s1, s4);
    }

    /**
     * Checks that a surface is not equal to null or to an object of another type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var value = new Random().nextDouble();
        final var s1 = new Surface(value, SurfaceUnit.SQUARE_METER);

        assertNotEquals(null, s1);
        assertNotEquals(s1, new Object());
    }

    /**
     * Checks that equal surfaces have the same hash code.
     */
    @Test
    void hashCode_whenEqualSurfaces_returnsSameHashCode() {
        final var value = new Random().nextDouble();
        final var s1 = new Surface(value, SurfaceUnit.SQUARE_METER);
        final var s2 = new Surface(value, SurfaceUnit.SQUARE_METER);

        assertEquals(s1.hashCode(), s1.hashCode());
        assertEquals(s1.hashCode(), s2.hashCode());
    }

    /**
     * Checks that surfaces with a different value or unit have different hash codes.
     */
    @Test
    void hashCode_whenDifferentValueOrUnit_returnsDifferentHashCode() {
        final var value = new Random().nextDouble();
        final var s1 = new Surface(value, SurfaceUnit.SQUARE_METER);
        final var s3 = new Surface(value + 1.0, SurfaceUnit.SQUARE_METER);
        final var s4 = new Surface(value, SurfaceUnit.SQUARE_CENTIMETER);

        assertNotEquals(s1.hashCode(), s3.hashCode());
        assertNotEquals(s1.hashCode(), s4.hashCode());
    }

    /**
     * Checks that surfaces that differ by less than the tolerance are equal, also across units.
     */
    @Test
    void equals_whenWithinTolerance_returnsTrue() {
        final var value = new Random().nextDouble();
        final var s1 = new Surface(value, SurfaceUnit.SQUARE_METER);
        final var s2 = new Surface(value, SurfaceUnit.SQUARE_METER);
        final var s3 = new Surface(value + TOLERANCE_FRACTION * ERROR, SurfaceUnit.SQUARE_METER);
        final var s5 = new Surface(value * SQUARE_CENTIMETERS_PER_SQUARE_METER, SurfaceUnit.SQUARE_CENTIMETER);

        assertTrue(s1.equals(s1, 0.0));
        assertTrue(s1.equals(s2, 0.0));
        assertTrue(s1.equals(s3, ERROR));
        assertTrue(s1.equals(s5, ERROR));
    }

    /**
     * Checks that surfaces that differ by more than the tolerance are not equal.
     */
    @Test
    void equals_whenOutsideTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var s1 = new Surface(value, SurfaceUnit.SQUARE_METER);
        final var s3 = new Surface(value + TOLERANCE_FRACTION * ERROR, SurfaceUnit.SQUARE_METER);
        final var s4 = new Surface(value, SurfaceUnit.SQUARE_CENTIMETER);

        assertFalse(s1.equals(s3, 0.0));
        assertFalse(s1.equals(s4, ERROR));
    }

    /**
     * Checks that a surface is not equal to null when a tolerance is used.
     */
    @Test
    void equals_whenNullAndTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var s1 = new Surface(value, SurfaceUnit.SQUARE_METER);

        assertFalse(s1.equals(null, ERROR));
    }

    /**
     * Checks that the value is the one provided at construction.
     */
    @Test
    void getValue_whenCreated_returnsInitialValue() {
        final var s = new Surface(1, SurfaceUnit.SQUARE_METER);

        assertEquals(1, s.getValue());
    }

    /**
     * Checks that a new value replaces the previous one.
     */
    @Test
    void setValue_whenValidValue_updatesValue() {
        final var s = new Surface(1, SurfaceUnit.SQUARE_METER);

        s.setValue(NEW_VALUE);

        assertEquals(NEW_VALUE, s.getValue());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void setValue_whenNullValue_throwsIllegalArgumentException() {
        final var s = new Surface(1, SurfaceUnit.SQUARE_METER);

        assertThrows(IllegalArgumentException.class, () -> s.setValue(null));
    }

    /**
     * Checks that the unit is the one provided at construction.
     */
    @Test
    void getUnit_whenCreated_returnsInitialUnit() {
        final var s = new Surface(1, SurfaceUnit.SQUARE_METER);

        assertEquals(SurfaceUnit.SQUARE_METER, s.getUnit());
    }

    /**
     * Checks that a new unit replaces the previous one.
     */
    @Test
    void setUnit_whenValidUnit_updatesUnit() {
        final var s = new Surface(1, SurfaceUnit.SQUARE_METER);

        s.setUnit(SurfaceUnit.SQUARE_YARD);

        assertEquals(SurfaceUnit.SQUARE_YARD, s.getUnit());
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void setUnit_whenNullUnit_throwsIllegalArgumentException() {
        final var s = new Surface(1, SurfaceUnit.SQUARE_METER);

        assertThrows(IllegalArgumentException.class, () -> s.setUnit(null));
    }

    /**
     * Checks the static addition of two double values into a result unit.
     */
    @Test
    void add_whenTwoDoublesAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Surface.add(value1, SurfaceUnit.SQUARE_METER, value2, SurfaceUnit.SQUARE_METER,
                SurfaceUnit.HECTARE);

        // check
        assertEquals((value1 + value2) * HECTARES_PER_SQUARE_METER, result, ERROR);
    }

    /**
     * Checks the static addition of two BigDecimal values into a result unit.
     */
    @Test
    void add_whenTwoBigDecimalsAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Surface.add(new BigDecimal(value1), SurfaceUnit.SQUARE_METER, new BigDecimal(value2),
                SurfaceUnit.SQUARE_METER, SurfaceUnit.HECTARE);

        // check
        assertEquals((value1 + value2) * HECTARES_PER_SQUARE_METER, result.doubleValue(), ERROR);
    }

    /**
     * Checks the static addition of two surfaces stored in a result surface.
     */
    @Test
    void add_whenTwoSurfacesAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Surface(value1, SurfaceUnit.SQUARE_METER);
        final var s2 = new Surface(value2, SurfaceUnit.SQUARE_METER);

        final var result = new Surface(0.0, SurfaceUnit.HECTARE);
        Surface.add(s1, s2, result);

        // check
        assertEquals(SurfaceUnit.SQUARE_METER, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.SQUARE_METER, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.HECTARE, result.getUnit());
        assertEquals((value1 + value2) * HECTARES_PER_SQUARE_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a double value is added to the instance.
     */
    @Test
    void add_whenDoubleValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Surface(value1, SurfaceUnit.SQUARE_METER);

        s1.add(value2, SurfaceUnit.SQUARE_METER);

        // check
        assertEquals(SurfaceUnit.SQUARE_METER, s1.getUnit());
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

        final var s1 = new Surface(value1, SurfaceUnit.SQUARE_METER);

        s1.add(new BigDecimal(value2), SurfaceUnit.SQUARE_METER);

        // check
        assertEquals(SurfaceUnit.SQUARE_METER, s1.getUnit());
        assertEquals(value1 + value2, s1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a surface is added to the instance.
     */
    @Test
    void add_whenSurface_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Surface(value1, SurfaceUnit.SQUARE_METER);
        final var s2 = new Surface(value2, SurfaceUnit.SQUARE_METER);

        s1.add(s2);

        // check
        assertEquals(SurfaceUnit.SQUARE_METER, s1.getUnit());
        assertEquals(value1 + value2, s1.getValue().doubleValue(), ERROR);

        assertEquals(SurfaceUnit.SQUARE_METER, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that the sum of the instance and a surface is stored in a result surface.
     */
    @Test
    void add_whenSurfaceAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Surface(value1, SurfaceUnit.SQUARE_METER);
        final var s2 = new Surface(value2, SurfaceUnit.SQUARE_METER);

        final var result = new Surface(0.0, SurfaceUnit.HECTARE);
        s1.add(s2, result);

        // check
        assertEquals(SurfaceUnit.SQUARE_METER, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.SQUARE_METER, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.HECTARE, result.getUnit());
        assertEquals((value1 + value2) * HECTARES_PER_SQUARE_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks the static addition of two surfaces returned as a new surface.
     */
    @Test
    void addAndReturnNew_whenTwoSurfacesAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Surface(value1, SurfaceUnit.SQUARE_METER);
        final var s2 = new Surface(value2, SurfaceUnit.SQUARE_METER);

        final var result = Surface.addAndReturnNew(s1, s2, SurfaceUnit.HECTARE);

        // check
        assertEquals(SurfaceUnit.SQUARE_METER, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.SQUARE_METER, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.HECTARE, result.getUnit());
        assertEquals((value1 + value2) * HECTARES_PER_SQUARE_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a double value is added to the instance returning a new surface.
     */
    @Test
    void addAndReturnNew_whenDoubleValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Surface(value1, SurfaceUnit.SQUARE_METER);

        final var result = s1.addAndReturnNew(value2, SurfaceUnit.SQUARE_METER, SurfaceUnit.HECTARE);

        // check
        assertEquals(SurfaceUnit.SQUARE_METER, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.HECTARE, result.getUnit());
        assertEquals((value1 + value2) * HECTARES_PER_SQUARE_METER,
                result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is added to the instance returning a new surface.
     */
    @Test
    void addAndReturnNew_whenBigDecimalValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Surface(value1, SurfaceUnit.SQUARE_METER);

        final var result = s1.addAndReturnNew(new BigDecimal(value2), SurfaceUnit.SQUARE_METER, SurfaceUnit.HECTARE);

        // check
        assertEquals(SurfaceUnit.SQUARE_METER, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.HECTARE, result.getUnit());
        assertEquals((value1 + value2) * HECTARES_PER_SQUARE_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a surface is added to the instance returning a new surface.
     */
    @Test
    void addAndReturnNew_whenSurfaceAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Surface(value1, SurfaceUnit.SQUARE_METER);
        final var s2 = new Surface(value2, SurfaceUnit.SQUARE_METER);

        final var result = s1.addAndReturnNew(s2, SurfaceUnit.HECTARE);

        // check
        assertEquals(SurfaceUnit.SQUARE_METER, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.SQUARE_METER, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.HECTARE, result.getUnit());
        assertEquals((value1 + value2) * HECTARES_PER_SQUARE_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks the static subtraction of two double values into a result unit.
     */
    @Test
    void subtract_whenTwoDoublesAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Surface.subtract(value1, SurfaceUnit.SQUARE_METER, value2, SurfaceUnit.SQUARE_METER,
                SurfaceUnit.HECTARE);

        // check
        assertEquals((value1 - value2) * HECTARES_PER_SQUARE_METER, result, ERROR);
    }

    /**
     * Checks the static subtraction of two BigDecimal values into a result unit.
     */
    @Test
    void subtract_whenTwoBigDecimalsAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Surface.subtract(new BigDecimal(value1), SurfaceUnit.SQUARE_METER, new BigDecimal(value2),
                SurfaceUnit.SQUARE_METER, SurfaceUnit.HECTARE);

        // check
        assertEquals((value1 - value2) * HECTARES_PER_SQUARE_METER, result.doubleValue(), ERROR);
    }

    /**
     * Checks the static subtraction of two surfaces stored in a result surface.
     */
    @Test
    void subtract_whenTwoSurfacesAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Surface(value1, SurfaceUnit.SQUARE_METER);
        final var s2 = new Surface(value2, SurfaceUnit.SQUARE_METER);

        final var result = new Surface(0.0, SurfaceUnit.HECTARE);
        Surface.subtract(s1, s2, result);

        // check
        assertEquals(SurfaceUnit.SQUARE_METER, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.SQUARE_METER, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.HECTARE, result.getUnit());
        assertEquals((value1 - value2) * HECTARES_PER_SQUARE_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a double value is subtracted from the instance.
     */
    @Test
    void subtract_whenDoubleValueAndUnit_subtractsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Surface(value1, SurfaceUnit.SQUARE_METER);

        s1.subtract(value2, SurfaceUnit.SQUARE_METER);

        // check
        assertEquals(SurfaceUnit.SQUARE_METER, s1.getUnit());
        assertEquals(value1 - value2, s1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is subtracted from the instance.
     */
    @Test
    void subtract_whenBigDecimalValueAndUnit_subtractsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Surface(value1, SurfaceUnit.SQUARE_METER);

        s1.subtract(new BigDecimal(value2), SurfaceUnit.SQUARE_METER);

        // check
        assertEquals(SurfaceUnit.SQUARE_METER, s1.getUnit());
        assertEquals(value1 - value2, s1.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a surface is subtracted from the instance.
     */
    @Test
    void subtract_whenSurface_subtractsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Surface(value1, SurfaceUnit.SQUARE_METER);
        final var s2 = new Surface(value2, SurfaceUnit.SQUARE_METER);

        s1.subtract(s2);

        // check
        assertEquals(SurfaceUnit.SQUARE_METER, s1.getUnit());
        assertEquals(value1 - value2, s1.getValue().doubleValue(), ERROR);

        assertEquals(SurfaceUnit.SQUARE_METER, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that the difference of the instance and a surface is stored in a result surface.
     */
    @Test
    void subtract_whenSurfaceAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Surface(value1, SurfaceUnit.SQUARE_METER);
        final var s2 = new Surface(value2, SurfaceUnit.SQUARE_METER);

        final var result = new Surface(0.0, SurfaceUnit.HECTARE);
        s1.subtract(s2, result);

        // check
        assertEquals(SurfaceUnit.SQUARE_METER, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.SQUARE_METER, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.HECTARE, result.getUnit());
        assertEquals((value1 - value2) * HECTARES_PER_SQUARE_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks the static subtraction of two surfaces returned as a new surface.
     */
    @Test
    void subtractAndReturnNew_whenTwoSurfacesAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Surface(value1, SurfaceUnit.SQUARE_METER);
        final var s2 = new Surface(value2, SurfaceUnit.SQUARE_METER);

        final var result = Surface.subtractAndReturnNew(s1, s2, SurfaceUnit.HECTARE);

        // check
        assertEquals(SurfaceUnit.SQUARE_METER, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.SQUARE_METER, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.HECTARE, result.getUnit());
        assertEquals((value1 - value2) * HECTARES_PER_SQUARE_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a double value is subtracted from the instance returning a new surface.
     */
    @Test
    void subtractAndReturnNew_whenDoubleValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Surface(value1, SurfaceUnit.SQUARE_METER);

        final var result = s1.subtractAndReturnNew(value2, SurfaceUnit.SQUARE_METER, SurfaceUnit.HECTARE);

        // check
        assertEquals(SurfaceUnit.SQUARE_METER, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.HECTARE, result.getUnit());
        assertEquals((value1 - value2) * HECTARES_PER_SQUARE_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is subtracted from the instance returning a new surface.
     */
    @Test
    void subtractAndReturnNew_whenBigDecimalValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Surface(value1, SurfaceUnit.SQUARE_METER);

        final var result = s1.subtractAndReturnNew(new BigDecimal(value2), SurfaceUnit.SQUARE_METER,
                SurfaceUnit.HECTARE);

        // check
        assertEquals(SurfaceUnit.SQUARE_METER, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.HECTARE, result.getUnit());
        assertEquals((value1 - value2) * HECTARES_PER_SQUARE_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a surface is subtracted from the instance returning a new surface.
     */
    @Test
    void subtractAndReturnNew_whenSurfaceAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var s1 = new Surface(value1, SurfaceUnit.SQUARE_METER);
        final var s2 = new Surface(value2, SurfaceUnit.SQUARE_METER);

        final var result = s1.subtractAndReturnNew(s2, SurfaceUnit.HECTARE);

        // check
        assertEquals(SurfaceUnit.SQUARE_METER, s1.getUnit());
        assertEquals(value1, s1.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.SQUARE_METER, s2.getUnit());
        assertEquals(value2, s2.getValue().doubleValue(), 0.0);

        assertEquals(SurfaceUnit.HECTARE, result.getUnit());
        assertEquals((value1 - value2) * HECTARES_PER_SQUARE_METER, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a serialized and deserialized surface is equal to the original but not the same instance.
     */
    @Test
    void serializeDeserialize_whenSerialized_returnsEqualInstance() throws IOException, ClassNotFoundException {
        final var value = new Random().nextDouble();
        final var s1 = new Surface(value, SurfaceUnit.SQUARE_METER);

        final var bytes = SerializationHelper.serialize(s1);
        final var s2 = SerializationHelper.deserialize(bytes);

        assertEquals(s1, s2);
        assertNotSame(s1, s2);
    }
}
