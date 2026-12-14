package io.github.imazere.foxymachines.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.foxymachines.FoxyMachines;
import io.github.imazere.foxymachines.guide.FoxyGuide;
import io.github.imazere.foxymachines.items.Gear;
import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.foxymachines.items.Materials;
import io.github.imazere.foxymachines.items.Tools;
import io.github.imazere.foxymachines.items.UpstreamFoxyMachines;
import io.github.imazere.foxymachines.listeners.FoxyListeners;
import io.github.imazere.foxymachines.machines.ElectricFurnaceLogic;
import io.github.imazere.foxymachines.machines.FoxyMenuMachineLogic;
import io.github.imazere.foxymachines.machines.ImprovementChamberLogic;
import io.github.imazere.foxymachines.machines.MachineBehaviors;
import io.github.imazere.foxymachines.machines.PotionMixerLogic;
import io.github.imazere.foxymachines.machines.ImprovementForgeLogic;
import io.github.imazere.foxymachines.machines.ElectricGoldRefineryLogic;
import io.github.imazere.foxymachines.tools.FoxyToolBehaviors;
import io.github.imazere.foxymachines.multiblock.SacrificialAltarRitual;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.BlockInteractContext;
import io.github.imazere.slimefun.api.combat.DamageContext;
import io.github.imazere.slimefun.api.combat.DamageType;
import io.github.imazere.slimefun.api.event.BlockBreakContext;
import io.github.imazere.slimefun.api.event.BlockInteractContext;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.multiblock.MatchedMultiblock;
import io.github.imazere.slimefun.api.multiblock.MultiblockInteraction;
import io.github.imazere.slimefun.api.multiblock.StructureFacing;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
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
        assertEquals(EXPECTED_ITEM_COUNT + api.catalog().size(), api.items().size());
        assertEquals(EXPECTED_ITEM_COUNT, bridge.size());
        assertTrue(api.recipes().size() >= 70);
        assertEquals(5, api.ticker().size());
        assertEquals(5, api.energy().nodeCount());
        assertEquals(5, behaviors.behaviors().size());
        assertEquals(UpstreamFoxyMachines.ITEM_COUNT, UpstreamFoxyMachines.ALL.length);

        assertTrue(api.machineDefinitions().isRegistered(Machines.ELECTRIC_FURNACE));
        assertTrue(api.machineDefinitions().isRegistered(Machines.IMPROVEMENT_CHAMBER));
        assertTrue(api.machineDefinitions().isRegistered(Machines.IMPROVEMENT_FORGE));
        assertTrue(api.machineDefinitions().isRegistered(Machines.POTION_MIXER));
        assertTrue(api.machineDefinitions().isRegistered(Machines.FORCEFIELD_ENGINE));
        assertTrue(api.machineDefinitions().get(Machines.FORCEFIELD_ENGINE).orElseThrow().hasWireless());
        assertTrue(api.machineDefinitions().isRegistered(Machines.FORCEFIELD_STABILIZER));
        assertTrue(api.machineDefinitions().isRegistered(Machines.FORCEFIELD_DOME));
        assertTrue(
                api.machineDefinitions()
                        .isRegistered(Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE));
        assertTrue(
                api.machineDefinitions().isRegistered(Machines.SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS));
        assertTrue(api.machineDefinitions().isRegistered(Machines.CHUNK_LOADER));
        assertEquals(11, api.machineDefinitions().size());
        assertTrue(api.wireless().channelCount() >= 1);
        assertTrue(api.menus().hasPreset(Machines.ELECTRIC_FURNACE));
        assertTrue(api.menus().hasPreset(Machines.IMPROVEMENT_FORGE));
        assertTrue(api.menus().hasPreset(Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE));
        assertTrue(api.menus().hasPreset(Machines.SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS));
        assertTrue(
                api.multiblocks()
                        .isRegistered(Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE));
        assertTrue(api.guide().itemGroups().get(FoxyGuide.GROUP_ROOT).isPresent());
        assertTrue(api.guide().researches().get(FoxyGuide.RESEARCH_GEAR).isPresent());
        assertTrue(api.guide().researches().get(new io.github.imazere.slimefun.api.item.SlimefunItemId(FoxyMachines.MOD_ID, "ingots")).isPresent());
        assertTrue(api.guide().researches().get(new io.github.imazere.slimefun.api.item.SlimefunItemId(FoxyMachines.MOD_ID, "ultimate_sword")).isPresent());
        assertTrue(api.guide().researches().get(new io.github.imazere.slimefun.api.item.SlimefunItemId(FoxyMachines.MOD_ID, "build_wands")).isPresent());
        assertTrue(api.listeners().itemUseListenerCount() >= 1);
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);

        DamageContext cursed =
                new DamageContext(
                        playerUuid(),
                        playerUuid(),
                        Gear.CURSED_SWORD,
                        null,
                        DamageType.MELEE,
                        10.0f);
        assertTrue(api.combat().dispatchDamage(cursed));
        assertEquals(12.5f, cursed.amount(), 0.001f);
    }

    @Test
    void menusAndListenersWireThroughCoreApi() {
        SlimefunApi api = SlimefunApi.createDefault();
        FoxyContent.register(api, bridge());

        MachineLocation loc = MachineLocation.of("overworld", 0, 64, 0);
        assertNotNull(api.menus().create(loc, Machines.POTION_MIXER));
        assertEquals(1, api.menus().liveMenuCount());

        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        ItemUseContext use = ItemUseContext.inAir(Gear.ELUCIDATOR, player, "tester", true);
        assertTrue(!api.listeners().dispatchItemUse(use));
        BlockBreakContext toolBreak =
                new BlockBreakContext(player, "tester", 0, 64, 0, "minecraft:stone", null, Gear.ELUCIDATOR);
        assertTrue(!api.listeners().dispatchBlockBreak(toolBreak));
        api.guide()
                .progress()
                .of(player)
                .tryUnlock(api.guide().researches().get(FoxyGuide.RESEARCH_GEAR).orElseThrow(), 40);
        assertTrue(api.listeners().dispatchItemUse(use));
        assertTrue(api.listeners().dispatchBlockBreak(toolBreak));
    }

    @Test
    void sacrificialMatAndBrickInteractDoNotCancelMenus() {
        SlimefunApi api = SlimefunApi.createDefault();
        FoxyContent.register(api, bridge());

        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        // Returning true would cancel NeoForge useBlock and skip MachineBlock.openMenu.
        assertTrue(
                !api.listeners()
                        .dispatchBlockInteract(
                                new BlockInteractContext(
                                        Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE,
                                        player,
                                        "tester",
                                        0,
                                        64,
                                        0,
                                        true,
                                        null)));
        assertTrue(
                !api.listeners()
                        .dispatchBlockInteract(
                                new BlockInteractContext(
                                        Machines.SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS,
                                        player,
                                        "tester",
                                        1,
                                        64,
                                        0,
                                        true,
                                        null)));
    }

    @Test
    void menuMachineInteractsDoNotCancelWhenUnlocked() {
        SlimefunApi api = SlimefunApi.createDefault();
        FoxyContent.register(api, bridge());

        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        // Gold refinery / potion mixer used to return true and cancel MachineBlock.openMenu.
        assertFalse(
                api.listeners()
                        .dispatchBlockInteract(
                                new BlockInteractContext(
                                        Machines.ELECTRIC_GOLD_REFINERY,
                                        player,
                                        "tester",
                                        2,
                                        64,
                                        0,
                                        true,
                                        null)));
        assertFalse(
                api.listeners()
                        .dispatchBlockInteract(
                                new BlockInteractContext(
                                        Machines.POTION_MIXER,
                                        player,
                                        "tester",
                                        3,
                                        64,
                                        0,
                                        true,
                                        null)));
        // Research polarity: unlocked players must not cancel (menu opens); locked may cancel.
        assertTrue(
                api.listeners()
                        .dispatchBlockInteract(
                                new BlockInteractContext(
                                        Machines.ELECTRIC_FURNACE,
                                        player,
                                        "tester",
                                        4,
                                        64,
                                        0,
                                        true,
                                        null)));
        api.guide()
                .progress()
                .of(player)
                .tryUnlock(api.guide().researches().get(FoxyGuide.RESEARCH_BASICS).orElseThrow(), 10);
        assertFalse(
                api.listeners()
                        .dispatchBlockInteract(
                                new BlockInteractContext(
                                        Machines.ELECTRIC_FURNACE,
                                        player,
                                        "tester",
                                        4,
                                        64,
                                        0,
                                        true,
                                        null)));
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
    void improvementForgeRequiresEnergyAndProduces() {
        SlimefunApi api = SlimefunApi.createDefault();
        FoxyMenuMachineLogic logic = FoxyContent.register(api, bridge()).improvementForge();
        MachineLocation loc = MachineLocation.of("foxymachines:prototype", 0, 64, 0);
        BlockMenu menu = api.menus().create(loc, Machines.IMPROVEMENT_FORGE);
        menu.set(10, LogicalItemStack.ofSlimefun(Materials.IMPROVEMENT_CORE, 1));
        menu.set(11, LogicalItemStack.ofSlimefun(Gear.HELMET_FRAME, 1));
        long needed = logic.energy().capacity();
        logic.energy().insert(needed);
        for (int i = 0; i < 25; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }
        assertTrue(logic.crafted() >= 1);
    }

    @Test
    void electricGoldRefineryRequiresEnergyAndProduces() {
        SlimefunApi api = SlimefunApi.createDefault();
        FoxyMenuMachineLogic logic = FoxyContent.register(api, bridge()).electricGoldRefinery();
        MachineLocation loc = MachineLocation.of("foxymachines:prototype", 1, 64, 0);
        BlockMenu menu = api.menus().create(loc, Machines.ELECTRIC_GOLD_REFINERY);
        menu.set(11, LogicalItemStack.ofVanilla("minecraft:gold_nugget", 9));
        logic.energy().insert(logic.energy().capacity());
        for (int i = 0; i < 12; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }
        assertTrue(logic.crafted() >= 1);
    }

    @Test
    void potionMixerRequiresEnergyAndProduces() {
        SlimefunApi api = SlimefunApi.createDefault();
        FoxyMenuMachineLogic logic = FoxyContent.register(api, bridge()).potionMixer();
        MachineLocation loc = MachineLocation.of("foxymachines:prototype", 2, 64, 0);
        BlockMenu menu = api.menus().create(loc, Machines.POTION_MIXER);
        menu.set(10, LogicalItemStack.ofSlimefun(Materials.PIXIE_QUEEN_HEART, 1));
        logic.energy().insert(logic.energy().capacity());
        for (int i = 0; i < 12; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }
        assertTrue(logic.crafted() >= 1);
    }

    @Test
    void toolBehaviorsRecordStaffAndRailUse() {
        FoxyToolBehaviors.STAFF_USES.set(0);
        FoxyToolBehaviors.RAIL_BOOSTS.set(0);
        SlimefunApi api = SlimefunApi.createDefault();
        FoxyContent.register(api, bridge());
        UUID player = playerUuid();
        assertTrue(
                api.listeners()
                        .dispatchItemUse(
                                ItemUseContext.inAir(Tools.ELECTRIC_WIND_STAFF, player, "tester", true)));
        assertEquals(1, FoxyToolBehaviors.STAFF_USES.get());
        assertTrue(
                api.listeners()
                        .dispatchBlockInteract(
                                new BlockInteractContext(
                                        Machines.BOOSTED_RAIL,
                                        player,
                                        "tester",
                                        9,
                                        64,
                                        9,
                                        true,
                                        null)));
        assertEquals(1, FoxyToolBehaviors.RAIL_BOOSTS.get());
    }

    @Test
    void sacrificialAltarDepositsHeldBloodWithoutCancellingInteract() {
        SlimefunApi api = SlimefunApi.createDefault();
        FoxyContent.register(api, bridge());

        int ox = 5;
        int oy = 65;
        int oz = 5;
        api.menus()
                .create(
                        MachineLocation.of("overworld", ox, oy, oz),
                        Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE);

        BlockInteractContext context = new BlockInteractContext(
                Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE,
                playerUuid(),
                "tester",
                ox,
                oy,
                oz,
                true,
                Materials.BLOOD);
        assertFalse(api.listeners().dispatchBlockInteract(context));

        var mat = api.menus().get(MachineLocation.of("overworld", ox, oy, oz)).orElseThrow();
        assertEquals(
                Materials.BLOOD,
                mat.get(SacrificialAltarRitual.MAT_CATALYST_SLOT).slimefunId().orElseThrow());
    }

    @Test
    void sacrificialAltarCraftsFromMatAndPedestalMenus() {
        SlimefunApi api = SlimefunApi.createDefault();
        FoxyContent.register(api, bridge());

        int ox = 8;
        int oy = 64;
        int oz = 8;
        var mat = api.menus()
                .create(
                        MachineLocation.of("overworld", ox, oy, oz),
                        Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE);
        mat.set(
                io.github.imazere.foxymachines.multiblock.SacrificialAltarRitual.MAT_CATALYST_SLOT,
                LogicalItemStack.ofSlimefun(Materials.BLOOD, 1));

        int[][] offsets = {{1, 0, 0}, {-1, 0, 0}, {0, 0, 1}, {0, 0, -1}};
        for (int[] offset : offsets) {
            api.menus()
                    .create(
                            MachineLocation.of(
                                    "overworld", ox + offset[0], oy + offset[1], oz + offset[2]),
                            Machines.SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS);
        }

        var matched = new MatchedMultiblock(
                api.multiblocks()
                        .get(Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE)
                        .orElseThrow(),
                ox,
                oy,
                oz,
                StructureFacing.NORTH);
        assertTrue(
                io.github.imazere.foxymachines.multiblock.SacrificialAltarRitual.tryCraft(
                                api.menus(), api.recipes(), matched)
                        .isPresent());
        assertTrue(
                mat.get(io.github.imazere.foxymachines.multiblock.SacrificialAltarRitual.MAT_CATALYST_SLOT)
                        .isEmpty());
        assertEquals(
                Materials.CURSED_SHARD,
                mat.get(io.github.imazere.foxymachines.multiblock.SacrificialAltarRitual.MAT_OUTPUT_SLOT)
                        .slimefunId()
                        .orElseThrow());
    }

    @Test
    void sacrificialAltarConsumesPedestalOfferings() {
        SlimefunApi api = SlimefunApi.createDefault();
        FoxyContent.register(api, bridge());

        // Extra ritual: BLOOD catalyst + MAGIC_LUMP_5 pedestal → EQUANIMOUS_GEM
        api.recipes()
                .register(
                        new SlimefunRecipe(
                                Materials.EQUANIMOUS_GEM,
                                RecipeType.ANCIENT_ALTAR,
                                List.of(Materials.BLOOD, Materials.MAGIC_LUMP_5)));

        int ox = 16;
        int oy = 70;
        int oz = 16;
        var mat = api.menus()
                .create(
                        MachineLocation.of("minecraft:overworld", ox, oy, oz),
                        Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE);
        mat.set(
                io.github.imazere.foxymachines.multiblock.SacrificialAltarRitual.MAT_CATALYST_SLOT,
                LogicalItemStack.ofSlimefun(Materials.BLOOD, 1));

        var north = api.menus()
                .create(
                        MachineLocation.of("minecraft:overworld", ox, oy, oz - 1),
                        Machines.SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS);
        north.set(
                io.github.imazere.foxymachines.multiblock.SacrificialAltarRitual.PEDESTAL_SLOT,
                LogicalItemStack.ofSlimefun(Materials.MAGIC_LUMP_5, 1));
        for (int[] offset : new int[][] {{1, 0, 0}, {-1, 0, 0}, {0, 0, 1}}) {
            api.menus()
                    .create(
                            MachineLocation.of(
                                    "minecraft:overworld",
                                    ox + offset[0],
                                    oy + offset[1],
                                    oz + offset[2]),
                            Machines.SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS);
        }

        var matched = new MatchedMultiblock(
                api.multiblocks()
                        .get(Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE)
                        .orElseThrow(),
                ox,
                oy,
                oz,
                StructureFacing.NORTH);
        assertTrue(
                io.github.imazere.foxymachines.multiblock.SacrificialAltarRitual.tryCraft(
                                api.menus(), api.recipes(), matched)
                        .isPresent());
        assertTrue(north.get(io.github.imazere.foxymachines.multiblock.SacrificialAltarRitual.PEDESTAL_SLOT)
                .isEmpty());
        assertEquals(
                Materials.EQUANIMOUS_GEM,
                mat.get(io.github.imazere.foxymachines.multiblock.SacrificialAltarRitual.MAT_OUTPUT_SLOT)
                        .slimefunId()
                        .orElseThrow());
    }

    @Test
    void sacrificialAltarMultiblockInteractDepositsHeldCatalystThenCrafts() {
        SlimefunApi api = SlimefunApi.createDefault();
        FoxyContent.register(api, bridge());

        int ox = 24;
        int oy = 70;
        int oz = 24;
        var mat = api.menus()
                .create(
                        MachineLocation.of("overworld", ox, oy, oz),
                        Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE);
        for (int[] offset : new int[][] {{1, 0, 0}, {-1, 0, 0}, {0, 0, 1}, {0, 0, -1}}) {
            api.menus()
                    .create(
                            MachineLocation.of(
                                    "overworld", ox + offset[0], oy + offset[1], oz + offset[2]),
                            Machines.SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS);
        }

        var matched = new MatchedMultiblock(
                api.multiblocks()
                        .get(Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE)
                        .orElseThrow(),
                ox,
                oy,
                oz,
                StructureFacing.NORTH);
        MultiblockInteraction interaction = new MultiblockInteraction(
                matched, playerUuid(), "tester", true, Materials.BLOOD);
        assertTrue(
                SacrificialAltarRitual.tryInteract(api.menus(), api.recipes(), interaction).isPresent());
        assertTrue(mat.get(SacrificialAltarRitual.MAT_CATALYST_SLOT).isEmpty());
        // No live ServerPlayer → result stays on mat OUTPUT (player-give falls back).
        assertEquals(
                Materials.CURSED_SHARD,
                mat.get(SacrificialAltarRitual.MAT_OUTPUT_SLOT).slimefunId().orElseThrow());
    }

    @Test
    void forcefieldGhostsAreRemovable() {
        SlimefunApi api = SlimefunApi.createDefault();
        FoxyContent.register(api, bridge());
        FoxyListeners.GHOSTS.clear();

        UUID player = playerUuid();
        assertTrue(
                api.listeners()
                        .dispatchBlockInteract(
                                new BlockInteractContext(
                                        Machines.FORCEFIELD_ENGINE, player, "tester", 5, 70, 5, true, null)));
        assertTrue(FoxyListeners.GHOSTS.contains(MachineLocation.of("overworld", 5, 71, 5)));

        ItemUseContext remover =
                new ItemUseContext(
                        Tools.GHOST_BLOCK_REMOVER, player, "tester", true, 5, 71, 5, "forcefield_shell");
        assertTrue(api.listeners().dispatchItemUse(remover));
        assertFalse(FoxyListeners.GHOSTS.contains(MachineLocation.of("overworld", 5, 71, 5)));
    }

    private static UUID playerUuid() {
        return UUID.fromString("00000000-0000-0000-0000-000000000042");
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                FoxyMachines.MOD_ID,
                DeferredRegister.createItems(FoxyMachines.MOD_ID),
                DeferredRegister.createBlocks(FoxyMachines.MOD_ID));
    }
}
