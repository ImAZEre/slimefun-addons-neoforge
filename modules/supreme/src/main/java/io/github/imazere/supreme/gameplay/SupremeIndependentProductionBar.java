package io.github.imazere.supreme.gameplay;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;
import io.github.imazere.supreme.world.SupremeProbeWorldEnvironment;
import io.github.imazere.slimefun.bridge.world.LevelWorldEnvironmentView;

/** Frozen independent confirm gates — probe FULL must not use harness shortcuts. */
public final class SupremeIndependentProductionBar {
    private SupremeIndependentProductionBar() {}

    public static boolean rejectsStaticGeneratorEnvironment(PlacedMachine placed) {
        return placed.environment()
                .filter(env -> env instanceof StaticWorldEnvironmentView)
                .isPresent();
    }

    public static boolean hasLevelBackedEnvironment(PlacedMachine placed) {
        return placed.environment()
                .filter(
                        env ->
                                env instanceof LevelWorldEnvironmentView
                                        || env instanceof SupremeProbeWorldEnvironment)
                .isPresent();
    }

    /** Menu must be location-keyed from placement, not an extra probe {@code menus().create}. */
    public static boolean menuFromPlacementOnly(
            SlimefunApi api, MachineLocation location, PlacedMachine placed) {
        if (!SupremeSurvivalProbeSession.isSurvivalPlacement(location)) {
            return false;
        }
        return api.menus().get(location).isPresent()
                && SupremeSurvivalProbeSession.probeDidNotOpenMenu(location);
    }

    public static boolean acceptableMachineEnvironment(PlacedMachine placed, boolean needsWorldEnv) {
        if (rejectsStaticGeneratorEnvironment(placed)) {
            return false;
        }
        if (!needsWorldEnv) {
            return true;
        }
        return hasLevelBackedEnvironment(placed)
                || placed.environment().isEmpty(); // consumer with default place env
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