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

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link TemperatureUnit}.
 */
class TemperatureUnitTest {

    /**
     * Checks that every unit maps to its expected unit system.
     */
    @Test
    void getUnitSystem_whenValidUnit_returnsExpectedSystem() {
        assertEquals(UnitSystem.METRIC, TemperatureUnit.getUnitSystem(TemperatureUnit.CELSIUS));
        assertEquals(UnitSystem.METRIC, TemperatureUnit.getUnitSystem(TemperatureUnit.KELVIN));
        assertEquals(UnitSystem.IMPERIAL, TemperatureUnit.getUnitSystem(TemperatureUnit.FAHRENHEIT));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void getUnitSystem_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureUnit.getUnitSystem(null));
    }

    /**
     * Checks that metric units are metric and that metric and imperial units cover all units.
     */
    @Test
    void getMetricUnits_whenCalled_returnsOnlyMetricUnits() {
        final var metricUnits = TemperatureUnit.getMetricUnits();
        final var imperialUnits = TemperatureUnit.getImperialUnits();

        for (final var metricUnit : metricUnits) {
            assertTrue(TemperatureUnit.isMetric(metricUnit));
            assertFalse(TemperatureUnit.isImperial(metricUnit));
        }

        assertEquals(metricUnits.length + imperialUnits.length, TemperatureUnit.values().length);
    }

    /**
     * Checks that imperial units are imperial and that metric and imperial units cover all units.
     */
    @Test
    void getImperialUnits_whenCalled_returnsOnlyImperialUnits() {
        final var metricUnits = TemperatureUnit.getMetricUnits();
        final var imperialUnits = TemperatureUnit.getImperialUnits();

        for (final var imperialUnit : imperialUnits) {
            assertTrue(TemperatureUnit.isImperial(imperialUnit));
            assertFalse(TemperatureUnit.isMetric(imperialUnit));
        }

        assertEquals(metricUnits.length + imperialUnits.length, TemperatureUnit.values().length);
    }

    /**
     * Checks metric detection for every unit.
     */
    @Test
    void isMetric_whenValidUnit_returnsExpectedResult() {
        assertTrue(TemperatureUnit.isMetric(TemperatureUnit.CELSIUS));
        assertTrue(TemperatureUnit.isMetric(TemperatureUnit.KELVIN));
        assertFalse(TemperatureUnit.isMetric(TemperatureUnit.FAHRENHEIT));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void isMetric_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureUnit.isMetric(null));
    }

    /**
     * Checks imperial detection for every unit.
     */
    @Test
    void isImperial_whenValidUnit_returnsExpectedResult() {
        assertFalse(TemperatureUnit.isImperial(TemperatureUnit.CELSIUS));
        assertFalse(TemperatureUnit.isImperial(TemperatureUnit.KELVIN));
        assertTrue(TemperatureUnit.isImperial(TemperatureUnit.FAHRENHEIT));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void isImperial_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureUnit.isImperial(null));
    }
}
