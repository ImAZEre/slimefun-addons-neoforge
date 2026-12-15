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
        StaticWorldEnvironmentView env = SupremeGenerationEnvironments.forType(type);
        int offset = Math.abs(id.path().hashCode() % 64);
        MachineLocation location = MachineLocation.of("minecraft:overworld", offset, 64, offset);
        env = envAtMachine(env, type, location);
        MachineDefinition definition = api.machineDefinitions().get(id).orElseThrow();
        PlacedMachine placed = api.worldMachines().place(definition, location, null, 0L, env);
        TickingMachine logic = placed.logic().orElseThrow();
        long before = generatorStored(logic);
        for (int i = 0; i < 20; i++) {
            logic.tick();
            if (generatorStored(logic) > before) {
                return true;
            }
        }
        return false;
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

    private static StaticWorldEnvironmentView envAtMachine(
            StaticWorldEnvironmentView env, SupremeGenerationType type, MachineLocation location) {
        int x = location.x().orElse(0);
        int y = location.y().orElse(64);
        int z = location.z().orElse(0);
        return switch (type) {
            case FIRE -> env.setCell(x + 1, y, z, StaticWorldEnvironmentView.Cell.lava());
            case WATER -> env.setCell(x, y, z + 1, StaticWorldEnvironmentView.Cell.water());
            case WIND -> env.setHeight(x, z, 120);
            case SKY ->
                    env.setCell(
                            x,
                            y + 36,
                            z,
                            StaticWorldEnvironmentView.Cell.EMPTY.withSeeSky(true).withLight(15));
            case DARK ->
                    env.setCell(x, y, z, StaticWorldEnvironmentView.Cell.EMPTY.withLight(0));
            case EVERY -> env;
        };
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
        SupremeMobKillMapping.mobTechForKill(entityKind, io.github.imazere.supreme.items.Materials.MOB_COLLECTOR_TOOL_I)
                .ifPresent(SupremeMobCollectionRuntime::enqueueMobSample);
        MachineDefinition definition =
                api.machineDefinitions().get(Machines.MOB_TECH_COLLECTOR_MACHINE).orElseThrow();
        MachineLocation location = MachineLocation.of("minecraft:overworld", 4, 64, 4);
        PlacedMachine placed = api.worldMachines().place(definition, location);
        SupremeMobTechCollectorLogic logic = (SupremeMobTechCollectorLogic) placed.logic().orElseThrow();
        placed.energy().ifPresent(node -> node.insert(5000));
        for (int i = 0; i < 30; i++) {
            logic.tick();
            if (logic.produced() > 0) {
                return true;
            }
        }
        return false;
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