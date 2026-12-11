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

import java.math.BigDecimal;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for {@link TemperatureConverter}.
 */
class TemperatureConverterTest {

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Numerator of the ratio of Fahrenheit to Celsius degrees.
     */
    private static final double FAHRENHEIT_RATIO_NUMERATOR = 9.0;

    /**
     * Denominator of the ratio of Fahrenheit to Celsius degrees.
     */
    private static final double FAHRENHEIT_RATIO_DENOMINATOR = 5.0;

    /**
     * Fahrenheit value equivalent to zero degrees Celsius.
     */
    private static final double FREEZING_POINT_FAHRENHEIT = 32.0;

    /**
     * Checks conversion between kelvin and Celsius in both directions.
     */
    @Test
    void kelvinToCelsius_whenValue_convertsInBothDirections() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue + TemperatureConverter.ABSOLUTE_ZERO,
                TemperatureConverter.kelvinToCelsius(inputValue), ERROR);
        assertEquals(inputValue - TemperatureConverter.ABSOLUTE_ZERO,
                TemperatureConverter.celsiusToKelvin(inputValue), ERROR);

        assertEquals(inputValue, TemperatureConverter.celsiusToKelvin(
                TemperatureConverter.kelvinToCelsius(inputValue)), ERROR);
        assertEquals(inputValue, TemperatureConverter.kelvinToCelsius(
                TemperatureConverter.celsiusToKelvin(inputValue)), ERROR);
    }

    /**
     * Checks conversion between Celsius and Fahrenheit in both directions.
     */
    @Test
    void celsiusToFahrenheit_whenValue_convertsInBothDirections() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue * FAHRENHEIT_RATIO_NUMERATOR / FAHRENHEIT_RATIO_DENOMINATOR + FREEZING_POINT_FAHRENHEIT,
                TemperatureConverter.celsiusToFahrenheit(inputValue),
                ERROR);
        assertEquals((inputValue - FREEZING_POINT_FAHRENHEIT) * FAHRENHEIT_RATIO_DENOMINATOR
                / FAHRENHEIT_RATIO_NUMERATOR,
                TemperatureConverter.fahrenheitToCelsius(inputValue),
                ERROR);

        assertEquals(inputValue, TemperatureConverter.fahrenheitToCelsius(
                TemperatureConverter.celsiusToFahrenheit(inputValue)), ERROR);
        assertEquals(inputValue, TemperatureConverter.celsiusToFahrenheit(
                TemperatureConverter.fahrenheitToCelsius(inputValue)), ERROR);
    }

    /**
     * Checks that a double value is converted between every pair of units.
     */
    @Test
    void convert_whenDoubleValueAndUnits_returnsConvertedValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue, TemperatureConverter.convert(inputValue,
                TemperatureUnit.CELSIUS, TemperatureUnit.CELSIUS), ERROR);
        assertEquals(TemperatureConverter.celsiusToFahrenheit(inputValue), TemperatureConverter.convert(inputValue,
                TemperatureUnit.CELSIUS, TemperatureUnit.FAHRENHEIT), ERROR);
        assertEquals(TemperatureConverter.celsiusToKelvin(inputValue), TemperatureConverter.convert(inputValue,
                TemperatureUnit.CELSIUS, TemperatureUnit.KELVIN), ERROR);

        assertEquals(TemperatureConverter.fahrenheitToCelsius(inputValue), TemperatureConverter.convert(inputValue,
                TemperatureUnit.FAHRENHEIT, TemperatureUnit.CELSIUS), ERROR);
        assertEquals(inputValue, TemperatureConverter.convert(inputValue, TemperatureUnit.FAHRENHEIT,
                TemperatureUnit.FAHRENHEIT), ERROR);
        assertEquals(TemperatureConverter.celsiusToKelvin(TemperatureConverter.fahrenheitToCelsius(inputValue)),
                TemperatureConverter.convert(inputValue, TemperatureUnit.FAHRENHEIT, TemperatureUnit.KELVIN), ERROR);

        assertEquals(TemperatureConverter.kelvinToCelsius(inputValue), TemperatureConverter.convert(inputValue,
                TemperatureUnit.KELVIN, TemperatureUnit.CELSIUS), ERROR);
        assertEquals(TemperatureConverter.celsiusToFahrenheit(TemperatureConverter.kelvinToCelsius(inputValue)),
                TemperatureConverter.convert(inputValue, TemperatureUnit.KELVIN, TemperatureUnit.FAHRENHEIT), ERROR);
        assertEquals(inputValue, TemperatureConverter.convert(inputValue, TemperatureUnit.KELVIN,
                TemperatureUnit.KELVIN), ERROR);
    }

    /**
     * Checks that a BigDecimal value converted to the same unit is unchanged.
     */
    @Test
    void convert_whenBigDecimalValueAndSameUnit_returnsSameValue() {
        final var inputValue = BigDecimal.valueOf(new Random().nextDouble());

        assertEquals(inputValue.doubleValue(), TemperatureConverter.convert(inputValue,
                        TemperatureUnit.KELVIN, TemperatureUnit.KELVIN).doubleValue(), ERROR);
    }

    /**
     * Checks that a temperature converted to a unit is stored in the output without modifying the input.
     */
    @Test
    void convert_whenTemperatureAndOutputUnit_storesConvertedValueInOutput() {
        final var value = new Random().nextDouble();
        final var inputTemperature = new Temperature(value, TemperatureUnit.CELSIUS);

        final var outputTemperature = new Temperature();
        TemperatureConverter.convert(inputTemperature, TemperatureUnit.KELVIN, outputTemperature);

        // check
        assertEquals(value, inputTemperature.getValue().doubleValue(), 0.0);
        assertEquals(TemperatureUnit.CELSIUS, inputTemperature.getUnit());

        assertEquals(TemperatureUnit.KELVIN, outputTemperature.getUnit());
        assertEquals(TemperatureConverter.convert(value, inputTemperature.getUnit(),
                outputTemperature.getUnit()), outputTemperature.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that a temperature is converted in place to the requested unit.
     */
    @Test
    void convert_whenTemperatureAndUnit_updatesTemperatureInPlace() {
        final var value = new Random().nextDouble();
        final var temperature = new Temperature(value, TemperatureUnit.CELSIUS);

        TemperatureConverter.convert(temperature, TemperatureUnit.KELVIN);

        // check
        assertEquals(TemperatureUnit.KELVIN, temperature.getUnit());
        assertEquals(TemperatureConverter.convert(value, TemperatureUnit.CELSIUS,
                TemperatureUnit.KELVIN), temperature.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that a new converted temperature is returned without modifying the input.
     */
    @Test
    void convertAndReturnNew_whenTemperatureAndUnit_returnsNewConvertedTemperature() {
        final var value = new Random().nextDouble();
        final var inputTemperature = new Temperature(value, TemperatureUnit.CELSIUS);

        final var outputTemperature = TemperatureConverter.convertAndReturnNew(inputTemperature,
                TemperatureUnit.KELVIN);

        // check
        assertEquals(value, inputTemperature.getValue().doubleValue(), 0.0);
        assertEquals(TemperatureUnit.CELSIUS, inputTemperature.getUnit());

        assertEquals(TemperatureUnit.KELVIN, outputTemperature.getUnit());
        assertEquals(TemperatureConverter.convert(value, inputTemperature.getUnit(), outputTemperature.getUnit()),
                outputTemperature.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that a temperature is converted into the unit of the output temperature.
     */
    @Test
    void convert_whenInputAndOutputTemperature_storesConvertedValueInOutput() {
        final var value = new Random().nextDouble();
        final var inputTemperature = new Temperature(value, TemperatureUnit.CELSIUS);

        final var outputTemperature = new Temperature();
        outputTemperature.setUnit(TemperatureUnit.KELVIN);
        TemperatureConverter.convert(inputTemperature, outputTemperature);

        // check
        assertEquals(value, inputTemperature.getValue().doubleValue(), 0.0);
        assertEquals(TemperatureUnit.CELSIUS, inputTemperature.getUnit());

        assertEquals(TemperatureUnit.KELVIN, outputTemperature.getUnit());
        assertEquals(TemperatureConverter.convert(value, inputTemperature.getUnit(), outputTemperature.getUnit()),
                outputTemperature.getValue().doubleValue(), 0.0);
    }
}
