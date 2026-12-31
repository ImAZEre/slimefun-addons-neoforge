package io.github.imazere.supreme.gameplay;

import java.util.Optional;

import io.github.imazere.supreme.bridge.SupremeGeneratorGameEvents;
import io.github.imazere.supreme.bridge.SupremeMachineProduction;
import io.github.imazere.supreme.bridge.SupremeSurvivalPlacement;
import io.github.imazere.supreme.items.BasicTools;
import io.github.imazere.supreme.items.Cards;
import io.github.imazere.supreme.items.Materials;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.ResourceCores;
import io.github.imazere.supreme.items.SupremeMobTech;
import io.github.imazere.supreme.items.UpstreamSupremeFabricators;
import io.github.imazere.supreme.machines.CoreForgeLogic;
import io.github.imazere.supreme.machines.ElectricCoreFabricatorLogic;
import io.github.imazere.supreme.machines.GearFabricatorLogic;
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

/** Independent-bar production: survival placement, no ECT-only, no direct {@code collectFromKill}. */
public final class SupremeSurvivalProductionProbe {
    private SupremeSurvivalProductionProbe() {}

    public static boolean demonstrates(SlimefunItemId id, SlimefunApi api, MachineBehaviors behaviors) {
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
            return techGeneratorProduces(Cards.CARD_STONE, api);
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
        if (isTechRoboticOutput(id, api)) {
            return techRoboticProduces(id, api);
        }
        if (isGearFabricatorOutput(id, api)) {
            return gearFabricatorProduces(id, api);
        }
        if (Machines.MOB_TECH_COLLECTOR_MACHINE.equals(id)) {
            return mobTechCollectorMachineProduces(api);
        }
        return false;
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
        if (!placeEnergyGenerator(api, genLoc)) {
            return false;
        }
        PlacedMachine quarry = SupremeSurvivalPlacement.placeMachine(api, quarryId, quarryLoc);
        if (!acceptConsumer(quarryLoc, quarry, api)) {
            return false;
        }
        if (!SupremeMachineProduction.energizeFromGenerator(api, genLoc, quarryLoc, 60)) {
            return false;
        }
        SupremeQuarryLogic logic = (SupremeQuarryLogic) quarry.logic().orElseThrow();
        BlockMenu menu = SupremeSurvivalPlacement.menuAfterPlace(api, quarryLoc);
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
        PlacedMachine placed = SupremeSurvivalPlacement.placeMachine(api, id, location, true);
        if (SupremeIndependentProductionBar.rejectsStaticGeneratorEnvironment(placed)) {
            return false;
        }
        if (!SupremeIndependentProductionBar.hasLevelBackedEnvironment(placed)) {
            return false;
        }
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

    private static boolean placeEnergyGenerator(SlimefunApi api, MachineLocation genLoc) {
        PlacedMachine gen =
                SupremeSurvivalPlacement.placeMachine(api, Machines.SUPREME_GENERATOR, genLoc, true);
        return SupremeIndependentProductionBar.hasLevelBackedEnvironment(gen);
    }

    private static boolean techGeneratorProduces(SlimefunItemId card, SlimefunApi api) {
        MachineLocation machineLoc = SupremeMachineProduction.probeLocation(card);
        MachineLocation genLoc = SupremeMachineProduction.neighbor(machineLoc, -1, 0, 0);
        if (!placeEnergyGenerator(api, genLoc)) {
            return false;
        }
        PlacedMachine placed = SupremeSurvivalPlacement.placeMachine(api, Machines.TECH_GENERATOR, machineLoc);
        if (!acceptConsumer(machineLoc, placed, api)) {
            return false;
        }
        if (!SupremeMachineProduction.energizeFromGenerator(api, genLoc, machineLoc, 200)) {
            return false;
        }
        TechGeneratorLogic logic = (TechGeneratorLogic) placed.logic().orElseThrow();
        BlockMenu menu = SupremeSurvivalPlacement.menuAfterPlace(api, machineLoc);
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
        if (!placeEnergyGenerator(api, genLoc)) {
            return false;
        }
        PlacedMachine placed = SupremeSurvivalPlacement.placeMachine(api, fabricatorId, machineLoc);
        if (!acceptConsumer(machineLoc, placed, api)) {
            return false;
        }
        SupremeMachineProduction.energizeFromGenerator(api, genLoc, machineLoc, 120);
        ElectricCoreFabricatorLogic logic = (ElectricCoreFabricatorLogic) placed.logic().orElseThrow();
        BlockMenu menu = SupremeSurvivalPlacement.menuAfterPlace(api, machineLoc);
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
        if (!placeEnergyGenerator(api, genLoc)) {
            return false;
        }
        PlacedMachine placed = SupremeSurvivalPlacement.placeMachine(api, Machines.CORE_FORGE, machineLoc);
        if (!acceptConsumer(machineLoc, placed, api)) {
            return false;
        }
        SupremeMachineProduction.energizeFromGenerator(api, genLoc, machineLoc, 120);
        BlockMenu menu = SupremeSurvivalPlacement.menuAfterPlace(api, machineLoc);
        String block = ResourceCores.CORE_STONE.equals(coreId) ? "minecraft:cobblestone" : "minecraft:granite";
        for (int slot : new int[] {0, 1, 2, 9, 10, 11, 18, 19, 20}) {
            menu.set(slot, LogicalItemStack.ofVanilla(block, 64));
        }
        for (int i = 0; i < 400; i++) {
            api.ticker().runTick();
            if (SupremeIndependentProductionBar.menuHasSlimefun(menu, coreId)) {
                return true;
            }
        }
        return false;
    }

    private static boolean mobCollectorProduces(SlimefunItemId expectedMobTech, SlimefunApi api) {
        SupremeMobDeathSimulator simulator = SupremeSurvivalProbeSession.mobDeathSimulator().orElse(null);
        if (simulator == null) {
            return false;
        }
        String entityKind =
                SupremeMobTech.MT_SimpleBee0.equals(expectedMobTech)
                        ? "minecraft:bee"
                        : SupremeMobTech.MT_SimpleGolem0.equals(expectedMobTech)
                                ? "minecraft:iron_golem"
                                : "minecraft:zombie";
        SlimefunItemId tool = Materials.MOB_COLLECTOR_TOOL_I;
        SupremeMobCollectionRuntime.clearPendingMobTech();
        simulator.deliverKill(entityKind, tool);
        if (!SupremeSurvivalProbeSession.syntheticLivingDeathDelivered()
                || SupremeMobCollectionRuntime.peekPendingMobTech().isEmpty()) {
            return false;
        }
        MachineLocation machineLoc = SupremeMachineProduction.probeLocation(expectedMobTech);
        MachineLocation genLoc = SupremeMachineProduction.neighbor(machineLoc, -1, 0, 0);
        if (!placeEnergyGenerator(api, genLoc)) {
            return false;
        }
        PlacedMachine placed =
                SupremeSurvivalPlacement.placeMachine(api, Machines.MOB_TECH_COLLECTOR_MACHINE, machineLoc);
        if (!acceptConsumer(machineLoc, placed, api)) {
            return false;
        }
        SupremeMachineProduction.energizeFromGenerator(api, genLoc, machineLoc, 40);
        BlockMenu menu = SupremeSurvivalPlacement.menuAfterPlace(api, machineLoc);
        for (int i = 0; i < 60; i++) {
            api.ticker().runTick();
            if (SupremeIndependentProductionBar.menuHasSlimefun(menu, expectedMobTech)) {
                return true;
            }
        }
        return SupremeIndependentProductionBar.menuHasSlimefun(menu, expectedMobTech);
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
        if (!placeEnergyGenerator(api, genLoc)) {
            return false;
        }
        PlacedMachine placed = SupremeSurvivalPlacement.placeMachine(api, Machines.GEAR_FABRICATOR, machineLoc);
        if (!acceptConsumer(machineLoc, placed, api)) {
            return false;
        }
        SupremeMachineProduction.energizeFromGenerator(api, genLoc, machineLoc, 120);
        BlockMenu menu = SupremeSurvivalPlacement.menuAfterPlace(api, machineLoc);
        loadShapelessInputs(menu, recipe.get());
        for (int i = 0; i < 400; i++) {
            api.ticker().runTick();
            if (SupremeIndependentProductionBar.menuHasSlimefun(menu, outputId)) {
                return gearOutputSatisfiesBar(outputId);
            }
        }
        return SupremeIndependentProductionBar.menuHasSlimefun(menu, outputId)
                && gearOutputSatisfiesBar(outputId);
    }

    private static boolean gearOutputSatisfiesBar(SlimefunItemId outputId) {
        if (!io.github.imazere.supreme.bridge.SupremeGearEnchantApplicator.tierRequiresEnchant(outputId)) {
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
        if (!placeEnergyGenerator(api, genLoc)) {
            return false;
        }
        PlacedMachine placed = SupremeSurvivalPlacement.placeMachine(api, machine, machineLoc);
        if (!acceptConsumer(machineLoc, placed, api)) {
            return false;
        }
        if (!SupremeMachineProduction.energizeFromGenerator(api, genLoc, machineLoc, 120)) {
            return false;
        }
        BlockMenu menu = SupremeSurvivalPlacement.menuAfterPlace(api, machineLoc);
        loadShapelessInputs(menu, recipe);
        for (int i = 0; i < 120; i++) {
            api.ticker().runTick();
            if (SupremeIndependentProductionBar.menuHasSlimefun(menu, expected)) {
                return true;
            }
        }
        return SupremeIndependentProductionBar.menuHasSlimefun(menu, expected);
    }

    private static boolean acceptConsumer(
            MachineLocation location, PlacedMachine placed, SlimefunApi api) {
        return SupremeIndependentProductionBar.menuFromPlacementOnly(api, location, placed);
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
            menu.set(slots[i], ing.isEmptySlot() ? LogicalItemStack.EMPTY : ing.required());
        }
    }

    private static boolean isResourceCore(SlimefunItemId id) {
        String path = id.path();
        return path.startsWith("core_") && !path.startsWith("core_of_");
    }
}