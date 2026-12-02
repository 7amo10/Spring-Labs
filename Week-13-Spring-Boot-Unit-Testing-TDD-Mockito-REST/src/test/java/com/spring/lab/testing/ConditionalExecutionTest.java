package com.spring.lab.testing;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Phase 1: Conditional & Environment-Aware Execution Tests")
class ConditionalExecutionTest {

    @Test
    @Disabled("Demonstrates skipping a test until upstream ticket #APEX-402 is resolved")
    void disabledPendingTicket() {
        assertTrue(false, "Should be skipped");
    }

    @Test
    @EnabledOnOs(OS.LINUX)
    @DisplayName("Runs exclusively on Linux build agents")
    void testForLinuxEnvironment() {
        assertTrue(System.getProperty("os.name").toLowerCase().contains("linux"));
    }

    @Test
    @EnabledOnOs({OS.WINDOWS, OS.MAC})
    @DisplayName("Runs only on Windows or macOS workstations")
    void testForDesktopWorkstations() {
        assertTrue(true);
    }

    @Test
    @EnabledIfEnvironmentVariable(named = "APEX_DEPLOY_ENV", matches = "STAGING")
    @DisplayName("Runs only when APEX_DEPLOY_ENV=STAGING")
    void testOnlyWhenStagingEnvSet() {
        assertTrue(true);
    }

    @Test
    @EnabledIfSystemProperty(named = "apex.ci.mode", matches = "true")
    @DisplayName("Runs only when -Dapex.ci.mode=true")
    void testOnlyWhenSystemPropertySet() {
        assertTrue(true);
    }
}
