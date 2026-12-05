package io.github.imazere.foxymachines.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.foxymachines.FoxyMachines;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

public final class Gear {
    public static final SlimefunItemId CURSED_SWORD = id("cursed_sword");
    public static final SlimefunItemId CELESTIAL_SWORD = id("celestial_sword");
    public static final SlimefunItemId ELUCIDATOR = id("elucidator");
    public static final SlimefunItemId HEALING_BOW = id("healing_bow");
    public static final SlimefunItemId ACRI_ARCUM = id("acri_arcum");
    public static final SlimefunItemId AQUATIC_HELMET = id("aquatic_helmet");
    public static final SlimefunItemId RESISTANT_CHESTPLATE = id("resistant_chestplate");
    public static final SlimefunItemId FIERY_LEGGINGS = id("fiery_leggings");
    public static final SlimefunItemId LIGHT_BOOTS = id("light_boots");
    public static final SlimefunItemId HELMET_FRAME = id("helmet_frame");
    public static final SlimefunItemId RESISTANT_CHESTPLATE_FRAME = id("resistant_chestplate_frame");
    public static final SlimefunItemId FIERY_LEGGINGS_FRAME = id("fiery_leggings_frame");
    public static final SlimefunItemId LIGHT_BOOTS_FRAME = id("light_boots_frame");

    private Gear() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(CURSED_SWORD, "Cursed Sword"));
        bridge.registerBoundItem(items, item(CELESTIAL_SWORD, "Celestial Sword"));
        bridge.registerBoundItem(items, item(ELUCIDATOR, "Elucidator"));
        bridge.registerBoundItem(items, item(HEALING_BOW, "Healing Bow"));
        bridge.registerBoundItem(items, item(ACRI_ARCUM, "Acri Arcum"));
        bridge.registerBoundItem(items, item(AQUATIC_HELMET, "Aquatic Helmet"));
        bridge.registerBoundItem(items, item(RESISTANT_CHESTPLATE, "Resistant Chestplate"));
        bridge.registerBoundItem(items, item(FIERY_LEGGINGS, "Fiery Leggings"));
        bridge.registerBoundItem(items, item(LIGHT_BOOTS, "Light Boots"));
        bridge.registerBoundItem(items, item(HELMET_FRAME, "Aquatic Helmet Frame"));
        bridge.registerBoundItem(items, item(RESISTANT_CHESTPLATE_FRAME, "Resistant Chestplate Frame"));
        bridge.registerBoundItem(items, item(FIERY_LEGGINGS_FRAME, "Fiery Leggings Frame"));
        bridge.registerBoundItem(items, item(LIGHT_BOOTS_FRAME, "Light Boots Frame"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(CURSED_SWORD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CURSED_SHARD)));
        recipes.register(new SlimefunRecipe(CELESTIAL_SWORD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CELESTIAL_SHARD)));
        recipes.register(new SlimefunRecipe(ELUCIDATOR, Machines.IMPROVEMENT_FORGE_TYPE, List.of(CURSED_SWORD, CELESTIAL_SWORD)));
        recipes.register(new SlimefunRecipe(HEALING_BOW, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ACRI_ARCUM, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(HELMET_FRAME, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.AQUATIC_NETHERITE_INGOT)));
        recipes.register(new SlimefunRecipe(AQUATIC_HELMET, Machines.IMPROVEMENT_FORGE_TYPE, List.of(HELMET_FRAME)));
        recipes.register(new SlimefunRecipe(RESISTANT_CHESTPLATE_FRAME, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.DEMONIC_PLATE)));
        recipes.register(new SlimefunRecipe(RESISTANT_CHESTPLATE, Machines.IMPROVEMENT_FORGE_TYPE, List.of(RESISTANT_CHESTPLATE_FRAME)));
        recipes.register(new SlimefunRecipe(FIERY_LEGGINGS_FRAME, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.MAGMA_ESSENCE)));
        recipes.register(new SlimefunRecipe(FIERY_LEGGINGS, Machines.IMPROVEMENT_FORGE_TYPE, List.of(FIERY_LEGGINGS_FRAME)));
        recipes.register(new SlimefunRecipe(LIGHT_BOOTS_FRAME, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.PARROT_FEATHER)));
        recipes.register(new SlimefunRecipe(LIGHT_BOOTS, Machines.IMPROVEMENT_FORGE_TYPE, List.of(LIGHT_BOOTS_FRAME)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FoxyMachines.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId itemId, String displayName) {
        return new SlimefunItem(itemId, displayName);
    }
}
