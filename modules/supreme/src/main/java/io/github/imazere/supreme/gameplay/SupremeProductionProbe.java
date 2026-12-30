package io.github.imazere.supreme.gameplay;

import java.util.Optional;

import io.github.imazere.supreme.bridge.SupremeGeneratorGameEvents;
import io.github.imazere.supreme.bridge.SupremeMachineProduction;
import io.github.imazere.supreme.bridge.SupremeMobCollectionGameEvents;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.ResourceCores;
import io.github.imazere.supreme.items.SupremeMobTech;
import io.github.imazere.supreme.items.UpstreamSupreme;
import io.github.imazere.supreme.items.UpstreamSupremeFabricators;
import io.github.imazere.supreme.machines.CoreForgeLogic;
import io.github.imazere.supreme.machines.GearFabricatorLogic;
import io.github.imazere.supreme.machines.ElectricCoreFabricatorLogic;
import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.supreme.machines.SupremeMobTechCollectorLogic;
import io.github.imazere.supreme.machines.SupremeMobTechMachineLogic;
import io.github.imazere.supreme.machines.SupremeQuarryLogic;
import io.github.imazere.supreme.machines.SupremeQuarryOutputs;
import io.github.imazere.supreme.machines.SupremeTechGeneratorOutputs;
import io.github.imazere.supreme.machines.TechGeneratorLogic;
import io.github.imazere.supreme.world.SupremeSurvivalSources;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.supreme.bridge.SupremeGearEnchantApplicator;

/** Runs short production ticks through placed-machine entry points (no ephemeral-only demos). */
public final class SupremeProductionProbe {
    private SupremeProductionProbe() {}

    public static boolean demonstratesProduction(SlimefunItemId id, SlimefunApi api, MachineBehaviors behaviors) {
        if (SupremeQuarryOutputs.hasOutputs(id)) {
            return quarryProduces(id, api);
        }
        Optional<SlimefunItemId> quarryForDrop = quarryProducing(id);
        if (quarryForDrop.isPresent()) {
            return quarryProduces(quarryForDrop.get(), api);
        }
        if (SupremeGeneratorGameEvents.typeForSafe(id).isPresent()) {
            return generatorProduces(id, api);
        }
        if (SupremeTechGeneratorOutputs.isCard(id)) {
            return techGeneratorProduces(id, api);
        }
        if (Machines.TECH_GENERATOR.equals(id)) {
            if (SupremeEnhancedCraftingProbe.demonstratesWinningRecipe(id, api)) {
                return true;
            }
            return techGeneratorProduces(io.github.imazere.supreme.items.Cards.CARD_STONE, api);
        }
        if (UpstreamSupremeFabricators.ELECTRIC_CORE_I.equals(id)
                || UpstreamSupremeFabricators.ELECTRIC_CORE_II.equals(id)
                || UpstreamSupremeFabricators.ELECTRIC_CORE_III.equals(id)) {
            return fabricatorProduces(id, api);
        }
        if (isResourceCore(id)) {
            return coreForgeProduces(id, api);
        }
        if (SupremeSurvivalSources.simpleMobTechFromCollection().contains(id)) {
            return mobCollectorProduces(id, api);
        }
        if (isTechMutationOutput(id, api)) {
            return techMutationProduces(id, api);
        }
        if (SupremeEnhancedCraftingProbe.isRoboticMobTechTierI(id)) {
            return SupremeEnhancedCraftingProbe.demonstratesWinningRecipe(id, api);
        }
        if (isTechRoboticOutput(id, api)) {
            return techRoboticProduces(id, api);
        }
        if (isGearFabricatorOutput(id, api)) {
            return gearFabricatorProduces(id, api);
        }
        if (Machines.MOB_TECH_COLLECTOR_MACHINE.equals(id)) {
            return mobTechCollectorMachineProduces(api);
        }
        if (isMachineTierCraft(id) && SupremeEnhancedCraftingProbe.demonstratesWinningRecipe(id, api)) {
            return true;
        }
        if (isAlloyGearEctCandidate(id) && SupremeEnhancedCraftingProbe.demonstratesWinningRecipe(id, api)) {
            return true;
        }
        return false;
    }

    private static boolean isMachineTierCraft(SlimefunItemId id) {
        String path = id.path();
        if (!path.endsWith("_ii") && !path.endsWith("_iii")) {
            return false;
        }
        return path.startsWith("electric_crafter_")
                || path.startsWith("electric_magical_")
                || path.startsWith("mob_collector_machine_")
                || path.startsWith("mob_tech_collector_machine_")
                || path.startsWith("virtual_aquarium_");
    }

    private static boolean isAlloyGearEctCandidate(SlimefunItemId id) {
        if (!id.namespace().equals(io.github.imazere.supreme.Supreme.MOD_ID)) {
            return false;
        }
        String path = id.path();
        return path.startsWith("adamantium_")
                || path.startsWith("titanium_")
                || path.startsWith("aurum_")
                || path.startsWith("alloy_");
    }

    private static boolean mobTechCollectorMachineProduces(SlimefunApi api) {
        return mobCollectorProduces(SupremeMobTech.MT_SimpleBee0, api);
    }

    private static Optional<SlimefunItemId> quarryProducing(SlimefunItemId product) {
        for (var entry : java.util.List.of(
                Machines.STONE_QUARRY,
                Machines.COAL_QUARRY,
                Machines.IRON_QUARRY,
                Machines.GOLD_QUARRY,
                Machines.DIAMOND_QUARRY,
                Machines.THORNIUM_QUARRY,
                Machines.SUPREME_NUGGETS_QUARRY)) {
            var drops = SupremeQuarryOutputs.dropsFor(entry);
            if (drops.isEmpty()) {
                continue;
            }
            for (SupremeQuarryOutputs.Drop drop : drops.get()) {
                if (drop.vanillaId().equals(product.toString())) {
                    return Optional.of(entry);
                }
            }
        }
        return Optional.empty();
    }

    private static boolean quarryProduces(SlimefunItemId quarryId, SlimefunApi api) {
        MachineLocation quarryLoc = SupremeMachineProduction.probeLocation(quarryId);
        MachineLocation genLoc = SupremeMachineProduction.neighbor(quarryLoc, -1, 0, 0);
        SupremeMachineProduction.placeSupremeGeneratorForEnergy(api, genLoc);
        PlacedMachine quarry = SupremeMachineProduction.place(api, quarryId, quarryLoc);
        if (!SupremeMachineProduction.energizeFromGenerator(api, genLoc, quarryLoc, 60)) {
            return false;
        }
        SupremeQuarryLogic logic = (SupremeQuarryLogic) quarry.logic().orElseThrow();
        BlockMenu menu = api.menus().create(quarryLoc, quarryId);
        for (int i = 0; i < 120; i++) {
            api.ticker().runTick();
            if (logic.produced() > 0) {
                return true;
            }
        }
        return logic.produced() > 0 || menuHasOutput(menu);
    }

    private static boolean menuHasOutput(BlockMenu menu) {
        for (int slot = 0; slot < menu.size(); slot++) {
            if (!menu.get(slot).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    private static boolean generatorProduces(SlimefunItemId id, SlimefunApi api) {
        MachineLocation location = SupremeMachineProduction.probeLocation(id);
        PlacedMachine placed = SupremeMachineProduction.placeElementalGenerator(api, id, location);
        var generatorNode = placed.energy().orElseThrow();
        long genBefore = generatorNode.stored();
        for (int i = 0; i < 120; i++) {
            api.ticker().runTick();
            if (generatorNode.stored() > genBefore) {
                return true;
            }
        }
        return generatorNode.stored() > genBefore;
    }

    private static boolean techGeneratorProduces(SlimefunItemId card, SlimefunApi api) {
        MachineLocation machineLoc = SupremeMachineProduction.probeLocation(card);
        MachineLocation genLoc = SupremeMachineProduction.neighbor(machineLoc, -1, 0, 0);
        SupremeMachineProduction.placeSupremeGeneratorForEnergy(api, genLoc);
        PlacedMachine placed = SupremeMachineProduction.place(api, Machines.TECH_GENERATOR, machineLoc);
        if (!SupremeMachineProduction.energizeFromGenerator(api, genLoc, machineLoc, 120)) {
            return false;
        }
        TechGeneratorLogic logic = (TechGeneratorLogic) placed.logic().orElseThrow();
        BlockMenu menu = api.menus().create(machineLoc, Machines.TECH_GENERATOR);
        menu.insert(LogicalItemStack.ofSlimefun(card, 1));
        for (int i = 0; i < 200; i++) {
            api.ticker().runTick();
            if (logic.produced() > 0) {
                return true;
            }
        }
        return logic.produced() > 0;
    }

    private static boolean fabricatorProduces(SlimefunItemId fabricatorId, SlimefunApi api) {
        MachineLocation machineLoc = SupremeMachineProduction.probeLocation(fabricatorId);
        MachineLocation genLoc = SupremeMachineProduction.neighbor(machineLoc, -1, 0, 0);
        SupremeMachineProduction.placeSupremeGeneratorForEnergy(api, genLoc);
        PlacedMachine placed = SupremeMachineProduction.place(api, fabricatorId, machineLoc);
        SupremeMachineProduction.energizeFromGenerator(api, genLoc, machineLoc, 120);
        ElectricCoreFabricatorLogic logic = (ElectricCoreFabricatorLogic) placed.logic().orElseThrow();
        BlockMenu menu = api.menus().create(machineLoc, fabricatorId);
        menu.insert(LogicalItemStack.ofVanilla("minecraft:cobblestone", 64 * 9));
        for (int i = 0; i < 400; i++) {
            api.ticker().runTick();
            if (logic.produced() > 0) {
                return true;
            }
        }
        return false;
    }

    private static boolean coreForgeProduces(SlimefunItemId coreId, SlimefunApi api) {
        MachineLocation machineLoc = SupremeMachineProduction.probeLocation(coreId);
        MachineLocation genLoc = SupremeMachineProduction.neighbor(machineLoc, -1, 0, 0);
        SupremeMachineProduction.placeSupremeGeneratorForEnergy(api, genLoc);
        PlacedMachine placed = SupremeMachineProduction.place(api, Machines.CORE_FORGE, machineLoc);
        SupremeMachineProduction.energizeFromGenerator(api, genLoc, machineLoc, 120);
        CoreForgeLogic logic = (CoreForgeLogic) placed.logic().orElseThrow();
        BlockMenu menu = api.menus().create(machineLoc, Machines.CORE_FORGE);
        String block = ResourceCores.CORE_STONE.equals(coreId) ? "minecraft:cobblestone" : "minecraft:granite";
        for (int slot : new int[] {0, 1, 2, 9, 10, 11, 18, 19, 20}) {
            menu.set(slot, LogicalItemStack.ofVanilla(block, 64));
        }
        for (int i = 0; i < 400; i++) {
            api.ticker().runTick();
            if (menuHas(menu, coreId)) {
                return true;
            }
        }
        return false;
    }

    private static boolean menuHas(BlockMenu menu, SlimefunItemId id) {
        for (int slot = 0; slot < menu.size(); slot++) {
            if (menu.get(slot).slimefunId().filter(id::equals).isPresent()) {
                return true;
            }
        }
        return false;
    }

    private static boolean mobCollectorProduces(SlimefunItemId expectedMobTech, SlimefunApi api) {
        String entityKind =
                SupremeMobTech.MT_SimpleBee0.equals(expectedMobTech)
                        ? "minecraft:bee"
                        : SupremeMobTech.MT_SimpleGolem0.equals(expectedMobTech)
                                ? "minecraft:iron_golem"
                                : "minecraft:zombie";
        SupremeMobCollectionRuntime.clearPendingMobTech();
        SupremeMobCollectionGameEvents.collectFromKill(
                entityKind, io.github.imazere.supreme.items.Materials.MOB_COLLECTOR_TOOL_I);
        MachineLocation machineLoc = SupremeMachineProduction.probeLocation(expectedMobTech);
        MachineLocation genLoc = SupremeMachineProduction.neighbor(machineLoc, -1, 0, 0);
        SupremeMachineProduction.placeSupremeGeneratorForEnergy(api, genLoc);
        PlacedMachine placed = SupremeMachineProduction.place(api, Machines.MOB_TECH_COLLECTOR_MACHINE, machineLoc);
        SupremeMachineProduction.energizeFromGenerator(api, genLoc, machineLoc, 40);
        SupremeMobTechCollectorLogic logic = (SupremeMobTechCollectorLogic) placed.logic().orElseThrow();
        BlockMenu menu = api.menus().create(machineLoc, Machines.MOB_TECH_COLLECTOR_MACHINE);
        for (int i = 0; i < 60; i++) {
            api.ticker().runTick();
            if (menuHas(menu, expectedMobTech)) {
                return true;
            }
        }
        return menuHas(menu, expectedMobTech);
    }

    private static boolean isTechMutationOutput(SlimefunItemId id, SlimefunApi api) {
        return findRecipe(api, Machines.TECH_MUTATION_TYPE, id).isPresent();
    }

    private static boolean isTechRoboticOutput(SlimefunItemId id, SlimefunApi api) {
        return findRecipe(api, Machines.TECH_ROBOTIC_PROCESS_TYPE, id).isPresent();
    }

    private static boolean isGearFabricatorOutput(SlimefunItemId id, SlimefunApi api) {
        return findRecipe(api, Machines.GEAR_FABRICATOR_TYPE, id).isPresent();
    }

    private static boolean techMutationProduces(SlimefunItemId outputId, SlimefunApi api) {
        Optional<SlimefunRecipe> recipe = findRecipe(api, Machines.TECH_MUTATION_TYPE, outputId);
        return recipe.isPresent() && runProcessorMachine(api, Machines.TECH_MUTATION_I, recipe.get(), outputId);
    }

    private static boolean techRoboticProduces(SlimefunItemId outputId, SlimefunApi api) {
        Optional<SlimefunRecipe> recipe = findRecipe(api, Machines.TECH_ROBOTIC_PROCESS_TYPE, outputId);
        return recipe.isPresent() && runProcessorMachine(api, Machines.TECH_ROBOTIC, recipe.get(), outputId);
    }

    private static boolean gearFabricatorProduces(SlimefunItemId outputId, SlimefunApi api) {
        Optional<SlimefunRecipe> recipe = findRecipe(api, Machines.GEAR_FABRICATOR_TYPE, outputId);
        if (recipe.isEmpty()) {
            return false;
        }
        MachineLocation machineLoc = SupremeMachineProduction.probeLocation(outputId);
        MachineLocation genLoc = SupremeMachineProduction.neighbor(machineLoc, -1, 0, 0);
        SupremeMachineProduction.placeSupremeGeneratorForEnergy(api, genLoc);
        PlacedMachine placed = SupremeMachineProduction.place(api, Machines.GEAR_FABRICATOR, machineLoc);
        SupremeMachineProduction.energizeFromGenerator(api, genLoc, machineLoc, 120);
        GearFabricatorLogic logic = (GearFabricatorLogic) placed.logic().orElseThrow();
        BlockMenu menu = api.menus().create(machineLoc, Machines.GEAR_FABRICATOR);
        fillShapedInputs(menu, recipe.get());
        for (int i = 0; i < 200; i++) {
            api.ticker().runTick();
            if (menuHas(menu, outputId)) {
                return gearOutputSatisfiesBar(outputId);
            }
        }
        return menuHas(menu, outputId) && gearOutputSatisfiesBar(outputId);
    }

    private static boolean gearOutputSatisfiesBar(SlimefunItemId outputId) {
        if (!SupremeGearEnchantApplicator.tierRequiresEnchant(outputId)) {
            return true;
        }
        return SupremeEnchantsAndEffects.fabricatorOutputHasEnchants(outputId);
    }

    private static Optional<SlimefunRecipe> findRecipe(SlimefunApi api, RecipeType type, SlimefunItemId result) {
        for (SlimefunRecipe recipe : api.recipes().recipes()) {
            if (type.equals(recipe.type()) && result.equals(recipe.result())) {
                return Optional.of(recipe);
            }
        }
        return Optional.empty();
    }

    private static boolean runProcessorMachine(
            SlimefunApi api, SlimefunItemId machine, SlimefunRecipe recipe, SlimefunItemId expected) {
        MachineLocation machineLoc = SupremeMachineProduction.probeLocation(expected);
        MachineLocation genLoc = SupremeMachineProduction.neighbor(machineLoc, -1, 0, 0);
        SupremeMachineProduction.placeSupremeGeneratorForEnergy(api, genLoc);
        PlacedMachine placed = SupremeMachineProduction.place(api, machine, machineLoc);
        if (!SupremeMachineProduction.energizeFromGenerator(api, genLoc, machineLoc, 120)) {
            return false;
        }
        SupremeMobTechMachineLogic logic = (SupremeMobTechMachineLogic) placed.logic().orElseThrow();
        BlockMenu menu = api.menus().create(machineLoc, machine);
        loadShapelessInputs(menu, recipe);
        for (int i = 0; i < 120; i++) {
            api.ticker().runTick();
            if (menuHas(menu, expected)) {
                return true;
            }
        }
        return menuHas(menu, expected);
    }

    private static void loadShapelessInputs(BlockMenu menu, SlimefunRecipe recipe) {
        int slot = 10;
        for (RecipeIngredient ing : recipe.ingredients()) {
            if (ing.isEmptySlot()) {
                continue;
            }
            LogicalItemStack stack = ing.required();
            menu.set(slot++, stack);
        }
    }

    private static void fillShapedInputs(BlockMenu menu, SlimefunRecipe recipe) {
        int[] slots = {0, 1, 2, 9, 10, 11, 18, 19, 20};
        var ingredients = recipe.ingredients();
        for (int i = 0; i < slots.length && i < ingredients.size(); i++) {
            RecipeIngredient ing = ingredients.get(i);
            if (ing.isEmptySlot()) {
                continue;
            }
            menu.set(slots[i], ing.required());
        }
    }

    private static boolean isResourceCore(SlimefunItemId id) {
        String path = id.path();
        return path.startsWith("core_") && !path.startsWith("core_of_");
    }

}