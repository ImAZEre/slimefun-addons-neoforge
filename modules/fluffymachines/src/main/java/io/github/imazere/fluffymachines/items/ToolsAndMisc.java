package io.github.imazere.fluffymachines.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.fluffymachines.FluffyMachines;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * FluffyMachines tools and misc items (first slice + deepen).
 *
 * <p>Ported from upstream {@code FluffyItems} / {@code FluffyItemSetup}
 * (NCBPFluffyBear). Tool use / interaction listeners are TODO.
 */
public final class ToolsAndMisc {
    public static final SlimefunItemId WATERING_CAN = id("watering_can");
    public static final SlimefunItemId SCYTHE = id("scythe");
    public static final SlimefunItemId FLUFFY_WRENCH = id("fluffy_wrench");
    public static final SlimefunItemId HELICOPTER_HAT = id("helicopter_hat");
    public static final SlimefunItemId FIREPROOF_RUNE = id("fireproof_rune");
    public static final SlimefunItemId ANCIENT_BOOK = id("ancient_book");
    public static final SlimefunItemId PAXEL = id("paxel");
    public static final SlimefunItemId DOLLY = id("dolly");
    public static final SlimefunItemId PORTABLE_CHARGER = id("portable_charger");

    private ToolsAndMisc() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(WATERING_CAN, "Watering Can"));
        bridge.registerBoundItem(items, item(SCYTHE, "Scythe"));
        bridge.registerBoundItem(items, item(FLUFFY_WRENCH, "Fluffy Wrench"));
        bridge.registerBoundItem(items, item(HELICOPTER_HAT, "Helicopter Hat"));
        bridge.registerBoundItem(items, item(FIREPROOF_RUNE, "Fireproof Rune"));
        bridge.registerBoundItem(items, item(ANCIENT_BOOK, "Ancient Book"));
        bridge.registerBoundItem(items, item(PAXEL, "Paxel"));
        bridge.registerBoundItem(items, item(DOLLY, "Dolly"));
        bridge.registerBoundItem(items, item(PORTABLE_CHARGER, "Portable Charger"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        // Watering can: upstream uses iron + bucket (vanilla matching TODO)
        recipes.register(new SlimefunRecipe(
                WATERING_CAN, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));

        recipes.register(new SlimefunRecipe(
                SCYTHE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));

        // Fluffy wrench: upstream needs copper ingots from Slimefun core — stub until those exist
        recipes.register(new SlimefunRecipe(
                FLUFFY_WRENCH, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));

        recipes.register(new SlimefunRecipe(
                HELICOPTER_HAT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));

        recipes.register(new SlimefunRecipe(
                FIREPROOF_RUNE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));

        // Ancient book: upstream ANCIENT_ALTAR — use NULL until altar type exists in core
        recipes.register(new SlimefunRecipe(
                ANCIENT_BOOK, RecipeType.NULL, List.of()));

        recipes.register(new SlimefunRecipe(
                PAXEL, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));

        recipes.register(new SlimefunRecipe(
                DOLLY, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));

        // Portable charger: upstream needs capacitors from Slimefun core — stub
        recipes.register(new SlimefunRecipe(
                PORTABLE_CHARGER, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FluffyMachines.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
