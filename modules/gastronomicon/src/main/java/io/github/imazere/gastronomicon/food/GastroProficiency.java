package io.github.imazere.gastronomicon.food;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Tracks per-player gastro food proficiency (upstream trainer gate + perfect bites). */
public final class GastroProficiency {
    public static final int TRAIN_THRESHOLD = 10;

    private static final Map<String, Integer> SCORES = new ConcurrentHashMap<>();

    private GastroProficiency() {}

    public static void recordEat(UUID playerId, SlimefunItemId food) {
        bump(playerId, food);
    }

    public static void recordCraft(UUID playerId, SlimefunItemId food) {
        bump(playerId, food);
    }

    private static void bump(UUID playerId, SlimefunItemId food) {
        SCORES.merge(key(playerId, food), 1, Integer::sum);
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

    private static String key(UUID playerId, SlimefunItemId food) {
        return playerId + "|" + food.namespace() + ":" + food.path();
    }

    /** Clears in-memory scores (unit tests only). */
    public static void resetForTests() {
        SCORES.clear();
    }
}