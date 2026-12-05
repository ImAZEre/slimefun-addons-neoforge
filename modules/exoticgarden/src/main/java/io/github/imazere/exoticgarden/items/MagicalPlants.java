package io.github.imazere.exoticgarden.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Magical ore-plant catalog (upstream registerMagicalPlant).
 *
 * <p>Crafting inputs that need Slimefun core materials / vanilla stacks are stubs until stack
 * matching exists. Essence harvest from the plant block is logical-only (world TODO).
 */
public final class MagicalPlants {
    public static final SlimefunItemId DIRT_PLANT = EgIds.id("dirt_plant");
    public static final SlimefunItemId DIRT_ESSENCE = EgIds.id("dirt_essence");
    public static final SlimefunItemId COAL_PLANT = EgIds.id("coal_plant");
    public static final SlimefunItemId COAL_ESSENCE = EgIds.id("coal_essence");
    public static final SlimefunItemId IRON_PLANT = EgIds.id("iron_plant");
    public static final SlimefunItemId IRON_ESSENCE = EgIds.id("iron_essence");
    public static final SlimefunItemId GOLD_PLANT = EgIds.id("gold_plant");
    public static final SlimefunItemId GOLD_ESSENCE = EgIds.id("gold_essence");
    public static final SlimefunItemId COPPER_PLANT = EgIds.id("copper_plant");
    public static final SlimefunItemId COPPER_ESSENCE = EgIds.id("copper_essence");
    public static final SlimefunItemId ALUMINUM_PLANT = EgIds.id("aluminum_plant");
    public static final SlimefunItemId ALUMINUM_ESSENCE = EgIds.id("aluminum_essence");
    public static final SlimefunItemId TIN_PLANT = EgIds.id("tin_plant");
    public static final SlimefunItemId TIN_ESSENCE = EgIds.id("tin_essence");
    public static final SlimefunItemId SILVER_PLANT = EgIds.id("silver_plant");
    public static final SlimefunItemId SILVER_ESSENCE = EgIds.id("silver_essence");
    public static final SlimefunItemId LEAD_PLANT = EgIds.id("lead_plant");
    public static final SlimefunItemId LEAD_ESSENCE = EgIds.id("lead_essence");
    public static final SlimefunItemId REDSTONE_PLANT = EgIds.id("redstone_plant");
    public static final SlimefunItemId REDSTONE_ESSENCE = EgIds.id("redstone_essence");
    public static final SlimefunItemId LAPIS_PLANT = EgIds.id("lapis_plant");
    public static final SlimefunItemId LAPIS_ESSENCE = EgIds.id("lapis_essence");
    public static final SlimefunItemId ENDER_PLANT = EgIds.id("ender_plant");
    public static final SlimefunItemId ENDER_ESSENCE = EgIds.id("ender_essence");
    public static final SlimefunItemId QUARTZ_PLANT = EgIds.id("quartz_plant");
    public static final SlimefunItemId QUARTZ_ESSENCE = EgIds.id("quartz_essence");
    public static final SlimefunItemId DIAMOND_PLANT = EgIds.id("diamond_plant");
    public static final SlimefunItemId DIAMOND_ESSENCE = EgIds.id("diamond_essence");
    public static final SlimefunItemId EMERALD_PLANT = EgIds.id("emerald_plant");
    public static final SlimefunItemId EMERALD_ESSENCE = EgIds.id("emerald_essence");
    public static final SlimefunItemId NETHERITE_PLANT = EgIds.id("netherite_plant");
    public static final SlimefunItemId NETHERITE_ESSENCE = EgIds.id("netherite_essence");
    public static final SlimefunItemId GLOWSTONE_PLANT = EgIds.id("glowstone_plant");
    public static final SlimefunItemId GLOWSTONE_ESSENCE = EgIds.id("glowstone_essence");
    public static final SlimefunItemId OBSIDIAN_PLANT = EgIds.id("obsidian_plant");
    public static final SlimefunItemId OBSIDIAN_ESSENCE = EgIds.id("obsidian_essence");
    public static final SlimefunItemId SLIME_PLANT = EgIds.id("slime_plant");
    public static final SlimefunItemId SLIME_ESSENCE = EgIds.id("slime_essence");

    public static final List<SlimefunItemId> ALL_PLANTS = List.of(
            DIRT_PLANT, COAL_PLANT, IRON_PLANT, GOLD_PLANT, COPPER_PLANT, ALUMINUM_PLANT, TIN_PLANT, SILVER_PLANT, LEAD_PLANT, REDSTONE_PLANT, LAPIS_PLANT, ENDER_PLANT, QUARTZ_PLANT, DIAMOND_PLANT, EMERALD_PLANT, NETHERITE_PLANT, GLOWSTONE_PLANT, OBSIDIAN_PLANT, SLIME_PLANT
    );

    private MagicalPlants() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundBlock(items, EgIds.item(DIRT_PLANT, "Dirt Plant"));
        bridge.registerBoundItem(items, EgIds.item(DIRT_ESSENCE, "Dirt Essence"));
        bridge.registerBoundBlock(items, EgIds.item(COAL_PLANT, "Coal Plant"));
        bridge.registerBoundItem(items, EgIds.item(COAL_ESSENCE, "Coal Essence"));
        bridge.registerBoundBlock(items, EgIds.item(IRON_PLANT, "Iron Plant"));
        bridge.registerBoundItem(items, EgIds.item(IRON_ESSENCE, "Iron Essence"));
        bridge.registerBoundBlock(items, EgIds.item(GOLD_PLANT, "Gold Plant"));
        bridge.registerBoundItem(items, EgIds.item(GOLD_ESSENCE, "Gold Essence"));
        bridge.registerBoundBlock(items, EgIds.item(COPPER_PLANT, "Copper Plant"));
        bridge.registerBoundItem(items, EgIds.item(COPPER_ESSENCE, "Copper Essence"));
        bridge.registerBoundBlock(items, EgIds.item(ALUMINUM_PLANT, "Aluminum Plant"));
        bridge.registerBoundItem(items, EgIds.item(ALUMINUM_ESSENCE, "Aluminum Essence"));
        bridge.registerBoundBlock(items, EgIds.item(TIN_PLANT, "Tin Plant"));
        bridge.registerBoundItem(items, EgIds.item(TIN_ESSENCE, "Tin Essence"));
        bridge.registerBoundBlock(items, EgIds.item(SILVER_PLANT, "Silver Plant"));
        bridge.registerBoundItem(items, EgIds.item(SILVER_ESSENCE, "Silver Essence"));
        bridge.registerBoundBlock(items, EgIds.item(LEAD_PLANT, "Lead Plant"));
        bridge.registerBoundItem(items, EgIds.item(LEAD_ESSENCE, "Lead Essence"));
        bridge.registerBoundBlock(items, EgIds.item(REDSTONE_PLANT, "Redstone Plant"));
        bridge.registerBoundItem(items, EgIds.item(REDSTONE_ESSENCE, "Redstone Essence"));
        bridge.registerBoundBlock(items, EgIds.item(LAPIS_PLANT, "Lapis Plant"));
        bridge.registerBoundItem(items, EgIds.item(LAPIS_ESSENCE, "Lapis Essence"));
        bridge.registerBoundBlock(items, EgIds.item(ENDER_PLANT, "Ender Plant"));
        bridge.registerBoundItem(items, EgIds.item(ENDER_ESSENCE, "Ender Essence"));
        bridge.registerBoundBlock(items, EgIds.item(QUARTZ_PLANT, "Quartz Plant"));
        bridge.registerBoundItem(items, EgIds.item(QUARTZ_ESSENCE, "Quartz Essence"));
        bridge.registerBoundBlock(items, EgIds.item(DIAMOND_PLANT, "Diamond Plant"));
        bridge.registerBoundItem(items, EgIds.item(DIAMOND_ESSENCE, "Diamond Essence"));
        bridge.registerBoundBlock(items, EgIds.item(EMERALD_PLANT, "Emerald Plant"));
        bridge.registerBoundItem(items, EgIds.item(EMERALD_ESSENCE, "Emerald Essence"));
        bridge.registerBoundBlock(items, EgIds.item(NETHERITE_PLANT, "Netherite Plant"));
        bridge.registerBoundItem(items, EgIds.item(NETHERITE_ESSENCE, "Netherite Essence"));
        bridge.registerBoundBlock(items, EgIds.item(GLOWSTONE_PLANT, "Glowstone Plant"));
        bridge.registerBoundItem(items, EgIds.item(GLOWSTONE_ESSENCE, "Glowstone Essence"));
        bridge.registerBoundBlock(items, EgIds.item(OBSIDIAN_PLANT, "Obsidian Plant"));
        bridge.registerBoundItem(items, EgIds.item(OBSIDIAN_ESSENCE, "Obsidian Essence"));
        bridge.registerBoundBlock(items, EgIds.item(SLIME_PLANT, "Slime Plant"));
        bridge.registerBoundItem(items, EgIds.item(SLIME_ESSENCE, "Slime Essence"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(DIRT_PLANT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(DIRT_ESSENCE, Foods.HARVEST_BUSH, List.of(DIRT_PLANT)));
        recipes.register(new SlimefunRecipe(COAL_PLANT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(COAL_ESSENCE, Foods.HARVEST_BUSH, List.of(COAL_PLANT)));
        recipes.register(new SlimefunRecipe(IRON_PLANT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(IRON_ESSENCE, Foods.HARVEST_BUSH, List.of(IRON_PLANT)));
        recipes.register(new SlimefunRecipe(GOLD_PLANT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(GOLD_ESSENCE, Foods.HARVEST_BUSH, List.of(GOLD_PLANT)));
        recipes.register(new SlimefunRecipe(COPPER_PLANT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(COPPER_ESSENCE, Foods.HARVEST_BUSH, List.of(COPPER_PLANT)));
        recipes.register(new SlimefunRecipe(ALUMINUM_PLANT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ALUMINUM_ESSENCE, Foods.HARVEST_BUSH, List.of(ALUMINUM_PLANT)));
        recipes.register(new SlimefunRecipe(TIN_PLANT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TIN_ESSENCE, Foods.HARVEST_BUSH, List.of(TIN_PLANT)));
        recipes.register(new SlimefunRecipe(SILVER_PLANT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SILVER_ESSENCE, Foods.HARVEST_BUSH, List.of(SILVER_PLANT)));
        recipes.register(new SlimefunRecipe(LEAD_PLANT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(LEAD_ESSENCE, Foods.HARVEST_BUSH, List.of(LEAD_PLANT)));
        recipes.register(new SlimefunRecipe(REDSTONE_PLANT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(REDSTONE_ESSENCE, Foods.HARVEST_BUSH, List.of(REDSTONE_PLANT)));
        recipes.register(new SlimefunRecipe(LAPIS_PLANT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(LAPIS_ESSENCE, Foods.HARVEST_BUSH, List.of(LAPIS_PLANT)));
        recipes.register(new SlimefunRecipe(ENDER_PLANT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ENDER_ESSENCE, Foods.HARVEST_BUSH, List.of(ENDER_PLANT)));
        recipes.register(new SlimefunRecipe(QUARTZ_PLANT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(QUARTZ_ESSENCE, Foods.HARVEST_BUSH, List.of(QUARTZ_PLANT)));
        recipes.register(new SlimefunRecipe(DIAMOND_PLANT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(DIAMOND_ESSENCE, Foods.HARVEST_BUSH, List.of(DIAMOND_PLANT)));
        recipes.register(new SlimefunRecipe(EMERALD_PLANT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(EMERALD_ESSENCE, Foods.HARVEST_BUSH, List.of(EMERALD_PLANT)));
        recipes.register(new SlimefunRecipe(NETHERITE_PLANT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(NETHERITE_ESSENCE, Foods.HARVEST_BUSH, List.of(NETHERITE_PLANT)));
        recipes.register(new SlimefunRecipe(GLOWSTONE_PLANT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(GLOWSTONE_ESSENCE, Foods.HARVEST_BUSH, List.of(GLOWSTONE_PLANT)));
        recipes.register(new SlimefunRecipe(OBSIDIAN_PLANT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(OBSIDIAN_ESSENCE, Foods.HARVEST_BUSH, List.of(OBSIDIAN_PLANT)));
        recipes.register(new SlimefunRecipe(SLIME_PLANT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SLIME_ESSENCE, Foods.HARVEST_BUSH, List.of(SLIME_PLANT)));
    }
}
