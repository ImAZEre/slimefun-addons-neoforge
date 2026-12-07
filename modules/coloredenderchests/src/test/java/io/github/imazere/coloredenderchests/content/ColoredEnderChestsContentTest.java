package io.github.imazere.coloredenderchests.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.coloredenderchests.ColoredEnderChests;
import io.github.imazere.coloredenderchests.guide.ColoredEnderChestsGuide;
import io.github.imazere.coloredenderchests.items.Machines;
import io.github.imazere.coloredenderchests.items.Materials;
import io.github.imazere.coloredenderchests.items.UpstreamColoredChests;
import io.github.imazere.coloredenderchests.machines.ColoredEnderChestLogic;
import io.github.imazere.coloredenderchests.machines.MachineBehaviors;
import io.github.imazere.coloredenderchests.persistence.ColoredEnderNamedStorageWiring;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.BlockInteractContext;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class ColoredEnderChestsContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(ColoredEnderChests.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(ColoredEnderChests.MOD_ID);
        AtomicInteger machineBlocks = new AtomicInteger();
        MinecraftItemBridge bridge = new MinecraftItemBridge(
                ColoredEnderChests.MOD_ID, items, blocks, deferred -> machineBlocks.incrementAndGet());

        MachineBehaviors behaviors = ColoredEnderChestsContent.register(api, bridge);

        assertTrue(api.items().contains(UpstreamColoredChests.SMALL_15_15_15));
        assertTrue(api.items().contains(UpstreamColoredChests.SMALL_0_0_0));
        assertTrue(api.items().contains(UpstreamColoredChests.BIG_0_0_0));
        assertTrue(api.items().contains(UpstreamColoredChests.big(7, 3, 12)));
        assertTrue(api.items().contains(Materials.ENDER_CHEST_FRAME));
        assertTrue(api.items().contains(Machines.WHITE_ENDER_CHEST));
        int bound = 8 + UpstreamColoredChests.ITEM_COUNT; // 3 mats + 5 machines + 8192
        assertEquals(bound + api.catalog().size(), api.items().size());
        assertEquals(bound, bridge.size());
        assertTrue(api.recipes().size() >= bound);
        // 5 first-slice BoundMachines + 8192 RGB matrix BoundMachines.
        assertEquals(5 + UpstreamColoredChests.ITEM_COUNT, machineBlocks.get());
        assertTrue(bridge.get(UpstreamColoredChests.SMALL_0_0_0).orElseThrow().hasBlock());
        assertTrue(bridge.get(UpstreamColoredChests.BIG_15_15_15).orElseThrow().hasBlock());
        assertTrue(api.menus().hasPreset(Machines.WHITE_ENDER_CHEST));
        assertTrue(api.menus().hasPreset(UpstreamColoredChests.SMALL_0_0_0));
        assertTrue(api.menus().hasPreset(UpstreamColoredChests.BIG_15_15_15));
        assertEquals(27, api.menus().getPreset(UpstreamColoredChests.SMALL_0_0_0).orElseThrow().size());
        assertEquals(54, api.menus().getPreset(UpstreamColoredChests.BIG_0_0_0).orElseThrow().size());
        assertTrue(api.machineDefinitions().isRegistered(UpstreamColoredChests.SMALL_0_0_0));
        assertTrue(api.machineDefinitions().isRegistered(UpstreamColoredChests.BIG_15_15_15));
        assertTrue(api.machineDefinitions().isRegistered(Machines.WHITE_ENDER_CHEST));
        assertEquals(
                5 + UpstreamColoredChests.ITEM_COUNT, api.machineDefinitions().size());
        assertEquals(3, behaviors.chestLogicCount());
        assertEquals(3, api.ticker().size());
        assertEquals(0, api.energy().nodeCount());
        assertTrue(api.guide().itemGroups().get(ColoredEnderChestsGuide.GROUP_ROOT).isPresent());
        assertTrue(api.guide().researches().get(ColoredEnderChestsGuide.RESEARCH_COLORED).isPresent());
        assertTrue(api.guide().researches().get(ColoredEnderChestsGuide.RESEARCH_BIG_COLORED).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);
        assertEquals(
                UpstreamColoredChests.COMBOS,
                api.guide()
                        .researches()
                        .get(ColoredEnderChestsGuide.RESEARCH_COLORED)
                        .orElseThrow()
                        .unlockedItems()
                        .size());
        assertEquals(
                UpstreamColoredChests.COMBOS,
                api.guide()
                        .researches()
                        .get(ColoredEnderChestsGuide.RESEARCH_BIG_COLORED)
                        .orElseThrow()
                        .unlockedItems()
                        .size());
        assertEquals(
                UpstreamColoredChests.ITEM_COUNT,
                api.guide()
                        .itemGroups()
                        .get(ColoredEnderChestsGuide.GROUP_UPSTREAM)
                        .orElseThrow()
                        .items()
                        .size());
        assertEquals(4 + UpstreamColoredChests.ITEM_COUNT, behaviors.wiring().channelCount());
    }

    @Test
    void upstreamAltarRecipesMatchWoolRgbAndCatalog() {
        SlimefunApi api = SlimefunApi.createDefault();
        ColoredEnderChestsContent.register(
                api,
                new MinecraftItemBridge(
                        ColoredEnderChests.MOD_ID,
                        DeferredRegister.createItems(ColoredEnderChests.MOD_ID),
                        DeferredRegister.createBlocks(ColoredEnderChests.MOD_ID)));

        SlimefunRecipe small =
                api.recipes().findByResult(UpstreamColoredChests.small(14, 11, 0)).orElseThrow();
        assertEquals(RecipeType.ANCIENT_ALTAR, small.type());
        List<RecipeIngredient> smallIn = small.ingredients();
        assertEquals(9, smallIn.size());
        assertEquals(Optional.of("minecraft:red_wool"), smallIn.get(0).vanillaItemId());
        assertEquals(Optional.of("minecraft:blue_wool"), smallIn.get(1).vanillaItemId());
        assertEquals(Optional.of("minecraft:white_wool"), smallIn.get(2).vanillaItemId());
        assertEquals(Optional.of("minecraft:obsidian"), smallIn.get(3).vanillaItemId());
        assertEquals(Optional.of("minecraft:chest"), smallIn.get(4).vanillaItemId());
        assertTrue(smallIn.get(6).slimefunId().isPresent());
        assertEquals("ancient_rune_ender", smallIn.get(6).slimefunId().orElseThrow().path());

        SlimefunRecipe big =
                api.recipes().findByResult(UpstreamColoredChests.big(14, 11, 0)).orElseThrow();
        assertEquals(RecipeType.ANCIENT_ALTAR, big.type());
        List<RecipeIngredient> bigIn = big.ingredients();
        assertEquals(9, bigIn.size());
        assertEquals(
                UpstreamColoredChests.small(14, 11, 0),
                bigIn.get(4).slimefunId().orElseThrow());
        assertEquals("wither_proof_obsidian", bigIn.get(3).slimefunId().orElseThrow().path());
        assertEquals("gold_24k", bigIn.get(7).slimefunId().orElseThrow().path());
    }

    @Test
    void sharedColorChannelSyncsAcrossMenus() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = ColoredEnderChestsContent.register(
                api,
                new MinecraftItemBridge(
                        ColoredEnderChests.MOD_ID,
                        DeferredRegister.createItems(ColoredEnderChests.MOD_ID),
                        DeferredRegister.createBlocks(ColoredEnderChests.MOD_ID)));

        ColoredEnderChestLogic small = behaviors.chest(UpstreamColoredChests.SMALL_0_0_0.path());
        LogicalItemStack dirt = LogicalItemStack.ofVanilla("minecraft:dirt", 16);
        small.deposit(0, dirt);
        assertEquals(16, small.peek(0).count());

        // Second logical instance on the same channel loads shared contents.
        MachineLocation other = MachineLocation.of("coloredenderchests", 9, 64, 9);
        api.menus().create(other, UpstreamColoredChests.SMALL_0_0_0);
        ColoredEnderChestLogic peer =
                new ColoredEnderChestLogic(
                        UpstreamColoredChests.SMALL_0_0_0,
                        behaviors.wiring(),
                        () -> api.menus().get(other));
        assertEquals(1, peer.tick()); // first tick loads shared channel into menu
        assertTrue(peer.loaded());
        assertEquals(16, peer.peek(0).count());
        assertEquals("minecraft:dirt", peer.peek(0).vanillaItemId().orElseThrow());

        peer.deposit(1, LogicalItemStack.ofVanilla("minecraft:cobblestone", 4));
        assertTrue(behaviors.wiring().loadColorInventory(UpstreamColoredChests.SMALL_0_0_0).isPresent());
        String blob = behaviors.wiring().loadColorInventory(UpstreamColoredChests.SMALL_0_0_0).orElseThrow();
        assertTrue(blob.contains("minecraft:dirt"));
        assertTrue(blob.contains("minecraft:cobblestone"));
    }

    @Test
    void bigChestChannelUses54Slots() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = ColoredEnderChestsContent.register(
                api,
                new MinecraftItemBridge(
                        ColoredEnderChests.MOD_ID,
                        DeferredRegister.createItems(ColoredEnderChests.MOD_ID),
                        DeferredRegister.createBlocks(ColoredEnderChests.MOD_ID)));

        ColoredEnderChestLogic big = behaviors.chest(UpstreamColoredChests.BIG_15_15_15.path());
        assertEquals(54, big.size());
        big.deposit(53, LogicalItemStack.ofVanilla("minecraft:ender_pearl", 2));
        assertEquals(2, big.peek(53).count());
    }

    @Test
    void firstSliceMenuInteractsDoNotCancelWhenUnlocked() {
        DeferredRegister.Items items = DeferredRegister.createItems(ColoredEnderChests.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(ColoredEnderChests.MOD_ID);
        SlimefunApi api = SlimefunApi.createDefault();
        ColoredEnderChestsContent.register(api, new MinecraftItemBridge(ColoredEnderChests.MOD_ID, items, blocks));

        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        assertFalse(
                api.listeners()
                        .dispatchBlockInteract(
                                new BlockInteractContext(
                                        Machines.BLUE_ENDER_CHEST, player, "tester", 0, 64, 0, true, null)));
        assertFalse(
                api.listeners()
                        .dispatchBlockInteract(
                                new BlockInteractContext(
                                        Machines.ENDER_CHEST_LINKER, player, "tester", 1, 64, 0, true, null)));
        assertFalse(
                api.listeners()
                        .dispatchBlockInteract(
                                new BlockInteractContext(
                                        UpstreamColoredChests.SMALL_0_0_0,
                                        player,
                                        "tester",
                                        2,
                                        64,
                                        0,
                                        true,
                                        null)));
    }

    @Test
    void namedStoragePersistsColorInventories() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = ColoredEnderChestsContent.register(
                api,
                new MinecraftItemBridge(
                        ColoredEnderChests.MOD_ID,
                        DeferredRegister.createItems(ColoredEnderChests.MOD_ID),
                        DeferredRegister.createBlocks(ColoredEnderChests.MOD_ID)));

        ColoredEnderNamedStorageWiring wiring = behaviors.wiring();
        wiring.saveColorInventory(Machines.WHITE_ENDER_CHEST, "{\"slots\":[]}");
        assertTrue(wiring.loadColorInventory(Machines.WHITE_ENDER_CHEST).isPresent());
        assertEquals("demo:white", wiring.colorOf(Machines.WHITE_ENDER_CHEST).orElseThrow());
        assertTrue(wiring.colorOf(Machines.RED_ENDER_CHEST).isPresent());
        assertEquals(
                "small:0_0_0",
                wiring.colorOf(UpstreamColoredChests.SMALL_0_0_0).orElseThrow());
        assertEquals(
                "big:15_15_15",
                wiring.colorOf(UpstreamColoredChests.BIG_15_15_15).orElseThrow());
    }

    @Test
    void researchCostsMatchUpstream() {
        SlimefunApi api = SlimefunApi.createDefault();
        ColoredEnderChestsContent.register(
                api,
                new MinecraftItemBridge(
                        ColoredEnderChests.MOD_ID,
                        DeferredRegister.createItems(ColoredEnderChests.MOD_ID),
                        DeferredRegister.createBlocks(ColoredEnderChests.MOD_ID)));

        assertEquals(
                20,
                api.guide()
                        .researches()
                        .get(ColoredEnderChestsGuide.RESEARCH_COLORED)
                        .orElseThrow()
                        .cost());
        assertEquals(
                30,
                api.guide()
                        .researches()
                        .get(ColoredEnderChestsGuide.RESEARCH_BIG_COLORED)
                        .orElseThrow()
                        .cost());
    }
}
