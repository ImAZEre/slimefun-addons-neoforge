package io.github.imazere.supreme.world;

import java.util.Optional;

import io.github.imazere.slimefun.api.world.FluidKind;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Non-{@link io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView} EVERY generator env
 * for parity when no {@link net.minecraft.world.level.Level} is attached (still not survival BE).
 */
public final class SupremeProbeWorldEnvironment implements WorldEnvironmentView {
    private final String dimension;

    public SupremeProbeWorldEnvironment(String dimension) {
        this.dimension = dimension;
    }

    public static SupremeProbeWorldEnvironment overworld() {
        return new SupremeProbeWorldEnvironment("minecraft:overworld");
    }

    @Override
    public String dimension() {
        return dimension;
    }

    @Override
    public boolean isWaterlogged(int x, int y, int z) {
        return false;
    }

    @Override
    public boolean hasFluid(int x, int y, int z, FluidKind kind) {
        return false;
    }

    @Override
    public int countAdjacentFluid(int x, int y, int z, FluidKind kind) {
        return 0;
    }

    @Override
    public Optional<Integer> height(int x, int z) {
        return Optional.of(64);
    }

    @Override
    public boolean isRaining() {
        return false;
    }

    @Override
    public boolean isThundering() {
        return false;
    }

    @Override
    public boolean canSeeSky(int x, int y, int z) {
        return true;
    }

    @Override
    public Optional<Integer> lightLevel(int x, int y, int z) {
        return Optional.of(15);
    }

    @Override
    public Optional<String> biomeId(int x, int y, int z) {
        return Optional.of("minecraft:plains");
    }

    @Override
    public Optional<Long> dayTime() {
        return Optional.of(6000L);
    }

    @Override
    public Optional<String> blockIdAt(int x, int y, int z) {
        return Optional.empty();
    }

    @Override
    public boolean setBlockIdAt(int x, int y, int z, String blockId) {
        return false;
    }

    @Override
    public boolean setWeather(boolean raining, boolean thundering) {
        return false;
    }
}