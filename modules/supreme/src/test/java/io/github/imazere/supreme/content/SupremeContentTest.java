package io.github.imazere.supreme.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.Materials;
import io.github.imazere.supreme.machines.CoreForgeLogic;
import io.github.imazere.supreme.machines.SupremeSmelteryLogic;
import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Registers first-slice content against an in-memory {@link SlimefunApi} and exercises tick/energy. */
class SupremeContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(Supreme.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(Supreme.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(Supreme.MOD_ID, items, blocks);

        MachineBehaviors behaviors = SupremeContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.TITANIUM_ALLOY));
        assertTrue(api.items().contains(Materials.REFINED_CORE));
        assertTrue(api.items().contains(Materials.SUPREME_NUGGET));
        assertTrue(api.items().contains(Machines.CORE_FORGE));
        assertTrue(api.items().contains(Machines.SUPREME_SMELTERY));
        assertTrue(api.items().contains(Machines.GEAR_FABRICATOR));
        assertEquals(11, api.items().size());
        assertEquals(11, bridge.size());
        assertTrue(api.recipes().size() >= 11);
        assertEquals(2, api.ticker().size());
        assertEquals(2, api.energy().nodeCount());
        assertEquals(2, behaviors.behaviors().size());
    }

    @Test
    void coreForgeRequiresEnergyAndProduces() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = SupremeContent.register(
                api,
                new MinecraftItemBridge(
                        Supreme.MOD_ID,
                        DeferredRegister.createItems(Supreme.MOD_ID),
                        DeferredRegister.createBlocks(Supreme.MOD_ID)));

        CoreForgeLogic logic = behaviors.coreForge();

        assertTrue(api.ticker().runTick() >= 0);
        assertEquals(0, logic.coresRefined());
        assertEquals(0, logic.energy().stored());

        long needed = CoreForgeLogic.ENERGY_PER_TICK * CoreForgeLogic.TICKS_PER_CORE;
        logic.energy().insert(needed);

        for (int i = 0; i < CoreForgeLogic.TICKS_PER_CORE; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, logic.coresRefined());
        assertEquals(0, logic.energy().stored());
    }

    @Test
    void supremeSmelteryRequiresEnergyAndProduces() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = SupremeContent.register(
                api,
                new MinecraftItemBridge(
                        Supreme.MOD_ID,
                        DeferredRegister.createItems(Supreme.MOD_ID),
                        DeferredRegister.createBlocks(Supreme.MOD_ID)));

        SupremeSmelteryLogic logic = behaviors.supremeSmeltery();

        long needed = SupremeSmelteryLogic.ENERGY_PER_TICK * SupremeSmelteryLogic.TICKS_PER_ALLOY;
        logic.energy().insert(needed);

        for (int i = 0; i < SupremeSmelteryLogic.TICKS_PER_ALLOY; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, logic.alloysSmelted());
        assertEquals(0, logic.energy().stored());
    }

    private static SlimefunApi createApi() {
        return SlimefunApi.createDefault();
    }
}
