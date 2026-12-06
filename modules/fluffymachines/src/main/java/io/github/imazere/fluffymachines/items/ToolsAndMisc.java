package io.github.imazere.fluffymachines.items;

import java.util.Collections;

import io.github.imazere.fluffymachines.FluffyMachines;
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
 * FluffyMachines tools and misc items — full upstream catalog (handheld / non-machine).
 *
 * <p>Ported from upstream {@code FluffyItems} / {@code FluffyItemSetup}
 * (NCBPFluffyBear). Tool use / interaction listeners are TODO (core event bridges missing).
 */
public final class ToolsAndMisc {
    // Tools
    public static final SlimefunItemId WATERING_CAN = id("watering_can");
    public static final SlimefunItemId SCYTHE = id("scythe");
    public static final SlimefunItemId FLUFFY_WRENCH = id("fluffy_wrench");
    public static final SlimefunItemId REINFORCED_FLUFFY_WRENCH = id("reinforced_fluffy_wrench");
    public static final SlimefunItemId CARBONADO_FLUFFY_WRENCH = id("carbonado_fluffy_wrench");
    public static final SlimefunItemId PAXEL = id("paxel");
    public static final SlimefunItemId UPGRADED_EXPLOSIVE_PICKAXE = id("upgraded_explosive_pickaxe");
    public static final SlimefunItemId UPGRADED_EXPLOSIVE_SHOVEL = id("upgraded_explosive_shovel");
    public static final SlimefunItemId UPGRADED_LUMBER_AXE = id("upgraded_lumber_axe");
    public static final SlimefunItemId WARP_PAD_CONFIGURATOR = id("warp_pad_configurator");
    public static final SlimefunItemId CARGO_MANIPULATOR = id("cargo_manipulator");
    public static final SlimefunItemId ACB_UPGRADE_CARD = id("acb_upgrade_card");

    // Portable chargers (5 tiers — replaces deepen-slice generic portable_charger)
    public static final SlimefunItemId SMALL_PORTABLE_CHARGER = id("small_portable_charger");
    public static final SlimefunItemId MEDIUM_PORTABLE_CHARGER = id("medium_portable_charger");
    public static final SlimefunItemId BIG_PORTABLE_CHARGER = id("big_portable_charger");
    public static final SlimefunItemId LARGE_PORTABLE_CHARGER = id("large_portable_charger");
    public static final SlimefunItemId CARBONADO_PORTABLE_CHARGER = id("carbonado_portable_charger");

    // Misc
    public static final SlimefunItemId HELICOPTER_HAT = id("helicopter_hat");
    public static final SlimefunItemId FIREPROOF_RUNE = id("fireproof_rune");
    public static final SlimefunItemId ANCIENT_BOOK = id("ancient_book");
    public static final SlimefunItemId DOLLY = id("dolly");

    /** All tool/misc IDs in registration order (for tests / catalog checks). */
    public static final SlimefunItemId[] ALL = {
        WATERING_CAN,
        SCYTHE,
        FLUFFY_WRENCH,
        REINFORCED_FLUFFY_WRENCH,
        CARBONADO_FLUFFY_WRENCH,
        PAXEL,
        UPGRADED_EXPLOSIVE_PICKAXE,
        UPGRADED_EXPLOSIVE_SHOVEL,
        UPGRADED_LUMBER_AXE,
        WARP_PAD_CONFIGURATOR,
        CARGO_MANIPULATOR,
        ACB_UPGRADE_CARD,
        SMALL_PORTABLE_CHARGER,
        MEDIUM_PORTABLE_CHARGER,
        BIG_PORTABLE_CHARGER,
        LARGE_PORTABLE_CHARGER,
        CARBONADO_PORTABLE_CHARGER,
        HELICOPTER_HAT,
        FIREPROOF_RUNE,
        ANCIENT_BOOK,
        DOLLY
    };

    private ToolsAndMisc() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(WATERING_CAN, "Watering Can"));
        bridge.registerBoundItem(items, item(SCYTHE, "Scythe"));
        bridge.registerBoundItem(items, item(FLUFFY_WRENCH, "Fluffy Wrench"));
        bridge.registerBoundItem(items, item(REINFORCED_FLUFFY_WRENCH, "Reinforced Fluffy Wrench"));
        bridge.registerBoundItem(items, item(CARBONADO_FLUFFY_WRENCH, "Carbonado Fluffy Wrench"));
        bridge.registerBoundItem(items, item(PAXEL, "Paxel"));
        bridge.registerBoundItem(items, item(UPGRADED_EXPLOSIVE_PICKAXE, "Upgraded Explosive Pickaxe"));
        bridge.registerBoundItem(items, item(UPGRADED_EXPLOSIVE_SHOVEL, "Upgraded Explosive Shovel"));
        bridge.registerBoundItem(items, item(UPGRADED_LUMBER_AXE, "Upgraded Lumber Axe"));
        bridge.registerBoundItem(items, item(WARP_PAD_CONFIGURATOR, "Warp Pad Configurator"));
        bridge.registerBoundItem(items, item(CARGO_MANIPULATOR, "Cargo Manipulator"));
        bridge.registerBoundItem(items, item(ACB_UPGRADE_CARD, "ACB Upgrade Card"));
        bridge.registerBoundItem(items, item(SMALL_PORTABLE_CHARGER, "Small Portable Charger"));
        bridge.registerBoundItem(items, item(MEDIUM_PORTABLE_CHARGER, "Medium Portable Charger"));
        bridge.registerBoundItem(items, item(BIG_PORTABLE_CHARGER, "Big Portable Charger"));
        bridge.registerBoundItem(items, item(LARGE_PORTABLE_CHARGER, "Large Portable Charger"));
        bridge.registerBoundItem(items, item(CARBONADO_PORTABLE_CHARGER, "Carbonado Portable Charger"));
        bridge.registerBoundItem(items, item(HELICOPTER_HAT, "Helicopter Hat"));
        bridge.registerBoundItem(items, item(FIREPROOF_RUNE, "Fireproof Rune"));
        bridge.registerBoundItem(items, item(ANCIENT_BOOK, "Ancient Book"));
        bridge.registerBoundItem(items, item(DOLLY, "Dolly"));
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId smallCap = catalogId(catalog, "small_capacitor");
        SlimefunItemId mediumCap = catalogId(catalog, "medium_capacitor");
        for (SlimefunItemId itemId : ALL) {
            if (itemId.equals(ANCIENT_BOOK)) {
                // Registered by FluffyAltarWiring as ANCIENT_ALTAR — skip here.
                continue;
            } else if (itemId.equals(SMALL_PORTABLE_CHARGER)) {
                recipes.register(
                        SlimefunRecipe.ofIngredients(
                                itemId,
                                RecipeType.ENHANCED_CRAFTING_TABLE,
                                RecipeIngredient.ofSlimefun(smallCap)));
            } else if (itemId.equals(MEDIUM_PORTABLE_CHARGER)
                    || itemId.equals(BIG_PORTABLE_CHARGER)) {
                recipes.register(
                        SlimefunRecipe.ofIngredients(
                                itemId,
                                RecipeType.ENHANCED_CRAFTING_TABLE,
                                RecipeIngredient.ofSlimefun(mediumCap)));
            } else if (itemId.equals(LARGE_PORTABLE_CHARGER)
                    || itemId.equals(CARBONADO_PORTABLE_CHARGER)) {
                recipes.register(
                        SlimefunRecipe.ofIngredients(
                                itemId,
                                RecipeType.ENHANCED_CRAFTING_TABLE,
                                RecipeIngredient.ofSlimefun(catalogId(catalog, "large_capacitor"))));
            } else {
                recipes.register(new SlimefunRecipe(
                        itemId, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
            }
        }
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FluffyMachines.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
