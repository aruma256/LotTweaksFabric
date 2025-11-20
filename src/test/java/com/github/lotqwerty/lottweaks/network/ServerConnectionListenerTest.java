package com.github.lotqwerty.lottweaks.network;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;

public class ServerConnectionListenerTest {

    @BeforeAll
    public static void setup() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    public void testServerConnectionListenerCreation() {
        ServerConnectionListener listener = new ServerConnectionListener();
        assertNotNull(listener);
    }

    @Test
    public void testImplementsCorrectInterface() {
        ServerConnectionListener listener = new ServerConnectionListener();
        assertTrue(listener instanceof net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Join);
    }
}
