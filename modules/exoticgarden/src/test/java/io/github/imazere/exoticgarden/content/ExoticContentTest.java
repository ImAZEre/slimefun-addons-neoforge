package io.github.imazere.exoticgarden.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.exoticgarden.ExoticGarden;
import io.github.imazere.exoticgarden.guide.ExoticGuide;
import io.github.imazere.exoticgarden.items.Foods;
import io.github.imazere.exoticgarden.items.MagicalPlants;
import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.exoticgarden.items.Tools;
import io.github.imazere.exoticgarden.items.Trees;
import io.github.imazere.exoticgarden.food.ExoticFoodWiring;
import io.github.imazere.exoticgarden.items.UpstreamExoticGarden;
import io.github.imazere.exoticgarden.machines.BushGrowthLogic;
import io.github.imazere.exoticgarden.machines.KitchenLogic;
import io.github.imazere.exoticgarden.machines.PlantBehaviors;
import io.github.imazere.exoticgarden.machines.SaplingGrowthLogic;
import io.github.imazere.exoticgarden.worldgen.ExoticChunkPlantScan;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the full catalog against an in-memory {@link SlimefunApi} and exercises bush / kitchen
 * ticks plus fillable API wiring.
 */
class ExoticContentTest {
    @Test
    void registersFullCatalog() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(ExoticGarden.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(ExoticGarden.MOD_ID);
        AtomicInteger machineBlocks = new AtomicInteger();
        MinecraftItemBridge bridge =
                new MinecraftItemBridge(
                        ExoticGarden.MOD_ID, items, blocks, deferred -> machineBlocks.incrementAndGet());

        PlantBehaviors behaviors = ExoticContent.register(api, bridge);

        assertTrue(api.items().contains(Plants.GRAPE));
        assertTrue(api.items().contains(Plants.COWBERRY));
        assertTrue(api.items().contains(Plants.COWBERRY_BUSH));
        assertTrue(api.items().contains(Plants.RED_BELL_PEPPER_BUSH));
        assertTrue(api.items().contains(Plants.GRAPE_JELLY_SANDWICH));
        assertTrue(api.items().contains(Plants.STRAWBERRY_PIE));
        assertTrue(api.items().contains(Trees.LEMON));
        assertTrue(api.items().contains(Trees.COCONUT_MILK));
        assertTrue(api.items().contains(Trees.DRAGON_FRUIT_SAPLING));
        assertTrue(api.items().contains(Trees.OAK_APPLE_PIE));
        assertTrue(api.items().contains(MagicalPlants.NETHERITE_PLANT));
        assertTrue(api.items().contains(MagicalPlants.DIRT_ESSENCE));
        assertTrue(api.items().contains(Foods.THAI_TEA));
        assertTrue(api.items().contains(Foods.STUFFED_RED_BELL_PEPPER));
        assertTrue(api.items().contains(Foods.BBQ_DOUBLE_BACON_WRAPPED_HOT_DOG_IN_A_TORTILLA_WITH_CHEESE));
        assertTrue(api.items().contains(Tools.KITCHEN));
        assertTrue(api.items().contains(Tools.CROOK));
        assertTrue(api.items().contains(Tools.GRASS_SEEDS));

        assertEquals(ExoticContent.CATALOG_ITEM_COUNT + api.catalog().size(), api.items().size());
        assertEquals(ExoticContent.CATALOG_ITEM_COUNT, bridge.size());
        assertEquals(UpstreamExoticGarden.FILLABLE_FEATURE_COUNT, 224);
        assertTrue(api.recipes().getType(Foods.HARVEST_BUSH.id()).isPresent());
        assertTrue(api.recipes().getType(Foods.HARVEST_TREE.id()).isPresent());
        assertTrue(api.recipes().getType(Foods.BREAKING_GRASS.id()).isPresent());
        assertTrue(api.recipes().getType(Foods.JUICER.id()).isPresent());
        assertTrue(api.recipes().getType(Foods.KITCHEN.id()).isPresent());
        assertTrue(api.recipes().size() >= 200);

        // 22 bushes + 11 saplings + kitchen
        assertEquals(Plants.ALL_BUSHES.size() + Trees.ALL_SAPLINGS.size() + 1, api.ticker().size());
        assertEquals(Plants.ALL_BUSHES.size(), behaviors.bushes().size());
        assertEquals(Trees.ALL_SAPLINGS.size(), behaviors.saplings().size());
        assertNotNull(behaviors.kitchen());
        assertEquals(Tools.KITCHEN, behaviors.kitchen().machineId());

        assertTrue(api.machineDefinitions().isRegistered(Tools.KITCHEN));
        assertTrue(api.machineDefinitions().isRegistered(Plants.GRAPE_BUSH));
        assertTrue(api.machineDefinitions().isRegistered(Plants.COWBERRY_BUSH));
        assertTrue(api.machineDefinitions().isRegistered(Trees.LEMON_SAPLING));
        assertTrue(api.machineDefinitions().isRegistered(Trees.DRAGON_FRUIT_SAPLING));
        // Saplings + bushes + kitchen must be BoundMachine (MachineBlock collector), not plain BoundBlock.
        assertEquals(
                Plants.ALL_BUSHES.size() + Trees.ALL_SAPLINGS.size() + 1,
                machineBlocks.get(),
                "growth hosts + kitchen must register MachineBlocks for place→BE");
        assertTrue(bridge.get(Trees.LEMON_SAPLING).orElseThrow().hasBlock());
        assertTrue(bridge.get(Plants.GRAPE_BUSH).orElseThrow().hasBlock());
        assertTrue(api.menus().hasPreset(Tools.KITCHEN));
        assertTrue(api.guide().itemGroups().get(ExoticGuide.GROUP_ROOT).isPresent());
        assertTrue(api.guide().researches().get(ExoticGuide.RESEARCH_KITCHEN).isPresent());
        assertTrue(api.listeners().itemUseListenerCount() >= 1 + Trees.ALL_SAPLINGS.size());
    }

    @Test
    void bushGrowthAndKitchenAdvance() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(ExoticGarden.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(ExoticGarden.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(ExoticGarden.MOD_ID, items, blocks);

        PlantBehaviors behaviors = ExoticContent.register(api, bridge);
        BushGrowthLogic grape = behaviors.grapeBush();
        BushGrowthLogic cowberry = behaviors.bush(Plants.COWBERRY_BUSH);
        KitchenLogic kitchen = behaviors.kitchen();
        SaplingGrowthLogic lemon = behaviors.sapling(Trees.LEMON_SAPLING);

        assertEquals(0, grape.harvestReady());
        assertEquals(0, cowberry.harvestReady());
        assertEquals(0, kitchen.craftsCompleted());
        assertEquals(0, lemon.treesGrown());
        assertEquals(Trees.schematicId(Trees.LEMON_SAPLING), lemon.schematicId());

        int ticks = Math.max(
                Math.max(BushGrowthLogic.TICKS_PER_HARVEST, KitchenLogic.TICKS_PER_CRAFT),
                SaplingGrowthLogic.TICKS_PER_TREE);
        for (int i = 0; i < ticks; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(ticks / BushGrowthLogic.TICKS_PER_HARVEST, grape.harvestReady());
        assertEquals(ticks / BushGrowthLogic.TICKS_PER_HARVEST, cowberry.harvestReady());
        assertEquals(
                ticks / BushGrowthLogic.TICKS_PER_HARVEST,
                behaviors.bush(Plants.TOMATO_BUSH).harvestReady());
        assertEquals(ticks / KitchenLogic.TICKS_PER_CRAFT, kitchen.craftsCompleted());
        assertEquals(ticks / SaplingGrowthLogic.TICKS_PER_TREE, lemon.treesGrown());
        assertTrue(lemon.isTreeReady());
        assertEquals(
                ticks / SaplingGrowthLogic.TICKS_PER_TREE,
                behaviors.sapling(Trees.DRAGON_FRUIT_SAPLING).treesGrown());
        assertEquals(0, grape.progress());
        assertEquals(0, lemon.progress());
    }

    @Test
    void saplingWithWorldLocationMarksPendingPasteAfterGrowth() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(ExoticGarden.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(ExoticGarden.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(ExoticGarden.MOD_ID, items, blocks);
        ExoticContent.register(api, bridge);

        MachineDefinition definition =
                api.machineDefinitions().get(Trees.LEMON_SAPLING).orElseThrow();
        MachineLocation location = MachineLocation.of("overworld", 8, 72, 8);
        PlacedMachine placed = api.worldMachines().place(definition, location);
        SaplingGrowthLogic logic = (SaplingGrowthLogic) placed.logic().orElseThrow();

        for (int i = 0; i < SaplingGrowthLogic.TICKS_PER_TREE; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.pendingPaste());
        logic.clearPendingPaste();
        assertEquals(1, logic.treesGrown());

        api.menus().create(location, Tools.KITCHEN);
        assertEquals(1, api.worldMachines().size());
        assertTrue(api.menus().get(location).isPresent());
        io.github.imazere.exoticgarden.events.SaplingStructurePasteEvents.afterSuccessfulPaste(
                api, location);
        assertEquals(0, api.worldMachines().size());
        assertTrue(api.menus().get(location).isEmpty());

        SaplingGrowthLogic prototype =
                new SaplingGrowthLogic(Trees.LEMON_SAPLING, Trees.schematicId(Trees.LEMON_SAPLING));
        for (int i = 0; i < SaplingGrowthLogic.TICKS_PER_TREE; i++) {
            prototype.tick();
        }
        assertFalse(prototype.pendingPaste());
    }

    @Test
    void menusAndListenersWireThroughCoreApi() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(ExoticGarden.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(ExoticGarden.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(ExoticGarden.MOD_ID, items, blocks);
        ExoticContent.register(api, bridge);

        MachineLocation loc = MachineLocation.of("overworld", 0, 64, 0);
        assertNotNull(api.menus().create(loc, Tools.KITCHEN));
        assertEquals(1, api.menus().liveMenuCount());

        ItemUseContext use = ItemUseContext.inAir(
                Tools.CROOK,
                UUID.fromString("00000000-0000-0000-0000-000000000042"),
                "tester",
                true);
        assertTrue(api.listeners().dispatchItemUse(use));
        assertTrue(api.foods().size() >= ExoticFoodWiring.edibleIds().size());
        assertTrue(api.worldgen().plantCount() >= Plants.ALL_BUSHES.size() + 4);
        assertTrue(api.worldgen().structureCount() >= 9);
        var plantScan = new ExoticChunkPlantScan(api.worldgen());
        int placed = plantScan.scanChunkDeterministic(1, 2);
        assertTrue(placed >= Plants.ALL_BUSHES.size());
        assertEquals(placed, plantScan.placementCount());
        assertTrue(
                api.worldgen()
                        .getPlant(MagicalPlants.NETHERITE_PLANT)
                        .orElseThrow()
                        .biomes()
                        .contains("#minecraft:is_nether"));
        assertTrue(
                api.worldgen()
                        .getStructure(Trees.LEMON_SAPLING)
                        .orElseThrow()
                        .placeBlockId()
                        .isPresent());
        assertEquals(
                "exoticgarden:trees/lemon_sapling",
                api.worldgen().getStructure(Trees.LEMON_SAPLING).orElseThrow().schematicId());
        assertNotNull(
                ExoticContentTest.class.getResourceAsStream(
                        "/data/exoticgarden/structure/trees/lemon_sapling.nbt"),
                "lemon tree structure NBT pack missing");
        assertNotNull(
                ExoticContentTest.class.getResourceAsStream(
                        "/data/exoticgarden/structure/trees/dragon_fruit_sapling.nbt"),
                "dragon fruit tree structure NBT pack missing");
        // Fruit BoundBlocks + NBT palette swap (no ARR head skins).
        for (var fruit : Trees.ALL_FRUIT_BLOCKS) {
            assertTrue(bridge.get(fruit).orElseThrow().hasBlock(), fruit + " must be BoundBlock");
        }
        assertTrue(
                nbtResourceContains(
                        "/data/exoticgarden/structure/trees/lemon_sapling.nbt", "exoticgarden:lemon"),
                "lemon NBT should embed BoundBlock fruit id");
        assertTrue(
                nbtResourceContains(
                        "/data/exoticgarden/structure/trees/pear_sapling.nbt", "exoticgarden:pear"),
                "pear NBT should embed BoundBlock fruit id");
        assertFalse(
                nbtResourceContains(
                        "/data/exoticgarden/structure/trees/lemon_sapling.nbt", "minecraft:player_head"),
                "lemon NBT should no longer use player_head fruit markers");
    }

    private static boolean nbtResourceContains(String resourcePath, String needle) {
        try (var in = ExoticContentTest.class.getResourceAsStream(resourcePath)) {
            assertNotNull(in, resourcePath);
            byte[] gzipped = in.readAllBytes();
            byte[] raw = new java.util.zip.GZIPInputStream(new java.io.ByteArrayInputStream(gzipped))
                    .readAllBytes();
            return new String(raw, java.nio.charset.StandardCharsets.ISO_8859_1).contains(needle);
        } catch (java.io.IOException e) {
            throw new AssertionError("failed reading " + resourcePath, e);
        }
    }
}
