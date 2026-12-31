package io.github.imazere.supreme.bridge;

import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.UpstreamSupremeFabricators;
import io.github.imazere.supreme.machines.CoreForgeLogic;
import io.github.imazere.supreme.machines.ElectricCoreFabricatorLogic;
import io.github.imazere.supreme.machines.SupremeMobTechMachineLogic;
import io.github.imazere.supreme.machines.SupremePowerDefaults;
import io.github.imazere.supreme.machines.SupremeQuarryLogic;
import io.github.imazere.supreme.machines.TechGeneratorLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

import io.github.imazere.supreme.machines.SupremeGenerationEnvironments;

/** Placed-machine production entry points shared by GameEvents bridges and parity probes. */
public final class SupremeMachineProduction {
    private static int probeSequence;

    public static final SlimefunItemId ENERGY_REGULATOR = SlimefunItemId.parse("slimefun:energy_regulator");

    private SupremeMachineProduction() {}

    /** Distinct coordinates for parity probes (avoids {@code WorldMachineTracker} place collisions). */
    public static MachineLocation probeLocation(SlimefunItemId id) {
        int seq = ++probeSequence;
        int h = Math.abs(id.path().hashCode());
        return MachineLocation.of("minecraft:overworld", 32 + seq * 11 + (h % 3), 64, 32 + seq * 13 + (h % 5));
    }

    public static void resetProbeLocations() {
        probeSequence = 0;
    }

    public static MachineLocation neighbor(MachineLocation anchor, int dx, int dy, int dz) {
        return anchor.offset(dx, dy, dz).orElseThrow(() -> new IllegalStateException("bad probe location: " + anchor));
    }

    public static PlacedMachine place(SlimefunApi api, SlimefunItemId machineId, MachineLocation location) {
        MachineDefinition definition =
                api.machineDefinitions().get(machineId).orElseThrow();
        return api.worldMachines().place(definition, location);
    }

    /** Blank overworld env for {@code EVERY} generators (no {@code playerBuiltAdjacency} cells). */
    public static PlacedMachine placeElementalGenerator(
            SlimefunApi api, SlimefunItemId generatorId, MachineLocation location) {
        MachineDefinition definition =
                api.machineDefinitions().get(generatorId).orElseThrow();
        WorldEnvironmentView env = SupremeGenerationEnvironments.blankOverworld();
        return api.worldMachines().place(definition, location, null, 0L, env);
    }

    /** Places a core energy regulator on the consumer network (survival-shaped distribute path). */
    public static PlacedMachine placeEnergyRegulatorAdjacent(SlimefunApi api, MachineLocation consumerLoc) {
        MachineLocation regLoc = neighbor(consumerLoc, 0, 0, 1);
        if (api.worldMachines().get(regLoc).isPresent()) {
            return api.worldMachines().get(regLoc).orElseThrow();
        }
        return place(api, ENERGY_REGULATOR, regLoc);
    }

    /**
     * Fills the consumer via {@link io.github.imazere.slimefun.api.tick.MachineTickScheduler#runTick()}
     * and a placed {@link #ENERGY_REGULATOR}. No {@code api.energy().transfer} or sink {@code insert}.
     */
    public static boolean energizeFromGenerator(
            SlimefunApi api, MachineLocation generatorLoc, MachineLocation consumerLoc, int ticks) {
        api.worldMachines().get(generatorLoc).orElseThrow();
        PlacedMachine consumer = api.worldMachines().get(consumerLoc).orElseThrow();
        var sink = consumer.energy().orElseThrow();
        placeEnergyRegulatorAdjacent(api, consumerLoc);
        long sinkBefore = sink.stored();
        for (int i = 0; i < ticks; i++) {
            api.ticker().runTick();
            if (sink.stored() > sinkBefore) {
                return true;
            }
        }
        return sink.stored() > sinkBefore;
    }

    public static void runScheduledTicks(SlimefunApi api, int ticks) {
        for (int i = 0; i < ticks; i++) {
            api.ticker().runTick();
        }
    }

    public static void resetProbeWorld(SlimefunApi api) {
        resetProbeLocations();
        api.worldMachines().clear();
        api.menus().clearLiveMenus();
        io.github.imazere.supreme.gameplay.SupremeEnchantsAndEffects.clearFabricatorOutputs();
        io.github.imazere.supreme.gameplay.SupremeSurvivalProbeSession.resetPerItem();
    }

    public static PlacedMachine placeSupremeGeneratorForEnergy(
            SlimefunApi api, MachineLocation generatorLocation) {
        return placeElementalGenerator(api, Machines.SUPREME_GENERATOR, generatorLocation);
    }

    public static TechGeneratorLogic placedTechGenerator(SlimefunApi api, MachineLocation location) {
        return (TechGeneratorLogic) place(api, Machines.TECH_GENERATOR, location).logic().orElseThrow();
    }

    public static SupremeQuarryLogic placedQuarry(SlimefunApi api, SlimefunItemId quarryId, MachineLocation location) {
        return (SupremeQuarryLogic) place(api, quarryId, location).logic().orElseThrow();
    }

    public static CoreForgeLogic placedCoreForge(SlimefunApi api, MachineLocation location) {
        return (CoreForgeLogic) place(api, Machines.CORE_FORGE, location).logic().orElseThrow();
    }

    public static ElectricCoreFabricatorLogic placedFabricator(
            SlimefunApi api, SlimefunItemId fabricatorId, MachineLocation location) {
        return (ElectricCoreFabricatorLogic) place(api, fabricatorId, location).logic().orElseThrow();
    }

    public static SupremeMobTechMachineLogic placedMobTechProcessor(
            SlimefunApi api, SlimefunItemId machine, MachineLocation location) {
        return (SupremeMobTechMachineLogic) place(api, machine, location).logic().orElseThrow();
    }

    public static long quarryEnergyNeeded() {
        return SupremePowerDefaults.QUARRY_CAPACITY;
    }

    public static SlimefunItemId defaultFabricator() {
        return UpstreamSupremeFabricators.ELECTRIC_CORE_I;
    }
}