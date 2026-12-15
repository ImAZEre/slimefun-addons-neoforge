package io.github.imazere.slimefunwarfare.items;

import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.id;
import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.item;

import java.util.List;

import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Upstream {@code Module} enum — 11 installable power-suit modules. */
public final class PowerSuitModules {
    public static final SlimefunItemId NANOFIBER_CUSHION = id("nanofiber_cushion");
    public static final SlimefunItemId MINI_JETS = id("mini_jets");
    public static final SlimefunItemId LIFE_SUPPORT = id("life_support");
    public static final SlimefunItemId HEAT_SINKS = id("heat_sinks");
    public static final SlimefunItemId HYDRAULICS = id("hydraulics");
    public static final SlimefunItemId REACTION_WHEELS = id("reaction_wheels");
    public static final SlimefunItemId ENERGY_SHIELD = id("energy_shield");
    public static final SlimefunItemId AQUAMASK = id("aquamask");
    public static final SlimefunItemId AUXILIARY_GENERATOR = id("auxiliary_generator");
    public static final SlimefunItemId ELECTRONIC_SPRINGS = id("electronic_springs");
    public static final SlimefunItemId MINI_PISTONS = id("mini_pistons");

    private static final java.util.List<SlimefunItemId> ALL = java.util.List.of(
            NANOFIBER_CUSHION,
            MINI_JETS,
            LIFE_SUPPORT,
            HEAT_SINKS,
            HYDRAULICS,
            REACTION_WHEELS,
            ENERGY_SHIELD,
            AQUAMASK,
            AUXILIARY_GENERATOR,
            ELECTRONIC_SPRINGS,
            MINI_PISTONS);

    private PowerSuitModules() {}

    public static boolean isModule(SlimefunItemId id) {
        return id != null && ALL.contains(id);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(NANOFIBER_CUSHION, "Nanofober Cushion"));
        bridge.registerBoundItem(items, item(MINI_JETS, "Mini Jets"));
        bridge.registerBoundItem(items, item(LIFE_SUPPORT, "Life Support Systems"));
        bridge.registerBoundItem(items, item(HEAT_SINKS, "Heat Sinks"));
        bridge.registerBoundItem(items, item(HYDRAULICS, "Integrated Hydraulics"));
        bridge.registerBoundItem(items, item(REACTION_WHEELS, "Reaction Wheels"));
        bridge.registerBoundItem(items, item(ENERGY_SHIELD, "Personal Energy Shield"));
        bridge.registerBoundItem(items, item(AQUAMASK, "AquaMask™"));
        bridge.registerBoundItem(items, item(AUXILIARY_GENERATOR, "Auxiliary Generator"));
        bridge.registerBoundItem(items, item(ELECTRONIC_SPRINGS, "Electronic Springs"));
        bridge.registerBoundItem(items, item(MINI_PISTONS, "Mini Pistons"));
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        ect(recipes, NANOFIBER_CUSHION, catalog, new String[] {
            "van:minecraft:feather",
            "war:reinforced_slimesteel",
            "van:minecraft:feather",
            "war:reinforced_slimesteel",
            "war:module_case",
            "war:reinforced_slimesteel",
            "van:minecraft:feather",
            "war:reinforced_slimesteel",
            "van:minecraft:feather",
        });
        ect(
                recipes,
                MINI_JETS,
                catalog,
                new String[] {
                    "war:osmium_superalloy",
                    "war:reinforced_slimesteel",
                    "war:osmium_superalloy",
                    "sf:steel_thruster",
                    "war:module_case",
                    "sf:steel_thruster",
                    "war:osmium_superalloy",
                    "war:reinforced_slimesteel",
                    "war:osmium_superalloy",
                });
        ect(
                recipes,
                LIFE_SUPPORT,
                catalog,
                new String[] {
                    "sf:essence_of_afterlife",
                    "war:slimesteel_ingot",
                    "sf:essence_of_afterlife",
                    "war:slimesteel_ingot",
                    "war:module_case",
                    "war:slimesteel_ingot",
                    "sf:essence_of_afterlife",
                    "war:slimesteel_ingot",
                    "sf:essence_of_afterlife",
                });
        ect(
                recipes,
                HEAT_SINKS,
                catalog,
                new String[] {
                    "van:minecraft:magma_cream",
                    "war:osmium_ingot",
                    "van:minecraft:magma_cream",
                    "war:osmium_ingot",
                    "war:module_case",
                    "war:osmium_ingot",
                    "van:minecraft:magma_cream",
                    "war:osmium_ingot",
                    "van:minecraft:magma_cream",
                });
        ect(
                recipes,
                HYDRAULICS,
                catalog,
                new String[] {
                    "sf:reinforced_plate",
                    "war:osmium_superalloy",
                    "sf:reinforced_plate",
                    "sf:bucket_of_fuel",
                    "war:module_case",
                    "sf:bucket_of_fuel",
                    "sf:reinforced_plate",
                    "war:osmium_superalloy",
                    "sf:reinforced_plate",
                });
        ect(
                recipes,
                REACTION_WHEELS,
                catalog,
                new String[] {
                    "sf:steel_plate",
                    "war:osmium_superalloy",
                    "sf:steel_plate",
                    "sf:steel_ingot",
                    "war:module_case",
                    "sf:steel_ingot",
                    "sf:steel_plate",
                    "war:osmium_superalloy",
                    "sf:steel_plate",
                });
        ect(
                recipes,
                ENERGY_SHIELD,
                catalog,
                new String[] {
                    "war:unpatentablium",
                    "war:osmium_superalloy",
                    "war:unpatentablium",
                    "war:power_suit_generator",
                    "war:module_case",
                    "war:power_suit_generator",
                    "war:energy_rectifier",
                    "war:segganesson",
                    "war:energy_rectifier",
                });
        ect(
                recipes,
                AQUAMASK,
                catalog,
                new String[] {
                    "van:minecraft:pufferfish",
                    "sf:cloth",
                    "van:minecraft:pufferfish",
                    "war:slimesteel_ingot",
                    "war:module_case",
                    "war:slimesteel_ingot",
                    "van:minecraft:pufferfish",
                    "sf:cloth",
                    "van:minecraft:pufferfish",
                });
        ect(
                recipes,
                AUXILIARY_GENERATOR,
                catalog,
                new String[] {
                    "war:osmium_superalloy",
                    "war:power_suit_generator",
                    "war:osmium_superalloy",
                    "war:segganesson",
                    "war:module_case",
                    "war:segganesson",
                    "war:osmium_superalloy",
                    "war:segganesson",
                    "war:osmium_superalloy",
                });
        ect(
                recipes,
                ELECTRONIC_SPRINGS,
                catalog,
                new String[] {
                    "war:reinforced_slimesteel",
                    "sf:advanced_circuit_board",
                    "war:reinforced_slimesteel",
                    "war:reinforced_slimesteel",
                    "war:module_case",
                    "war:reinforced_slimesteel",
                    "war:reinforced_slimesteel",
                    "sf:basic_circuit_board",
                    "war:reinforced_slimesteel",
                });
        ect(
                recipes,
                MINI_PISTONS,
                catalog,
                new String[] {
                    "war:reinforced_slimesteel",
                    "van:minecraft:piston",
                    "war:reinforced_slimesteel",
                    "war:reinforced_slimesteel",
                    "war:module_case",
                    "war:reinforced_slimesteel",
                    "war:reinforced_slimesteel",
                    "van:minecraft:piston",
                    "war:reinforced_slimesteel",
                });
    }

    private static SlimefunItemId warfareAlias(String shortName) {
        if ("reinforced_slimesteel".equals(shortName)) {
            return Components.REINFORCED_SLIMESTEEL_INGOT;
        }
        return SlimefunItemId.parse("slimefunwarfare:" + shortName);
    }

    private static void ect(RecipeRegistry recipes, SlimefunItemId result, IngredientCatalog catalog, String[] cells) {
        RecipeIngredient[] grid = new RecipeIngredient[9];
        for (int i = 0; i < 9; i++) {
            grid[i] = parse(catalog, cells[i]);
        }
        recipes.register(SlimefunRecipe.ofIngredients(result, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(grid)));
    }

    private static RecipeIngredient parse(IngredientCatalog catalog, String token) {
        if (token.equals("e")) {
            return RecipeIngredient.EMPTY_SLOT;
        }
        if (token.startsWith("van:")) {
            return RecipeIngredient.ofVanilla(token.substring(4), 1);
        }
        if (token.startsWith("sf:")) {
            SlimefunItemId id = SlimefunItemId.parse("slimefun:" + token.substring(3));
            return RecipeIngredient.ofSlimefun(
                    catalog.get(id).orElseThrow(() -> new IllegalStateException("missing " + id)).id());
        }
        if (token.startsWith("war:")) {
            return RecipeIngredient.ofSlimefun(warfareAlias(token.substring(4)));
        }
        throw new IllegalArgumentException(token);
    }
}