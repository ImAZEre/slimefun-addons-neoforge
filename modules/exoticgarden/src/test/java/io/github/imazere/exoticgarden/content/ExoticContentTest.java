package io.github.imazere.exoticgarden.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.exoticgarden.ExoticGarden;
import io.github.imazere.exoticgarden.guide.ExoticGuide;
import io.github.imazere.exoticgarden.items.Foods;
import io.github.imazere.exoticgarden.items.MagicalPlants;
import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.exoticgarden.items.Tools;
import io.github.imazere.exoticgarden.items.Trees;
import io.github.imazere.exoticgarden.machines.BushGrowthLogic;
import io.github.imazere.exoticgarden.machines.KitchenLogic;
import io.github.imazere.exoticgarden.machines.PlantBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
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
        MinecraftItemBridge bridge = new MinecraftItemBridge(ExoticGarden.MOD_ID, items, blocks);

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
        assertTrue(api.recipes().getType(Foods.HARVEST_BUSH.id()).isPresent());
        assertTrue(api.recipes().getType(Foods.HARVEST_TREE.id()).isPresent());
        assertTrue(api.recipes().getType(Foods.BREAKING_GRASS.id()).isPresent());
        assertTrue(api.recipes().getType(Foods.JUICER.id()).isPresent());
        assertTrue(api.recipes().getType(Foods.KITCHEN.id()).isPresent());
        assertTrue(api.recipes().size() >= 200);

        // 22 bushes + kitchen
        assertEquals(Plants.ALL_BUSHES.size() + 1, api.ticker().size());
        assertEquals(Plants.ALL_BUSHES.size(), behaviors.bushes().size());
        assertNotNull(behaviors.kitchen());
        assertEquals(Tools.KITCHEN, behaviors.kitchen().machineId());

        assertTrue(api.machineDefinitions().isRegistered(Tools.KITCHEN));
        assertTrue(api.machineDefinitions().isRegistered(Plants.GRAPE_BUSH));
        assertTrue(api.machineDefinitions().isRegistered(Plants.COWBERRY_BUSH));
        assertTrue(api.menus().hasPreset(Tools.KITCHEN));
        assertTrue(api.guide().itemGroups().get(ExoticGuide.GROUP_ROOT).isPresent());
        assertTrue(api.guide().researches().get(ExoticGuide.RESEARCH_KITCHEN).isPresent());
        assertTrue(api.listeners().itemUseListenerCount() >= 1);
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

        assertEquals(0, grape.harvestReady());
        assertEquals(0, cowberry.harvestReady());
        assertEquals(0, kitchen.craftsCompleted());

        int ticks = Math.max(BushGrowthLogic.TICKS_PER_HARVEST, KitchenLogic.TICKS_PER_CRAFT);
        for (int i = 0; i < ticks; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, grape.harvestReady());
        assertEquals(1, cowberry.harvestReady());
        assertEquals(1, behaviors.bush(Plants.TOMATO_BUSH).harvestReady());
        assertEquals(ticks / KitchenLogic.TICKS_PER_CRAFT, kitchen.craftsCompleted());
        assertEquals(0, grape.progress());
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
        assertTrue(api.foods().size() >= 50);
        assertTrue(api.worldgen().plantCount() >= Plants.ALL_BUSHES.size() + 4);
        assertTrue(api.worldgen().structureCount() >= 9);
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
    }
}
