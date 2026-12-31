package io.github.imazere.supreme.bridge;

import java.util.Objects;
import java.util.Optional;

import net.minecraft.world.level.Level;

import io.github.imazere.supreme.gameplay.SupremeSurvivalProbeSession;
import io.github.imazere.supreme.world.SupremeProbeWorldEnvironment;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;
import io.github.imazere.slimefun.bridge.world.LevelWorldEnvironmentView;

/** Survival-shaped {@link PlacedMachine} placement for parity (no probe menu opens, no static generator env). */
public final class SupremeSurvivalPlacement {
    private static volatile Optional<Level> probeLevel = Optional.empty();

    private SupremeSurvivalPlacement() {}

    /** Test harness: supply a live {@link Level} so generator env is {@link LevelWorldEnvironmentView}. */
    public static void bindProbeLevel(Level level) {
        probeLevel = Optional.of(Objects.requireNonNull(level, "level"));
    }

    public static void clearProbeLevel() {
        probeLevel = Optional.empty();
    }

    public static PlacedMachine placeMachine(SlimefunApi api, SlimefunItemId machineId, MachineLocation location) {
        return placeMachine(api, machineId, location, false);
    }

    public static PlacedMachine placeMachine(
            SlimefunApi api, SlimefunItemId machineId, MachineLocation location, boolean needsLevelBackedEnv) {
        MachineDefinition definition =
                api.machineDefinitions().get(machineId).orElseThrow();
        WorldEnvironmentView env = null;
        if (needsLevelBackedEnv) {
            env =
                    probeLevel
                            .<WorldEnvironmentView>map(LevelWorldEnvironmentView::new)
                            .orElseGet(SupremeProbeWorldEnvironment::overworld);
        }
        PlacedMachine placed;
        if (env != null) {
            placed = api.worldMachines().place(definition, location, null, 0L, env);
        } else {
            placed = api.worldMachines().place(definition, location);
        }
        SupremeSurvivalProbeSession.markSurvivalPlacement(location);
        return placed;
    }

    public static BlockMenu menuAfterPlace(SlimefunApi api, MachineLocation location) {
        return api.menus().get(location).orElseThrow(() -> new IllegalStateException("No menu at " + location));
    }
}