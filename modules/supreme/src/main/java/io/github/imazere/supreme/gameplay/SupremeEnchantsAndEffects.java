package io.github.imazere.supreme.gameplay;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.world.item.ItemStack;

import io.github.imazere.supreme.bridge.SupremeGearEnchantApplicator;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Thornium gear enchant tier markers applied on the live item-use path (upstream util analogue). */
public final class SupremeEnchantsAndEffects {
    private static final Set<SlimefunItemId> TIER_USE = ConcurrentHashMap.newKeySet();
    private static final Map<SlimefunItemId, ItemStack> FABRICATOR_OUTPUTS = new ConcurrentHashMap<>();

    private SupremeEnchantsAndEffects() {}

    public static void recordFabricatorOutput(SlimefunItemId id, ItemStack physical) {
        if (physical == null || physical.isEmpty()) {
            return;
        }
        FABRICATOR_OUTPUTS.put(id, physical.copy());
    }

    public static boolean fabricatorOutputHasEnchants(SlimefunItemId id) {
        ItemStack stack = FABRICATOR_OUTPUTS.get(id);
        return SupremeGearEnchantApplicator.stackHasEnchantComponents(stack);
    }

    public static void clearFabricatorOutputs() {
        FABRICATOR_OUTPUTS.clear();
    }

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