package io.github.imazere.gastronomicon.crops;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;

/**
 * Planted crop maturity. Unknown positions are immature (closes place-and-harvest dupe).
 * Ages only when sky/block light is above 7, matching upstream SimpleSeed.
 */
public final class CropGrowthTracker {
    public static final int MATURE = 100;
    public static final int GROWTH_PER_TICK = 5;
    public static final int MIN_LIGHT = 8;

    public record Plant(SlimefunItemId seed, int age) {}

    private static final Map<MachineLocation, Plant> PLANTS = new ConcurrentHashMap<>();
    private static Runnable persistHook = () -> {};

    private CropGrowthTracker() {}

    public static void setPersistHook(Runnable hook) {
        persistHook = hook == null ? () -> {} : hook;
    }

    public static void registerPlanted(MachineLocation location, SlimefunItemId seed) {
        PLANTS.put(location, new Plant(seed, 0));
        persistHook.run();
    }

    public static void clear(MachineLocation location) {
        PLANTS.remove(location);
        persistHook.run();
    }

    public static boolean isMature(MachineLocation location) {
        Plant plant = PLANTS.get(location);
        return plant != null && plant.age() >= MATURE;
    }

    public static Optional<SlimefunItemId> seedAt(MachineLocation location) {
        Plant plant = PLANTS.get(location);
        return plant == null ? Optional.empty() : Optional.of(plant.seed());
    }

    /** Test helper: age every plant without a world/light check. */
    public static void tickGrowth() {
        PLANTS.replaceAll((loc, plant) -> new Plant(plant.seed(), Math.min(MATURE, plant.age() + GROWTH_PER_TICK)));
        persistHook.run();
    }

    public static void tickGrowth(MinecraftServer server) {
        boolean changed = false;
        for (Map.Entry<MachineLocation, Plant> entry : List.copyOf(PLANTS.entrySet())) {
            MachineLocation loc = entry.getKey();
            Optional<String> dim = loc.dimension();
            if (dim.isEmpty() || loc.x().isEmpty() || loc.y().isEmpty() || loc.z().isEmpty()) {
                continue;
            }
            Identifier id = Identifier.parse(dim.get());
            ServerLevel level = null;
            for (ServerLevel candidate : server.getAllLevels()) {
                if (candidate.dimension().identifier().equals(id)) {
                    level = candidate;
                    break;
                }
            }
            if (level == null) {
                continue;
            }
            BlockPos pos = new BlockPos(loc.x().getAsInt(), loc.y().getAsInt(), loc.z().getAsInt());
            if (level.getMaxLocalRawBrightness(pos) < MIN_LIGHT) {
                continue;
            }
            Plant plant = entry.getValue();
            if (plant.age() >= MATURE) {
                continue;
            }
            int nextAge = Math.min(MATURE, plant.age() + GROWTH_PER_TICK);
            PLANTS.put(loc, new Plant(plant.seed(), nextAge));
            GastroCropStageApplier.applyIfNeeded(level, loc, nextAge);
            changed = true;
        }
        if (changed) {
            persistHook.run();
        }
    }

    public static List<PlantSnapshot> snapshot() {
        List<PlantSnapshot> out = new ArrayList<>();
        for (Map.Entry<MachineLocation, Plant> entry : PLANTS.entrySet()) {
            out.add(new PlantSnapshot(entry.getKey().key(), entry.getValue().seed().toString(), entry.getValue().age()));
        }
        return List.copyOf(out);
    }

    public static void loadSnapshot(List<PlantSnapshot> entries) {
        PLANTS.clear();
        for (PlantSnapshot entry : entries) {
            PLANTS.put(MachineLocation.of(entry.key()), new Plant(SlimefunItemId.parse(entry.seed()), entry.age()));
        }
    }

    public static void resetForTests() {
        PLANTS.clear();
        persistHook = () -> {};
    }

    public record PlantSnapshot(String key, String seed, int age) {}

    static boolean brightEnough(Level level, BlockPos pos) {
        return level.getMaxLocalRawBrightness(pos) >= MIN_LIGHT;
    }
}
