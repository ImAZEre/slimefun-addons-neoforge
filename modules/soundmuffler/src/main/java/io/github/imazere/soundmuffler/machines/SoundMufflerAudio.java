package io.github.imazere.soundmuffler.machines;

import java.util.Objects;
import java.util.Optional;

import io.github.imazere.soundmuffler.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;

/**
 * Production sound-muffling path (Bukkit ProtocolLib listener analog). Used by NeoForge game events
 * and parity unit tests.
 */
public final class SoundMufflerAudio {
    public record SoundAt(String dimension, int x, int y, int z) {}

    /** Empty = pass through unchanged; {@code CANCELLED} = mute; otherwise scaled volume 0..1. */
    public record MuffleEffect(Optional<Float> volumeMultiplier, boolean cancelled) {
        public static final MuffleEffect PASS = new MuffleEffect(Optional.empty(), false);
        public static final MuffleEffect CANCELLED = new MuffleEffect(Optional.empty(), true);

        public static MuffleEffect scale(float multiplier) {
            return new MuffleEffect(Optional.of(multiplier), false);
        }
    }

    private SoundMufflerAudio() {}

    public static MuffleEffect resolve(SlimefunApi api, SoundAt at, float ignoredOriginalVolume) {
        Objects.requireNonNull(api, "api");
        Objects.requireNonNull(at, "at");
        return findController(api, at).map(SoundMufflerAudio::effectFor).orElse(MuffleEffect.PASS);
    }

    public static Optional<SoundMufflerLogic> findController(SlimefunApi api, SoundAt at) {
        SoundMufflerLogic bestActive = null;
        int bestActiveDistance = Integer.MAX_VALUE;
        SoundMufflerLogic fallbackInactive = null;
        int fallbackInactiveDistance = Integer.MAX_VALUE;

        for (PlacedMachine placed : api.worldMachines().all()) {
            if (!Machines.SOUND_MUFFLER.equals(placed.itemId())) {
                continue;
            }
            if (!(placed.logic().orElse(null) instanceof SoundMufflerLogic logic)) {
                continue;
            }
            MachineLocation loc = placed.location();
            if (at.dimension != null && loc.dimension().isPresent() && !loc.dimension().get().equals(at.dimension)) {
                continue;
            }
            int mx = loc.x().orElseThrow();
            int my = loc.y().orElseThrow();
            int mz = loc.z().orElseThrow();
            if (!withinDistance(at.x, at.y, at.z, mx, my, mz, SoundMufflerLogic.DISTANCE)) {
                continue;
            }
            int distance = chebyshevDistance(at.x, at.y, at.z, mx, my, mz);
            if (logic.isMufflingActive()) {
                if (distance < bestActiveDistance) {
                    bestActiveDistance = distance;
                    bestActive = logic;
                }
            } else if (distance < fallbackInactiveDistance) {
                fallbackInactiveDistance = distance;
                fallbackInactive = logic;
            }
        }
        if (bestActive != null) {
            return Optional.of(bestActive);
        }
        return Optional.ofNullable(fallbackInactive);
    }

    static boolean withinDistance(int sx, int sy, int sz, int mx, int my, int mz, int distance) {
        return sx >= mx - distance
                && sx < mx + distance
                && sy >= my - distance
                && sy < my + distance
                && sz >= mz - distance
                && sz < mz + distance;
    }

    static int chebyshevDistance(int sx, int sy, int sz, int mx, int my, int mz) {
        int dx = Math.abs(sx - mx);
        int dy = Math.abs(sy - my);
        int dz = Math.abs(sz - mz);
        return Math.max(dx, Math.max(dy, dz));
    }

    private static MuffleEffect effectFor(SoundMufflerLogic logic) {
        if (!logic.isMufflingActive()) {
            return MuffleEffect.PASS;
        }
        int storedVolume = logic.volume();
        if (storedVolume == 0) {
            return MuffleEffect.CANCELLED;
        }
        return MuffleEffect.scale(storedVolume / 100.0f);
    }
}