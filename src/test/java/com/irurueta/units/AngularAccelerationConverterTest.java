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
 * Unit tests for {@link AngularAccelerationConverter}.
 */
class AngularAccelerationConverterTest {

    /**
     * Number of degrees in half a turn, used to convert between degrees and radians.
     */
    private static final double DEGREES_PER_HALF_TURN = 180.0;

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Checks that radians per squared second are converted to degrees per squared second.
     */
    @Test
    void radiansPerSquaredSecondToDegreesPerSquaredSecond_whenValue_returnsDegrees() {
        final var inputValue = new Random().nextDouble();

        assertEquals(AngularAccelerationConverter.radiansPerSquaredSecondToDegreesPerSquaredSecond(inputValue),
                inputValue * DEGREES_PER_HALF_TURN / Math.PI, ERROR);
    }

    /**
     * Checks that degrees per squared second are converted to radians per squared second.
     */
    @Test
    void degreesPerSquaredSecondToRadiansPerSquaredSecond_whenValue_returnsRadians() {
        final var inputValue = new Random().nextDouble();

        assertEquals(AngularAccelerationConverter.degreesPerSquaredSecondToRadiansPerSquaredSecond(inputValue),
                inputValue * Math.PI / DEGREES_PER_HALF_TURN, ERROR);
    }

    /**
     * Checks that a double value in degrees per squared second is unchanged when converted to the same unit.
     */
    @Test
    void convert_whenDoubleValueFromDegreesToDegrees_returnsSameValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue, AngularAccelerationConverter.convert(inputValue,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that a double value is converted from degrees to radians per squared second.
     */
    @Test
    void convert_whenDoubleValueFromDegreesToRadians_returnsConvertedValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(AngularAccelerationConverter.degreesPerSquaredSecondToRadiansPerSquaredSecond(inputValue),
                AngularAccelerationConverter.convert(inputValue, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND,
                        AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that a double value is converted from radians to degrees per squared second.
     */
    @Test
    void convert_whenDoubleValueFromRadiansToDegrees_returnsConvertedValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(AngularAccelerationConverter.radiansPerSquaredSecondToDegreesPerSquaredSecond(inputValue),
                AngularAccelerationConverter.convert(inputValue, AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND,
                        AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that a double value in radians per squared second is unchanged when converted to the same unit.
     */
    @Test
    void convert_whenDoubleValueFromRadiansToRadians_returnsSameValue() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue, AngularAccelerationConverter.convert(inputValue,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND), ERROR);
    }

    /**
     * Checks that a BigDecimal value in degrees per squared second is unchanged when converted to the same unit.
     */
    @Test
    void convert_whenBigDecimalFromDegreesToDegrees_returnsSameValue() {
        final var inputValue = BigDecimal.valueOf(new Random().nextDouble());

        assertEquals(inputValue.doubleValue(), AngularAccelerationConverter.convert(inputValue,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND).doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is converted from degrees to radians per squared second.
     */
    @Test
    void convert_whenBigDecimalFromDegreesToRadians_returnsConvertedValue() {
        final var inputValue = BigDecimal.valueOf(new Random().nextDouble());

        assertEquals(AngularAccelerationConverter.degreesPerSquaredSecondToRadiansPerSquaredSecond(
                inputValue.doubleValue()), AngularAccelerationConverter.convert(inputValue,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND).doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value is converted from radians to degrees per squared second.
     */
    @Test
    void convert_whenBigDecimalFromRadiansToDegrees_returnsConvertedValue() {
        final var inputValue = BigDecimal.valueOf(new Random().nextDouble());

        assertEquals(AngularAccelerationConverter.radiansPerSquaredSecondToDegreesPerSquaredSecond(
                inputValue.doubleValue()), AngularAccelerationConverter.convert(inputValue,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND).doubleValue(), ERROR);
    }

    /**
     * Checks that a BigDecimal value in radians per squared second is unchanged when converted to the same unit.
     */
    @Test
    void convert_whenBigDecimalFromRadiansToRadians_returnsSameValue() {
        final var inputValue = BigDecimal.valueOf(new Random().nextDouble());

        assertEquals(inputValue.doubleValue(), AngularAccelerationConverter.convert(inputValue,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND).doubleValue(), ERROR);
    }

    /**
     * Checks that an angular acceleration is converted to a unit and stored in the output.
     */
    @Test
    void convert_whenAngularAccelerationAndOutputUnit_storesConvertedValueInOutput() {
        final var value = new Random().nextDouble();
        final var input = new AngularAcceleration(value, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        final var output = new AngularAcceleration();
        AngularAccelerationConverter.convert(input, AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, output);

        // check
        assertEquals(value, input.getValue().doubleValue(), 0.0);
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, input.getUnit());

        assertEquals(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, output.getUnit());
        assertEquals(AngularAccelerationConverter.convert(value, input.getUnit(), output.getUnit()),
                output.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that an angular acceleration is converted in place to a new unit.
     */
    @Test
    void convert_whenAngularAccelerationAndUnit_updatesAngularAccelerationInPlace() {
        final var value = new Random().nextDouble();
        final var angularAcceleration = new AngularAcceleration(value,
                AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        AngularAccelerationConverter.convert(angularAcceleration, AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);

        // check
        assertEquals(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, angularAcceleration.getUnit());
        assertEquals(AngularAccelerationConverter.convert(value, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND,
                        AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND),
                angularAcceleration.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that converting to a unit returns a new angular acceleration and leaves the input untouched.
     */
    @Test
    void convertAndReturnNew_whenAngularAccelerationAndUnit_returnsNewConvertedAngularAcceleration() {
        final var value = new Random().nextDouble();
        final var input = new AngularAcceleration(value, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        final var output = AngularAccelerationConverter.convertAndReturnNew(input,
                AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);

        // check
        assertEquals(value, input.getValue().doubleValue(), 0.0);
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, input.getUnit());

        assertEquals(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, output.getUnit());
        assertEquals(AngularAccelerationConverter.convert(value, input.getUnit(), output.getUnit()),
                output.getValue().doubleValue(), 0.0);
    }

    /**
     * Checks that an input angular acceleration is converted into the unit of the output and stored in it.
     */
    @Test
    void convert_whenInputAndOutputAngularAcceleration_storesConvertedValueInOutput() {
        final var value = new Random().nextDouble();
        final var input = new AngularAcceleration(value, AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND);

        final var output = new AngularAcceleration();
        output.setUnit(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND);
        AngularAccelerationConverter.convert(input, output);

        // check
        assertEquals(value, input.getValue().doubleValue(), 0.0);
        assertEquals(AngularAccelerationUnit.DEGREES_PER_SQUARED_SECOND, input.getUnit());

        assertEquals(AngularAccelerationUnit.RADIANS_PER_SQUARED_SECOND, output.getUnit());
        assertEquals(AngularAccelerationConverter.convert(value, input.getUnit(), output.getUnit()),
                output.getValue().doubleValue(), 0.0);
    }
}
