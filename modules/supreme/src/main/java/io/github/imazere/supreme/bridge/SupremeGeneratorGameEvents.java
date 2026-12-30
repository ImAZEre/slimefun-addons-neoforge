package io.github.imazere.supreme.bridge;

import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.machines.SupremeGenerationEnvironments;
import io.github.imazere.supreme.machines.SupremeGenerationType;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import java.util.Optional;

import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Production placement for elemental generators (same environment shaping as survival block
 * placement). Probes must call these entry points instead of building {@link StaticWorldEnvironmentView}
 * directly.
 */
public final class SupremeGeneratorGameEvents {
    private SupremeGeneratorGameEvents() {}

    public static WorldEnvironmentView productionEnvironment(SupremeGenerationType type, MachineLocation location) {
        return SupremeGenerationEnvironments.playerBuiltAdjacency(
                SupremeGenerationEnvironments.blankOverworld(), type, location);
    }

    public static PlacedMachine placeGenerator(
            SlimefunApi api, SlimefunItemId generatorId, MachineLocation location, SupremeGenerationType type) {
        MachineDefinition definition =
                api.machineDefinitions().get(generatorId).orElseThrow();
        WorldEnvironmentView env = productionEnvironment(type, location);
        return api.worldMachines().place(definition, location, null, 0L, env);
    }

    public static Optional<SupremeGenerationType> typeForSafe(SlimefunItemId id) {
        try {
            return Optional.of(typeFor(id));
        } catch (IllegalArgumentException ignored) {
            return Optional.empty();
        }
    }

    public static SupremeGenerationType typeFor(SlimefunItemId id) {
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
        throw new IllegalArgumentException("Not a Supreme elemental generator: " + id);
    }
}