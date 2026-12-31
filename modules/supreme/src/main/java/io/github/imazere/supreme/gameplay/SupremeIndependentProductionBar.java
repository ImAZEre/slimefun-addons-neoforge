package io.github.imazere.supreme.gameplay;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;
import io.github.imazere.supreme.machines.SupremeQuarryOutputs;
import io.github.imazere.supreme.world.SupremeProbeWorldEnvironment;
import io.github.imazere.supreme.world.SupremeSurvivalSources;
import io.github.imazere.slimefun.bridge.world.LevelWorldEnvironmentView;

/** Frozen independent confirm gates — probe FULL must not use harness shortcuts. */
public final class SupremeIndependentProductionBar {
    private SupremeIndependentProductionBar() {}

    public static boolean rejectsStaticGeneratorEnvironment(PlacedMachine placed) {
        return placed.environment()
                .filter(env -> env instanceof StaticWorldEnvironmentView)
                .isPresent();
    }

    /** Only a live {@link LevelWorldEnvironmentView} counts — not {@link SupremeProbeWorldEnvironment}. */
    public static boolean hasStrictLevelWorldEnvironment(PlacedMachine placed) {
        return placed.environment().filter(env -> env instanceof LevelWorldEnvironmentView).isPresent();
    }

    public static boolean rejectsProbeWorldEnvironment(PlacedMachine placed) {
        return placed.environment().filter(env -> env instanceof SupremeProbeWorldEnvironment).isPresent();
    }

    public static boolean requiresLivingDeathEvidence(SlimefunItemId id) {
        return SupremeSurvivalSources.simpleMobTechFromCollection().contains(id);
    }

    public static boolean requiresQuarryMultiblockEvidence(SlimefunItemId id) {
        return SupremeQuarryOutputs.dropProductRequiresQuarryMultiblock(id);
    }

    /** Harness {@code worldMachines().place} and session flags are never FULL menu evidence. */
    public static boolean menuFromPlacementOnly(
            SlimefunApi api, MachineLocation location, PlacedMachine placed) {
        return false;
    }

    public static boolean acceptableMachineEnvironment(PlacedMachine placed, boolean needsWorldEnv) {
        if (rejectsStaticGeneratorEnvironment(placed)) {
            return false;
        }
        if (!needsWorldEnv) {
            return true;
        }
        return hasStrictLevelWorldEnvironment(placed);
    }

    public static boolean menuHasSlimefun(BlockMenu menu, io.github.imazere.slimefun.api.item.SlimefunItemId id) {
        for (int slot = 0; slot < menu.size(); slot++) {
            if (menu.get(slot).slimefunId().filter(id::equals).isPresent()) {
                return true;
            }
        }
        return false;
    }

    public static WorldEnvironmentView rejectStaticForSurvival(WorldEnvironmentView env) {
        if (env instanceof StaticWorldEnvironmentView) {
            throw new IllegalArgumentException("StaticWorldEnvironmentView is not survival-shaped production evidence");
        }
        return env;
    }
}