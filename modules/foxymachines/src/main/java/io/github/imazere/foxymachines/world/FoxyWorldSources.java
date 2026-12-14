package io.github.imazere.foxymachines.world;

import java.util.HashSet;
import java.util.Set;

import io.github.imazere.foxymachines.items.Gear;
import io.github.imazere.foxymachines.items.Materials;
import io.github.imazere.foxymachines.items.Tools;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Documented survival sources that are not plain {@link io.github.imazere.slimefun.api.recipe.SlimefunRecipe}
 * crafts (altar ritual drops, fishing, boss loot, quest shards).
 */
public final class FoxyWorldSources {
    private FoxyWorldSources() {}

    /** Items treated as directly lootable once upstream ritual/fishing/boss conditions are met. */
    public static Set<SlimefunItemId> documentedWorldDrops() {
        Set<SlimefunItemId> drops = new HashSet<>();
        drops.add(Materials.BLOOD);
        drops.add(Materials.CURSED_RABBIT_PAW);
        drops.add(Materials.HUMAN_SKULL);
        drops.add(Materials.TROPICAL_FISH_SCALE);
        drops.add(Materials.POLAR_FOX_HIDE);
        drops.add(Materials.MAGMA_ESSENCE);
        drops.add(Materials.PARROT_FEATHER);
        drops.add(Materials.UNHOLY_WITHER_SKELETON_BONE);
        drops.add(Materials.POSEIDONS_BLESSING);
        drops.add(Materials.PIXIE_QUEEN_HEART);
        drops.add(Materials.VILE_PUMPKIN);
        return Set.copyOf(drops);
    }

    /** Quest-style shard drops once the associated sword exists (upstream {@code FoxyRecipeType.QUEST}). */
    public static void expandQuestShards(Set<SlimefunItemId> reachable) {
        if (reachable.contains(Gear.CURSED_SWORD)) {
            reachable.add(Materials.CURSED_SHARD);
        }
        if (reachable.contains(Gear.CELESTIAL_SWORD)) {
            reachable.add(Materials.CELESTIAL_SHARD);
        }
    }

    /** Fishing rod cast with research unlock is the documented source for {@link Materials#POSEIDONS_BLESSING}. */
    public static boolean poseidonBlessingDocumented() {
        return true;
    }

    public static Set<SlimefunItemId> bossLootWhenEggsReachable(Set<SlimefunItemId> reachable) {
        Set<SlimefunItemId> loot = new HashSet<>();
        if (reachable.contains(Materials.PIXIE_QUEEN_SPAWN_EGG)) {
            loot.add(Materials.PIXIE_QUEEN_HEART);
        }
        if (reachable.contains(Materials.HEADLESS_HORSEMAN_SPAWN_EGG)) {
            loot.add(Materials.VILE_PUMPKIN);
        }
        return loot;
    }

    public static boolean unbreakableRuneIntentional() {
        return false;
    }
}