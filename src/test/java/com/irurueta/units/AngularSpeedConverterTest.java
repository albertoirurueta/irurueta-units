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

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link AngularSpeedConverter}.
 */
class AngularSpeedConverterTest {

    /**
     * Degrees in half a turn, that is, in pi radians.
     */
    private static final double DEGREES_PER_HALF_TURN = 180.0;

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Checks conversion between radians per second and degrees per second in both directions.
     */
    @Test
    void radiansPerSecondToDegreesPerSecond_whenValue_convertsInBothDirections() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue * DEGREES_PER_HALF_TURN / Math.PI,
                AngularSpeedConverter.radiansPerSecondToDegreesPerSecond(inputValue), ERROR);
        assertEquals(inputValue * Math.PI / DEGREES_PER_HALF_TURN,
                AngularSpeedConverter.degreesPerSecondToRadiansPerSecond(inputValue), ERROR);
    }

    /**
     * Checks that a double value is converted between all combinations of units.
     */
    @Test
    void convert_whenDoubleValueAndUnits_returnsConvertedValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue, AngularSpeedConverter.convert(inputValue, AngularSpeedUnit.DEGREES_PER_SECOND,
                AngularSpeedUnit.DEGREES_PER_SECOND), ERROR);
        assertEquals(AngularSpeedConverter.degreesPerSecondToRadiansPerSecond(inputValue),
                AngularSpeedConverter.convert(inputValue, AngularSpeedUnit.DEGREES_PER_SECOND,
                        AngularSpeedUnit.RADIANS_PER_SECOND), ERROR);

        assertEquals(AngularSpeedConverter.radiansPerSecondToDegreesPerSecond(inputValue),
                AngularSpeedConverter.convert(inputValue, AngularSpeedUnit.RADIANS_PER_SECOND,
                        AngularSpeedUnit.DEGREES_PER_SECOND), ERROR);
        assertEquals(inputValue, AngularSpeedConverter.convert(inputValue, AngularSpeedUnit.RADIANS_PER_SECOND,
                AngularSpeedUnit.RADIANS_PER_SECOND), ERROR);
    }

    /**
     * Checks that a number is converted between all combinations of units.
     */
    @Test
    void convert_whenNumberAndUnits_returnsConvertedValue() {
        final var inputValue = BigDecimal.valueOf(new Random().nextDouble());

        assertEquals(inputValue.doubleValue(), AngularSpeedConverter.convert(inputValue,
                AngularSpeedUnit.DEGREES_PER_SECOND, AngularSpeedUnit.DEGREES_PER_SECOND).doubleValue(), ERROR);
        assertEquals(AngularSpeedConverter.degreesPerSecondToRadiansPerSecond(inputValue.doubleValue()),
                AngularSpeedConverter.convert(inputValue, AngularSpeedUnit.DEGREES_PER_SECOND,
                        AngularSpeedUnit.RADIANS_PER_SECOND).doubleValue(), ERROR);

        assertEquals(AngularSpeedConverter.radiansPerSecondToDegreesPerSecond(inputValue.doubleValue()),
                AngularSpeedConverter.convert(inputValue, AngularSpeedUnit.RADIANS_PER_SECOND,
                        AngularSpeedUnit.DEGREES_PER_SECOND).doubleValue(), ERROR);
        assertEquals(inputValue.doubleValue(), AngularSpeedConverter.convert(inputValue,
                AngularSpeedUnit.RADIANS_PER_SECOND, AngularSpeedUnit.RADIANS_PER_SECOND).doubleValue(), ERROR);
    }

    /**
     * Checks that an angular speed is converted to a unit and stored in an output instance without modifying the
     * input.
     */
    @Test
    void convert_whenAngularSpeedUnitAndOutput_storesConvertedValueInOutput() {
        final var value = new Random().nextDouble();
        final var input = new AngularSpeed(value, AngularSpeedUnit.DEGREES_PER_SECOND);

        final var output = new AngularSpeed();
        AngularSpeedConverter.convert(input, AngularSpeedUnit.RADIANS_PER_SECOND, output);

        assertEquals(value, input.getValue().doubleValue(), 0.0);
        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, input.getUnit());

        assertEquals(AngularSpeedUnit.RADIANS_PER_SECOND, output.getUnit());
        assertEquals(output.getValue().doubleValue(), AngularSpeedConverter.convert(value, input.getUnit(),
                output.getUnit()), 0.0);
    }

    /**
     * Checks that an angular speed is converted in place to the provided unit.
     */
    @Test
    void convert_whenAngularSpeedAndUnit_updatesAngularSpeed() {
        final var value = new Random().nextDouble();
        final var angularSpeed = new AngularSpeed(value, AngularSpeedUnit.DEGREES_PER_SECOND);

        AngularSpeedConverter.convert(angularSpeed, AngularSpeedUnit.RADIANS_PER_SECOND);

        assertEquals(AngularSpeedUnit.RADIANS_PER_SECOND, angularSpeed.getUnit());
        assertEquals(angularSpeed.getValue().doubleValue(), AngularSpeedConverter.convert(value,
                AngularSpeedUnit.DEGREES_PER_SECOND, AngularSpeedUnit.RADIANS_PER_SECOND), 0.0);
    }

    /**
     * Checks that an angular speed is converted to the unit of an output instance, which stores the result, without
     * modifying the input.
     */
    @Test
    void convert_whenInputAndOutputAngularSpeeds_storesConvertedValueInOutput() {
        final var value = new Random().nextDouble();
        final var input = new AngularSpeed(value, AngularSpeedUnit.DEGREES_PER_SECOND);

        final var output = new AngularSpeed();
        output.setUnit(AngularSpeedUnit.RADIANS_PER_SECOND);
        AngularSpeedConverter.convert(input, output);

        assertEquals(value, input.getValue().doubleValue(), 0.0);
        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, input.getUnit());

        assertEquals(AngularSpeedUnit.RADIANS_PER_SECOND, output.getUnit());
        assertEquals(output.getValue().doubleValue(), AngularSpeedConverter.convert(value, input.getUnit(),
                output.getUnit()), 0.0);
    }

    /**
     * Checks that a new angular speed is returned in the requested unit without modifying the input.
     */
    @Test
    void convertAndReturnNew_whenAngularSpeedAndUnit_returnsNewConvertedAngularSpeed() {
        final var value = new Random().nextDouble();
        final var input = new AngularSpeed(value, AngularSpeedUnit.DEGREES_PER_SECOND);

        final var output = AngularSpeedConverter.convertAndReturnNew(input, AngularSpeedUnit.RADIANS_PER_SECOND);

        assertEquals(value, input.getValue().doubleValue(), 0.0);
        assertEquals(AngularSpeedUnit.DEGREES_PER_SECOND, input.getUnit());

        assertEquals(AngularSpeedUnit.RADIANS_PER_SECOND, output.getUnit());
        assertEquals(AngularSpeedConverter.convert(value, input.getUnit(), output.getUnit()),
                output.getValue().doubleValue(), 0.0);
    }
}
