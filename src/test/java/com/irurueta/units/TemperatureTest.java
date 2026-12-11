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
 * Unit tests for {@link Temperature}.
 */
class TemperatureTest {

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Temperature value used to build instances in constructor and setter tests.
     */
    private static final int TEMPERATURE_VALUE = 1000;

    /**
     * Value used when replacing the value of an existing temperature.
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
        final var t = new Temperature();

        assertNull(t.getValue());
        assertNull(t.getUnit());
    }

    /**
     * Checks that the constructor stores the provided value and unit.
     */
    @Test
    void constructor_whenValueAndUnit_storesValueAndUnit() {
        final var t = new Temperature(TEMPERATURE_VALUE, TemperatureUnit.CELSIUS);

        assertEquals(TEMPERATURE_VALUE, t.getValue());
        assertEquals(TemperatureUnit.CELSIUS, t.getUnit());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void constructor_whenNullValue_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Temperature(null, TemperatureUnit.CELSIUS));
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void constructor_whenNullUnit_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Temperature(TEMPERATURE_VALUE, null));
    }

    /**
     * Checks that temperatures with the same value and unit are equal.
     */
    @Test
    void equals_whenSameValueAndUnit_returnsTrue() {
        final var value = new Random().nextDouble();
        final var t1 = new Temperature(value, TemperatureUnit.CELSIUS);
        final var t2 = new Temperature(value, TemperatureUnit.CELSIUS);

        //noinspection EqualsWithItself
        assertEquals(t1, t1);
        assertEquals(t1, t2);
    }

    /**
     * Checks that temperatures with a different value or unit are not equal.
     */
    @Test
    void equals_whenDifferentValueOrUnit_returnsFalse() {
        final var value = new Random().nextDouble();
        final var t1 = new Temperature(value, TemperatureUnit.CELSIUS);
        final var t3 = new Temperature(value + 1.0, TemperatureUnit.CELSIUS);
        final var t4 = new Temperature(value, TemperatureUnit.KELVIN);

        assertNotEquals(t1, t3);
        assertNotEquals(t1, t4);
    }

    /**
     * Checks that a temperature is not equal to null or to an object of a different type.
     */
    @Test
    void equals_whenNullOrDifferentType_returnsFalse() {
        final var value = new Random().nextDouble();
        final var t1 = new Temperature(value, TemperatureUnit.CELSIUS);

        assertNotEquals(null, t1);
        assertNotEquals(t1, new Object());
    }

    /**
     * Checks that equal temperatures have the same hash code.
     */
    @Test
    void hashCode_whenEqualTemperatures_returnsSameHashCode() {
        final var value = new Random().nextDouble();
        final var t1 = new Temperature(value, TemperatureUnit.CELSIUS);
        final var t2 = new Temperature(value, TemperatureUnit.CELSIUS);

        assertEquals(t1.hashCode(), t1.hashCode());
        assertEquals(t1.hashCode(), t2.hashCode());
    }

    /**
     * Checks that temperatures with a different value or unit have different hash codes.
     */
    @Test
    void hashCode_whenDifferentValueOrUnit_returnsDifferentHashCode() {
        final var value = new Random().nextDouble();
        final var t1 = new Temperature(value, TemperatureUnit.CELSIUS);
        final var t3 = new Temperature(value + 1.0, TemperatureUnit.CELSIUS);
        final var t4 = new Temperature(value, TemperatureUnit.KELVIN);

        assertNotEquals(t1.hashCode(), t3.hashCode());
        assertNotEquals(t1.hashCode(), t4.hashCode());
    }

    /**
     * Checks that temperatures that differ by less than the tolerance, or are equivalent in another unit, are equal.
     */
    @Test
    void equals_whenWithinTolerance_returnsTrue() {
        final var value = new Random().nextDouble();
        final var t1 = new Temperature(value, TemperatureUnit.CELSIUS);
        final var t2 = new Temperature(value, TemperatureUnit.CELSIUS);
        final var t3 = new Temperature(value + TOLERANCE_FRACTION * ERROR, TemperatureUnit.CELSIUS);
        final var t5 = new Temperature(TemperatureConverter.celsiusToKelvin(value), TemperatureUnit.KELVIN);

        assertTrue(t1.equals(t1, 0.0));
        assertTrue(t1.equals(t2, 0.0));
        assertTrue(t1.equals(t3, ERROR));
        assertTrue(t1.equals(t5, ERROR));
    }

    /**
     * Checks that temperatures that differ by more than the tolerance are not equal.
     */
    @Test
    void equals_whenOutsideTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var t1 = new Temperature(value, TemperatureUnit.CELSIUS);
        final var t3 = new Temperature(value + TOLERANCE_FRACTION * ERROR, TemperatureUnit.CELSIUS);
        final var t4 = new Temperature(value, TemperatureUnit.FAHRENHEIT);

        assertFalse(t1.equals(t3, 0.0));
        assertFalse(t1.equals(t4, ERROR));
    }

    /**
     * Checks that a null temperature is never equal within a tolerance.
     */
    @Test
    void equals_whenNullAndTolerance_returnsFalse() {
        final var value = new Random().nextDouble();
        final var t1 = new Temperature(value, TemperatureUnit.CELSIUS);

        assertFalse(t1.equals(null, ERROR));
    }

    /**
     * Checks that the value provided at construction is returned.
     */
    @Test
    void getValue_whenCreated_returnsInitialValue() {
        final var t = new Temperature(1, TemperatureUnit.CELSIUS);

        assertEquals(1, t.getValue());
    }

    /**
     * Checks that a new value replaces the previous one.
     */
    @Test
    void setValue_whenValidValue_updatesValue() {
        final var t = new Temperature(1, TemperatureUnit.CELSIUS);

        t.setValue(NEW_VALUE);

        assertEquals(NEW_VALUE, t.getValue());
    }

    /**
     * Checks that a null value is rejected.
     */
    @Test
    void setValue_whenNullValue_throwsIllegalArgumentException() {
        final var t = new Temperature(1, TemperatureUnit.CELSIUS);

        assertThrows(IllegalArgumentException.class, () -> t.setValue(null));
    }

    /**
     * Checks that the unit provided at construction is returned.
     */
    @Test
    void getUnit_whenCreated_returnsInitialUnit() {
        final var t = new Temperature(1, TemperatureUnit.CELSIUS);

        assertEquals(TemperatureUnit.CELSIUS, t.getUnit());
    }

    /**
     * Checks that a new unit replaces the previous one.
     */
    @Test
    void setUnit_whenValidUnit_updatesUnit() {
        final var t = new Temperature(1, TemperatureUnit.CELSIUS);

        t.setUnit(TemperatureUnit.KELVIN);

        assertEquals(TemperatureUnit.KELVIN, t.getUnit());
    }

    /**
     * Checks that a null unit is rejected.
     */
    @Test
    void setUnit_whenNullUnit_throwsIllegalArgumentException() {
        final var t = new Temperature(1, TemperatureUnit.CELSIUS);

        assertThrows(IllegalArgumentException.class, () -> t.setUnit(null));
    }

    /**
     * Checks that two double values with units are added into the result unit.
     */
    @Test
    void add_whenTwoDoublesAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Temperature.add(value1, TemperatureUnit.CELSIUS, value2, TemperatureUnit.CELSIUS,
                TemperatureUnit.KELVIN);

        // check
        final var expected = TemperatureConverter.celsiusToKelvin(value1 + value2);
        assertEquals(expected, result, ERROR);

        // test again for different units
        final var value2b = TemperatureConverter.celsiusToFahrenheit(value2);
        final var result2 = Temperature.add(value1, TemperatureUnit.CELSIUS, value2b, TemperatureUnit.FAHRENHEIT,
                TemperatureUnit.KELVIN);

        // check
        assertEquals(expected, result2, ERROR);
    }

    /**
     * Checks that two BigDecimal values with units are added into the result unit.
     */
    @Test
    void add_whenTwoBigDecimalsAndResultUnit_returnsSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Temperature.add(new BigDecimal(value1), TemperatureUnit.CELSIUS,
                new BigDecimal(value2), TemperatureUnit.CELSIUS, TemperatureUnit.KELVIN);

        // check
        final var expected = TemperatureConverter.celsiusToKelvin(value1 + value2);
        assertEquals(expected, result.doubleValue(), ERROR);

        // test again for different units
        final var value2b = TemperatureConverter.celsiusToFahrenheit(value2);
        final var result2 = Temperature.add(new BigDecimal(value1), TemperatureUnit.CELSIUS,
                new BigDecimal(value2b), TemperatureUnit.FAHRENHEIT, TemperatureUnit.KELVIN);

        // check
        assertEquals(expected, result2.doubleValue(), ERROR);
    }

    /**
     * Checks that two temperatures are added and the sum is stored in the result without modifying the inputs.
     */
    @Test
    void add_whenTwoTemperaturesAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Temperature(value1, TemperatureUnit.CELSIUS);
        final var t2 = new Temperature(value2, TemperatureUnit.CELSIUS);

        final var result = new Temperature(0.0, TemperatureUnit.KELVIN);
        Temperature.add(t1, t2, result);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TemperatureUnit.CELSIUS, t2.getUnit());
        assertEquals(value2, t2.getValue().doubleValue(), 0.0);

        final var expected = TemperatureConverter.celsiusToKelvin(value1 + value2);
        assertEquals(TemperatureUnit.KELVIN, result.getUnit());
        assertEquals(expected, result.getValue().doubleValue(), ERROR);

        // test again for different units
        final var value2b = TemperatureConverter.celsiusToFahrenheit(value2);
        final var t2b = new Temperature(value2b, TemperatureUnit.FAHRENHEIT);

        final var result2 = new Temperature(0.0, TemperatureUnit.KELVIN);
        Temperature.add(t1, t2b, result2);

        // check
        assertEquals(TemperatureUnit.KELVIN, result2.getUnit());
        assertEquals(expected, result2.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding two temperatures returns a new temperature in the result unit.
     */
    @Test
    void addAndReturnNew_whenTwoTemperaturesAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Temperature(value1, TemperatureUnit.CELSIUS);
        final var t2 = new Temperature(value2, TemperatureUnit.CELSIUS);

        final var result = Temperature.addAndReturnNew(t1, t2, TemperatureUnit.KELVIN);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TemperatureUnit.CELSIUS, t2.getUnit());
        assertEquals(value2, t2.getValue().doubleValue(), 0.0);

        final var expected = TemperatureConverter.celsiusToKelvin(value1 + value2);
        assertEquals(TemperatureUnit.KELVIN, result.getUnit());
        assertEquals(expected, result.getValue().doubleValue(), ERROR);

        // test again for different units
        final var value2b = TemperatureConverter.celsiusToFahrenheit(value2);
        final var t2b = new Temperature(value2b, TemperatureUnit.FAHRENHEIT);

        final var result2 = Temperature.addAndReturnNew(t1, t2b, TemperatureUnit.KELVIN);

        // check
        assertEquals(TemperatureUnit.KELVIN, result2.getUnit());
        assertEquals(expected, result2.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a double value to an instance returns a new temperature.
     */
    @Test
    void addAndReturnNew_whenDoubleValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Temperature(value1, TemperatureUnit.CELSIUS);

        final var result = t1.addAndReturnNew(value2, TemperatureUnit.CELSIUS, TemperatureUnit.KELVIN);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        final var expected = TemperatureConverter.celsiusToKelvin(value1 + value2);
        assertEquals(TemperatureUnit.KELVIN, result.getUnit());
        assertEquals(expected, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a BigDecimal value to an instance returns a new temperature.
     */
    @Test
    void addAndReturnNew_whenBigDecimalValueAndUnits_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Temperature(value1, TemperatureUnit.CELSIUS);

        final var result = t1.addAndReturnNew(new BigDecimal(value2), TemperatureUnit.CELSIUS, TemperatureUnit.KELVIN);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        final var expected = TemperatureConverter.celsiusToKelvin(value1 + value2);
        assertEquals(TemperatureUnit.KELVIN, result.getUnit());
        assertEquals(expected, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that adding a temperature to an instance returns a new temperature in the result unit.
     */
    @Test
    void addAndReturnNew_whenTemperatureAndResultUnit_returnsNewSum() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Temperature(value1, TemperatureUnit.CELSIUS);
        final var t2 = new Temperature(value2, TemperatureUnit.CELSIUS);

        final var result = t1.addAndReturnNew(t2, TemperatureUnit.KELVIN);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TemperatureUnit.CELSIUS, t2.getUnit());
        assertEquals(value2, t2.getValue().doubleValue(), 0.0);

        final var expected = TemperatureConverter.celsiusToKelvin(value1 + value2);
        assertEquals(TemperatureUnit.KELVIN, result.getUnit());
        assertEquals(expected, result.getValue().doubleValue(), ERROR);

        // test again for different units
        final var value2b = TemperatureConverter.celsiusToFahrenheit(value2);
        final var t2b = new Temperature(value2b, TemperatureUnit.FAHRENHEIT);

        final var result2 = t1.addAndReturnNew(t2b, TemperatureUnit.KELVIN);

        // check
        assertEquals(TemperatureUnit.KELVIN, result2.getUnit());
        assertEquals(expected, result2.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a double value with unit is added to the instance.
     */
    @Test
    void add_whenDoubleValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Temperature(value1, TemperatureUnit.CELSIUS);

        t1.add(value2, TemperatureUnit.CELSIUS);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1.getUnit());
        assertEquals(value1 + value2, t1.getValue().doubleValue(), ERROR);

        // test again for different units
        final var value2b = TemperatureConverter.celsiusToFahrenheit(value2);
        final var t1b = new Temperature(value1, TemperatureUnit.CELSIUS);

        t1b.add(value2b, TemperatureUnit.FAHRENHEIT);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1b.getUnit());
        assertEquals(value1 + value2, t1b.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value with unit is added to the instance.
     */
    @Test
    void add_whenBigDecimalValueAndUnit_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Temperature(value1, TemperatureUnit.CELSIUS);

        t1.add(new BigDecimal(value2), TemperatureUnit.CELSIUS);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1.getUnit());
        assertEquals(value1 + value2, t1.getValue().doubleValue(), ERROR);

        // test again for different units
        final var value2b = TemperatureConverter.celsiusToFahrenheit(value2);
        final var t1b = new Temperature(value1, TemperatureUnit.CELSIUS);

        t1b.add(new BigDecimal(value2b), TemperatureUnit.FAHRENHEIT);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1b.getUnit());
        assertEquals(value1 + value2, t1b.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a temperature is added to the instance without modifying the argument.
     */
    @Test
    void add_whenTemperature_addsToInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Temperature(value1, TemperatureUnit.CELSIUS);
        final var t2 = new Temperature(value2, TemperatureUnit.CELSIUS);

        t1.add(t2);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1.getUnit());
        assertEquals(value1 + value2, t1.getValue().doubleValue(), ERROR);

        assertEquals(TemperatureUnit.CELSIUS, t2.getUnit());
        assertEquals(value2, t2.getValue().doubleValue(), 0.0);

        // test again for different units
        final var value2b = TemperatureConverter.celsiusToFahrenheit(value2);
        final var t1b = new Temperature(value1, TemperatureUnit.CELSIUS);
        final var t2b = new Temperature(value2b, TemperatureUnit.FAHRENHEIT);

        t1b.add(t2b);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1b.getUnit());
        assertEquals(value1 + value2, t1b.getValue().doubleValue(), ERROR);

        assertEquals(TemperatureUnit.FAHRENHEIT, t2b.getUnit());
        assertEquals(value2b, t2b.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that the sum of the instance and a temperature is stored in the result.
     */
    @Test
    void add_whenTemperatureAndResult_storesSumInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Temperature(value1, TemperatureUnit.CELSIUS);
        final var t2 = new Temperature(value2, TemperatureUnit.CELSIUS);

        final var result = new Temperature(0.0, TemperatureUnit.KELVIN);
        t1.add(t2, result);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TemperatureUnit.CELSIUS, t2.getUnit());
        assertEquals(value2, t2.getValue().doubleValue(), 0.0);

        final var expected = TemperatureConverter.celsiusToKelvin(value1 + value2);
        assertEquals(TemperatureUnit.KELVIN, result.getUnit());
        assertEquals(expected, result.getValue().doubleValue(), ERROR);

        // test again for different units
        final var value2b = TemperatureConverter.celsiusToFahrenheit(value2);
        final var t2b = new Temperature(value2b, TemperatureUnit.FAHRENHEIT);

        final var result2 = new Temperature(0.0, TemperatureUnit.KELVIN);
        t1.add(t2b, result2);

        // check
        assertEquals(TemperatureUnit.KELVIN, result2.getUnit());
        assertEquals(expected, result2.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that two double values with units are subtracted into the result unit.
     */
    @Test
    void subtract_whenTwoDoublesAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Temperature.subtract(value1, TemperatureUnit.CELSIUS,
                value2, TemperatureUnit.CELSIUS, TemperatureUnit.KELVIN);

        // check
        final var expected = TemperatureConverter.celsiusToKelvin(value1 - value2);
        assertEquals(expected, result, ERROR);

        // test again for different units
        final var value2b = TemperatureConverter.celsiusToFahrenheit(value2);
        final var result2 = Temperature.subtract(value1, TemperatureUnit.CELSIUS,
                value2b, TemperatureUnit.FAHRENHEIT, TemperatureUnit.KELVIN);

        // check
        assertEquals(expected, result2, ERROR);
    }

    /**
     * Checks that two BigDecimal values with units are subtracted into the result unit.
     */
    @Test
    void subtract_whenTwoBigDecimalsAndResultUnit_returnsDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var result = Temperature.subtract(new BigDecimal(value1), TemperatureUnit.CELSIUS,
                new BigDecimal(value2), TemperatureUnit.CELSIUS, TemperatureUnit.KELVIN);

        // check
        final var expected = TemperatureConverter.celsiusToKelvin(value1 - value2);
        assertEquals(expected, result.doubleValue(), ERROR);

        // test again for different units
        final var value2b = TemperatureConverter.celsiusToFahrenheit(value2);
        final var result2 = Temperature.subtract(new BigDecimal(value1), TemperatureUnit.CELSIUS,
                new BigDecimal(value2b), TemperatureUnit.FAHRENHEIT, TemperatureUnit.KELVIN);

        // check
        assertEquals(expected, result2.doubleValue(), ERROR);
    }

    /**
     * Checks that two temperatures are subtracted and the difference is stored in the result without modifying the
     * inputs.
     */
    @Test
    void subtract_whenTwoTemperaturesAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Temperature(value1, TemperatureUnit.CELSIUS);
        final var t2 = new Temperature(value2, TemperatureUnit.CELSIUS);

        final var result = new Temperature(0.0, TemperatureUnit.KELVIN);
        Temperature.subtract(t1, t2, result);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TemperatureUnit.CELSIUS, t2.getUnit());
        assertEquals(value2, t2.getValue().doubleValue(), 0.0);

        final var expected = TemperatureConverter.celsiusToKelvin(value1 - value2);
        assertEquals(TemperatureUnit.KELVIN, result.getUnit());
        assertEquals(expected, result.getValue().doubleValue(), ERROR);

        // test again for different units
        final var value2b = TemperatureConverter.celsiusToFahrenheit(value2);
        final var t2b = new Temperature(value2b, TemperatureUnit.FAHRENHEIT);

        final var result2 = new Temperature(0.0, TemperatureUnit.KELVIN);
        Temperature.subtract(t1, t2b, result2);

        // check
        assertEquals(TemperatureUnit.KELVIN, result2.getUnit());
        assertEquals(expected, result2.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting two temperatures returns a new temperature in the result unit.
     */
    @Test
    void subtractAndReturnNew_whenTwoTemperaturesAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Temperature(value1, TemperatureUnit.CELSIUS);
        final var t2 = new Temperature(value2, TemperatureUnit.CELSIUS);

        final var result = Temperature.subtractAndReturnNew(t1, t2, TemperatureUnit.KELVIN);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TemperatureUnit.CELSIUS, t2.getUnit());
        assertEquals(value2, t2.getValue().doubleValue(), 0.0);

        final var expected = TemperatureConverter.celsiusToKelvin(value1 - value2);
        assertEquals(TemperatureUnit.KELVIN, result.getUnit());
        assertEquals(expected, result.getValue().doubleValue(), ERROR);

        // test again for different units
        final var value2b = TemperatureConverter.celsiusToFahrenheit(value2);
        final var t2b = new Temperature(value2b, TemperatureUnit.FAHRENHEIT);

        final var result2 = Temperature.subtractAndReturnNew(t1, t2b, TemperatureUnit.KELVIN);

        // check
        assertEquals(TemperatureUnit.KELVIN, result2.getUnit());
        assertEquals(expected, result2.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a double value from an instance returns a new temperature.
     */
    @Test
    void subtractAndReturnNew_whenDoubleValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Temperature(value1, TemperatureUnit.CELSIUS);

        final var result = t1.subtractAndReturnNew(value2, TemperatureUnit.CELSIUS, TemperatureUnit.KELVIN);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        final var expected = TemperatureConverter.celsiusToKelvin(value1 - value2);
        assertEquals(TemperatureUnit.KELVIN, result.getUnit());
        assertEquals(expected, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a BigDecimal value from an instance returns a new temperature.
     */
    @Test
    void subtractAndReturnNew_whenBigDecimalValueAndUnits_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Temperature(value1, TemperatureUnit.CELSIUS);

        final var result = t1.subtractAndReturnNew(new BigDecimal(value2), TemperatureUnit.CELSIUS,
                TemperatureUnit.KELVIN);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        final var expected = TemperatureConverter.celsiusToKelvin(value1 - value2);
        assertEquals(TemperatureUnit.KELVIN, result.getUnit());
        assertEquals(expected, result.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that subtracting a temperature from an instance returns a new temperature in the result unit.
     */
    @Test
    void subtractAndReturnNew_whenTemperatureAndResultUnit_returnsNewDifference() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Temperature(value1, TemperatureUnit.CELSIUS);
        final var t2 = new Temperature(value2, TemperatureUnit.CELSIUS);

        final var result = t1.subtractAndReturnNew(t2, TemperatureUnit.KELVIN);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TemperatureUnit.CELSIUS, t2.getUnit());
        assertEquals(value2, t2.getValue().doubleValue(), 0.0);

        final var expected = TemperatureConverter.celsiusToKelvin(value1 - value2);
        assertEquals(TemperatureUnit.KELVIN, result.getUnit());
        assertEquals(expected, result.getValue().doubleValue(), ERROR);

        // test again for different units
        final var value2b = TemperatureConverter.celsiusToFahrenheit(value2);
        final var t2b = new Temperature(value2b, TemperatureUnit.FAHRENHEIT);

        final var result2 = t1.subtractAndReturnNew(t2b, TemperatureUnit.KELVIN);

        // check
        assertEquals(TemperatureUnit.KELVIN, result2.getUnit());
        assertEquals(expected, result2.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a double value with unit is subtracted from the instance.
     */
    @Test
    void subtract_whenDoubleValueAndUnit_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Temperature(value1, TemperatureUnit.CELSIUS);

        t1.subtract(value2, TemperatureUnit.CELSIUS);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1.getUnit());
        assertEquals(value1 - value2, t1.getValue().doubleValue(), ERROR);

        // test again for different units
        final var value2b = TemperatureConverter.celsiusToFahrenheit(value2);
        final var t1b = new Temperature(value1, TemperatureUnit.CELSIUS);

        t1b.subtract(value2b, TemperatureUnit.FAHRENHEIT);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1b.getUnit());
        assertEquals(value1 - value2, t1b.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value with unit is subtracted from the instance.
     */
    @Test
    void subtract_whenBigDecimalValueAndUnit_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Temperature(value1, TemperatureUnit.CELSIUS);

        t1.subtract(new BigDecimal(value2), TemperatureUnit.CELSIUS);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1.getUnit());
        assertEquals(value1 - value2, t1.getValue().doubleValue(), ERROR);

        // test again for different units
        final var value2b = TemperatureConverter.celsiusToFahrenheit(value2);
        final var t1b = new Temperature(value1, TemperatureUnit.CELSIUS);

        t1b.subtract(new BigDecimal(value2b), TemperatureUnit.FAHRENHEIT);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1b.getUnit());
        assertEquals(value1 - value2, t1b.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a temperature is subtracted from the instance without modifying the argument.
     */
    @Test
    void subtract_whenTemperature_subtractsFromInstance() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Temperature(value1, TemperatureUnit.CELSIUS);
        final var t2 = new Temperature(value2, TemperatureUnit.CELSIUS);

        t1.subtract(t2);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1.getUnit());
        assertEquals(value1 - value2, t1.getValue().doubleValue(), ERROR);

        assertEquals(TemperatureUnit.CELSIUS, t2.getUnit());
        assertEquals(value2, t2.getValue().doubleValue(), 0.0);

        // test again for different units
        final var value2b = TemperatureConverter.celsiusToFahrenheit(value2);
        final var t1b = new Temperature(value1, TemperatureUnit.CELSIUS);
        final var t2b = new Temperature(value2b, TemperatureUnit.FAHRENHEIT);

        t1b.subtract(t2b);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1b.getUnit());
        assertEquals(value1 - value2, t1b.getValue().doubleValue(), ERROR);

        assertEquals(TemperatureUnit.FAHRENHEIT, t2b.getUnit());
        assertEquals(value2b, t2b.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that the difference of the instance and a temperature is stored in the result.
     */
    @Test
    void subtract_whenTemperatureAndResult_storesDifferenceInResult() {
        final var r = new Random();
        final var value1 = r.nextDouble();
        final var value2 = r.nextDouble();

        final var t1 = new Temperature(value1, TemperatureUnit.CELSIUS);
        final var t2 = new Temperature(value2, TemperatureUnit.CELSIUS);

        final var result = new Temperature(0.0, TemperatureUnit.KELVIN);
        t1.subtract(t2, result);

        // check
        assertEquals(TemperatureUnit.CELSIUS, t1.getUnit());
        assertEquals(value1, t1.getValue().doubleValue(), 0.0);

        assertEquals(TemperatureUnit.CELSIUS, t2.getUnit());
        assertEquals(value2, t2.getValue().doubleValue(), 0.0);

        final var expected = TemperatureConverter.celsiusToKelvin(value1 - value2);
        assertEquals(TemperatureUnit.KELVIN, result.getUnit());
        assertEquals(expected, result.getValue().doubleValue(), ERROR);

        // test again for different units
        final var value2b = TemperatureConverter.celsiusToFahrenheit(value2);
        final var t2b = new Temperature(value2b, TemperatureUnit.FAHRENHEIT);

        final var result2 = new Temperature(0.0, TemperatureUnit.KELVIN);
        t1.subtract(t2b, result2);

        // check
        assertEquals(TemperatureUnit.KELVIN, result2.getUnit());
        assertEquals(expected, result2.getValue().doubleValue(), ERROR);
    }

    /**
     * Checks that a serialized and deserialized temperature equals the original but is a different instance.
     */
    @Test
    void serializeDeserialize_whenSerialized_returnsEqualInstance() throws IOException, ClassNotFoundException {
        final var value = new Random().nextDouble();
        final var t1 = new Temperature(value, TemperatureUnit.CELSIUS);

        final var bytes = SerializationHelper.serialize(t1);
        final var t2 = SerializationHelper.deserialize(bytes);

        assertEquals(t1, t2);
        assertNotSame(t1, t2);
    }
}
