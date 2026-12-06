package io.github.imazere.sfcalc.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.sfcalc.SFCalc;
import io.github.imazere.sfcalc.guide.SFCalcGuide;
import io.github.imazere.sfcalc.items.Machines;
import io.github.imazere.sfcalc.items.Materials;
import io.github.imazere.sfcalc.machines.ElectricConsumerLogic;
import io.github.imazere.sfcalc.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class SFCalcContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(SFCalc.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(SFCalc.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(SFCalc.MOD_ID, items, blocks);

        MachineBehaviors behaviors = SFCalcContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.CALC_CHIP));
        assertTrue(api.items().contains(Machines.RECIPE_ANALYZER));
        assertTrue(api.items().contains(io.github.imazere.sfcalc.items.SFCalcSystems.SFCALC_COMMAND));
        assertEquals(9 + api.catalog().size(), api.items().size());
        assertEquals(9, bridge.size());
        assertTrue(api.recipes().size() >= 9);
        assertEquals(2, api.ticker().size());
        assertEquals(2, api.energy().nodeCount());
        assertEquals(2, behaviors.consumerCount());
        assertEquals(0, behaviors.generatorCount());
        assertTrue(api.machineDefinitions().isRegistered(Machines.RECIPE_ANALYZER));
        assertTrue(api.menus().hasPreset(Machines.RECIPE_ANALYZER));
        assertTrue(api.guide().itemGroups().get(SFCalcGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);

    }

    @Test
    void consumerCompletesCycleWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = SFCalcContent.register(
                api,
                new MinecraftItemBridge(
                        SFCalc.MOD_ID,
                        DeferredRegister.createItems(SFCalc.MOD_ID),
                        DeferredRegister.createBlocks(SFCalc.MOD_ID)));

        ElectricConsumerLogic logic = behaviors.consumer("recipe_analyzer");
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
    }
}
