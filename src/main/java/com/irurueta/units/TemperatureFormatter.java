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

import java.text.ParseException;
import java.util.Locale;

/**
 * Formats and parses temperature value and unit.
 */
public class TemperatureFormatter extends MeasureFormatter<Temperature, TemperatureUnit> {

    /**
     * Celsius symbol.
     */
    public static final String CELSIUS = "ºC";

    /**
     * Fahrenheit symbol.
     */
    public static final String FAHRENHEIT = "ºF";

    /**
     * Kelvin symbol.
     */
    public static final String KELVIN = "K";

    /**
     * Constructor.
     */
    public TemperatureFormatter() {
        super();
    }

    /**
     * Constructor with locale.
     *
     * @param locale locale.
     * @throws IllegalArgumentException if locale is null.
     */
    public TemperatureFormatter(final Locale locale) {
        super(locale);
    }

    /**
     * Copy constructor.
     *
     * @param formatter input instance to copy from.
     * @throws NullPointerException if provided formatter is null.
     */
    public TemperatureFormatter(final TemperatureFormatter formatter) {
        this(formatter.getLocale());
    }

    /**
     * Determines if two temperature formatters are equal by comparing all of their
     * internal parameters.
     *
     * @param obj another object to compare.
     * @return true if provided object is assumed to be equal to this instance.
     */
    @Override
    public boolean equals(final Object obj) {
        final var equals = super.equals(obj);
        return (obj instanceof TemperatureFormatter) && equals;
    }

    /**
     * Hash code generated for this instance.
     * Hash codes can be internally used by some collections to coarsely compare
     * objects. This implementation only calls parent implementation to avoid
     * static analyzer warning.
     * It is kept because {@link #equals(Object)} is overridden, so both
     * methods remain consistent.
     *
     * @return hash code.
     */
    @Override
    @SuppressWarnings("PMD.UselessOverridingMethod")
    public int hashCode() {
        return super.hashCode();
    }

    /**
     * Gets unit system for detected unit into provided string representation
     * of a measurement.
     *
     * @param source a measurement string representation to be checked.
     * @return a unit system (either metric or imperial) or null if unit
     * cannot be determined.
     */
    @Override
    public UnitSystem getUnitSystem(final String source) {
        final var unit = findUnit(source);
        return unit != null ? TemperatureUnit.getUnitSystem(unit) : null;
    }

    /**
     * Parses provided string and tries to determine a temperature value and unit.
     *
     * @param source a string to be parsed.
     * @return a temperature containing a value and unit.
     * @throws ParseException       if provided string cannot be parsed.
     * @throws UnknownUnitException if unit cannot be determined.
     */
    @Override
    public Temperature parse(final String source) throws ParseException, UnknownUnitException {
        return internalParse(source, new Temperature());
    }

    /**
     * Attempts to determine a temperature unit within a measurement string
     * representation.
     *
     * @param source a measurement string representation.
     * @return a temperature unit, or null if none can be determined.
     */
    @Override
    public TemperatureUnit findUnit(final String source) {
        if (containsSymbol(source, CELSIUS)) {
            return TemperatureUnit.CELSIUS;
        }
        if (containsSymbol(source, FAHRENHEIT)) {
            return TemperatureUnit.FAHRENHEIT;
        }
        if (containsSymbol(source, KELVIN)) {
            return TemperatureUnit.KELVIN;
        }
        return null;
    }

    /**
     * Formats and converts provided temperature value and unit using provided
     * unit system.
     * If provided value is too large for provided unit, this method will
     * convert it to a more appropriate unit using provided unit system (either
     * metric or imperial).
     * <p>
     * This implementation just formats provided value using provided unit,
     * ignoring provided unit system.
     *
     * @param value  a temperature value.
     * @param unit   a temperature unit.
     * @param system system unit to convert temperature to.
     * @return a string representation of temperature value and unit.
     */
    @Override
    public String formatAndConvert(final Number value, final TemperatureUnit unit, final UnitSystem system) {
        return format(value, unit);
    }

    /**
     * Returns unit string representation.
     *
     * @param unit a temperature unit.
     * @return its string representation.
     */
    @Override
    public String getUnitSymbol(final TemperatureUnit unit) {
        return switch (unit) {
            case FAHRENHEIT -> FAHRENHEIT;
            case CELSIUS -> CELSIUS;
            default -> KELVIN;
        };
    }
}
