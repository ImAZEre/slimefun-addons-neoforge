package io.github.imazere.supreme.machines;

import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;

/**
 * Player-built adjacency on a blank {@link StaticWorldEnvironmentView} (not type-keyed idealized
 * presets). Used for survival-shaped generator placement and parity probes.
 */
public final class SupremeGenerationEnvironments {
    private SupremeGenerationEnvironments() {}

    /** Empty overworld view; callers set adjacency at the placed machine coordinates. */
    public static StaticWorldEnvironmentView blankOverworld() {
        return new StaticWorldEnvironmentView("minecraft:overworld");
    }

    public static StaticWorldEnvironmentView playerBuiltAdjacency(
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
            case DARK -> env.setCell(x, y, z, StaticWorldEnvironmentView.Cell.EMPTY.withLight(0));
            case EVERY -> env;
        };
    }
}