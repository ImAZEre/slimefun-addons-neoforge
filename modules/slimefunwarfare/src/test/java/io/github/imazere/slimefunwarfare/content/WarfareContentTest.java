package io.github.imazere.slimefunwarfare.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.items.Components;
import io.github.imazere.slimefunwarfare.items.Explosives;
import io.github.imazere.slimefunwarfare.items.Guns;
import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefunwarfare.items.Materials;
import io.github.imazere.slimefunwarfare.machines.AirLiquefierLogic;
import io.github.imazere.slimefunwarfare.machines.BulletPressLogic;
import io.github.imazere.slimefunwarfare.machines.ExplosiveSynthesizerLogic;
import io.github.imazere.slimefunwarfare.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class WarfareContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(SlimefunWarfare.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(SlimefunWarfare.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(SlimefunWarfare.MOD_ID, items, blocks);

        MachineBehaviors behaviors = WarfareContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.GUN_BARREL));
        assertTrue(api.items().contains(Explosives.GRENADE));
        assertTrue(api.items().contains(Components.SCOPE));
        assertTrue(api.items().contains(Guns.GUN_PISTOL));
        assertTrue(api.items().contains(Machines.AIR_LIQUEFIER));
        assertEquals(WarfareContent.CATALOG_ITEM_COUNT, api.items().size());
        assertEquals(WarfareContent.CATALOG_ITEM_COUNT, bridge.size());
        assertTrue(api.recipes().size() >= 85);
        assertEquals(3, api.ticker().size());
        assertEquals(3, api.energy().nodeCount());
        assertEquals(3, behaviors.behaviors().size());
    }

    @Test
    void bulletPressRequiresEnergyAndProduces() {
        MachineBehaviors behaviors = registerBehaviors();
        BulletPressLogic logic = behaviors.bulletPress();
        long needed = BulletPressLogic.ENERGY_PER_TICK * BulletPressLogic.TICKS_PER_ROUND;
        logic.energy().insert(needed);
        for (int i = 0; i < BulletPressLogic.TICKS_PER_ROUND; i++) {
            logic.tick();
        }
        assertEquals(1, logic.roundsProduced());
    }

    @Test
    void explosiveSynthesizerRequiresEnergyAndProduces() {
        MachineBehaviors behaviors = registerBehaviors();
        ExplosiveSynthesizerLogic logic = behaviors.explosiveSynthesizer();
        long needed = ExplosiveSynthesizerLogic.ENERGY_PER_TICK * ExplosiveSynthesizerLogic.TICKS_PER_CHARGE;
        logic.energy().insert(needed);
        for (int i = 0; i < ExplosiveSynthesizerLogic.TICKS_PER_CHARGE; i++) {
            logic.tick();
        }
        assertEquals(1, logic.chargesProduced());
    }

    @Test
    void airLiquefierRequiresEnergyAndProduces() {
        MachineBehaviors behaviors = registerBehaviors();
        AirLiquefierLogic logic = behaviors.airLiquefier();
        long needed = AirLiquefierLogic.ENERGY_PER_TICK * AirLiquefierLogic.TICKS_PER_BATCH;
        logic.energy().insert(needed);
        for (int i = 0; i < AirLiquefierLogic.TICKS_PER_BATCH; i++) {
            logic.tick();
        }
        assertEquals(1, logic.liquidAirProduced());
    }

    private static MachineBehaviors registerBehaviors() {
        return WarfareContent.register(
                SlimefunApi.createDefault(),
                new MinecraftItemBridge(
                        SlimefunWarfare.MOD_ID,
                        DeferredRegister.createItems(SlimefunWarfare.MOD_ID),
                        DeferredRegister.createBlocks(SlimefunWarfare.MOD_ID)));
    }
}
