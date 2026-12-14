package io.github.imazere.gastronomicon.machines;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.imazere.gastronomicon.content.GastroContent;
import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;

class GastroStationContainerTest {
    @Test
    void barleyPorridgeRequiresAndConsumesBowl() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = GastroContent.register(api, bridge());

        MachineLocation loc = MachineLocation.of("prototype", 1, 64, 0);
        MultiStoveTemperatureStore.clear(loc);
        var menu = api.menus().create(loc, Machines.MULTI_STOVE);
        MultiStoveTemperatureStore.cycle(loc);
        MultiStoveTemperatureStore.cycle(loc);
        menu.set(10, LogicalItemStack.ofSlimefun(Tools.STEEL_POT, 1));
        menu.set(11, LogicalItemStack.ofSlimefun(Crops.BARLEY, 1));
        menu.set(12, LogicalItemStack.ofVanilla("minecraft:water_bucket", 1));

        for (int i = 0; i < 16; i++) {
            api.ticker().runTick();
        }
        assertTrue(behaviors.multiStove().crafted() == 0);

        menu.set(14, LogicalItemStack.ofVanilla("minecraft:bowl", 2));
        for (int i = 0; i < 16; i++) {
            api.ticker().runTick();
        }
        assertTrue(behaviors.multiStove().crafted() >= 1);
        assertEquals(Foods.BARLEY_PORRIDGE, menu.get(15).slimefunId().orElse(null));
        assertEquals(1, menu.get(14).count());
    }

    @Test
    void matchesBowlAndPotionKeys() {
        assertTrue(GastroStationContainers.matchesKey(LogicalItemStack.ofVanilla("minecraft:bowl", 1), "minecraft:bowl"));
        assertFalse(
                GastroStationContainers.matchesKey(LogicalItemStack.ofVanilla("minecraft:bucket", 1), "minecraft:bowl"));
        assertTrue(
                GastroStationContainers.matchesKey(LogicalItemStack.ofVanilla("minecraft:potion", 1), "minecraft:potion"));
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                Gastronomicon.MOD_ID,
                DeferredRegister.createItems(Gastronomicon.MOD_ID),
                DeferredRegister.createBlocks(Gastronomicon.MOD_ID));
    }
}