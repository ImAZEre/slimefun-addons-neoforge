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
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Placed-machine production entry points shared by GameEvents bridges and parity probes. */
public final class SupremeMachineProduction {
    private static int probeSequence;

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

    public static boolean energizeFromGenerator(
            SlimefunApi api, MachineLocation generatorLoc, MachineLocation consumerLoc, int ticks) {
        PlacedMachine generator = api.worldMachines().get(generatorLoc).orElseThrow();
        PlacedMachine consumer = api.worldMachines().get(consumerLoc).orElseThrow();
        var genNode = generator.energy().orElseThrow();
        var sink = consumer.energy().orElseThrow();
        TickingMachine logic = generator.logic().orElseThrow();
        long sinkBefore = sink.stored();
        for (int i = 0; i < ticks; i++) {
            logic.tick();
            if (genNode.stored() > 0) {
                api.energy().transfer(genNode.id(), sink.id(), genNode.stored());
            }
            if (sink.stored() > sinkBefore) {
                return true;
            }
        }
        return sink.stored() > sinkBefore;
    }

    public static PlacedMachine placeSupremeGeneratorForEnergy(
            SlimefunApi api, MachineLocation generatorLocation) {
        return SupremeGeneratorGameEvents.placeGenerator(
                api, Machines.SUPREME_GENERATOR, generatorLocation, SupremeGeneratorGameEvents.typeFor(Machines.SUPREME_GENERATOR));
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