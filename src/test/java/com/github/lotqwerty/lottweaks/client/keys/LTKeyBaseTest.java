package com.github.lotqwerty.lottweaks.client.keys;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.lwjgl.glfw.GLFW;

import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;

public class LTKeyBaseTest {

    @BeforeAll
    public static void setup() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    public void testKeyCreation() {
        LTKeyBase key = new LTKeyBase("test.key", GLFW.GLFW_KEY_T, "Test Category");
        assertNotNull(key);
        assertEquals("test.key", key.getName());
    }

    @Test
    public void testInitialPressTime() {
        TestLTKeyBase key = new TestLTKeyBase("test.key", GLFW.GLFW_KEY_T, "Test");
        assertEquals(0, key.getPressTime());
    }

    @Test
    public void testInitialDoubleTapTick() {
        TestLTKeyBase key = new TestLTKeyBase("test.key", GLFW.GLFW_KEY_T, "Test");
        assertEquals(0, key.getDoubleTapTick());
    }

    @Test
    public void testKeyDescription() {
        String description = "test.key.description";
        LTKeyBase key = new LTKeyBase(description, GLFW.GLFW_KEY_K, "Test Category");
        assertEquals(description, key.getName());
    }

    @Test
    public void testKeyCategory() {
        String category = "Custom Category";
        LTKeyBase key = new LTKeyBase("test.key", GLFW.GLFW_KEY_C, category);
        assertEquals(category, key.getCategory());
    }

    @Test
    public void testDifferentKeyCodes() {
        LTKeyBase key1 = new LTKeyBase("test.key1", GLFW.GLFW_KEY_A, "Test");
        LTKeyBase key2 = new LTKeyBase("test.key2", GLFW.GLFW_KEY_B, "Test");

        assertNotNull(key1);
        assertNotNull(key2);
    }

    // Helper class to expose protected fields for testing
    private static class TestLTKeyBase extends LTKeyBase {
        public TestLTKeyBase(String description, int keyCode, String category) {
            super(description, keyCode, category);
        }

        public int getPressTime() {
            return this.pressTime;
        }

        public int getDoubleTapTick() {
            return this.doubleTapTick;
        }
    }
}
