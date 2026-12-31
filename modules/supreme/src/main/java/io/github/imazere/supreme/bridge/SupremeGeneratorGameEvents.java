package io.github.imazere.supreme.bridge;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.machines.SupremeGenerationEnvironments;
import io.github.imazere.supreme.machines.SupremeGenerationType;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.bridge.machine.MachineBlock;
import java.util.Optional;

import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Elemental generator helpers. Survival placement uses {@link MachineBlock} and the block entity's
 * live world environment view; {@link #onBlockPlace} is the bus hook
 * analogue to DynaTech / Galactifun machine events. Parity probes use {@link SupremeMachineProduction}
 * ({@code worldMachines.place} + core energy regulator), not {@link #productionEnvironment}.
 */
@EventBusSubscriber(modid = Supreme.MOD_ID)
public final class SupremeGeneratorGameEvents {
    private SupremeGeneratorGameEvents() {}

    public static WorldEnvironmentView productionEnvironment(SupremeGenerationType type, MachineLocation location) {
        return SupremeGenerationEnvironments.playerBuiltAdjacency(
                SupremeGenerationEnvironments.blankOverworld(), type, location);
    }

    @SubscribeEvent
    public static void onBlockPlace(BlockEvent.EntityPlaceEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        BlockState state = event.getPlacedBlock();
        if (!(state.getBlock() instanceof MachineBlock machineBlock)) {
            return;
        }
        Optional<SupremeGenerationType> type = typeForSafe(machineBlock.slimefunId());
        if (type.isEmpty()) {
            return;
        }
        // MachineBlockEntity attaches with LevelWorldEnvironmentView; elemental checks use live adjacency.
    }

    /**
     * @deprecated parity uses default {@link SupremeMachineProduction#placeSupremeGeneratorForEnergy};
     *     do not use {@link SupremeGenerationEnvironments#playerBuiltAdjacency} as FULL evidence.
     */
    @Deprecated
    public static PlacedMachine placeGenerator(
            SlimefunApi api, SlimefunItemId generatorId, MachineLocation location, SupremeGenerationType type) {
        MachineDefinition definition =
                api.machineDefinitions().get(generatorId).orElseThrow();
        return api.worldMachines().place(definition, location);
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