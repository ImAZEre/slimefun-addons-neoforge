package io.github.imazere.supreme.gameplay;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Thornium gear enchant tier markers applied on the live item-use path (upstream util analogue). */
public final class SupremeEnchantsAndEffects {
    private static final Set<SlimefunItemId> TIER_USE = ConcurrentHashMap.newKeySet();

    private SupremeEnchantsAndEffects() {}

    public static void noteTierUse(SlimefunItemId id) {
        TIER_USE.add(id);
    }

    public static boolean tierUseRecorded(SlimefunItemId id) {
        return TIER_USE.contains(id);
    }

    public static boolean hasProductionTier(SlimefunItemId id) {
        String path = id.path();
        if (!path.contains("_thornium") && !path.contains("_magic") && !path.contains("_rare")
                && !path.contains("_epic") && !path.contains("_legendary") && !path.contains("_supreme")) {
            return false;
        }
        if (path.startsWith("helmet_")
                || path.startsWith("chestplate_")
                || path.startsWith("leggings_")
                || path.startsWith("boots_")
                || path.startsWith("sword_")
                || path.startsWith("axe_")
                || path.startsWith("pickaxe_")
                || path.startsWith("shovel_")
                || path.startsWith("bow_")
                || path.startsWith("shield_")) {
            return true;
        }
        return false;
    }
}