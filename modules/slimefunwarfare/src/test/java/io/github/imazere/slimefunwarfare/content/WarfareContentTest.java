package io.github.imazere.slimefunwarfare.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefunwarfare.items.Materials;
import io.github.imazere.slimefunwarfare.machines.BulletPressLogic;
import io.github.imazere.slimefunwarfare.machines.ExplosiveSynthesizerLogic;
import io.github.imazere.slimefunwarfare.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Registers first-slice content against an in-memory {@link SlimefunApi} and exercises tick/energy. */
class WarfareContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(SlimefunWarfare.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(SlimefunWarfare.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(SlimefunWarfare.MOD_ID, items, blocks);

        MachineBehaviors behaviors = WarfareContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.GUN_BARREL));
        assertTrue(api.items().contains(Materials.BASIC_ROUND));
        assertTrue(api.items().contains(Materials.EXPLOSIVE_CHARGE));
        assertTrue(api.items().contains(Machines.BULLET_PRESS));
        assertTrue(api.items().contains(Machines.EXPLOSIVE_SYNTHESIZER));
        assertTrue(api.items().contains(Machines.ARMORY_BENCH));
        assertEquals(13, api.items().size());
        assertEquals(13, bridge.size());
        assertTrue(api.recipes().size() >= 13);
        assertEquals(2, api.ticker().size());
        assertEquals(2, api.energy().nodeCount());
        assertEquals(2, behaviors.behaviors().size());
    }

    @Test
    void bulletPressRequiresEnergyAndProduces() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = WarfareContent.register(
                api,
                new MinecraftItemBridge(
                        SlimefunWarfare.MOD_ID,
                        DeferredRegister.createItems(SlimefunWarfare.MOD_ID),
                        DeferredRegister.createBlocks(SlimefunWarfare.MOD_ID)));

        BulletPressLogic logic = behaviors.bulletPress();

        assertTrue(api.ticker().runTick() >= 0);
        assertEquals(0, logic.roundsProduced());
        assertEquals(0, logic.energy().stored());

        long needed = BulletPressLogic.ENERGY_PER_TICK * BulletPressLogic.TICKS_PER_ROUND;
        logic.energy().insert(needed);

        for (int i = 0; i < BulletPressLogic.TICKS_PER_ROUND; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, logic.roundsProduced());
        assertEquals(0, logic.energy().stored());
    }

    @Test
    void explosiveSynthesizerRequiresEnergyAndProduces() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = WarfareContent.register(
                api,
                new MinecraftItemBridge(
                        SlimefunWarfare.MOD_ID,
                        DeferredRegister.createItems(SlimefunWarfare.MOD_ID),
                        DeferredRegister.createBlocks(SlimefunWarfare.MOD_ID)));

        ExplosiveSynthesizerLogic logic = behaviors.explosiveSynthesizer();

        long needed = ExplosiveSynthesizerLogic.ENERGY_PER_TICK * ExplosiveSynthesizerLogic.TICKS_PER_CHARGE;
        logic.energy().insert(needed);

        for (int i = 0; i < ExplosiveSynthesizerLogic.TICKS_PER_CHARGE; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, logic.chargesProduced());
        assertEquals(0, logic.energy().stored());
    }

    private static SlimefunApi createApi() {
        return SlimefunApi.createDefault();
    }
}
