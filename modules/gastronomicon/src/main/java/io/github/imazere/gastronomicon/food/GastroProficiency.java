package io.github.imazere.gastronomicon.food;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Tracks per-player gastro food proficiency (upstream trainer gate + perfect bites). */
public final class GastroProficiency {
    public static final int TRAIN_THRESHOLD = 10;

    private static final Map<String, Integer> SCORES = new ConcurrentHashMap<>();
    private static Runnable persistHook = () -> {};

    private GastroProficiency() {}

    public static void setPersistHook(Runnable hook) {
        persistHook = hook != null ? hook : () -> {};
    }

    public static void recordEat(UUID playerId, SlimefunItemId food) {
        bump(playerId, food);
    }

    public static void recordCraft(UUID playerId, SlimefunItemId food) {
        bump(playerId, food);
    }

    public static void loadScore(UUID playerId, SlimefunItemId food, int score) {
        if (score <= 0) {
            return;
        }
        SCORES.put(key(playerId, food), score);
    }

    private static void bump(UUID playerId, SlimefunItemId food) {
        SCORES.merge(key(playerId, food), 1, Integer::sum);
        persistHook.run();
    }

    public static int score(UUID playerId, SlimefunItemId food) {
        return SCORES.getOrDefault(key(playerId, food), 0);
    }

    public static boolean canTrain(UUID playerId, SlimefunItemId food) {
        return score(playerId, food) >= TRAIN_THRESHOLD;
    }

    public static boolean isPerfectTier(UUID playerId, SlimefunItemId food) {
        return score(playerId, food) >= TRAIN_THRESHOLD * 2;
    }

    /**
     * Chance [0,1] for a perfect stack on craft after trainer unlock (10+ bites/crafts), ramping to
     * guaranteed at perfect tier (20+).
     */
    public static double perfectCraftChance(UUID playerId, SlimefunItemId food) {
        int s = score(playerId, food);
        if (s < TRAIN_THRESHOLD) {
            return 0.0;
        }
        if (s >= TRAIN_THRESHOLD * 2) {
            return 1.0;
        }
        return (s - TRAIN_THRESHOLD) / (double) TRAIN_THRESHOLD;
    }

    public static List<ScoreSnapshot> snapshotScores() {
        List<ScoreSnapshot> snaps = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : SCORES.entrySet()) {
            String[] parts = entry.getKey().split("\\|", 2);
            if (parts.length != 2) {
                continue;
            }
            try {
                snaps.add(
                        new ScoreSnapshot(UUID.fromString(parts[0]), SlimefunItemId.parse(parts[1]), entry.getValue()));
            } catch (RuntimeException ignored) {
                // skip
            }
        }
        return List.copyOf(snaps);
    }

    private static String key(UUID playerId, SlimefunItemId food) {
        return playerId + "|" + food.namespace() + ":" + food.path();
    }

    /** Clears in-memory scores (unit tests only). */
    public static void resetForTests() {
        SCORES.clear();
        persistHook = () -> {};
    }

    public record ScoreSnapshot(UUID playerId, SlimefunItemId food, int score) {}
}