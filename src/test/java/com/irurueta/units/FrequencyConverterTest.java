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

import java.math.BigDecimal;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for {@link FrequencyConverter}.
 */
class FrequencyConverterTest {

    /**
     * Hertz in one kilohertz.
     */
    private static final double HERTZ_PER_KILOHERTZ = 1e3;
    /**
     * Hertz in one megahertz.
     */
    private static final double HERTZ_PER_MEGAHERTZ = 1e6;
    /**
     * Hertz in one gigahertz.
     */
    private static final double HERTZ_PER_GIGAHERTZ = 1e9;
    /**
     * Hertz in one terahertz.
     */
    private static final double HERTZ_PER_TERAHERTZ = 1e12;

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Checks conversion between hertz and kilohertz in both directions.
     */
    @Test
    void hertzToKiloHertz_whenValue_convertsInBothDirections() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue / HERTZ_PER_KILOHERTZ, FrequencyConverter.hertzToKiloHertz(inputValue), ERROR);
        assertEquals(inputValue * HERTZ_PER_KILOHERTZ, FrequencyConverter.kiloHertzToHertz(inputValue), ERROR);
    }

    /**
     * Checks conversion between hertz and megahertz in both directions.
     */
    @Test
    void hertzToMegaHertz_whenValue_convertsInBothDirections() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue / HERTZ_PER_MEGAHERTZ, FrequencyConverter.hertzToMegaHertz(inputValue), ERROR);
        assertEquals(inputValue * HERTZ_PER_MEGAHERTZ, FrequencyConverter.megaHertzToHertz(inputValue), ERROR);
    }

    /**
     * Checks conversion between hertz and gigahertz in both directions.
     */
    @Test
    void hertzToGigaHertz_whenValue_convertsInBothDirections() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue / HERTZ_PER_GIGAHERTZ, FrequencyConverter.hertzToGigaHertz(inputValue), ERROR);
        assertEquals(inputValue * HERTZ_PER_GIGAHERTZ, FrequencyConverter.gigaHertzToHertz(inputValue), ERROR);
    }

    /**
     * Checks conversion between hertz and terahertz in both directions.
     */
    @Test
    void hertzToTeraHertz_whenValue_convertsInBothDirections() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue / HERTZ_PER_TERAHERTZ, FrequencyConverter.hertzToTeraHertz(inputValue), ERROR);
        assertEquals(inputValue * HERTZ_PER_TERAHERTZ, FrequencyConverter.teraHertzToHertz(inputValue), ERROR);
    }

    /**
     * Checks conversion of a primitive value from hertz to every unit.
     */
    @Test
    void convert_whenDoubleValueFromHertz_returnsConvertedValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue, FrequencyConverter.convert(inputValue, FrequencyUnit.HERTZ, FrequencyUnit.HERTZ),
                ERROR);
        assertEquals(FrequencyConverter.hertzToKiloHertz(inputValue), FrequencyConverter.convert(inputValue,
                        FrequencyUnit.HERTZ, FrequencyUnit.KILOHERTZ), ERROR);
        assertEquals(FrequencyConverter.hertzToMegaHertz(inputValue), FrequencyConverter.convert(inputValue,
                        FrequencyUnit.HERTZ, FrequencyUnit.MEGAHERTZ), ERROR);
        assertEquals(FrequencyConverter.hertzToGigaHertz(inputValue), FrequencyConverter.convert(inputValue,
                        FrequencyUnit.HERTZ, FrequencyUnit.GIGAHERTZ), ERROR);
        assertEquals(FrequencyConverter.hertzToTeraHertz(inputValue), FrequencyConverter.convert(inputValue,
                        FrequencyUnit.HERTZ, FrequencyUnit.TERAHERTZ), ERROR);
    }

    /**
     * Checks conversion of a primitive value from kilohertz to every unit.
     */
    @Test
    void convert_whenDoubleValueFromKilohertz_returnsConvertedValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(FrequencyConverter.kiloHertzToHertz(inputValue), FrequencyConverter.convert(inputValue,
                        FrequencyUnit.KILOHERTZ, FrequencyUnit.HERTZ), ERROR);
        assertEquals(inputValue, FrequencyConverter.convert(inputValue, FrequencyUnit.KILOHERTZ,
                        FrequencyUnit.KILOHERTZ), ERROR);
        assertEquals(FrequencyConverter.hertzToMegaHertz(FrequencyConverter.kiloHertzToHertz(inputValue)),
                FrequencyConverter.convert(inputValue, FrequencyUnit.KILOHERTZ, FrequencyUnit.MEGAHERTZ), ERROR);
        assertEquals(FrequencyConverter.hertzToGigaHertz(FrequencyConverter.kiloHertzToHertz(inputValue)),
                FrequencyConverter.convert(inputValue, FrequencyUnit.KILOHERTZ, FrequencyUnit.GIGAHERTZ), ERROR);
        assertEquals(FrequencyConverter.hertzToTeraHertz(FrequencyConverter.kiloHertzToHertz(inputValue)),
                FrequencyConverter.convert(inputValue, FrequencyUnit.KILOHERTZ, FrequencyUnit.TERAHERTZ), ERROR);
    }

    /**
     * Checks conversion of a primitive value from megahertz to every unit.
     */
    @Test
    void convert_whenDoubleValueFromMegahertz_returnsConvertedValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(FrequencyConverter.megaHertzToHertz(inputValue), FrequencyConverter.convert(inputValue,
                        FrequencyUnit.MEGAHERTZ, FrequencyUnit.HERTZ), ERROR);
        assertEquals(FrequencyConverter.hertzToKiloHertz(FrequencyConverter.megaHertzToHertz(inputValue)),
                FrequencyConverter.convert(inputValue, FrequencyUnit.MEGAHERTZ, FrequencyUnit.KILOHERTZ), ERROR);
        assertEquals(inputValue, FrequencyConverter.convert(inputValue, FrequencyUnit.MEGAHERTZ,
                        FrequencyUnit.MEGAHERTZ), ERROR);
        assertEquals(FrequencyConverter.hertzToGigaHertz(FrequencyConverter.megaHertzToHertz(inputValue)),
                FrequencyConverter.convert(inputValue, FrequencyUnit.MEGAHERTZ, FrequencyUnit.GIGAHERTZ), ERROR);
        assertEquals(FrequencyConverter.hertzToTeraHertz(FrequencyConverter.megaHertzToHertz(inputValue)),
                FrequencyConverter.convert(inputValue, FrequencyUnit.MEGAHERTZ, FrequencyUnit.TERAHERTZ), ERROR);
    }

    /**
     * Checks conversion of a primitive value from gigahertz to every unit.
     */
    @Test
    void convert_whenDoubleValueFromGigahertz_returnsConvertedValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(FrequencyConverter.gigaHertzToHertz(inputValue),
                FrequencyConverter.convert(inputValue, FrequencyUnit.GIGAHERTZ, FrequencyUnit.HERTZ), ERROR);
        assertEquals(FrequencyConverter.hertzToKiloHertz(FrequencyConverter.gigaHertzToHertz(inputValue)),
                FrequencyConverter.convert(inputValue, FrequencyUnit.GIGAHERTZ, FrequencyUnit.KILOHERTZ), ERROR);
        assertEquals(FrequencyConverter.hertzToMegaHertz(FrequencyConverter.gigaHertzToHertz(inputValue)),
                FrequencyConverter.convert(inputValue, FrequencyUnit.GIGAHERTZ, FrequencyUnit.MEGAHERTZ), ERROR);
        assertEquals(inputValue, FrequencyConverter.convert(inputValue, FrequencyUnit.GIGAHERTZ,
                        FrequencyUnit.GIGAHERTZ), ERROR);
        assertEquals(FrequencyConverter.hertzToTeraHertz(FrequencyConverter.gigaHertzToHertz(inputValue)),
                FrequencyConverter.convert(inputValue, FrequencyUnit.GIGAHERTZ, FrequencyUnit.TERAHERTZ), ERROR);
    }

    /**
     * Checks conversion of a primitive value from terahertz to every unit.
     */
    @Test
    void convert_whenDoubleValueFromTerahertz_returnsConvertedValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(FrequencyConverter.teraHertzToHertz(inputValue),
                FrequencyConverter.convert(inputValue, FrequencyUnit.TERAHERTZ, FrequencyUnit.HERTZ), ERROR);
        assertEquals(FrequencyConverter.hertzToKiloHertz(FrequencyConverter.teraHertzToHertz(inputValue)),
                FrequencyConverter.convert(inputValue, FrequencyUnit.TERAHERTZ, FrequencyUnit.KILOHERTZ), ERROR);
        assertEquals(FrequencyConverter.hertzToMegaHertz(FrequencyConverter.teraHertzToHertz(inputValue)),
                FrequencyConverter.convert(inputValue, FrequencyUnit.TERAHERTZ, FrequencyUnit.MEGAHERTZ), ERROR);
        assertEquals(FrequencyConverter.hertzToGigaHertz(FrequencyConverter.teraHertzToHertz(inputValue)),
                FrequencyConverter.convert(inputValue, FrequencyUnit.TERAHERTZ, FrequencyUnit.GIGAHERTZ), ERROR);
        assertEquals(inputValue, FrequencyConverter.convert(inputValue, FrequencyUnit.TERAHERTZ,
                        FrequencyUnit.TERAHERTZ), ERROR);
    }

    /**
     * Checks that converting a BigDecimal value to the same unit returns the same value.
     */
    @Test
    void convert_whenBigDecimalValueAndSameUnit_returnsSameValue() {
        final var inputValue = BigDecimal.valueOf(new Random().nextDouble());

        assertEquals(inputValue.doubleValue(),
                FrequencyConverter.convert(inputValue, FrequencyUnit.HERTZ, FrequencyUnit.HERTZ).doubleValue(),
                ERROR);
    }

    /**
     * Checks that a frequency is converted into an output frequency leaving the input untouched.
     */
    @Test
    void convert_whenFrequencyAndOutputUnit_storesConvertedValueInOutput() {
        final var value = new Random().nextDouble();
        final var inputFrequency = new Frequency(value, FrequencyUnit.KILOHERTZ);

        final var outputFrequency = new Frequency();
        FrequencyConverter.convert(inputFrequency, FrequencyUnit.HERTZ, outputFrequency);

        // check
        assertEquals(value, inputFrequency.getValue().doubleValue(), 0.0);
        assertEquals(FrequencyUnit.KILOHERTZ, inputFrequency.getUnit());

        assertEquals(FrequencyUnit.HERTZ, outputFrequency.getUnit());
        assertEquals(FrequencyConverter.convert(value, inputFrequency.getUnit(), outputFrequency.getUnit()),
                outputFrequency.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that a frequency is converted in place to the given unit.
     */
    @Test
    void convert_whenFrequencyAndUnit_updatesFrequencyInPlace() {
        final var value = new Random().nextDouble();
        final var frequency = new Frequency(value, FrequencyUnit.KILOHERTZ);

        FrequencyConverter.convert(frequency, FrequencyUnit.HERTZ);

        // check
        assertEquals(FrequencyUnit.HERTZ, frequency.getUnit());
        assertEquals(FrequencyConverter.convert(value, FrequencyUnit.KILOHERTZ, FrequencyUnit.HERTZ),
                frequency.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that a new converted frequency is returned leaving the input untouched.
     */
    @Test
    void convertAndReturnNew_whenFrequencyAndUnit_returnsNewConvertedFrequency() {
        final var value = new Random().nextDouble();
        final var inputFrequency = new Frequency(value, FrequencyUnit.KILOHERTZ);

        final var outputFrequency = FrequencyConverter.convertAndReturnNew(inputFrequency, FrequencyUnit.HERTZ);

        // check
        assertEquals(value, inputFrequency.getValue().doubleValue(), 0.0);
        assertEquals(FrequencyUnit.KILOHERTZ, inputFrequency.getUnit());

        assertEquals(FrequencyUnit.HERTZ, outputFrequency.getUnit());
        assertEquals(FrequencyConverter.convert(value, inputFrequency.getUnit(), outputFrequency.getUnit()),
                outputFrequency.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that a frequency is converted into the unit of an output frequency leaving the input untouched.
     */
    @Test
    void convert_whenInputAndOutputFrequency_storesConvertedValueInOutput() {
        final var value = new Random().nextDouble();
        final var inputFrequency = new Frequency(value, FrequencyUnit.KILOHERTZ);

        final var outputFrequency = new Frequency();
        outputFrequency.setUnit(FrequencyUnit.HERTZ);
        FrequencyConverter.convert(inputFrequency, outputFrequency);

        // check
        assertEquals(value, inputFrequency.getValue().doubleValue(), 0.0);
        assertEquals(FrequencyUnit.KILOHERTZ, inputFrequency.getUnit());

        assertEquals(FrequencyUnit.HERTZ, outputFrequency.getUnit());
        assertEquals(FrequencyConverter.convert(value, inputFrequency.getUnit(), outputFrequency.getUnit()),
                outputFrequency.getValue().doubleValue(), 0.0);
    }
}
