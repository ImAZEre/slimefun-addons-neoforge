package io.github.imazere.gastronomicon.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Materials;
import io.github.imazere.gastronomicon.machines.ElectricStoveLogic;
import io.github.imazere.gastronomicon.machines.FermenterLogic;
import io.github.imazere.gastronomicon.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Registers first-slice content against an in-memory {@link SlimefunApi} and exercises tick/energy. */
class GastroContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(Gastronomicon.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(Gastronomicon.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(Gastronomicon.MOD_ID, items, blocks);

        MachineBehaviors behaviors = GastroContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.FLOUR));
        assertTrue(api.items().contains(Materials.BREAD_LOAF));
        assertTrue(api.items().contains(Materials.FERMENTED_MASH));
        assertTrue(api.items().contains(Machines.CULINARY_WORKBENCH));
        assertTrue(api.items().contains(Machines.ELECTRIC_STOVE));
        assertTrue(api.items().contains(Machines.FERMENTER));
        assertEquals(12, api.items().size());
        assertEquals(12, bridge.size());
        assertTrue(api.recipes().size() >= 12);
        assertEquals(2, api.ticker().size());
        assertEquals(2, api.energy().nodeCount());
        assertEquals(2, behaviors.behaviors().size());
    }

    @Test
    void electricStoveRequiresEnergyAndProduces() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = GastroContent.register(
                api,
                new MinecraftItemBridge(
                        Gastronomicon.MOD_ID,
                        DeferredRegister.createItems(Gastronomicon.MOD_ID),
                        DeferredRegister.createBlocks(Gastronomicon.MOD_ID)));

        ElectricStoveLogic logic = behaviors.electricStove();

        assertTrue(api.ticker().runTick() >= 0);
        assertEquals(0, logic.cookCycles());
        assertEquals(0, logic.energy().stored());

        long needed = ElectricStoveLogic.ENERGY_PER_TICK * ElectricStoveLogic.TICKS_PER_COOK;
        logic.energy().insert(needed);

        for (int i = 0; i < ElectricStoveLogic.TICKS_PER_COOK; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, logic.cookCycles());
        assertEquals(0, logic.energy().stored());
    }

    @Test
    void fermenterRequiresEnergyAndProduces() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = GastroContent.register(
                api,
                new MinecraftItemBridge(
                        Gastronomicon.MOD_ID,
                        DeferredRegister.createItems(Gastronomicon.MOD_ID),
                        DeferredRegister.createBlocks(Gastronomicon.MOD_ID)));

        FermenterLogic logic = behaviors.fermenter();

        long needed = FermenterLogic.ENERGY_PER_TICK * FermenterLogic.TICKS_PER_BATCH;
        logic.energy().insert(needed);

        for (int i = 0; i < FermenterLogic.TICKS_PER_BATCH; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, logic.batchesProduced());
        assertEquals(0, logic.energy().stored());
    }

    private static SlimefunApi createApi() {
        return SlimefunApi.createDefault();
    }
}
