package com.github.lotqwerty.lottweaks;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class LotTweaksTest {

    @BeforeAll
    public static void setup() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    public void testSimpleAssertion() {
        assertEquals(1, 1);
    }

    @Test
    public void testModConstants() {
        assertEquals("lottweaks", LotTweaks.MODID);
        assertEquals("LotTweaks", LotTweaks.NAME);
    }

    @Test
    public void testItemStackCreation() {
        ItemStack stack = new ItemStack(Items.STONE);
        assertNotNull(stack);
        assertEquals(Items.STONE, stack.getItem());
    }

    @Test
    public void testVersion() {
        assertNotNull(LotTweaks.VERSION);
        assertFalse(LotTweaks.VERSION.isEmpty());
        assertTrue(LotTweaks.VERSION.matches("\\d+\\.\\d+\\.\\d+"));
    }

    @Test
    public void testConfigDefaults() {
        assertEquals(128, LotTweaks.CONFIG.MAX_RANGE);
        assertEquals(1, LotTweaks.CONFIG.REPLACE_INTERVAL);
        assertFalse(LotTweaks.CONFIG.REQUIRE_OP_TO_USE_REPLACE);
        assertFalse(LotTweaks.CONFIG.DISABLE_ANIMATIONS);
        assertFalse(LotTweaks.CONFIG.SNEAK_TO_SWITCH_GROUP);
        assertFalse(LotTweaks.CONFIG.INVERT_REPLACE_LOCK);
        assertTrue(LotTweaks.CONFIG.SHOW_BLOCKCONFIG_ERROR_LOG_TO_CHAT);
    }
}
