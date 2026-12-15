package io.github.imazere.supreme.machines;

import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;

/** Test and placement environments that satisfy {@link SupremeGenerationType} world checks. */
public final class SupremeGenerationEnvironments {
    private SupremeGenerationEnvironments() {}

    public static StaticWorldEnvironmentView forType(SupremeGenerationType type) {
        StaticWorldEnvironmentView env = new StaticWorldEnvironmentView("minecraft:overworld");
        return switch (type) {
            case FIRE -> env.setCell(1, 64, 0, StaticWorldEnvironmentView.Cell.lava());
            case WATER -> env.setCell(0, 64, 1, StaticWorldEnvironmentView.Cell.water());
            case WIND -> env.setHeight(0, 0, 120);
            case SKY ->
                    env.setCell(
                            0,
                            100,
                            0,
                            StaticWorldEnvironmentView.Cell.EMPTY.withSeeSky(true).withLight(15));
            case DARK -> env.setCell(0, 64, 0, StaticWorldEnvironmentView.Cell.EMPTY.withLight(0));
            case EVERY -> env;
        };
    }
}