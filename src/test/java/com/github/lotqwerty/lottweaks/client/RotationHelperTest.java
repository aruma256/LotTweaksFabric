package com.github.lotqwerty.lottweaks.client;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.List;

import com.github.lotqwerty.lottweaks.client.RotationHelper.Group;

public class RotationHelperTest {

    @BeforeAll
    public static void setup() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
        // Load item groups from default configuration
        RotationHelper.loadAllItemGroupFromStrArray();
    }

    @Test
    public void testCanRotateWithValidItem() {
        ItemStack stoneStack = new ItemStack(Items.STONE);
        // Stone should be in the primary rotation group
        boolean canRotate = RotationHelper.canRotate(stoneStack, Group.PRIMARY);
        assertTrue(canRotate, "Stone should be rotatable in PRIMARY group");
    }

    @Test
    public void testCanRotateWithNullStack() {
        assertFalse(RotationHelper.canRotate(null, Group.PRIMARY));
    }

    @Test
    public void testCanRotateWithEmptyStack() {
        ItemStack emptyStack = ItemStack.EMPTY;
        assertFalse(RotationHelper.canRotate(emptyStack, Group.PRIMARY));
    }

    @Test
    public void testCanRotateWithAirItem() {
        ItemStack airStack = new ItemStack(Items.AIR);
        assertFalse(RotationHelper.canRotate(airStack, Group.PRIMARY));
    }

    @Test
    public void testGetAllRotateResultWithValidItem() {
        ItemStack stoneStack = new ItemStack(Items.STONE);
        List<ItemStack> rotations = RotationHelper.getAllRotateResult(stoneStack, Group.PRIMARY);

        assertNotNull(rotations, "Rotation list should not be null");
        assertTrue(rotations.size() > 1, "Stone should have multiple rotation options");

        // First item should be the original item
        assertEquals(Items.STONE, rotations.get(0).getItem());
    }

    @Test
    public void testGetAllRotateResultWithNullStack() {
        List<ItemStack> rotations = RotationHelper.getAllRotateResult(null, Group.PRIMARY);
        assertNull(rotations);
    }

    @Test
    public void testGetAllRotateResultWithEmptyStack() {
        ItemStack emptyStack = ItemStack.EMPTY;
        List<ItemStack> rotations = RotationHelper.getAllRotateResult(emptyStack, Group.PRIMARY);
        assertNull(rotations);
    }

    @Test
    public void testGetAllRotateResultWithNonRotatableItem() {
        ItemStack diamondStack = new ItemStack(Items.DIAMOND);
        List<ItemStack> rotations = RotationHelper.getAllRotateResult(diamondStack, Group.PRIMARY);
        // Diamond is not in the default rotation groups
        assertNull(rotations);
    }

    @Test
    public void testLoadAllItemGroupFromStrArray() {
        boolean result = RotationHelper.loadAllItemGroupFromStrArray();
        assertTrue(result, "Loading item groups should succeed");
    }

    @Test
    public void testDefaultItemGroupsNotEmpty() {
        assertFalse(RotationHelper.ITEM_GROUPS_STRLIST_PRIMARY.isEmpty(),
                   "Primary item groups list should not be empty");
    }

    @Test
    public void testWoolRotationInPrimaryGroup() {
        ItemStack whiteWool = new ItemStack(Items.WHITE_WOOL);
        List<ItemStack> rotations = RotationHelper.getAllRotateResult(whiteWool, Group.PRIMARY);

        assertNotNull(rotations, "Wool should be rotatable");
        assertTrue(rotations.size() == 16, "Wool should have 16 color variations");
    }

    @Test
    public void testPlankRotationInPrimaryGroup() {
        ItemStack oakPlanks = new ItemStack(Items.OAK_PLANKS);
        List<ItemStack> rotations = RotationHelper.getAllRotateResult(oakPlanks, Group.PRIMARY);

        assertNotNull(rotations, "Oak planks should be rotatable");
        assertTrue(rotations.size() > 1, "Planks should have multiple variations");

        // Verify oak planks is the first item
        assertEquals(Items.OAK_PLANKS, rotations.get(0).getItem());
    }

    @Test
    public void testLogGroupConfigInitialization() {
        assertNotNull(RotationHelper.LOG_GROUP_CONFIG);
    }

    @Test
    public void testGroupEnumValues() {
        Group[] groups = Group.values();
        assertEquals(2, groups.length, "Should have 2 groups: PRIMARY and SECONDARY");
        assertEquals(Group.PRIMARY, groups[0]);
        assertEquals(Group.SECONDARY, groups[1]);
    }
}
