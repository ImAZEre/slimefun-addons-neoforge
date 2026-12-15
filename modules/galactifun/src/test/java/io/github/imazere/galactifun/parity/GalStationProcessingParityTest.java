package io.github.imazere.galactifun.parity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.content.GalactifunContent;
import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.machines.GalRecipeMachineLogic;
import io.github.imazere.galactifun.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.catalog.gameplay.CoreMachineBehaviors;
import io.github.imazere.slimefun.api.catalog.gameplay.CoreMachineMenus;
import io.github.imazere.slimefun.api.catalog.gameplay.CoreMultiblockBindings;
import io.github.imazere.slimefun.api.catalog.gameplay.MultiblockCraftLogic;
import io.github.imazere.slimefun.api.catalog.gameplay.ProcessingConsumerLogic;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.multiblock.MatchedMultiblock;
import io.github.imazere.slimefun.api.multiblock.MultiblockDefinition;
import io.github.imazere.slimefun.api.multiblock.MultiblockInteraction;
import io.github.imazere.slimefun.api.multiblock.StructureFacing;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Integration-style parity for post-#153 station/material outputs (strict gameplay bar). */
class GalStationProcessingParityTest {
    private static final RecipeType COMPRESSOR = new RecipeType("slimefun", "compressor");
    private static final SlimefunItemId COMPRESSOR_MULTIBLOCK = SlimefunItemId.parse("slimefun:compressor");
    private static final RecipeType HEATED_PRESSURE = new RecipeType("slimefun", "heated_pressure_chamber");
    private static final SlimefunItemId HEATED_CHAMBER =
            SlimefunItemId.parse("slimefun:heated_pressure_chamber");

    @Test
    void compressorMultiblockProducesSheetTiers() {
        SlimefunApi api = workshopApi();
        assertCompressorMultiblockCraft(api, Materials.ALUMINUM_COMPOSITE_SHEET, repeat(Materials.ALUMINUM_COMPOSITE, 9));
        assertCompressorMultiblockCraft(api, Materials.HEAVY_DUTY_SHEET, repeat(Materials.ALUMINUM_COMPOSITE_SHEET, 9));
        assertCompressorMultiblockCraft(api, Materials.ULTRA_DUTY_SHEET, repeat(Materials.SPACE_GRADE_PLATE, 4));
    }

    @Test
    void heatedPressureChamberProducesSpaceGradePlate() {
        SlimefunApi api = workshopApi();
        MachineLocation loc = MachineLocation.of("galactifun:mars", 8, 70, 8);
        BlockMenu menu = api.menus().create(loc, HEATED_CHAMBER);
        menu.set(10, LogicalItemStack.ofSlimefun(Materials.HEAVY_DUTY_SHEET, 1));
        menu.set(11, LogicalItemStack.ofSlimefun(Materials.TUNGSTEN_CARBIDE, 1));

        EnergyNode energy = EnergyNode.create(EnergyNodeType.CONSUMER, 512L);
        energy.insert(512L);
        ProcessingConsumerLogic logic =
                new ProcessingConsumerLogic(
                        "heated_pressure_chamber",
                        energy,
                        5L,
                        10,
                        api.recipes(),
                        HEATED_PRESSURE,
                        () -> java.util.Optional.of(menu));

        for (int i = 0; i < 12; i++) {
            logic.tick();
        }
        assertTrue(logic.crafted() >= 1);
        assertEquals(Materials.SPACE_GRADE_PLATE, menu.get(14).slimefunId().orElseThrow());
    }

    @Test
    void assemblyTableProducesLifeSupportModule() {
        SlimefunApi api = SlimefunApi.createDefault();
        CoreMachineMenus.register(api);
        CoreMachineBehaviors.register(api);
        MachineBehaviors behaviors = GalactifunContent.register(api, bridge());
        GalRecipeMachineLogic assembly = behaviors.recipeMachine(Machines.ASSEMBLY_TABLE.path());

        MachineLocation loc = MachineLocation.of("galactifun:prototype", 3, 64, 0);
        BlockMenu menu = api.menus().create(loc, Machines.ASSEMBLY_TABLE);
        menu.set(10, LogicalItemStack.ofSlimefun(Materials.ADVANCED_PROCESSING_UNIT, 1));
        menu.set(11, LogicalItemStack.ofSlimefun(Materials.OXYGEN_REGENERATOR, 1));

        assembly.energy().insert(128L * 35);
        for (int i = 0; i < 35; i++) {
            assembly.tick();
        }
        assertTrue(assembly.crafted() >= 1);
        boolean hasOutput =
                java.util.stream.IntStream.of(24, 25, 33, 34)
                        .anyMatch(slot -> menu.get(slot).slimefunId().orElse(null) == Materials.LIFE_SUPPORT_MODULE);
        assertTrue(hasOutput);
    }

    @Test
    void enhancedCraftingTableRecipesCraftStationParts() {
        SlimefunApi api = workshopApi();
        assertEctCraft(
                api,
                Materials.REINFORCED_CHANNEL,
                List.of(Materials.HEAVY_DUTY_SHEET, Materials.HEAVY_DUTY_SHEET));
        assertEctCraft(
                api,
                Materials.FUEL_TANK,
                List.of(Materials.HEAVY_DUTY_SHEET, Materials.REINFORCED_CHANNEL));
        assertEctCraft(
                api,
                Materials.NOSE_CONE,
                List.of(Materials.HEAVY_DUTY_SHEET, Materials.DIAMOND_CIRCUIT));
    }

    @Test
    void marsCatalogIncludesMunpowderDroppingMartian() {
        assertTrue(
                io.github.imazere.galactifun.world.GalAlienCatalog.all().stream()
                        .anyMatch(
                                alien ->
                                        "galactifun:mars".equals(alien.dimensionId())
                                                && "martian".equals(alien.id())
                                                && alien.drops().stream()
                                                        .anyMatch(d -> d.item().equals(Materials.MUNPOWDER))));
        assertTrue(
                io.github.imazere.galactifun.world.GalAlienNaturalSpawns.usesNaturalChunkSpawns(
                        "galactifun:mars"));
    }

    private static void assertCompressorMultiblockCraft(
            SlimefunApi api, SlimefunItemId result, List<LogicalItemStack> offered) {
        assertTrue(
                api.recipes().findShapeless(COMPRESSOR, offered).filter(r -> r.result().equals(result)).isPresent()
                        || api.recipes().findCrafting(COMPRESSOR, offered)
                                .filter(r -> r.result().equals(result))
                                .isPresent());

        var crafted =
                MultiblockCraftLogic.craftFromOffered(api.recipes(), COMPRESSOR, offered).orElseThrow();
        assertEquals(result, crafted.result());
        assertTrue(crafted.fromInventory());

        assertTrue(api.multiblocks().isRegistered(COMPRESSOR_MULTIBLOCK));
        MultiblockDefinition definition =
                api.multiblocks().get(COMPRESSOR_MULTIBLOCK).orElseThrow();
        MultiblockInteraction interaction =
                new MultiblockInteraction(
                        new MatchedMultiblock(definition, 0, 64, 0, StructureFacing.NORTH),
                        UUID.randomUUID(),
                        "compressor_parity",
                        true,
                        null,
                        0);
        interaction.setInventoryOffer(offered);
        assertTrue(definition.handler().onInteract(interaction));
        assertEquals(result, interaction.craftOutcome().orElseThrow().result());
    }

    private static void assertEctCraft(SlimefunApi api, SlimefunItemId result, List<SlimefunItemId> inputs) {
        List<LogicalItemStack> offered =
                inputs.stream().map(id -> LogicalItemStack.ofSlimefun(id, 1)).toList();
        assertTrue(
                MultiblockCraftLogic.craftFromOffered(api.recipes(), RecipeType.ENHANCED_CRAFTING_TABLE, offered)
                        .filter(o -> o.result().equals(result))
                        .isPresent());
    }

    private static List<LogicalItemStack> repeat(SlimefunItemId id, int count) {
        List<LogicalItemStack> stacks = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            stacks.add(LogicalItemStack.ofSlimefun(id, 1));
        }
        return stacks;
    }

    private static SlimefunApi workshopApi() {
        SlimefunApi api = SlimefunApi.createDefault();
        CoreMachineMenus.register(api);
        CoreMachineBehaviors.register(api);
        CoreMultiblockBindings.register(api);
        GalactifunContent.register(api, bridge());
        return api;
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                Galactifun.MOD_ID,
                DeferredRegister.createItems(Galactifun.MOD_ID),
                DeferredRegister.createBlocks(Galactifun.MOD_ID));
    }
}