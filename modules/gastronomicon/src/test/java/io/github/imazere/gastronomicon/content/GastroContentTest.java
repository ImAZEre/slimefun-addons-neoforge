package io.github.imazere.gastronomicon.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Materials;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.gastronomicon.machines.ElectricKitchenLogic;
import io.github.imazere.gastronomicon.machines.ElectricStoveLogic;
import io.github.imazere.gastronomicon.machines.FermenterLogic;
import io.github.imazere.gastronomicon.machines.GrainMillLogic;
import io.github.imazere.gastronomicon.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class GastroContentTest {
    @Test
    void registersDeepenCatalog() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(Gastronomicon.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(Gastronomicon.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(Gastronomicon.MOD_ID, items, blocks);

        MachineBehaviors behaviors = GastroContent.register(api, bridge);

        assertTrue(api.items().contains(Crops.ASPARAGUS));
        assertTrue(api.items().contains(Tools.BAKING_TRAY));
        assertTrue(api.items().contains(Foods.GREEK_SALAD));
        assertTrue(api.items().contains(Machines.GRAIN_MILL));
        assertTrue(api.items().contains(Materials.FLOUR));
        assertEquals(GastroContent.CATALOG_ITEM_COUNT, api.items().size());
        assertEquals(4, api.ticker().size());
        assertEquals(4, behaviors.behaviors().size());
    }

    @Test
    void grainMillAndElectricKitchenConsumers() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = GastroContent.register(
                api,
                new MinecraftItemBridge(
                        Gastronomicon.MOD_ID,
                        DeferredRegister.createItems(Gastronomicon.MOD_ID),
                        DeferredRegister.createBlocks(Gastronomicon.MOD_ID)));

        GrainMillLogic mill = behaviors.grainMill();
        mill.energy().insert(GrainMillLogic.ENERGY_PER_TICK * GrainMillLogic.TICKS_PER_BATCH);
        for (int i = 0; i < GrainMillLogic.TICKS_PER_BATCH; i++) {
            api.ticker().runTick();
        }
        assertEquals(1, mill.batchesMilled());

        ElectricKitchenLogic kitchen = behaviors.electricKitchen();
        kitchen.energy().insert(ElectricKitchenLogic.ENERGY_PER_TICK * ElectricKitchenLogic.TICKS_PER_CRAFT);
        for (int i = 0; i < ElectricKitchenLogic.TICKS_PER_CRAFT; i++) {
            api.ticker().runTick();
        }
        assertEquals(1, kitchen.craftCycles());
    }

    @Test
    void electricStoveRequiresEnergyAndProduces() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = GastroContent.register(
                api,
                new MinecraftItemBridge(
                        Gastronomicon.MOD_ID,
                        DeferredRegister.createItems(Gastronomicon.MOD_ID),
                        DeferredRegister.createBlocks(Gastronomicon.MOD_ID)));

        ElectricStoveLogic logic = behaviors.electricStove();
        logic.energy().insert(ElectricStoveLogic.ENERGY_PER_TICK * ElectricStoveLogic.TICKS_PER_COOK);
        for (int i = 0; i < ElectricStoveLogic.TICKS_PER_COOK; i++) {
            api.ticker().runTick();
        }
        assertEquals(1, logic.cookCycles());
    }

    @Test
    void fermenterRequiresEnergyAndProduces() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = GastroContent.register(
                api,
                new MinecraftItemBridge(
                        Gastronomicon.MOD_ID,
                        DeferredRegister.createItems(Gastronomicon.MOD_ID),
                        DeferredRegister.createBlocks(Gastronomicon.MOD_ID)));

        FermenterLogic logic = behaviors.fermenter();
        logic.energy().insert(FermenterLogic.ENERGY_PER_TICK * FermenterLogic.TICKS_PER_BATCH);
        for (int i = 0; i < FermenterLogic.TICKS_PER_BATCH; i++) {
            api.ticker().runTick();
        }
        assertEquals(1, logic.batchesProduced());
    }
}