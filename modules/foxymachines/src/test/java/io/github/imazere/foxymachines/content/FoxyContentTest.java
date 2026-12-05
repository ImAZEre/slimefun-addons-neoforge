package io.github.imazere.foxymachines.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.foxymachines.FoxyMachines;
import io.github.imazere.foxymachines.items.Gear;
import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.foxymachines.items.Materials;
import io.github.imazere.foxymachines.machines.ElectricFurnaceLogic;
import io.github.imazere.foxymachines.machines.ElectricGoldRefineryLogic;
import io.github.imazere.foxymachines.machines.ImprovementChamberLogic;
import io.github.imazere.foxymachines.machines.MachineBehaviors;
import io.github.imazere.foxymachines.machines.PotionMixerLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Deepen catalog registration against an in-memory {@link SlimefunApi}. */
class FoxyContentTest {
    private static final int EXPECTED_ITEM_COUNT = 84;

    @Test
    void registersDeepenCatalog() {
        SlimefunApi api = SlimefunApi.createDefault();
        MinecraftItemBridge bridge = bridge();
        MachineBehaviors behaviors = FoxyContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.IMPROVEMENT_CORE));
        assertTrue(api.items().contains(Materials.DAMIENIUM));
        assertTrue(api.items().contains(Gear.ELUCIDATOR));
        assertTrue(api.items().contains(Machines.IMPROVEMENT_FORGE));
        assertTrue(api.items().contains(Machines.IMPROVEMENT_CHAMBER));
        assertTrue(api.items().contains(Machines.ELECTRIC_GOLD_REFINERY));
        assertEquals(EXPECTED_ITEM_COUNT, api.items().size());
        assertEquals(EXPECTED_ITEM_COUNT, bridge.size());
        assertTrue(api.recipes().size() >= 70);
        assertEquals(4, api.ticker().size());
        assertEquals(4, api.energy().nodeCount());
        assertEquals(4, behaviors.behaviors().size());
    }

    @Test
    void electricFurnaceRequiresEnergyAndProduces() {
        SlimefunApi api = SlimefunApi.createDefault();
        ElectricFurnaceLogic logic = FoxyContent.register(api, bridge()).electricFurnace();

        long needed = ElectricFurnaceLogic.ENERGY_PER_TICK * ElectricFurnaceLogic.TICKS_PER_SMELT;
        logic.energy().insert(needed);
        for (int i = 0; i < ElectricFurnaceLogic.TICKS_PER_SMELT; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }
        assertEquals(1, logic.smeltCycles());
    }

    @Test
    void improvementChamberRequiresEnergyAndProduces() {
        SlimefunApi api = SlimefunApi.createDefault();
        ImprovementChamberLogic logic = FoxyContent.register(api, bridge()).improvementChamber();
        long needed = ImprovementChamberLogic.ENERGY_PER_TICK * ImprovementChamberLogic.TICKS_PER_UPGRADE;
        logic.energy().insert(needed);
        for (int i = 0; i < ImprovementChamberLogic.TICKS_PER_UPGRADE; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }
        assertEquals(1, logic.upgradeCycles());
    }

    @Test
    void electricGoldRefineryRequiresEnergyAndProduces() {
        SlimefunApi api = SlimefunApi.createDefault();
        ElectricGoldRefineryLogic logic = FoxyContent.register(api, bridge()).electricGoldRefinery();
        long needed = ElectricGoldRefineryLogic.ENERGY_PER_TICK * ElectricGoldRefineryLogic.TICKS_PER_REFINE;
        logic.energy().insert(needed);
        for (int i = 0; i < ElectricGoldRefineryLogic.TICKS_PER_REFINE; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }
        assertEquals(1, logic.refineCycles());
    }

    @Test
    void potionMixerRequiresEnergyAndProduces() {
        SlimefunApi api = SlimefunApi.createDefault();
        PotionMixerLogic logic = FoxyContent.register(api, bridge()).potionMixer();
        long needed = PotionMixerLogic.ENERGY_PER_TICK * PotionMixerLogic.TICKS_PER_MIX;
        logic.energy().insert(needed);
        for (int i = 0; i < PotionMixerLogic.TICKS_PER_MIX; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }
        assertEquals(1, logic.mixCycles());
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                FoxyMachines.MOD_ID,
                DeferredRegister.createItems(FoxyMachines.MOD_ID),
                DeferredRegister.createBlocks(FoxyMachines.MOD_ID));
    }
}