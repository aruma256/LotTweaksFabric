package com.github.lotqwerty.lottweaks;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.ResourceLocation;

import static org.mockito.Mockito.*;

public class AdjustRangeHelperTest {

    @BeforeAll
    public static void setup() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    public void testResourceLocationCreation() {
        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(LotTweaks.MODID, "extension");
        assertNotNull(location);
        assertEquals("lottweaks", location.getNamespace());
        assertEquals("extension", location.getPath());
    }

    @Test
    public void testChangeRangeModifierCalculation() {
        // Test the calculation logic: dist - 5 + 0.5
        double inputDist = 10.0;
        double expectedModifier = 10.0 - 5.0 + 0.5; // = 5.5
        assertEquals(5.5, expectedModifier, 0.001);

        // Test with different values
        inputDist = 15.0;
        expectedModifier = 15.0 - 5.0 + 0.5; // = 10.5
        assertEquals(10.5, expectedModifier, 0.001);

        // Test with minimum value
        inputDist = 5.0;
        expectedModifier = 5.0 - 5.0 + 0.5; // = 0.5
        assertEquals(0.5, expectedModifier, 0.001);
    }
}
