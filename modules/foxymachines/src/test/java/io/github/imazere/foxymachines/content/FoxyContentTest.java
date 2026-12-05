package io.github.imazere.foxymachines.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.foxymachines.FoxyMachines;
import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.foxymachines.items.Materials;
import io.github.imazere.foxymachines.machines.ElectricFurnaceLogic;
import io.github.imazere.foxymachines.machines.ImprovementChamberLogic;
import io.github.imazere.foxymachines.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Registers first-slice content against an in-memory {@link SlimefunApi} and exercises tick/energy. */
class FoxyContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(FoxyMachines.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(FoxyMachines.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(FoxyMachines.MOD_ID, items, blocks);

        MachineBehaviors behaviors = FoxyContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.IMPROVEMENT_CORE));
        assertTrue(api.items().contains(Materials.BOOSTED_INGOT));
        assertTrue(api.items().contains(Materials.IMPROVED_PART));
        assertTrue(api.items().contains(Machines.ELECTRIC_FURNACE));
        assertTrue(api.items().contains(Machines.IMPROVEMENT_CHAMBER));
        assertTrue(api.items().contains(Machines.CHUNK_LOADER));
        assertEquals(11, api.items().size());
        assertEquals(11, bridge.size());
        assertTrue(api.recipes().size() >= 11);
        assertEquals(2, api.ticker().size());
        assertEquals(2, api.energy().nodeCount());
        assertEquals(2, behaviors.behaviors().size());
    }

    @Test
    void electricFurnaceRequiresEnergyAndProduces() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = FoxyContent.register(
                api,
                new MinecraftItemBridge(
                        FoxyMachines.MOD_ID,
                        DeferredRegister.createItems(FoxyMachines.MOD_ID),
                        DeferredRegister.createBlocks(FoxyMachines.MOD_ID)));

        ElectricFurnaceLogic logic = behaviors.electricFurnace();

        assertTrue(api.ticker().runTick() >= 0);
        assertEquals(0, logic.smeltCycles());
        assertEquals(0, logic.energy().stored());

        long needed = ElectricFurnaceLogic.ENERGY_PER_TICK * ElectricFurnaceLogic.TICKS_PER_SMELT;
        logic.energy().insert(needed);

        for (int i = 0; i < ElectricFurnaceLogic.TICKS_PER_SMELT; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, logic.smeltCycles());
        assertEquals(0, logic.energy().stored());
    }

    @Test
    void improvementChamberRequiresEnergyAndProduces() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = FoxyContent.register(
                api,
                new MinecraftItemBridge(
                        FoxyMachines.MOD_ID,
                        DeferredRegister.createItems(FoxyMachines.MOD_ID),
                        DeferredRegister.createBlocks(FoxyMachines.MOD_ID)));

        ImprovementChamberLogic logic = behaviors.improvementChamber();

        long needed = ImprovementChamberLogic.ENERGY_PER_TICK * ImprovementChamberLogic.TICKS_PER_UPGRADE;
        logic.energy().insert(needed);

        for (int i = 0; i < ImprovementChamberLogic.TICKS_PER_UPGRADE; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, logic.upgradeCycles());
        assertEquals(0, logic.energy().stored());
    }

    private static SlimefunApi createApi() {
        return SlimefunApi.createDefault();
    }
}
