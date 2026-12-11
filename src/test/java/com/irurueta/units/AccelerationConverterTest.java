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
 * Unit tests for {@link AccelerationConverter}.
 */
class AccelerationConverterTest {

    /**
     * Meters in one foot.
     */
    private static final double METERS_PER_FOOT = 0.3048;

    /**
     * Absolute tolerance used when comparing floating point values.
     */
    private static final double ERROR = 1e-6;

    /**
     * Checks conversion between meters per squared second and feet per squared second in both directions.
     */
    @Test
    void metersPerSquaredSecondToFeetPerSquaredSecond_whenValue_convertsInBothDirections() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue / METERS_PER_FOOT,
                AccelerationConverter.metersPerSquaredSecondToFeetPerSquaredSecond(inputValue), ERROR);
        assertEquals(inputValue * METERS_PER_FOOT,
                AccelerationConverter.feetPerSquaredSecondToMetersPerSquaredSecond(inputValue), ERROR);
    }

    /**
     * Checks conversion between meters per squared second and standard gravity in both directions.
     */
    @Test
    void metersPerSquaredSecondToGravity_whenValue_convertsInBothDirections() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue / AccelerationConverter.STANDARD_GRAVITY,
                AccelerationConverter.metersPerSquaredSecondToGravity(inputValue), ERROR);
        assertEquals(inputValue * AccelerationConverter.STANDARD_GRAVITY,
                AccelerationConverter.gravityToMetersPerSquaredSecond(inputValue), ERROR);
    }

    /**
     * Checks conversion of a primitive value between every pair of units.
     */
    @Test
    void convert_whenDoubleValue_returnsConvertedValueForEveryUnitPair() {
        final var inputValue = new Random().nextDouble();

        assertEquals(inputValue, AccelerationConverter.convert(inputValue, AccelerationUnit.METERS_PER_SQUARED_SECOND,
                        AccelerationUnit.METERS_PER_SQUARED_SECOND), ERROR);
        assertEquals(AccelerationConverter.metersPerSquaredSecondToFeetPerSquaredSecond(inputValue),
                AccelerationConverter.convert(inputValue, AccelerationUnit.METERS_PER_SQUARED_SECOND,
                        AccelerationUnit.FEET_PER_SQUARED_SECOND), ERROR);
        assertEquals(AccelerationConverter.metersPerSquaredSecondToGravity(inputValue),
                AccelerationConverter.convert(inputValue, AccelerationUnit.METERS_PER_SQUARED_SECOND,
                        AccelerationUnit.G), ERROR);

        assertEquals(AccelerationConverter.feetPerSquaredSecondToMetersPerSquaredSecond(inputValue),
                AccelerationConverter.convert(inputValue, AccelerationUnit.FEET_PER_SQUARED_SECOND,
                        AccelerationUnit.METERS_PER_SQUARED_SECOND), ERROR);
        assertEquals(inputValue, AccelerationConverter.convert(inputValue, AccelerationUnit.FEET_PER_SQUARED_SECOND,
                AccelerationUnit.FEET_PER_SQUARED_SECOND), ERROR);
        assertEquals(AccelerationConverter.metersPerSquaredSecondToGravity(
                AccelerationConverter.feetPerSquaredSecondToMetersPerSquaredSecond(inputValue)),
                AccelerationConverter.convert(inputValue, AccelerationUnit.FEET_PER_SQUARED_SECOND, AccelerationUnit.G),
                ERROR);

        assertEquals(AccelerationConverter.gravityToMetersPerSquaredSecond(inputValue),
                AccelerationConverter.convert(inputValue, AccelerationUnit.G,
                        AccelerationUnit.METERS_PER_SQUARED_SECOND), ERROR);
        assertEquals(AccelerationConverter.metersPerSquaredSecondToFeetPerSquaredSecond(
                AccelerationConverter.gravityToMetersPerSquaredSecond(inputValue)),
                AccelerationConverter.convert(inputValue, AccelerationUnit.G, AccelerationUnit.FEET_PER_SQUARED_SECOND),
                ERROR);
        assertEquals(inputValue, AccelerationConverter.convert(inputValue, AccelerationUnit.G, AccelerationUnit.G),
                ERROR);
    }

    /**
     * Checks that a BigDecimal value is converted between equal units without change.
     */
    @Test
    void convert_whenBigDecimalValueAndSameUnit_returnsSameValue() {
        final var inputValue = BigDecimal.valueOf(new Random().nextDouble());

        assertEquals(inputValue.doubleValue(),
                AccelerationConverter.convert(inputValue, AccelerationUnit.METERS_PER_SQUARED_SECOND,
                        AccelerationUnit.METERS_PER_SQUARED_SECOND).doubleValue(), ERROR);
    }

    /**
     * Checks that converting an acceleration in place updates its value and unit.
     */
    @Test
    void convert_whenAccelerationAndUnit_updatesAccelerationInPlace() {
        final var value = new Random().nextDouble();
        final var acceleration = new Acceleration(value, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        AccelerationConverter.convert(acceleration, AccelerationUnit.FEET_PER_SQUARED_SECOND);

        // check
        assertEquals(AccelerationUnit.FEET_PER_SQUARED_SECOND, acceleration.getUnit());
        assertEquals(acceleration.getValue().doubleValue(),
                AccelerationConverter.convert(value, AccelerationUnit.METERS_PER_SQUARED_SECOND,
                        AccelerationUnit.FEET_PER_SQUARED_SECOND), 0.0);
    }

    /**
     * Checks that converting an acceleration into an output acceleration with a unit leaves the input unchanged.
     */
    @Test
    void convert_whenAccelerationAndOutputUnit_storesConvertedValueInOutput() {
        final var value = new Random().nextDouble();
        final var inputAcceleration = new Acceleration(value, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        final var outputAcceleration = new Acceleration();
        AccelerationConverter.convert(inputAcceleration, AccelerationUnit.FEET_PER_SQUARED_SECOND, outputAcceleration);

        // check
        assertEquals(inputAcceleration.getValue().doubleValue(), value, 0.0);
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, inputAcceleration.getUnit());

        assertEquals(AccelerationUnit.FEET_PER_SQUARED_SECOND, outputAcceleration.getUnit());
        assertEquals(outputAcceleration.getValue().doubleValue(),
                AccelerationConverter.convert(value, inputAcceleration.getUnit(), outputAcceleration.getUnit()),
                0.0);
    }

    /**
     * Checks that a new converted acceleration is returned and the input is left unchanged.
     */
    @Test
    void convertAndReturnNew_whenAccelerationAndUnit_returnsNewConvertedAcceleration() {
        final var value = new Random().nextDouble();
        final var inputAcceleration = new Acceleration(value, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        final var outputAcceleration = AccelerationConverter.convertAndReturnNew(inputAcceleration,
                AccelerationUnit.FEET_PER_SQUARED_SECOND);

        // check
        assertEquals(value, inputAcceleration.getValue().doubleValue(), 0.0);
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, inputAcceleration.getUnit());

        assertEquals(AccelerationUnit.FEET_PER_SQUARED_SECOND, outputAcceleration.getUnit());
        assertEquals(outputAcceleration.getValue().doubleValue(),
                AccelerationConverter.convert(value, inputAcceleration.getUnit(), outputAcceleration.getUnit()),
                0.0);
    }

    /**
     * Checks that converting an acceleration into an output acceleration already holding a unit stores the converted
     * value.
     */
    @Test
    void convert_whenInputAndOutputAcceleration_storesConvertedValueInOutput() {
        final var value = new Random().nextDouble();
        final var inputAcceleration = new Acceleration(value, AccelerationUnit.METERS_PER_SQUARED_SECOND);

        final var outputAcceleration = new Acceleration();
        outputAcceleration.setUnit(AccelerationUnit.FEET_PER_SQUARED_SECOND);
        AccelerationConverter.convert(inputAcceleration, outputAcceleration);

        // check
        assertEquals(inputAcceleration.getValue().doubleValue(), value, 0.0);
        assertEquals(AccelerationUnit.METERS_PER_SQUARED_SECOND, inputAcceleration.getUnit());

        assertEquals(AccelerationUnit.FEET_PER_SQUARED_SECOND, outputAcceleration.getUnit());
        assertEquals(outputAcceleration.getValue().doubleValue(),
                AccelerationConverter.convert(value, inputAcceleration.getUnit(), outputAcceleration.getUnit()),
                0.0);
    }
}
