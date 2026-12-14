package io.github.imazere.fnamplifications.machines;

import java.util.Objects;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/** FN solar / PowerX generators with upstream day/night production. */
public final class FnDayNightGeneratorLogic implements TickingMachine {
    private final String name;
    private final EnergyNode energy;
    private final WorldEnvironmentView world;
    private final int x;
    private final int y;
    private final int z;
    private final FnUpstreamGeneratorRates.Profile profile;

    public FnDayNightGeneratorLogic(
            String name,
            EnergyNode energy,
            WorldEnvironmentView world,
            int x,
            int y,
            int z,
            FnUpstreamGeneratorRates.Profile profile) {
        this.name = Objects.requireNonNull(name, "name");
        this.energy = Objects.requireNonNull(energy, "energy");
        this.world = Objects.requireNonNull(world, "world");
        this.x = x;
        this.y = y;
        this.z = z;
        this.profile = Objects.requireNonNull(profile, "profile");
    }

    public String name() {
        return name;
    }

    public EnergyNode energy() {
        return energy;
    }

    public FnUpstreamGeneratorRates.Profile profile() {
        return profile;
    }

    @Override
    public int tick() {
        if (profile.solar() && !isOverworld(world.dimension())) {
            return 0;
        }
        if (profile.solar() && !world.canSeeSky(x, y, z)) {
            return 0;
        }
        long rate = isDaytime() ? profile.dayRate() : profile.nightRate();
        if (rate <= 0) {
            return 0;
        }
        return energy.insert(rate) > 0 ? 1 : 0;
    }

    private boolean isDaytime() {
        if (world.isRaining() || world.isThundering()) {
            return false;
        }
        return world.dayTime().map(t -> t < 12_000L).orElse(true);
    }

    static boolean isOverworld(String dimension) {
        if (dimension == null || dimension.isBlank()) {
            return false;
        }
        String id = dimension.toLowerCase();
        return id.equals("overworld") || id.equals("minecraft:overworld") || id.endsWith(":overworld");
    }
}