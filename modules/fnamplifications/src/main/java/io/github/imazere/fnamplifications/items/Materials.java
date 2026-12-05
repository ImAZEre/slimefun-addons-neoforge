package io.github.imazere.fnamplifications.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** FNAmplifications materials — first playable slice. */
public final class Materials {
    public static final SlimefunItemId SCRAP = id("scrap");
    public static final SlimefunItemId METAL_SCRAP = id("metal_scrap");
    public static final SlimefunItemId AMPLIFIER_CHIP = id("amplifier_chip");
    public static final SlimefunItemId FAL_ALLOY = id("fal_alloy");
    public static final SlimefunItemId POWER_CRYSTAL = id("power_crystal");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(SCRAP, "Scrap"));
        bridge.registerBoundItem(items, item(METAL_SCRAP, "Metal Scrap"));
        bridge.registerBoundItem(items, item(AMPLIFIER_CHIP, "Amplifier Chip"));
        bridge.registerBoundItem(items, item(FAL_ALLOY, "FAL Alloy"));
        bridge.registerBoundItem(items, item(POWER_CRYSTAL, "Power Crystal"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(SCRAP, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(METAL_SCRAP, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(SCRAP)));
        recipes.register(new SlimefunRecipe(AMPLIFIER_CHIP, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(METAL_SCRAP)));
        recipes.register(new SlimefunRecipe(FAL_ALLOY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(AMPLIFIER_CHIP)));
        recipes.register(new SlimefunRecipe(POWER_CRYSTAL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FAL_ALLOY)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FNAmplifications.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
