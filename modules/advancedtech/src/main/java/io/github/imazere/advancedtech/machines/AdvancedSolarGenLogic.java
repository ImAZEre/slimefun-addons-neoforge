package io.github.imazere.advancedtech.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.function.Supplier;

import io.github.imazere.advancedtech.items.UpstreamBaseItems;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.machine.WorldMachineTracker;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Advanced Solar Generator: day/night rates only while a Command Hub is horizontally adjacent.
 *
 * <p>Upstream day=2056, night=1080, capacity 0 buffer (generation only when hub-linked). Non-overworld
 * dimensions produce 0 unless the view id contains {@code overworld} (upstream NORMAL-only default).
 *
 * <p>Day/night uses the NeoForge core solar light proxy ({@code light >= 12}) plus weather → night,
 * uses {@link WorldEnvironmentView#dayTime()} when present; weather proxy as fallback.
 */
public final class AdvancedSolarGenLogic implements TickingMachine {
    public static final long DAY_ENERGY = 2056L;
    public static final long NIGHT_ENERGY = 1080L;

    private final EnergyNode energy;
    private final WorldEnvironmentView world;
    private final WorldMachineTracker tracker;
    private final Supplier<MachineLocation> location;
    private final int x;
    private final int y;
    private final int z;
    private boolean hubConnected;
    private long generated;
    private int ticks;

    public AdvancedSolarGenLogic(
            EnergyNode energy,
            WorldEnvironmentView world,
            WorldMachineTracker tracker,
            Supplier<MachineLocation> location,
            int x,
            int y,
            int z) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.world = Objects.requireNonNull(world, "world");
        this.tracker = Objects.requireNonNull(tracker, "tracker");
        this.location = Objects.requireNonNull(location, "location");
        this.x = x;
        this.y = y;
        this.z = z;
        refreshHub();
    }

    public EnergyNode energy() {
        return energy;
    }

    public boolean hubConnected() {
        return hubConnected;
    }

    public long generated() {
        return generated;
    }

    public int ticks() {
        return ticks;
    }

    @Override
    public int tick() {
        ticks++;
        refreshHub();
        if (!hubConnected) {
            return 0;
        }
        if (!isOverworld(world.dimension())) {
            return 0;
        }
        if (!world.canSeeSky(x, y, z)) {
            return 0;
        }
        int light = world.lightLevel(x, y, z).orElse(15);
        // Upstream requires sky light 15; NeoForge light proxy also uses a brightness floor for day.
        if (light < 15) {
            return 0;
        }
        long rate = isDaytime() ? DAY_ENERGY : NIGHT_ENERGY;
        if (rate <= 0) {
            return 0;
        }
        long inserted = energy.insert(rate);
        if (inserted <= 0) {
            return 0;
        }
        generated += inserted;
        return 1;
    }

    /** Upstream {@code AdvancedSolarGenLib#isDaytime}: dusk band 12300–23850 is night. */
    private boolean isDaytime() {
        if (world.isRaining() || world.isThundering()) {
            return false;
        }
        return world.dayTime().map(AdvancedSolarGenLogic::isDaytimeTick).orElse(true);
    }

    public static boolean isDaytimeTick(long time) {
        long ticks = Math.floorMod(time, 24_000L);
        return ticks < 12_300L || ticks > 23_850L;
    }

    static boolean isOverworld(String dimension) {
        if (dimension == null || dimension.isBlank()) {
            return false;
        }
        String id = dimension.toLowerCase();
        return id.equals("overworld")
                || id.equals("minecraft:overworld")
                || id.endsWith(":overworld");
    }

    private void refreshHub() {
        MachineLocation loc = location.get();
        hubConnected = false;
        for (MachineLocation neighbor : loc.cardinalNeighbors()) {
            OptionalInt ny = neighbor.y();
            if (ny.isPresent() && ny.getAsInt() != y) {
                continue;
            }
            Optional<PlacedMachine> placed = tracker.get(neighbor);
            if (placed.isPresent() && UpstreamBaseItems.COMMAND_HUB.equals(placed.get().itemId())) {
                hubConnected = true;
                return;
            }
        }
    }
}
