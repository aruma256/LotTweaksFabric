package com.github.lotqwerty.lottweaks.client;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;

public class LotTweaksClientTest {

    @BeforeAll
    public static void setup() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @BeforeEach
    public void resetServerVersion() {
        LotTweaksClient.clearServerVersion();
    }

    @Test
    public void testDefaultServerVersion() {
        LotTweaksClient.clearServerVersion();
        assertEquals("0", LotTweaksClient.getServerVersion());
    }

    @Test
    public void testSetServerVersion() {
        String testVersion = "2.3.6";
        LotTweaksClient.setServerVersion(testVersion);
        assertEquals(testVersion, LotTweaksClient.getServerVersion());
    }

    @Test
    public void testClearServerVersion() {
        LotTweaksClient.setServerVersion("1.0.0");
        LotTweaksClient.clearServerVersion();
        assertEquals("0", LotTweaksClient.getServerVersion());
    }

    @Test
    public void testRequireServerVersionWithEqualVersion() {
        LotTweaksClient.setServerVersion("2.3.6");
        assertTrue(LotTweaksClient.requireServerVersion("2.3.6"));
    }

    @Test
    public void testRequireServerVersionWithNewerServerVersion() {
        LotTweaksClient.setServerVersion("2.4.0");
        assertTrue(LotTweaksClient.requireServerVersion("2.3.6"));
    }

    @Test
    public void testRequireServerVersionWithOlderServerVersion() {
        LotTweaksClient.setServerVersion("2.3.0");
        assertFalse(LotTweaksClient.requireServerVersion("2.3.6"));
    }

    @Test
    public void testRequireServerVersionWithDefaultVersion() {
        LotTweaksClient.clearServerVersion();
        assertFalse(LotTweaksClient.requireServerVersion("1.0.0"));
    }

    @Test
    public void testRequireServerVersionZeroComparison() {
        LotTweaksClient.setServerVersion("0");
        assertTrue(LotTweaksClient.requireServerVersion("0"));
    }

    @Test
    public void testServerVersionStringComparison() {
        // Test lexicographic comparison
        LotTweaksClient.setServerVersion("3.0.0");
        assertTrue(LotTweaksClient.requireServerVersion("2.9.9"));

        LotTweaksClient.setServerVersion("2.10.0");
        assertTrue(LotTweaksClient.requireServerVersion("2.9.0"));
    }

    @Test
    public void testMultipleVersionUpdates() {
        LotTweaksClient.setServerVersion("1.0.0");
        assertEquals("1.0.0", LotTweaksClient.getServerVersion());

        LotTweaksClient.setServerVersion("2.0.0");
        assertEquals("2.0.0", LotTweaksClient.getServerVersion());

        LotTweaksClient.setServerVersion("3.0.0");
        assertEquals("3.0.0", LotTweaksClient.getServerVersion());
    }
}
