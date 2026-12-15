package io.github.imazere.slimefunwarfare.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.guide.WarfareGuide;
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
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.machine.MachineLocation;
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
        assertEquals(WarfareContent.CATALOG_ITEM_COUNT + api.catalog().size(), api.items().size());
        assertEquals(WarfareContent.CATALOG_ITEM_COUNT, bridge.size());
        assertTrue(api.recipes().size() >= 120);
        assertEquals(4, api.ticker().size());
        assertTrue(api.energy().nodeCount() >= 9);
        assertEquals(4, behaviors.behaviors().size());

        assertTrue(api.machineDefinitions().isRegistered(Machines.BULLET_PRESS));
        assertTrue(api.machineDefinitions().isRegistered(Machines.EXPLOSIVE_SYNTHESIZER));
        assertTrue(api.machineDefinitions().isRegistered(Machines.AIR_LIQUEFIER));
        assertTrue(api.machineDefinitions().get(Machines.AIR_LIQUEFIER).orElseThrow().hasFluidTank());
        assertEquals(9, api.machineDefinitions().size());
        assertTrue(api.menus().hasPreset(Machines.BULLET_PRESS));
        assertTrue(api.menus().hasPreset(Machines.ARMORY_BENCH));
        assertTrue(api.guide().itemGroups().get(WarfareGuide.GROUP_ROOT).isPresent());
        assertTrue(api.guide().researches().get(WarfareGuide.RESEARCH_FIREARMS).isPresent());
        assertTrue(api.guide().researches().get(WarfareGuide.RESEARCH_HEAVY_WEAPONS).isPresent());
        assertTrue(api.guide().researches().get(WarfareGuide.RESEARCH_EXPLOSIVES).isPresent());
        assertEquals(5, api.guide().researches().get(WarfareGuide.RESEARCH_FIREARMS).orElseThrow().unlockedItems().size());
        assertTrue(api.listeners().itemUseListenerCount() >= 1);
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);
        assertEquals(3, api.worldgen().oreCount());
        assertEquals(2, api.worldgen().structureCount());
        assertTrue(
                api.worldgen()
                        .getOre(io.github.imazere.slimefunwarfare.items.RareEarths.MONAZITE)
                        .orElseThrow()
                        .biomes()
                        .contains("#minecraft:is_overworld"));
        // placeBlock markers must resolve to BoundBlocks (BuiltInRegistries.BLOCK).
        assertTrue(
                bridge.get(io.github.imazere.slimefunwarfare.items.RareEarths.MONAZITE)
                        .orElseThrow()
                        .hasBlock());
        assertTrue(
                bridge.get(io.github.imazere.slimefunwarfare.items.RareEarths.NDFEB_ALLOY_BLOCK)
                        .orElseThrow()
                        .hasBlock());
        assertEquals(
                io.github.imazere.slimefunwarfare.items.RareEarths.MONAZITE.toString(),
                api.worldgen()
                        .getStructure(io.github.imazere.slimefunwarfare.items.RareEarths.TERFENOL_D_BLOCK)
                        .orElseThrow()
                        .placeBlockId()
                        .orElseThrow());
        assertEquals(
                io.github.imazere.slimefunwarfare.items.RareEarths.NDFEB_ALLOY_BLOCK.toString(),
                api.worldgen()
                        .getStructure(io.github.imazere.slimefunwarfare.items.RareEarths.NDFEB_ALLOY_BLOCK)
                        .orElseThrow()
                        .placeBlockId()
                        .orElseThrow());
        assertEquals(
                "slimefunwarfare:structures/rare_earth_deposit",
                api.worldgen()
                        .getStructure(io.github.imazere.slimefunwarfare.items.RareEarths.TERFENOL_D_BLOCK)
                        .orElseThrow()
                        .schematicId());
        assertNotNull(
                WarfareContentTest.class.getResourceAsStream(
                        "/data/slimefunwarfare/structure/structures/rare_earth_deposit.nbt"),
                "rare earth deposit NBT pack missing");
        assertNotNull(
                WarfareContentTest.class.getResourceAsStream(
                        "/data/slimefunwarfare/structure/structures/nether_alloy_cache.nbt"),
                "nether alloy cache NBT pack missing");
        assertTrue(
                nbtResourceContains(
                        "/data/slimefunwarfare/structure/structures/rare_earth_deposit.nbt",
                        "slimefunwarfare:monazite"),
                "rare earth deposit NBT must embed BoundBlock monazite");
        assertTrue(
                nbtResourceContains(
                        "/data/slimefunwarfare/structure/structures/nether_alloy_cache.nbt",
                        "slimefunwarfare:ndfeb_alloy_block"),
                "nether alloy cache NBT must embed BoundBlock ndfeb_alloy_block");
    }

    private static boolean nbtResourceContains(String resourcePath, String needle) {
        try (var in = WarfareContentTest.class.getResourceAsStream(resourcePath)) {
            assertNotNull(in, resourcePath);
            byte[] gzipped = in.readAllBytes();
            byte[] raw = new java.util.zip.GZIPInputStream(new java.io.ByteArrayInputStream(gzipped))
                    .readAllBytes();
            return new String(raw, java.nio.charset.StandardCharsets.ISO_8859_1).contains(needle);
        } catch (java.io.IOException e) {
            throw new AssertionError("failed reading " + resourcePath, e);
        }
    }

    @Test
    void menusAndListenersWireThroughCoreApi() {
        SlimefunApi api = SlimefunApi.createDefault();
        WarfareContent.register(api, bridge());

        MachineLocation loc = MachineLocation.of("overworld", 0, 64, 0);
        assertNotNull(api.menus().create(loc, Machines.BULLET_PRESS));
        assertEquals(1, api.menus().liveMenuCount());

        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        ItemUseContext use = ItemUseContext.inAir(Guns.GUN_PISTOL, player, "tester", true);
        assertTrue(!api.listeners().dispatchItemUse(use));
        api.guide()
                .progress()
                .of(player)
                .tryUnlock(api.guide().researches().get(WarfareGuide.RESEARCH_FIREARMS).orElseThrow(), 25);
        io.github.imazere.slimefunwarfare.gameplay.WarfarePlayerAmmo.grant(
                player, io.github.imazere.slimefunwarfare.items.Ammo.IRON_BULLET, 1);
        assertTrue(api.listeners().dispatchItemUse(use));
        assertTrue(api.combat().projectileCount() >= 10);
        assertTrue(api.combat().getProjectile(io.github.imazere.slimefunwarfare.items.Ammo.IRON_BULLET).isPresent());
        assertEquals(
                io.github.imazere.slimefun.bridge.combat.ProjectileSpawner.NBT_PROJECTILE_ID,
                io.github.imazere.slimefunwarfare.combat.WarfareProjectileBridge.nbtKey());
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
        return WarfareContent.register(SlimefunApi.createDefault(), bridge());
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                SlimefunWarfare.MOD_ID,
                DeferredRegister.createItems(SlimefunWarfare.MOD_ID),
                DeferredRegister.createBlocks(SlimefunWarfare.MOD_ID));
    }
}
