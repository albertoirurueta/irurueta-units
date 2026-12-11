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

import java.io.IOException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link BuildInfo}.
 */
class BuildInfoTest {

    /**
     * Checks that the singleton instance is always the same.
     */
    @Test
    void getInstance_whenCalledTwice_returnsSameInstance() {
        final var info1 = BuildInfo.getInstance();
        final var info2 = BuildInfo.getInstance();

        assertSame(info1, info2);
    }

    /**
     * Checks that the build number is the one in the properties file, or null if it has none.
     */
    @Test
    void getBuildNumber_whenCalled_returnsPropertyValue() throws IOException {
        final var properties = loadProperties();

        assertEquals(properties.getProperty("BUILD_NUMBER"), BuildInfo.getInstance().getBuildNumber());
    }

    /**
     * Checks that the commit is the one in the properties file, or null if it has none.
     */
    @Test
    void getCommit_whenCalled_returnsPropertyValue() throws IOException {
        final var properties = loadProperties();

        assertEquals(properties.getProperty("COMMIT"), BuildInfo.getInstance().getCommit());
    }

    /**
     * Checks that the branch is the one in the properties file, or null if it has none.
     */
    @Test
    void getBranch_whenCalled_returnsPropertyValue() throws IOException {
        final var properties = loadProperties();

        assertEquals(properties.getProperty("BRANCH"), BuildInfo.getInstance().getBranch());
    }

    /**
     * Checks that mandatory build information is available.
     */
    @Test
    void getBuildTimestamp_whenCalled_returnsMandatoryInformation() {
        final var info = BuildInfo.getInstance();

        final var buildTimestamp = info.getBuildTimestamp();
        final var groupId = info.getGroupId();
        final var artifactId = info.getArtifactId();
        final var version = info.getVersion();

        assertNotNull(buildTimestamp);
        assertNotNull(groupId);
        assertNotNull(artifactId);
        assertNotNull(version);

        Logger.getGlobal().log(Level.INFO, "Build timestamp: {0}", buildTimestamp);
        Logger.getGlobal().log(Level.INFO, "Group ID: {0}", groupId);
        Logger.getGlobal().log(Level.INFO, "Artifact ID: {0}", artifactId);
        Logger.getGlobal().log(Level.INFO, "Version: {0}", version);
    }

    /**
     * Loads the properties file that contains the build information.
     *
     * @return properties in the file.
     * @throws IOException if the file cannot be read.
     */
    private static Properties loadProperties() throws IOException {
        final var properties = new Properties();
        try (var stream = BuildInfo.class.getResourceAsStream("build-info.properties")) {
            properties.load(stream);
        }
        return properties;
    }
}
