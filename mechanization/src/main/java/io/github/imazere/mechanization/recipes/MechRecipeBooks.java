package io.github.imazere.mechanization.recipes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import io.github.imazere.mechanization.items.Materials;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/**
 * Datapack-aligned processing tables for alloy furnace / arc furnace / grinder (plus casting /
 * centrifuge books sharing the same shape).
 *
 * <p>Upstream alloy recipes consume molten tanks + solids. Here solid/raw proxies use registered
 * Mechanization material ids so guide / machine consumers resolve outputs without inventing
 * never-registered fluid item ids.
 */
public final class MechRecipeBooks {
    public static final RecipeType ALLOY_FURNACE = new RecipeType("mechanization", "alloy_furnace");
    public static final RecipeType ARC_FURNACE = new RecipeType("mechanization", "arc_furnace");
    public static final RecipeType GRINDER = new RecipeType("mechanization", "grinder");
    public static final RecipeType CASTING_BASIN = new RecipeType("mechanization", "casting_basin");
    public static final RecipeType CENTRIFUGE = new RecipeType("mechanization", "centrifuge");

    private final Map<String, List<MechMachineRecipe>> books = new LinkedHashMap<>();

    private MechRecipeBooks() {}

    public static MechRecipeBooks create() {
        MechRecipeBooks books = new MechRecipeBooks();
        books.seedAlloy();
        books.seedArc();
        books.seedGrinder();
        books.seedCasting();
        books.seedCentrifuge();
        return books;
    }

    public List<MechMachineRecipe> alloy() {
        return book("alloy");
    }

    public List<MechMachineRecipe> arc() {
        return book("arc");
    }

    public List<MechMachineRecipe> grinder() {
        return book("grinder");
    }

    public List<MechMachineRecipe> casting() {
        return book("casting");
    }

    public List<MechMachineRecipe> centrifuge() {
        return book("centrifuge");
    }

    public Optional<MechMachineRecipe> find(String book, SlimefunItemId primaryInput) {
        Objects.requireNonNull(book, "book");
        Objects.requireNonNull(primaryInput, "primaryInput");
        for (MechMachineRecipe recipe : book(book)) {
            if (recipe.inputs().get(0).equals(primaryInput)) {
                return Optional.of(recipe);
            }
        }
        return Optional.empty();
    }

    public int recipeCount() {
        int n = 0;
        for (List<MechMachineRecipe> recipes : books.values()) {
            n += recipes.size();
        }
        return n;
    }

    /** Mirrors book entries into the core {@link RecipeRegistry} under typed {@link RecipeType}s. */
    public void registerInto(RecipeRegistry recipes) {
        Objects.requireNonNull(recipes, "recipes");
        recipes.registerType(ALLOY_FURNACE);
        recipes.registerType(ARC_FURNACE);
        recipes.registerType(GRINDER);
        recipes.registerType(CASTING_BASIN);
        recipes.registerType(CENTRIFUGE);
        for (MechMachineRecipe recipe : alloy()) {
            recipes.register(new SlimefunRecipe(recipe.output(), ALLOY_FURNACE, recipe.inputs()));
        }
        for (MechMachineRecipe recipe : arc()) {
            recipes.register(new SlimefunRecipe(recipe.output(), ARC_FURNACE, recipe.inputs()));
        }
        for (MechMachineRecipe recipe : grinder()) {
            recipes.register(new SlimefunRecipe(recipe.output(), GRINDER, recipe.inputs()));
        }
        for (MechMachineRecipe recipe : casting()) {
            recipes.register(new SlimefunRecipe(recipe.output(), CASTING_BASIN, recipe.inputs()));
        }
        for (MechMachineRecipe recipe : centrifuge()) {
            recipes.register(new SlimefunRecipe(recipe.output(), CENTRIFUGE, recipe.inputs()));
        }
    }

    private List<MechMachineRecipe> book(String key) {
        return Collections.unmodifiableList(books.getOrDefault(key, List.of()));
    }

    private void add(String book, MechMachineRecipe recipe) {
        books.computeIfAbsent(book, ignored -> new ArrayList<>()).add(recipe);
    }

    private void seedAlloy() {
        add("alloy", recipe("steel", List.of(Materials.IRON_PLATE, Materials.COAL_PLATE), Materials.STEEL_INGOT, 20));
        add(
                "alloy",
                recipe(
                        "conductive_alloy",
                        List.of(Materials.COPPER_PLATE, Materials.GOLD_PLATE, Materials.REDSTONE_PLATE),
                        Materials.CONDUCTIVE_INGOT,
                        30));
        add(
                "alloy",
                recipe(
                        "structural_alloy",
                        List.of(Materials.IRON_PLATE, Materials.TIN_INGOT, Materials.TITANIUM_INGOT),
                        Materials.STRUCTURAL_INGOT,
                        30));
        add(
                "alloy",
                recipe(
                        "reinforced_structural_alloy",
                        List.of(Materials.STRUCTURAL_INGOT, Materials.DIAMOND_PLATE),
                        Materials.REINFORCED_STRUCTURAL_INGOT,
                        40));
        add(
                "alloy",
                recipe(
                        "titanium_steel",
                        List.of(Materials.STEEL_INGOT, Materials.TITANIUM_INGOT),
                        Materials.TITANIUM_STEEL_INGOT,
                        30));
        add(
                "alloy",
                recipe(
                        "super_conductive_alloy",
                        List.of(Materials.CONDUCTIVE_INGOT, Materials.DIAMOND_PLATE),
                        Materials.SUPER_CONDUCTIVE_INGOT,
                        40));
        add(
                "alloy",
                recipe(
                        "nether_alloy",
                        List.of(Materials.NETHER_ALLOY_RAW, Materials.GOLD_PLATE),
                        Materials.NETHER_ALLOY_INGOT,
                        40));
        add(
                "alloy",
                recipe(
                        "ender_alloy",
                        List.of(Materials.ENDER_ALLOY_RAW, Materials.DIAMOND_PLATE),
                        Materials.ENDER_ALLOY_INGOT,
                        40));
        add(
                "alloy",
                recipe(
                        "crystal_composite",
                        List.of(Materials.QUARTZ_PLATE, Materials.AMETHYST_PLATE, Materials.DIAMOND_PLATE),
                        Materials.CRYSTAL_COMPOSITE,
                        40));
    }

    private void seedArc() {
        add("arc", recipe("tin_ingot", List.of(Materials.TIN_RAW), Materials.TIN_INGOT, 15));
        add("arc", recipe("titanium_ingot", List.of(Materials.TITANIUM_RAW), Materials.TITANIUM_INGOT, 20));
        add("arc", recipe("steel_plate", List.of(Materials.STEEL_INGOT), Materials.STEEL_PLATE, 15));
        add("arc", recipe("copper_plate", List.of(Materials.COPPER_ROD), Materials.COPPER_PLATE, 15));
        add("arc", recipe("iron_rod", List.of(Materials.IRON_PLATE), Materials.IRON_ROD, 15));
        add("arc", recipe("titanium_plate", List.of(Materials.TITANIUM_INGOT), Materials.TITANIUM_PLATE, 20));
    }

    private void seedGrinder() {
        add("grinder", recipe("tin_raw", List.of(Materials.TIN_ORE), Materials.TIN_RAW, 15));
        add("grinder", recipe("titanium_raw", List.of(Materials.TITANIUM_ORE), Materials.TITANIUM_RAW, 20));
        add("grinder", recipe("uranium_raw", List.of(Materials.URANIUM_ORE), Materials.URANIUM_RAW, 20));
        add("grinder", recipe("tin_raw_ds", List.of(Materials.TIN_ORE_DEEPSLATE), Materials.TIN_RAW, 15));
        add(
                "grinder",
                recipe("titanium_raw_ds", List.of(Materials.TITANIUM_ORE_DEEPSLATE), Materials.TITANIUM_RAW, 20));
        add(
                "grinder",
                recipe("uranium_raw_ds", List.of(Materials.URANIUM_ORE_DEEPSLATE), Materials.URANIUM_RAW, 20));
    }

    private void seedCasting() {
        add("casting", recipe("steel_ingot", List.of(Materials.STEEL_RAW), Materials.STEEL_INGOT, 15));
        add("casting", recipe("tin_ingot", List.of(Materials.TIN_RAW), Materials.TIN_INGOT, 15));
        add("casting", recipe("titanium_ingot", List.of(Materials.TITANIUM_RAW), Materials.TITANIUM_INGOT, 20));
    }

    private void seedCentrifuge() {
        add("centrifuge", recipe("uranium", List.of(Materials.URANIUM_RAW), Materials.URANIUM_INGOT, 40));
        add(
                "centrifuge",
                recipe("plutonium", List.of(Materials.URANIUM_INGOT), Materials.PLUTONIUM_INGOT, 60));
    }

    private static MechMachineRecipe recipe(
            String id, List<SlimefunItemId> inputs, SlimefunItemId output, int ticks) {
        return new MechMachineRecipe(id, inputs, output, ticks);
    }
}
