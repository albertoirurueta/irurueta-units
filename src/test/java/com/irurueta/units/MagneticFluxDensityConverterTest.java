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
 * Unit tests for {@link MagneticFluxDensityConverter}.
 */
class MagneticFluxDensityConverterTest {

    /**
     * Teslas in one nanotesla.
     */
    private static final double TESLA_PER_NANOTESLA = 1e-9;

    /**
     * Teslas in one microtesla.
     */
    private static final double TESLA_PER_MICROTESLA = 1e-6;

    /**
     * Teslas in one millitesla.
     */
    private static final double TESLA_PER_MILLITESLA = 1e-3;

    /**
     * Teslas in one kilotesla.
     */
    private static final double TESLA_PER_KILOTESLA = 1e3;

    /**
     * Teslas in one megatesla.
     */
    private static final double TESLA_PER_MEGATESLA = 1e6;

    /**
     * Teslas in one gigatesla.
     */
    private static final double TESLA_PER_GIGATESLA = 1e9;

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Checks conversion between teslas and nanoteslas in both directions.
     */
    @Test
    void teslaToNanotesla_whenValue_convertsInBothDirections() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue / TESLA_PER_NANOTESLA,
                MagneticFluxDensityConverter.teslaToNanoTesla(inputValue), ERROR);
        assertEquals(inputValue * TESLA_PER_NANOTESLA,
                MagneticFluxDensityConverter.nanoTeslaToTesla(inputValue), ERROR);
    }

    /**
     * Checks conversion between teslas and microteslas in both directions.
     */
    @Test
    void teslaToMicrotesla_whenValue_convertsInBothDirections() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue / TESLA_PER_MICROTESLA,
                MagneticFluxDensityConverter.teslaToMicroTesla(inputValue), ERROR);
        assertEquals(inputValue * TESLA_PER_MICROTESLA,
                MagneticFluxDensityConverter.microTeslaToTesla(inputValue), ERROR);
    }

    /**
     * Checks conversion between teslas and milliteslas in both directions.
     */
    @Test
    void teslaToMillitesla_whenValue_convertsInBothDirections() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue / TESLA_PER_MILLITESLA,
                MagneticFluxDensityConverter.teslaToMilliTesla(inputValue), ERROR);
        assertEquals(inputValue * TESLA_PER_MILLITESLA,
                MagneticFluxDensityConverter.milliTeslaToTesla(inputValue), ERROR);
    }

    /**
     * Checks conversion between teslas and kiloteslas in both directions.
     */
    @Test
    void teslaToKilotesla_whenValue_convertsInBothDirections() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue / TESLA_PER_KILOTESLA,
                MagneticFluxDensityConverter.teslaToKiloTesla(inputValue), ERROR);
        assertEquals(inputValue * TESLA_PER_KILOTESLA,
                MagneticFluxDensityConverter.kiloTeslaToTesla(inputValue), ERROR);
    }

    /**
     * Checks conversion between teslas and megateslas in both directions.
     */
    @Test
    void teslaToMegatesla_whenValue_convertsInBothDirections() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue / TESLA_PER_MEGATESLA,
                MagneticFluxDensityConverter.teslaToMegaTesla(inputValue), ERROR);
        assertEquals(inputValue * TESLA_PER_MEGATESLA,
                MagneticFluxDensityConverter.megaTeslaToTesla(inputValue), ERROR);
    }

    /**
     * Checks conversion between teslas and gigateslas in both directions.
     */
    @Test
    void teslaToGigatesla_whenValue_convertsInBothDirections() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue / TESLA_PER_GIGATESLA,
                MagneticFluxDensityConverter.teslaToGigaTesla(inputValue), ERROR);
        assertEquals(inputValue * TESLA_PER_GIGATESLA,
                MagneticFluxDensityConverter.gigaTeslaToTesla(inputValue), ERROR);
    }

    /**
     * Checks that a primitive value in nanoteslas is converted to every unit.
     */
    @Test
    void convert_whenDoubleValueFromNanotesla_returnsConvertedValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue, MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.NANOTESLA,
                        MagneticFluxDensityUnit.NANOTESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToMicroTesla(
                MagneticFluxDensityConverter.nanoTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.NANOTESLA,
                        MagneticFluxDensityUnit.MICROTESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToMilliTesla(
                MagneticFluxDensityConverter.nanoTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.NANOTESLA,
                        MagneticFluxDensityUnit.MILLITESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.nanoTeslaToTesla(inputValue),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.NANOTESLA,
                        MagneticFluxDensityUnit.TESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToKiloTesla(
                MagneticFluxDensityConverter.nanoTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.NANOTESLA,
                        MagneticFluxDensityUnit.KILOTESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToMegaTesla(
                MagneticFluxDensityConverter.nanoTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.NANOTESLA,
                        MagneticFluxDensityUnit.MEGATESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToGigaTesla(
                MagneticFluxDensityConverter.nanoTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.NANOTESLA,
                        MagneticFluxDensityUnit.GIGATESLA), ERROR);
    }

    /**
     * Checks that a primitive value in microteslas is converted to every unit.
     */
    @Test
    void convert_whenDoubleValueFromMicrotesla_returnsConvertedValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(MagneticFluxDensityConverter.teslaToNanoTesla(
                MagneticFluxDensityConverter.microTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MICROTESLA,
                        MagneticFluxDensityUnit.NANOTESLA), ERROR);
        assertEquals(inputValue, MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MICROTESLA,
                        MagneticFluxDensityUnit.MICROTESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToMilliTesla(
                MagneticFluxDensityConverter.microTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MICROTESLA,
                        MagneticFluxDensityUnit.MILLITESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.microTeslaToTesla(inputValue),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MICROTESLA,
                        MagneticFluxDensityUnit.TESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToKiloTesla(
                MagneticFluxDensityConverter.microTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MICROTESLA,
                        MagneticFluxDensityUnit.KILOTESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToMegaTesla(
                MagneticFluxDensityConverter.microTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MICROTESLA,
                        MagneticFluxDensityUnit.MEGATESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToGigaTesla(
                MagneticFluxDensityConverter.microTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MICROTESLA,
                        MagneticFluxDensityUnit.GIGATESLA), ERROR);
    }

    /**
     * Checks that a primitive value in milliteslas is converted to every unit.
     */
    @Test
    void convert_whenDoubleValueFromMillitesla_returnsConvertedValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(MagneticFluxDensityConverter.teslaToNanoTesla(
                MagneticFluxDensityConverter.milliTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MILLITESLA,
                        MagneticFluxDensityUnit.NANOTESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToMicroTesla(
                MagneticFluxDensityConverter.milliTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MILLITESLA,
                        MagneticFluxDensityUnit.MICROTESLA), ERROR);
        assertEquals(inputValue, MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MILLITESLA,
                        MagneticFluxDensityUnit.MILLITESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.milliTeslaToTesla(inputValue),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MILLITESLA,
                        MagneticFluxDensityUnit.TESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToKiloTesla(
                MagneticFluxDensityConverter.milliTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MILLITESLA,
                        MagneticFluxDensityUnit.KILOTESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToMegaTesla(
                MagneticFluxDensityConverter.milliTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MILLITESLA,
                        MagneticFluxDensityUnit.MEGATESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToGigaTesla(
                MagneticFluxDensityConverter.milliTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MILLITESLA,
                        MagneticFluxDensityUnit.GIGATESLA), ERROR);
    }

    /**
     * Checks that a primitive value in teslas is converted to every unit.
     */
    @Test
    void convert_whenDoubleValueFromTesla_returnsConvertedValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(MagneticFluxDensityConverter.teslaToNanoTesla(inputValue),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.TESLA,
                        MagneticFluxDensityUnit.NANOTESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToMicroTesla(inputValue),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.TESLA,
                        MagneticFluxDensityUnit.MICROTESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToMilliTesla(inputValue),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.TESLA,
                        MagneticFluxDensityUnit.MILLITESLA), ERROR);
        assertEquals(inputValue, MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.TESLA,
                        MagneticFluxDensityUnit.TESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToKiloTesla(inputValue),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.TESLA,
                        MagneticFluxDensityUnit.KILOTESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToMegaTesla(inputValue),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.TESLA,
                        MagneticFluxDensityUnit.MEGATESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToGigaTesla(inputValue),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.TESLA,
                        MagneticFluxDensityUnit.GIGATESLA), ERROR);
    }

    /**
     * Checks that a primitive value in kiloteslas is converted to every unit.
     */
    @Test
    void convert_whenDoubleValueFromKilotesla_returnsConvertedValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(MagneticFluxDensityConverter.teslaToNanoTesla(
                MagneticFluxDensityConverter.kiloTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.KILOTESLA,
                        MagneticFluxDensityUnit.NANOTESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToMicroTesla(
                MagneticFluxDensityConverter.kiloTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.KILOTESLA,
                        MagneticFluxDensityUnit.MICROTESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToMilliTesla(
                MagneticFluxDensityConverter.kiloTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.KILOTESLA,
                        MagneticFluxDensityUnit.MILLITESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.kiloTeslaToTesla(inputValue),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.KILOTESLA,
                        MagneticFluxDensityUnit.TESLA), ERROR);
        assertEquals(inputValue, MagneticFluxDensityConverter.convert(inputValue,
                        MagneticFluxDensityUnit.KILOTESLA, MagneticFluxDensityUnit.KILOTESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToMegaTesla(
                MagneticFluxDensityConverter.kiloTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.KILOTESLA,
                        MagneticFluxDensityUnit.MEGATESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToGigaTesla(
                MagneticFluxDensityConverter.kiloTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.KILOTESLA,
                        MagneticFluxDensityUnit.GIGATESLA), ERROR);
    }

    /**
     * Checks that a primitive value in megateslas is converted to every unit.
     */
    @Test
    void convert_whenDoubleValueFromMegatesla_returnsConvertedValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(MagneticFluxDensityConverter.teslaToNanoTesla(
                MagneticFluxDensityConverter.megaTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MEGATESLA,
                        MagneticFluxDensityUnit.NANOTESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToMicroTesla(
                MagneticFluxDensityConverter.megaTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MEGATESLA,
                        MagneticFluxDensityUnit.MICROTESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToMilliTesla(
                MagneticFluxDensityConverter.megaTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MEGATESLA,
                        MagneticFluxDensityUnit.MILLITESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.megaTeslaToTesla(inputValue),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MEGATESLA,
                        MagneticFluxDensityUnit.TESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToKiloTesla(
                MagneticFluxDensityConverter.megaTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MEGATESLA,
                        MagneticFluxDensityUnit.KILOTESLA), ERROR);
        assertEquals(inputValue, MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MEGATESLA,
                        MagneticFluxDensityUnit.MEGATESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToGigaTesla(
                MagneticFluxDensityConverter.megaTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.MEGATESLA,
                        MagneticFluxDensityUnit.GIGATESLA), ERROR);
    }

    /**
     * Checks that a primitive value in gigateslas is converted to every unit.
     */
    @Test
    void convert_whenDoubleValueFromGigatesla_returnsConvertedValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(MagneticFluxDensityConverter.teslaToNanoTesla(
                MagneticFluxDensityConverter.gigaTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.GIGATESLA,
                        MagneticFluxDensityUnit.NANOTESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToMicroTesla(
                MagneticFluxDensityConverter.gigaTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.GIGATESLA,
                        MagneticFluxDensityUnit.MICROTESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToMilliTesla(
                MagneticFluxDensityConverter.gigaTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.GIGATESLA,
                        MagneticFluxDensityUnit.MILLITESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.gigaTeslaToTesla(inputValue),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.GIGATESLA,
                        MagneticFluxDensityUnit.TESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToKiloTesla(
                MagneticFluxDensityConverter.gigaTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.GIGATESLA,
                        MagneticFluxDensityUnit.KILOTESLA), ERROR);
        assertEquals(MagneticFluxDensityConverter.teslaToMegaTesla(
                MagneticFluxDensityConverter.gigaTeslaToTesla(inputValue)),
                MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.GIGATESLA,
                        MagneticFluxDensityUnit.MEGATESLA), ERROR);
        assertEquals(inputValue, MagneticFluxDensityConverter.convert(inputValue, MagneticFluxDensityUnit.GIGATESLA,
                        MagneticFluxDensityUnit.GIGATESLA), ERROR);
    }

    /**
     * Checks that a BigDecimal value is returned unchanged when converting to the same unit.
     */
    @Test
    void convert_whenBigDecimalValueAndSameUnit_returnsSameValue() {
        final var inputValue = BigDecimal.valueOf(new Random().nextDouble());

        assertEquals(inputValue.doubleValue(), MagneticFluxDensityConverter.convert(inputValue,
                        MagneticFluxDensityUnit.TESLA, MagneticFluxDensityUnit.TESLA).doubleValue(), ERROR);
    }

    /**
     * Checks that a measurement is converted into an output measurement with the given unit.
     */
    @Test
    void convert_whenMeasurementAndOutputUnit_storesConvertedValueInOutput() {
        final var value = new Random().nextDouble();
        final var inputB = new MagneticFluxDensity(value, MagneticFluxDensityUnit.MICROTESLA);

        final var outputB = new MagneticFluxDensity();
        MagneticFluxDensityConverter.convert(inputB, MagneticFluxDensityUnit.TESLA, outputB);

        // check
        assertEquals(value, inputB.getValue().doubleValue(), 0.0);
        assertEquals(MagneticFluxDensityUnit.MICROTESLA, inputB.getUnit());

        assertEquals(MagneticFluxDensityUnit.TESLA, outputB.getUnit());
        assertEquals(MagneticFluxDensityConverter.convert(value, inputB.getUnit(), outputB.getUnit()),
                outputB.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that a measurement is converted in place to the given unit.
     */
    @Test
    void convert_whenMeasurementAndUnit_updatesMeasurementInPlace() {
        final var value = new Random().nextDouble();
        final var b = new MagneticFluxDensity(value, MagneticFluxDensityUnit.MICROTESLA);

        MagneticFluxDensityConverter.convert(b, MagneticFluxDensityUnit.TESLA);

        // check
        assertEquals(MagneticFluxDensityUnit.TESLA, b.getUnit());
        assertEquals(MagneticFluxDensityConverter.convert(value, MagneticFluxDensityUnit.MICROTESLA,
                MagneticFluxDensityUnit.TESLA), b.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that an input measurement is converted into an output measurement using the output unit.
     */
    @Test
    void convert_whenInputAndOutputMeasurement_storesConvertedValueInOutput() {
        final var value = new Random().nextDouble();
        final var inputB = new MagneticFluxDensity(value, MagneticFluxDensityUnit.MICROTESLA);

        final var outputB = new MagneticFluxDensity();
        outputB.setUnit(MagneticFluxDensityUnit.TESLA);
        MagneticFluxDensityConverter.convert(inputB, outputB);

        // check
        assertEquals(value, inputB.getValue().doubleValue(), 0.0);
        assertEquals(MagneticFluxDensityUnit.MICROTESLA, inputB.getUnit());

        assertEquals(MagneticFluxDensityUnit.TESLA, outputB.getUnit());
        assertEquals(MagneticFluxDensityConverter.convert(value, inputB.getUnit(), outputB.getUnit()),
                outputB.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that a measurement is converted into a new measurement with the given unit.
     */
    @Test
    void convertAndReturnNew_whenMeasurementAndUnit_returnsNewConvertedMeasurement() {
        final var value = new Random().nextDouble();
        final var inputB = new MagneticFluxDensity(value, MagneticFluxDensityUnit.MICROTESLA);

        final var outputB = MagneticFluxDensityConverter.convertAndReturnNew(inputB, MagneticFluxDensityUnit.TESLA);

        // check
        assertEquals(value, inputB.getValue().doubleValue(), 0.0);
        assertEquals(MagneticFluxDensityUnit.MICROTESLA, inputB.getUnit());

        assertEquals(MagneticFluxDensityUnit.TESLA, outputB.getUnit());
        assertEquals(MagneticFluxDensityConverter.convert(value, inputB.getUnit(), outputB.getUnit()),
                outputB.getValue().doubleValue(), 0.0);
    }
}
