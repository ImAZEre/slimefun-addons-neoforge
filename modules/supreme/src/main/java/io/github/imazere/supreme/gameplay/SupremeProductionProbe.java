package io.github.imazere.supreme.gameplay;

import java.util.Optional;

import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.ResourceCores;
import io.github.imazere.supreme.items.SupremeMobTech;
import io.github.imazere.supreme.items.UpstreamSupreme;
import io.github.imazere.supreme.items.UpstreamSupremeFabricators;
import io.github.imazere.supreme.machines.AquaGeneratorLogic;
import io.github.imazere.supreme.machines.CoreForgeLogic;
import io.github.imazere.supreme.machines.ElectricCoreFabricatorLogic;
import io.github.imazere.supreme.machines.ElementalGeneratorLogic;
import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.supreme.bridge.SupremeMobCollectionGameEvents;
import io.github.imazere.supreme.machines.SupremeGenerationEnvironments;
import io.github.imazere.supreme.machines.SupremeGenerationType;
import io.github.imazere.supreme.machines.SupremeMachineMenus;
import io.github.imazere.supreme.machines.SupremeMobTechCollectorLogic;
import io.github.imazere.supreme.machines.SupremeMobTechMachineLogic;
import io.github.imazere.supreme.machines.SupremeMobTechProgression;
import io.github.imazere.supreme.machines.SupremeQuarryLogic;
import io.github.imazere.supreme.machines.SupremeQuarryOutputs;
import io.github.imazere.supreme.machines.SupremePowerDefaults;
import io.github.imazere.supreme.world.SupremeSurvivalSources;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;

/** Runs short production ticks on the same runtime machine classes used in-game (no bulk demo hooks). */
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
        if (isElementalGenerator(id)) {
            return generatorProduces(id, api);
        }
        if (UpstreamSupremeFabricators.ELECTRIC_CORE_I.equals(id)
                || UpstreamSupremeFabricators.ELECTRIC_CORE_II.equals(id)
                || UpstreamSupremeFabricators.ELECTRIC_CORE_III.equals(id)) {
            return fabricatorProduces(api);
        }
        if (isResourceCore(id)) {
            return coreForgeProduces(id, api);
        }
        if (SupremeSurvivalSources.simpleMobTechFromCollection().contains(id)) {
            return mobCollectorProduces(id, api);
        }
        if (isMobTechMachineOutput(id)) {
            return mobTechMachineProduces(id, api);
        }
        return false;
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
        BlockMenu menu = SupremeMachineMenus.ephemeral(api.menus(), quarryId);
        EnergyNode energy = EnergyNode.create(EnergyNodeType.CONSUMER, SupremePowerDefaults.QUARRY_CAPACITY);
        SupremeQuarryLogic logic =
                new SupremeQuarryLogic(
                        quarryId,
                        energy,
                        SupremePowerDefaults.QUARRY_CONSUMPTION,
                        5,
                        () -> Optional.of(menu));
        energy.insert(SupremePowerDefaults.QUARRY_CAPACITY);
        for (int i = 0; i < 80; i++) {
            logic.tick();
            if (logic.produced() > 0) {
                return true;
            }
        }
        return false;
    }

    private static boolean generatorProduces(SlimefunItemId id, SlimefunApi api) {
        SupremeGenerationType type = generationTypeFor(id);
        int offset = Math.abs(id.path().hashCode() % 64);
        MachineLocation location = MachineLocation.of("minecraft:overworld", offset, 64, offset);
        StaticWorldEnvironmentView env =
                SupremeGenerationEnvironments.playerBuiltAdjacency(
                        SupremeGenerationEnvironments.blankOverworld(), type, location);
        MachineDefinition definition = api.machineDefinitions().get(id).orElseThrow();
        PlacedMachine placed = api.worldMachines().place(definition, location, null, 0L, env);
        TickingMachine logic = placed.logic().orElseThrow();
        EnergyNode generatorNode = placed.energy().orElseThrow();
        MachineDefinition capDef =
                api.machineDefinitions().get(Machines.AURUM_CAPACITOR).orElseThrow();
        MachineLocation capLoc = MachineLocation.of("minecraft:overworld", offset + 1, 64, offset);
        PlacedMachine capacitor = api.worldMachines().place(capDef, capLoc);
        EnergyNode capNode = capacitor.energy().orElseThrow();
        long capBefore = capNode.stored();
        for (int i = 0; i < 40; i++) {
            logic.tick();
            if (generatorNode.stored() <= 0) {
                continue;
            }
            api.energy().transfer(generatorNode.id(), capNode.id(), generatorNode.stored());
            if (capNode.stored() > capBefore) {
                return true;
            }
        }
        return capNode.stored() > capBefore;
    }

    private static long generatorStored(TickingMachine logic) {
        if (logic instanceof ElementalGeneratorLogic elemental) {
            return elemental.energy().stored();
        }
        if (logic instanceof AquaGeneratorLogic aqua) {
            return aqua.energy().stored();
        }
        return 0;
    }

    private static boolean fabricatorProduces(SlimefunApi api) {
        SlimefunItemId machine = UpstreamSupremeFabricators.ELECTRIC_CORE_I;
        BlockMenu menu = SupremeMachineMenus.ephemeral(api.menus(), machine);
        menu.insert(LogicalItemStack.ofVanilla("cobblestone", 64 * 9));
        EnergyNode energy = EnergyNode.create(EnergyNodeType.CONSUMER, SupremePowerDefaults.FABRICATOR_I_CAPACITY);
        ElectricCoreFabricatorLogic logic =
                new ElectricCoreFabricatorLogic(
                        energy,
                        SupremePowerDefaults.FABRICATOR_I_CONSUMPTION,
                        SupremePowerDefaults.FABRICATOR_I_SPEED,
                        api.recipes(),
                        () -> Optional.of(menu));
        energy.insert(SupremePowerDefaults.FABRICATOR_I_CAPACITY);
        for (int i = 0; i < 200; i++) {
            logic.tick();
            if (logic.produced() > 0) {
                return true;
            }
        }
        return false;
    }

    private static boolean coreForgeProduces(SlimefunItemId coreId, SlimefunApi api) {
        BlockMenu menu = SupremeMachineMenus.ephemeral(api.menus(), Machines.CORE_FORGE);
        String block = ResourceCores.CORE_STONE.equals(coreId) ? "minecraft:cobblestone" : "minecraft:granite";
        for (int slot : new int[] {0, 1, 2, 9, 10, 11, 18, 19, 20}) {
            menu.set(slot, LogicalItemStack.ofVanilla(block, 64));
        }
        EnergyNode energy = EnergyNode.create(EnergyNodeType.CONSUMER, MachineBehaviors.CORE_FORGE_CAPACITY);
        CoreForgeLogic logic = new CoreForgeLogic(energy, api.recipes(), () -> Optional.of(menu));
        energy.insert(MachineBehaviors.CORE_FORGE_CAPACITY);
        for (int i = 0; i < 200; i++) {
            logic.tick();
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
        MachineDefinition definition =
                api.machineDefinitions().get(Machines.MOB_TECH_COLLECTOR_MACHINE).orElseThrow();
        int offset = Math.abs(expectedMobTech.path().hashCode() % 64);
        MachineLocation location = MachineLocation.of("minecraft:overworld", 8 + offset, 64, 8 + offset);
        PlacedMachine placed = api.worldMachines().place(definition, location);
        SupremeMobTechCollectorLogic logic = (SupremeMobTechCollectorLogic) placed.logic().orElseThrow();
        placed.energy().ifPresent(node -> node.insert(5000));
        BlockMenu menu = api.menus().create(location, Machines.MOB_TECH_COLLECTOR_MACHINE);
        for (int i = 0; i < 30; i++) {
            logic.tick();
            if (menuHas(menu, expectedMobTech)) {
                return true;
            }
        }
        return menuHas(menu, expectedMobTech);
    }

    private static boolean isMobTechMachineOutput(SlimefunItemId id) {
        return previousTier(id, SupremeMobTechProgression::nextRoboticTier).isPresent()
                || previousTier(id, SupremeMobTechProgression::nextMutationTier).isPresent();
    }

    private static boolean mobTechMachineProduces(SlimefunItemId outputId, SlimefunApi api) {
        Optional<SlimefunItemId> roboticIn = previousTier(outputId, SupremeMobTechProgression::nextRoboticTier);
        if (roboticIn.isPresent()) {
            return runMobTechMachine(
                    api, Machines.TECH_ROBOTIC, roboticIn.get(), SupremeMobTechProgression::nextRoboticTier, outputId);
        }
        Optional<SlimefunItemId> mutationIn = previousTier(outputId, SupremeMobTechProgression::nextMutationTier);
        if (mutationIn.isPresent()) {
            return runMobTechMachine(
                    api,
                    Machines.TECH_MUTATION_I,
                    mutationIn.get(),
                    SupremeMobTechProgression::nextMutationTier,
                    outputId);
        }
        return false;
    }

    private static boolean runMobTechMachine(
            SlimefunApi api,
            SlimefunItemId machine,
            SlimefunItemId inputId,
            java.util.function.Function<SlimefunItemId, Optional<SlimefunItemId>> upgrade,
            SlimefunItemId expected) {
        BlockMenu menu = SupremeMachineMenus.ephemeral(api.menus(), machine);
        menu.insert(LogicalItemStack.ofSlimefun(inputId, 1));
        EnergyNode energy = EnergyNode.create(EnergyNodeType.CONSUMER, 12_000);
        SupremeMobTechMachineLogic logic =
                new SupremeMobTechMachineLogic(energy, 10, () -> Optional.of(menu), upgrade);
        energy.insert(12_000);
        for (int i = 0; i < 30; i++) {
            logic.tick();
            if (menuHas(menu, expected)) {
                return true;
            }
        }
        return false;
    }

    private static Optional<SlimefunItemId> previousTier(
            SlimefunItemId outputId,
            java.util.function.Function<SlimefunItemId, Optional<SlimefunItemId>> forward) {
        for (SlimefunItemId candidate : UpstreamSupreme.ALL) {
            if (forward.apply(candidate).filter(outputId::equals).isPresent()) {
                return Optional.of(candidate);
            }
        }
        return Optional.empty();
    }

    private static boolean isResourceCore(SlimefunItemId id) {
        String path = id.path();
        return path.startsWith("core_") && !path.startsWith("core_of_");
    }

    private static boolean isElementalGenerator(SlimefunItemId id) {
        return generationTypeFor(id) != null;
    }

    private static SupremeGenerationType generationTypeFor(SlimefunItemId id) {
        if (id.equals(Machines.BASIC_IGNIS_GENERATOR) || id.equals(Machines.IGNIS_GENERATOR)) {
            return SupremeGenerationType.FIRE;
        }
        if (id.equals(Machines.BASIC_VENTUS_GENERATOR) || id.equals(Machines.VENTUS_GENERATOR)) {
            return SupremeGenerationType.WIND;
        }
        if (id.equals(Machines.BASIC_AQUA_GENERATOR) || id.equals(Machines.AQUA_GENERATOR)) {
            return SupremeGenerationType.WATER;
        }
        if (id.equals(Machines.BASIC_LUX_GENERATOR) || id.equals(Machines.LUX_GENERATOR)) {
            return SupremeGenerationType.SKY;
        }
        if (id.equals(Machines.BASIC_LUMIUM_GENERATOR) || id.equals(Machines.LUMIUM_GENERATOR)) {
            return SupremeGenerationType.DARK;
        }
        if (id.equals(Machines.THORNIUM_GENERATOR) || id.equals(Machines.SUPREME_GENERATOR)) {
            return SupremeGenerationType.EVERY;
        }
        return null;
    }
}