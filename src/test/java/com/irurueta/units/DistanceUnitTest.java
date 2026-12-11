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

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link DistanceUnit}.
 */
class DistanceUnitTest {

    /**
     * Checks that every unit maps to its expected unit system.
     */
    @Test
    void getUnitSystem_whenValidUnit_returnsExpectedSystem() {
        assertEquals(UnitSystem.METRIC, DistanceUnit.getUnitSystem(DistanceUnit.MILLIMETER));
        assertEquals(UnitSystem.METRIC, DistanceUnit.getUnitSystem(DistanceUnit.CENTIMETER));
        assertEquals(UnitSystem.METRIC, DistanceUnit.getUnitSystem(DistanceUnit.METER));
        assertEquals(UnitSystem.METRIC, DistanceUnit.getUnitSystem(DistanceUnit.KILOMETER));
        assertEquals(UnitSystem.IMPERIAL, DistanceUnit.getUnitSystem(DistanceUnit.INCH));
        assertEquals(UnitSystem.IMPERIAL, DistanceUnit.getUnitSystem(DistanceUnit.FOOT));
        assertEquals(UnitSystem.IMPERIAL, DistanceUnit.getUnitSystem(DistanceUnit.YARD));
        assertEquals(UnitSystem.IMPERIAL, DistanceUnit.getUnitSystem(DistanceUnit.MILE));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void getUnitSystem_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> DistanceUnit.getUnitSystem(null));
    }

    /**
     * Checks that metric units are metric and that metric and imperial units cover all units.
     */
    @Test
    void getMetricUnits_whenCalled_returnsOnlyMetricUnits() {
        final var metricUnits = DistanceUnit.getMetricUnits();
        final var imperialUnits = DistanceUnit.getImperialUnits();

        for (final var metricUnit : metricUnits) {
            assertTrue(DistanceUnit.isMetric(metricUnit));
            assertFalse(DistanceUnit.isImperial(metricUnit));
        }

        assertEquals(metricUnits.length + imperialUnits.length, DistanceUnit.values().length);
    }

    /**
     * Checks that imperial units are imperial and that metric and imperial units cover all units.
     */
    @Test
    void getImperialUnits_whenCalled_returnsOnlyImperialUnits() {
        final var metricUnits = DistanceUnit.getMetricUnits();
        final var imperialUnits = DistanceUnit.getImperialUnits();

        for (final var imperialUnit : imperialUnits) {
            assertTrue(DistanceUnit.isImperial(imperialUnit));
            assertFalse(DistanceUnit.isMetric(imperialUnit));
        }

        assertEquals(metricUnits.length + imperialUnits.length, DistanceUnit.values().length);
    }

    /**
     * Checks metric detection for every unit.
     */
    @Test
    void isMetric_whenValidUnit_returnsExpectedResult() {
        assertTrue(DistanceUnit.isMetric(DistanceUnit.MILLIMETER));
        assertTrue(DistanceUnit.isMetric(DistanceUnit.CENTIMETER));
        assertTrue(DistanceUnit.isMetric(DistanceUnit.METER));
        assertTrue(DistanceUnit.isMetric(DistanceUnit.KILOMETER));
        assertFalse(DistanceUnit.isMetric(DistanceUnit.INCH));
        assertFalse(DistanceUnit.isMetric(DistanceUnit.FOOT));
        assertFalse(DistanceUnit.isMetric(DistanceUnit.YARD));
        assertFalse(DistanceUnit.isMetric(DistanceUnit.MILE));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void isMetric_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> DistanceUnit.isMetric(null));
    }

    /**
     * Checks imperial detection for every unit.
     */
    @Test
    void isImperial_whenValidUnit_returnsExpectedResult() {
        assertFalse(DistanceUnit.isImperial(DistanceUnit.MILLIMETER));
        assertFalse(DistanceUnit.isImperial(DistanceUnit.CENTIMETER));
        assertFalse(DistanceUnit.isImperial(DistanceUnit.METER));
        assertFalse(DistanceUnit.isImperial(DistanceUnit.KILOMETER));
        assertTrue(DistanceUnit.isImperial(DistanceUnit.INCH));
        assertTrue(DistanceUnit.isImperial(DistanceUnit.FOOT));
        assertTrue(DistanceUnit.isImperial(DistanceUnit.YARD));
        assertTrue(DistanceUnit.isImperial(DistanceUnit.MILE));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void isImperial_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> DistanceUnit.isImperial(null));
    }
}
