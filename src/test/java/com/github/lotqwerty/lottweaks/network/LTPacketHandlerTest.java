package com.github.lotqwerty.lottweaks.network;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.network.FriendlyByteBuf;

import com.github.lotqwerty.lottweaks.LotTweaks;
import com.github.lotqwerty.lottweaks.network.LTPacketHandler.ReplaceMessage;
import com.github.lotqwerty.lottweaks.network.LTPacketHandler.AdjustRangeMessage;
import com.github.lotqwerty.lottweaks.network.LTPacketHandler.HelloMessage;

public class LTPacketHandlerTest {

    @BeforeAll
    public static void setup() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    public void testReplaceMessageCreation() {
        BlockPos pos = new BlockPos(10, 64, 20);
        BlockState state = Blocks.STONE.defaultBlockState();
        BlockState checkState = Blocks.DIRT.defaultBlockState();

        ReplaceMessage message = new ReplaceMessage(pos, state, checkState);

        assertNotNull(message);
        assertEquals(pos, message.pos());
        assertEquals(state, message.state());
        assertEquals(checkState, message.checkState());
    }

    @Test
    public void testReplaceMessageSerialization() {
        BlockPos pos = new BlockPos(10, 64, 20);
        BlockState state = Blocks.STONE.defaultBlockState();
        BlockState checkState = Blocks.DIRT.defaultBlockState();

        ReplaceMessage originalMessage = new ReplaceMessage(pos, state, checkState);

        // Serialize
        FriendlyByteBuf buf = PacketByteBufs.create();
        originalMessage.toBytes(buf);

        // Deserialize
        ReplaceMessage deserializedMessage = new ReplaceMessage(buf);

        // Verify
        assertEquals(originalMessage.pos(), deserializedMessage.pos());
        assertEquals(originalMessage.state(), deserializedMessage.state());
        assertEquals(originalMessage.checkState(), deserializedMessage.checkState());
    }

    @Test
    public void testReplaceMessageType() {
        ReplaceMessage message = new ReplaceMessage(
            new BlockPos(0, 0, 0),
            Blocks.STONE.defaultBlockState(),
            Blocks.DIRT.defaultBlockState()
        );

        assertNotNull(message.type());
        assertEquals(ReplaceMessage.TYPE, message.type());
    }

    @Test
    public void testAdjustRangeMessageCreation() {
        double distance = 15.5;
        AdjustRangeMessage message = new AdjustRangeMessage(distance);

        assertNotNull(message);
        assertEquals(distance, message.dist(), 0.001);
    }

    @Test
    public void testAdjustRangeMessageSerialization() {
        double distance = 20.75;
        AdjustRangeMessage originalMessage = new AdjustRangeMessage(distance);

        // Serialize
        FriendlyByteBuf buf = PacketByteBufs.create();
        originalMessage.toBytes(buf);

        // Deserialize
        AdjustRangeMessage deserializedMessage = new AdjustRangeMessage(buf);

        // Verify
        assertEquals(originalMessage.dist(), deserializedMessage.dist(), 0.001);
    }

    @Test
    public void testAdjustRangeMessageType() {
        AdjustRangeMessage message = new AdjustRangeMessage(10.0);

        assertNotNull(message.type());
        assertEquals(AdjustRangeMessage.TYPE, message.type());
    }

    @Test
    public void testHelloMessageCreation() {
        String version = "2.3.6";
        HelloMessage message = new HelloMessage(version);

        assertNotNull(message);
        assertEquals(version, message.version());
    }

    @Test
    public void testHelloMessageSerialization() {
        String version = LotTweaks.VERSION;
        HelloMessage originalMessage = new HelloMessage(version);

        // Serialize
        FriendlyByteBuf buf = PacketByteBufs.create();
        originalMessage.toBytes(buf);

        // Deserialize
        HelloMessage deserializedMessage = new HelloMessage(buf);

        // Verify
        assertEquals(originalMessage.version(), deserializedMessage.version());
    }

    @Test
    public void testHelloMessageType() {
        HelloMessage message = new HelloMessage("1.0.0");

        assertNotNull(message.type());
        assertEquals(HelloMessage.TYPE, message.type());
    }

    @Test
    public void testHelloMessageWithEmptyVersion() {
        String emptyVersion = "";
        HelloMessage message = new HelloMessage(emptyVersion);

        assertEquals(emptyVersion, message.version());

        // Test serialization with empty version
        FriendlyByteBuf buf = PacketByteBufs.create();
        message.toBytes(buf);

        HelloMessage deserializedMessage = new HelloMessage(buf);
        assertEquals(emptyVersion, deserializedMessage.version());
    }

    @Test
    public void testAdjustRangeMessageWithNegativeDistance() {
        double negativeDistance = -5.0;
        AdjustRangeMessage message = new AdjustRangeMessage(negativeDistance);

        assertEquals(negativeDistance, message.dist(), 0.001);
    }

    @Test
    public void testAdjustRangeMessageWithZeroDistance() {
        double zeroDistance = 0.0;
        AdjustRangeMessage message = new AdjustRangeMessage(zeroDistance);

        assertEquals(zeroDistance, message.dist(), 0.001);
    }

    @Test
    public void testAdjustRangeMessageWithMaxRange() {
        double maxRange = LotTweaks.CONFIG.MAX_RANGE;
        AdjustRangeMessage message = new AdjustRangeMessage(maxRange);

        assertEquals(maxRange, message.dist(), 0.001);
    }
}
