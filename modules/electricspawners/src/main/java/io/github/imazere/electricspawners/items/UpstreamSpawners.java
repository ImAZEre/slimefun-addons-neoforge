package io.github.imazere.electricspawners.items;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import io.github.imazere.electricspawners.ElectricSpawners;
import io.github.imazere.electricspawners.machines.SpawnerEntityIds;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Upstream ElectricSpawners roster from config.yml mobs list
 * (https://github.com/Slimefun-Addon-Community/ElectricSpawners).
 *
 * <p>IDs mirror ELECTRIC_SPAWNER_&lt;MOB&gt; as lowercase paths. Recipes use IngredientCatalog
 * Exact ElectricSpawner craft: upstream 3×3 ECT — plutonium, motors, mob spawn egg (typed core), blistering_ingot_3, large capacitor.
 */
public final class UpstreamSpawners {
    public static final int ITEM_COUNT = 27;

    public static final SlimefunItemId ELECTRIC_SPAWNER_BLAZE = id("electric_spawner_blaze");
    public static final SlimefunItemId ELECTRIC_SPAWNER_CAVE_SPIDER = id("electric_spawner_cave_spider");
    public static final SlimefunItemId ELECTRIC_SPAWNER_CHICKEN = id("electric_spawner_chicken");
    public static final SlimefunItemId ELECTRIC_SPAWNER_COW = id("electric_spawner_cow");
    public static final SlimefunItemId ELECTRIC_SPAWNER_CREEPER = id("electric_spawner_creeper");
    public static final SlimefunItemId ELECTRIC_SPAWNER_ENDERMAN = id("electric_spawner_enderman");
    public static final SlimefunItemId ELECTRIC_SPAWNER_ENDERMITE = id("electric_spawner_endermite");
    public static final SlimefunItemId ELECTRIC_SPAWNER_GHAST = id("electric_spawner_ghast");
    public static final SlimefunItemId ELECTRIC_SPAWNER_GUARDIAN = id("electric_spawner_guardian");
    public static final SlimefunItemId ELECTRIC_SPAWNER_HORSE = id("electric_spawner_horse");
    public static final SlimefunItemId ELECTRIC_SPAWNER_IRON_GOLEM = id("electric_spawner_iron_golem");
    public static final SlimefunItemId ELECTRIC_SPAWNER_MAGMA_CUBE = id("electric_spawner_magma_cube");
    public static final SlimefunItemId ELECTRIC_SPAWNER_MUSHROOM_COW = id("electric_spawner_mushroom_cow");
    public static final SlimefunItemId ELECTRIC_SPAWNER_OCELOT = id("electric_spawner_ocelot");
    public static final SlimefunItemId ELECTRIC_SPAWNER_PIG = id("electric_spawner_pig");
    public static final SlimefunItemId ELECTRIC_SPAWNER_RABBIT = id("electric_spawner_rabbit");
    public static final SlimefunItemId ELECTRIC_SPAWNER_SHEEP = id("electric_spawner_sheep");
    public static final SlimefunItemId ELECTRIC_SPAWNER_SILVERFISH = id("electric_spawner_silverfish");
    public static final SlimefunItemId ELECTRIC_SPAWNER_SKELETON = id("electric_spawner_skeleton");
    public static final SlimefunItemId ELECTRIC_SPAWNER_SLIME = id("electric_spawner_slime");
    public static final SlimefunItemId ELECTRIC_SPAWNER_SPIDER = id("electric_spawner_spider");
    public static final SlimefunItemId ELECTRIC_SPAWNER_SQUID = id("electric_spawner_squid");
    public static final SlimefunItemId ELECTRIC_SPAWNER_VILLAGER = id("electric_spawner_villager");
    public static final SlimefunItemId ELECTRIC_SPAWNER_WITHER_SKELETON = id("electric_spawner_wither_skeleton");
    public static final SlimefunItemId ELECTRIC_SPAWNER_WITCH = id("electric_spawner_witch");
    public static final SlimefunItemId ELECTRIC_SPAWNER_WOLF = id("electric_spawner_wolf");
    public static final SlimefunItemId ELECTRIC_SPAWNER_ZOMBIE = id("electric_spawner_zombie");

    private static final Map<String, SlimefunItemId> BY_MOB = buildMobIndex();
    private static final List<SlimefunItemId> ALL = List.copyOf(BY_MOB.values());

    private UpstreamSpawners() {}

    public static List<SlimefunItemId> all() {
        return ALL;
    }

    public static SlimefunItemId forMob(String mobKey) {
        SlimefunItemId itemId = BY_MOB.get(mobKey.toUpperCase(Locale.ROOT));
        if (itemId == null) {
            throw new IllegalArgumentException("unknown mob: " + mobKey);
        }
        return itemId;
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        for (String mob : SpawnerEntityIds.configMobs()) {
            registerMachine(bridge, items, forMob(mob), displayName(mob));
        }
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId plutonium = catalogId(catalog, "plutonium");
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId blistering = catalogId(catalog, "blistering_ingot_3");
        SlimefunItemId largeCap = catalogId(catalog, "large_capacitor");

        for (String mob : SpawnerEntityIds.configMobs()) {
            SlimefunItemId itemId = forMob(mob);
            RecipeIngredient mobCore = RecipeIngredient.ofVanilla(SpawnerEntityIds.spawnEggItemId(mob));
            recipes.register(SlimefunRecipe.ofIngredients(
                    itemId,
                    RecipeType.ENHANCED_CRAFTING_TABLE,
                    RecipeIngredient.EMPTY_SLOT,
                    RecipeIngredient.ofSlimefun(plutonium),
                    RecipeIngredient.EMPTY_SLOT,
                    RecipeIngredient.ofSlimefun(motor),
                    mobCore,
                    RecipeIngredient.ofSlimefun(motor),
                    RecipeIngredient.ofSlimefun(blistering),
                    RecipeIngredient.ofSlimefun(largeCap),
                    RecipeIngredient.ofSlimefun(blistering)));
        }
    }

    private static String displayName(String mob) {
        return "Powered Spawner (" + humanize(mob) + ")";
    }

    private static String humanize(String mob) {
        String[] parts = mob.toLowerCase(Locale.ROOT).split("_");
        StringBuilder out = new StringBuilder();
        for (String part : parts) {
            if (part.isEmpty()) {
                continue;
            }
            if (!out.isEmpty()) {
                out.append(' ');
            }
            out.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1));
        }
        return out.toString();
    }

    private static void registerMachine(
            MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId itemId, String name) {
        bridge.registerBoundMachine(items, new SlimefunItem(itemId, name));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ElectricSpawners.MOD_ID, path);
    }

    private static Map<String, SlimefunItemId> buildMobIndex() {
        Map<String, SlimefunItemId> map = new LinkedHashMap<>();
        for (String mob : SpawnerEntityIds.configMobs()) {
            map.put(mob, id(SpawnerEntityIds.logicKey(mob)));
        }
        return Collections.unmodifiableMap(map);
    }
}