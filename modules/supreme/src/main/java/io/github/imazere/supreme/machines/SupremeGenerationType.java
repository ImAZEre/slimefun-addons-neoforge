package io.github.imazere.supreme.machines;

import io.github.imazere.slimefun.api.world.FluidKind;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/** Upstream {@code GenerationType} coupling for elemental Supreme generators. */
public enum SupremeGenerationType {
    FIRE,
    WIND,
    WATER,
    SKY,
    DARK,
    EVERY;

    public boolean allowsGeneration(WorldEnvironmentView world, int x, int y, int z) {
        return switch (this) {
            case FIRE -> world.countAdjacentFluid(x, y, z, FluidKind.LAVA) > 0;
            case WIND -> world.height(x, z).orElse(y) <= y + 2;
            case WATER ->
                    world.countAdjacentFluid(x, y, z, FluidKind.WATER) > 0 || world.isWaterlogged(x, y, z);
            case SKY -> world.canSeeSky(x, y, z);
            case DARK -> world.lightLevel(x, y, z).orElse(15) <= 7;
            case EVERY -> true;
        };
    }
}