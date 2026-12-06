package io.github.imazere.supreme.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Upstream Supreme electric + multiblock fabricators from {@code SetupMachines} /
 * {@code SetupMultiBlockMachine}, plus NestedItemGroup icon stacks from {@code ItemGroups}.
 *
 * <p>Upstream stack ids keep the {@code SUPREME_} prefix; NeoForge paths strip it so inventory
 * soft-match maps {@code SUPREME_ELECTRIC_CORE_I} → {@code electric_core_i}.
 */
public final class UpstreamSupremeFabricators {
    public static final int ITEM_COUNT = 14;

    public static final SlimefunItemId MAIN_ITEM = id("main_item");
    public static final SlimefunItemId ELECTRIC_ITEM = id("electric_item");

    public static final SlimefunItemId ELECTRIC_CORE_I = id("electric_core_i");
    public static final SlimefunItemId ELECTRIC_CORE_II = id("electric_core_ii");
    public static final SlimefunItemId ELECTRIC_CORE_III = id("electric_core_iii");
    public static final SlimefunItemId ELECTRIC_GEAR_I = id("electric_gear_i");
    public static final SlimefunItemId ELECTRIC_GEAR_II = id("electric_gear_ii");
    public static final SlimefunItemId ELECTRIC_GEAR_III = id("electric_gear_iii");
    public static final SlimefunItemId ELECTRIC_MAGICAL_I = id("electric_magical_i");
    public static final SlimefunItemId ELECTRIC_MAGICAL_II = id("electric_magical_ii");
    public static final SlimefunItemId ELECTRIC_MAGICAL_III = id("electric_magical_iii");

    public static final SlimefunItemId MULTIBLOCK_CORE = id("multiblock_core");
    public static final SlimefunItemId MULTIBLOCK_GEAR = id("multiblock_gear");
    public static final SlimefunItemId MULTIBLOCK_MAGICAL = id("multiblock_magical");

    private UpstreamSupremeFabricators() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(MAIN_ITEM, "Supreme Main"));
        bridge.registerBoundItem(items, item(ELECTRIC_ITEM, "Supreme Electric"));

        bridge.registerBoundMachine(items, item(ELECTRIC_CORE_I, "Electric Core Machine"));
        bridge.registerBoundMachine(items, item(ELECTRIC_CORE_II, "Electric Core Machine II"));
        bridge.registerBoundMachine(items, item(ELECTRIC_CORE_III, "Electric Core Machine III"));
        bridge.registerBoundMachine(items, item(ELECTRIC_GEAR_I, "Electric Gear Machine"));
        bridge.registerBoundMachine(items, item(ELECTRIC_GEAR_II, "Electric Gear Machine II"));
        bridge.registerBoundMachine(items, item(ELECTRIC_GEAR_III, "Electric Gear Machine III"));
        bridge.registerBoundMachine(items, item(ELECTRIC_MAGICAL_I, "Electric Magical Machine"));
        bridge.registerBoundMachine(items, item(ELECTRIC_MAGICAL_II, "Electric Magical Machine II"));
        bridge.registerBoundMachine(items, item(ELECTRIC_MAGICAL_III, "Electric Magical Machine III"));

        bridge.registerBoundMachine(items, item(MULTIBLOCK_CORE, "Core Fabricator"));
        bridge.registerBoundMachine(items, item(MULTIBLOCK_GEAR, "Gear Fabricator Multiblock"));
        bridge.registerBoundMachine(items, item(MULTIBLOCK_MAGICAL, "Magical Fabricator"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        // Category icons are display-only upstream (CustomItemStack wrappers).
        recipes.register(new SlimefunRecipe(MAIN_ITEM, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ELECTRIC_ITEM, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));

        recipes.register(new SlimefunRecipe(
                ELECTRIC_CORE_I,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        UpstreamSupremeResidual.RUSTLESS_MACHINE,
                        UpstreamSupremeResidual.INDUCTIVE_MACHINE,
                        UpstreamSupremeResidual.RUSTLESS_MACHINE)));
        recipes.register(new SlimefunRecipe(
                ELECTRIC_CORE_II,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(ELECTRIC_CORE_I, UpstreamSupremeResidual.INDUCTOR_MACHINE)));
        recipes.register(new SlimefunRecipe(
                ELECTRIC_CORE_III,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(ELECTRIC_CORE_II, UpstreamSupremeResidual.THORNERITE, UpstreamSupremeResidual.SUPREME)));

        recipes.register(new SlimefunRecipe(
                ELECTRIC_GEAR_I,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(UpstreamSupremeResidual.PETRIFIER_MACHINE, Materials.SYNTHETIC_RUBY)));
        recipes.register(new SlimefunRecipe(
                ELECTRIC_GEAR_II,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(ELECTRIC_GEAR_I, UpstreamSupremeResidual.INDUCTOR_MACHINE)));
        recipes.register(new SlimefunRecipe(
                ELECTRIC_GEAR_III,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(ELECTRIC_GEAR_II, UpstreamSupremeResidual.THORNERITE, UpstreamSupremeResidual.SUPREME)));

        recipes.register(new SlimefunRecipe(
                ELECTRIC_MAGICAL_I,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(UpstreamSupremeResidual.PETRIFIER_MACHINE, Materials.SYNTHETIC_RUBY)));
        recipes.register(new SlimefunRecipe(
                ELECTRIC_MAGICAL_II,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(ELECTRIC_MAGICAL_I, UpstreamSupremeResidual.INDUCTOR_MACHINE)));
        recipes.register(new SlimefunRecipe(
                ELECTRIC_MAGICAL_III,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(ELECTRIC_MAGICAL_II, UpstreamSupremeResidual.THORNERITE, UpstreamSupremeResidual.SUPREME)));

        recipes.register(new SlimefunRecipe(
                MULTIBLOCK_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CORE_OF_LIFE)));
        recipes.register(new SlimefunRecipe(
                MULTIBLOCK_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.ALLOY_PLATE)));
        recipes.register(new SlimefunRecipe(
                MULTIBLOCK_MAGICAL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.SYNTHETIC_AMETHYST)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Supreme.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
