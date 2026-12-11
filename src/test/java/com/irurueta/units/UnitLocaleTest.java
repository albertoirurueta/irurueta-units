/*
 * Copyright (C) 2026 Alberto Irurueta Carro (alberto@irurueta.com)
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

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for {@link UnitLocale}.
 */
class UnitLocaleTest {

    /**
     * Language used in tests.
     */
    private static final String ENGLISH = "en";

    /**
     * Checks that the default unit system matches the default locale.
     */
    @Test
    void getDefault_whenDefaultLocale_returnsExpectedSystem() {
        final var defaultLocale = Locale.getDefault();
        final var isImperial = "US".equals(defaultLocale.getCountry())
                || "LR".equals(defaultLocale.getCountry())
                || "MM".equals(defaultLocale.getCountry());

        assertEquals(isImperial, UnitLocale.getDefault() == UnitSystem.IMPERIAL);
    }

    /**
     * Checks that the USA locale is imperial.
     */
    @Test
    void getFrom_whenUsaLocale_returnsImperial() {
        final var locale = new Locale(ENGLISH, UnitLocale.USA);
        assertEquals(UnitSystem.IMPERIAL, UnitLocale.getFrom(locale));
    }

    /**
     * Checks that the Liberia locale is imperial.
     */
    @Test
    void getFrom_whenLiberiaLocale_returnsImperial() {
        final var locale = new Locale(ENGLISH, UnitLocale.LIBERIA);
        assertEquals(UnitSystem.IMPERIAL, UnitLocale.getFrom(locale));
    }

    /**
     * Checks that the Burma locale is imperial.
     */
    @Test
    void getFrom_whenBurmaLocale_returnsImperial() {
        final var locale = new Locale(ENGLISH, UnitLocale.BURMA);
        assertEquals(UnitSystem.IMPERIAL, UnitLocale.getFrom(locale));
    }

    /**
     * Checks that the United Kingdom locale is metric.
     */
    @Test
    void getFrom_whenUnitedKingdomLocale_returnsMetric() {
        final var locale = new Locale(ENGLISH, "GB");
        assertEquals(UnitSystem.METRIC, UnitLocale.getFrom(locale));
    }

    /**
     * Checks that the Spanish locale is metric.
     */
    @Test
    void getFrom_whenSpanishLocale_returnsMetric() {
        final var locale = new Locale("es", "ES");
        assertEquals(UnitSystem.METRIC, UnitLocale.getFrom(locale));
    }
}
