/*
 * Copyright (C) 2026 Alberto Irurueta Carro (alberto@irurueta.com)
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

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Answers.CALLS_REAL_METHODS;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.withSettings;

/**
 * Unit tests for {@link Measurement}.
 */
class MeasurementTest {

    /**
     * Value used in tests.
     */
    private static final int VALUE = 5;

    /**
     * Another value used in tests.
     */
    private static final int OTHER_VALUE = 7;

    /**
     * Tolerance used in tests.
     */
    private static final double TOLERANCE = 0.5;

    /**
     * Checks that the constructor stores value and unit.
     */
    @Test
    void constructor_whenValidArguments_storesValueAndUnit() {
        final var measurement = create(VALUE, DistanceUnit.METER);

        assertEquals(VALUE, measurement.getValue());
        assertEquals(DistanceUnit.METER, measurement.getUnit());
    }

    /**
     * Checks that the empty constructor leaves value and unit unset.
     */
    @Test
    void constructor_whenEmpty_leavesValueAndUnitUnset() {
        final var measurement = createEmpty();

        assertNull(measurement.getValue());
        assertNull(measurement.getUnit());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void constructor_whenNullValue_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> createReal(null, DistanceUnit.METER));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void constructor_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> createReal(VALUE, null));
    }

    /**
     * Checks that equal measurements are equal.
     */
    @Test
    void equals_whenSameValueAndUnit_returnsTrue() {
        final var measurement1 = createReal(VALUE, DistanceUnit.METER);
        final var measurement2 = createReal(VALUE, DistanceUnit.METER);

        assertEquals(measurement1, measurement2);
    }

    /**
     * Checks that a measurement is equal to itself.
     */
    @Test
    void equals_whenSameInstance_returnsTrue() {
        final var measurement = createReal(VALUE, DistanceUnit.METER);

        assertEquals(measurement, measurement);
    }

    /**
     * Checks that a measurement is not equal to null.
     */
    @Test
    void equals_whenNull_returnsFalse() {
        final var measurement = createReal(VALUE, DistanceUnit.METER);

        assertNotEquals(null, measurement);
    }

    /**
     * Checks that a measurement is not equal to an object of a different type.
     */
    @Test
    void equals_whenDifferentType_returnsFalse() {
        final var measurement = createReal(VALUE, DistanceUnit.METER);

        assertNotEquals(measurement, new Object());
    }

    /**
     * Checks that measurements with different values are not equal.
     */
    @Test
    void equals_whenDifferentValue_returnsFalse() {
        final var measurement1 = createReal(VALUE, DistanceUnit.METER);
        final var measurement2 = createReal(OTHER_VALUE, DistanceUnit.METER);

        assertNotEquals(measurement1, measurement2);
    }

    /**
     * Checks that measurements with different units are not equal.
     */
    @Test
    void equals_whenDifferentUnit_returnsFalse() {
        final var measurement1 = createReal(VALUE, DistanceUnit.METER);
        final var measurement2 = createReal(VALUE, DistanceUnit.MILE);

        assertNotEquals(measurement1, measurement2);
    }

    /**
     * Checks that measurements without value and unit are not equal.
     */
    @Test
    void equals_whenValueAndUnitUnset_returnsFalse() {
        final var empty = createEmpty();
        final var measurement = createReal(VALUE, DistanceUnit.METER);

        assertNotEquals(measurement, empty);
    }

    /**
     * Checks that equality with tolerance holds when values are close.
     */
    @Test
    void equals_whenWithinTolerance_returnsTrue() {
        final var measurement1 = create(VALUE, DistanceUnit.METER);
        final var measurement2 = create(VALUE + TOLERANCE, DistanceUnit.METER);

        assertTrue(measurement1.equals(measurement2, TOLERANCE));
    }

    /**
     * Checks that equality with tolerance fails when values are far.
     */
    @Test
    void equals_whenOutsideTolerance_returnsFalse() {
        final var measurement1 = create(VALUE, DistanceUnit.METER);
        final var measurement2 = create(OTHER_VALUE, DistanceUnit.METER);

        assertFalse(measurement1.equals(measurement2, TOLERANCE));
    }

    /**
     * Checks that equality with tolerance fails when units differ.
     */
    @Test
    void equals_whenToleranceAndDifferentUnit_returnsFalse() {
        final var measurement1 = create(VALUE, DistanceUnit.METER);
        final var measurement2 = create(VALUE, DistanceUnit.MILE);

        assertFalse(measurement1.equals(measurement2, TOLERANCE));
    }

    /**
     * Checks that equality with tolerance fails when the other measurement is null.
     */
    @Test
    void equals_whenToleranceAndNullOther_returnsFalse() {
        final var measurement = create(VALUE, DistanceUnit.METER);

        assertFalse(measurement.equals(null, TOLERANCE));
    }

    /**
     * Checks that equality with tolerance fails when value or unit are unset.
     */
    @Test
    void equals_whenToleranceAndUnsetValueAndUnit_returnsFalse() {
        final var empty = createEmpty();
        final var measurement = create(VALUE, DistanceUnit.METER);

        assertFalse(empty.equals(measurement, TOLERANCE));
        assertFalse(measurement.equals(empty, TOLERANCE));
    }

    /**
     * Checks that equal measurements have the same hash code.
     */
    @Test
    void hashCode_whenEqualMeasurements_returnsSameHash() {
        final var measurement1 = createReal(VALUE, DistanceUnit.METER);
        final var measurement2 = createReal(VALUE, DistanceUnit.METER);

        assertEquals(measurement1.hashCode(), measurement2.hashCode());
    }

    /**
     * Checks that different measurements have different hash codes.
     */
    @Test
    void hashCode_whenDifferentMeasurements_returnsDifferentHash() {
        final var measurement1 = createReal(VALUE, DistanceUnit.METER);
        final var measurement2 = createReal(OTHER_VALUE, DistanceUnit.MILE);

        assertNotEquals(measurement1.hashCode(), measurement2.hashCode());
    }

    /**
     * Checks that a new value can be set.
     */
    @Test
    void setValue_whenValidValue_updatesValue() {
        final var measurement = create(VALUE, DistanceUnit.METER);

        measurement.setValue(OTHER_VALUE);

        assertEquals(OTHER_VALUE, measurement.getValue());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void setValue_whenNull_throwsIllegalArgumentException() {
        final var measurement = create(VALUE, DistanceUnit.METER);

        assertThrows(IllegalArgumentException.class, () -> measurement.setValue(null));
        assertEquals(VALUE, measurement.getValue());
    }

    /**
     * Checks that a new unit can be set.
     */
    @Test
    void setUnit_whenValidUnit_updatesUnit() {
        final var measurement = create(VALUE, DistanceUnit.METER);

        measurement.setUnit(DistanceUnit.MILE);

        assertEquals(DistanceUnit.MILE, measurement.getUnit());
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void setUnit_whenNull_throwsIllegalArgumentException() {
        final var measurement = create(VALUE, DistanceUnit.METER);

        assertThrows(IllegalArgumentException.class, () -> measurement.setUnit(null));
        assertEquals(DistanceUnit.METER, measurement.getUnit());
    }

    /**
     * Creates a measurement through its protected constructor.
     *
     * @param value value of the measurement.
     * @param unit  unit of the measurement.
     * @return a measurement.
     */
    @SuppressWarnings("unchecked")
    private static Measurement<DistanceUnit> create(final Number value, final DistanceUnit unit) {
        return mock(Measurement.class, withSettings().useConstructor(value, unit).defaultAnswer(CALLS_REAL_METHODS));
    }

    /**
     * Creates a concrete measurement, since mocks do not delegate {@code equals} and {@code hashCode} to the real
     * implementation.
     *
     * @param value value of the measurement.
     * @param unit  unit of the measurement.
     * @return a measurement.
     */
    private static Measurement<DistanceUnit> createReal(final Number value, final DistanceUnit unit) {
        return new Distance(value, unit);
    }

    /**
     * Creates a measurement through its package constructor, without value nor unit.
     *
     * @return an empty measurement.
     */
    @SuppressWarnings("unchecked")
    private static Measurement<DistanceUnit> createEmpty() {
        return mock(Measurement.class, withSettings().defaultAnswer(CALLS_REAL_METHODS).useConstructor());
    }
}
