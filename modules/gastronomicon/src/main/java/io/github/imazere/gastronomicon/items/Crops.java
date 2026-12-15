package io.github.imazere.gastronomicon.items;

import java.util.Collections;
import java.util.List;
import java.util.Set;

import io.github.imazere.gastronomicon.crops.GastroCropCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Crops, seeds, saplings, mushrooms, fish, and raw meats (upstream raw ingredients). */
public final class Crops {
    public static final SlimefunItemId QUINOA = GastroIds.id("quinoa");
    public static final SlimefunItemId OATS = GastroIds.id("oats");
    public static final SlimefunItemId SOYBEANS = GastroIds.id("soybeans");
    public static final SlimefunItemId BARLEY = GastroIds.id("barley");
    public static final SlimefunItemId BARLEY_SEEDS = GastroIds.id("barley_seeds");
    public static final SlimefunItemId RYE = GastroIds.id("rye");
    public static final SlimefunItemId RYE_SEEDS = GastroIds.id("rye_seeds");
    public static final SlimefunItemId SORGHUM = GastroIds.id("sorghum");
    public static final SlimefunItemId SORGHUM_SEEDS = GastroIds.id("sorghum_seeds");
    public static final SlimefunItemId TURNIP = GastroIds.id("turnip");
    public static final SlimefunItemId TURNIP_SEEDS = GastroIds.id("turnip_seeds");
    public static final SlimefunItemId SQUASH = GastroIds.id("squash");
    public static final SlimefunItemId SQUASH_SEEDS = GastroIds.id("squash_seeds");
    public static final SlimefunItemId SQUASH_STEM = GastroIds.id("squash_stem");
    public static final SlimefunItemId CELERY = GastroIds.id("celery");
    public static final SlimefunItemId BOK_CHOY = GastroIds.id("bok_choy");
    public static final SlimefunItemId BOK_CHOY_SEEDS = GastroIds.id("bok_choy_seeds");
    public static final SlimefunItemId BROCCOLI = GastroIds.id("broccoli");
    public static final SlimefunItemId BROCCOLI_SEEDS = GastroIds.id("broccoli_seeds");
    public static final SlimefunItemId CUCUMBER = GastroIds.id("cucumber");
    public static final SlimefunItemId CUCUMBER_SEEDS = GastroIds.id("cucumber_seeds");
    public static final SlimefunItemId BASIL = GastroIds.id("basil");
    public static final SlimefunItemId BASIL_SEEDS = GastroIds.id("basil_seeds");
    public static final SlimefunItemId SPINACH = GastroIds.id("spinach");
    public static final SlimefunItemId SPINACH_SEEDS = GastroIds.id("spinach_seeds");
    public static final SlimefunItemId BRUSSLES_SPROUTS = GastroIds.id("brussles_sprouts");
    public static final SlimefunItemId MINT = GastroIds.id("mint");
    public static final SlimefunItemId MINT_SEEDS = GastroIds.id("mint_seeds");
    public static final SlimefunItemId CHILI_PEPPER = GastroIds.id("chili_pepper");
    public static final SlimefunItemId CHILI_PEPPER_SEEDS = GastroIds.id("chili_pepper_seeds");
    public static final SlimefunItemId PARSLEY = GastroIds.id("parsley");
    public static final SlimefunItemId PARSLEY_SEEDS = GastroIds.id("parsley_seeds");
    public static final SlimefunItemId CASSAVA = GastroIds.id("cassava");
    public static final SlimefunItemId LENTILS = GastroIds.id("lentils");
    public static final SlimefunItemId PEANUTS = GastroIds.id("peanuts");
    public static final SlimefunItemId BEANS = GastroIds.id("beans");
    public static final SlimefunItemId PEAS = GastroIds.id("peas");
    public static final SlimefunItemId ASPARAGUS = GastroIds.id("asparagus");
    public static final SlimefunItemId ASPARAGUS_SEEDS = GastroIds.id("asparagus_seeds");
    public static final SlimefunItemId GREEN_ONION = GastroIds.id("green_onion");
    public static final SlimefunItemId GREEN_ONION_SEEDS = GastroIds.id("green_onion_seeds");
    public static final SlimefunItemId CAULIFLOWER = GastroIds.id("cauliflower");
    public static final SlimefunItemId CAULIFLOWER_SEEDS = GastroIds.id("cauliflower_seeds");
    public static final SlimefunItemId AVOCADO = GastroIds.id("avocado");
    public static final SlimefunItemId AVOCADO_PIT = GastroIds.id("avocado_pit");
    public static final SlimefunItemId TURMERIC = GastroIds.id("turmeric");
    public static final SlimefunItemId CUMIN_SEEDS = GastroIds.id("cumin_seeds");
    public static final SlimefunItemId RED_BEANS = GastroIds.id("red_beans");
    public static final SlimefunItemId CANTALOUPE = GastroIds.id("cantaloupe");
    public static final SlimefunItemId CANTALOUPE_SEEDS = GastroIds.id("cantaloupe_seeds");
    public static final SlimefunItemId CANTALOUPE_STEM = GastroIds.id("cantaloupe_stem");
    public static final SlimefunItemId HONEYDEW_MELON = GastroIds.id("honeydew_melon");
    public static final SlimefunItemId HONEYDEW_MELON_SEEDS = GastroIds.id("honeydew_melon_seeds");
    public static final SlimefunItemId HONEYDEW_MELON_STEM = GastroIds.id("honeydew_melon_stem");
    public static final SlimefunItemId SESAME_SEEDS = GastroIds.id("sesame_seeds");
    public static final SlimefunItemId VANILLA_BEANS = GastroIds.id("vanilla_beans");
    public static final SlimefunItemId VANILLA_PLANT = GastroIds.id("vanilla_plant");
    public static final SlimefunItemId LYCHEE = GastroIds.id("lychee");
    public static final SlimefunItemId LYCHEE_SAPLING = GastroIds.id("lychee_sapling");
    public static final SlimefunItemId BANANA = GastroIds.id("banana");
    public static final SlimefunItemId BANANA_SAPLING = GastroIds.id("banana_sapling");
    public static final SlimefunItemId FIDDLEHEADS = GastroIds.id("fiddleheads");
    public static final SlimefunItemId TRUFFLE = GastroIds.id("truffle");
    public static final SlimefunItemId ENOKI_MUSHROOMS = GastroIds.id("enoki_mushrooms");
    public static final SlimefunItemId KING_OYSTER_MUSHROOM = GastroIds.id("king_oyster_mushroom");
    public static final SlimefunItemId BUTTON_MUSHROOM = GastroIds.id("button_mushroom");
    public static final SlimefunItemId CLAM = GastroIds.id("clam");
    public static final SlimefunItemId RAW_CHEVON = GastroIds.id("raw_chevon");
    public static final SlimefunItemId COOKED_CHEVON = GastroIds.id("cooked_chevon");
    public static final SlimefunItemId SALMON_ROE = GastroIds.id("salmon_roe");
    public static final SlimefunItemId GUARDIAN_FIN = GastroIds.id("guardian_fin");
    public static final SlimefunItemId RAW_SQUID = GastroIds.id("raw_squid");
    public static final SlimefunItemId COOKED_SQUID = GastroIds.id("cooked_squid");
    public static final SlimefunItemId RAW_MACKEREL = GastroIds.id("raw_mackerel");
    public static final SlimefunItemId COOKED_MACKEREL = GastroIds.id("cooked_mackerel");
    public static final SlimefunItemId RAW_EEL = GastroIds.id("raw_eel");
    public static final SlimefunItemId COOKED_EEL = GastroIds.id("cooked_eel");
    public static final SlimefunItemId RAW_TROUT = GastroIds.id("raw_trout");
    public static final SlimefunItemId COOKED_TROUT = GastroIds.id("cooked_trout");
    public static final SlimefunItemId RAW_BASS = GastroIds.id("raw_bass");
    public static final SlimefunItemId COOKED_BASS = GastroIds.id("cooked_bass");
    public static final SlimefunItemId RAW_CARP = GastroIds.id("raw_carp");
    public static final SlimefunItemId COOKED_CARP = GastroIds.id("cooked_carp");
    public static final SlimefunItemId RAW_PIKE = GastroIds.id("raw_pike");
    public static final SlimefunItemId COOKED_PIKE = GastroIds.id("cooked_pike");
    public static final SlimefunItemId RAW_TUNA = GastroIds.id("raw_tuna");
    public static final SlimefunItemId COOKED_TUNA = GastroIds.id("cooked_tuna");
    public static final SlimefunItemId SHRIMP = GastroIds.id("shrimp");
    public static final SlimefunItemId CRAB = GastroIds.id("crab");
    public static final SlimefunItemId RAW_TURKEY = GastroIds.id("raw_turkey");
    public static final SlimefunItemId COOKED_TURKEY = GastroIds.id("cooked_turkey");

    /** Crops used as {@code plantBlock} in worldgen — must be BoundBlocks. */
    public static final Set<SlimefunItemId> WORLDGEN_PLANT_BLOCKS = Set.of(
            QUINOA,
            OATS,
            SOYBEANS,
            BARLEY,
            RYE,
            SORGHUM,
            TURNIP,
            SQUASH,
            CELERY,
            BOK_CHOY,
            BROCCOLI,
            CUCUMBER,
            BASIL,
            SPINACH,
            MINT,
            CHILI_PEPPER,
            PARSLEY,
            LENTILS,
            PEANUTS,
            BEANS,
            PEAS,
            ASPARAGUS,
            GREEN_ONION,
            CAULIFLOWER,
            AVOCADO,
            TURMERIC,
            BRUSSLES_SPROUTS,
            CASSAVA,
            RED_BEANS,
            CANTALOUPE,
            HONEYDEW_MELON,
            VANILLA_BEANS,
            VANILLA_PLANT,
            LYCHEE,
            BANANA);

    private Crops() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        registerCrop(items, bridge, QUINOA, "Quinoa");
        registerCrop(items, bridge, OATS, "Oats");
        registerCrop(items, bridge, SOYBEANS, "Soybeans");
        registerCrop(items, bridge, BARLEY, "Barley");
        registerCrop(items, bridge, BARLEY_SEEDS, "Barley Seeds");
        registerCrop(items, bridge, RYE, "Rye");
        registerCrop(items, bridge, RYE_SEEDS, "Rye Seeds");
        registerCrop(items, bridge, SORGHUM, "Sorghum");
        registerCrop(items, bridge, SORGHUM_SEEDS, "Sorghum Seeds");
        registerCrop(items, bridge, TURNIP, "Turnip");
        registerCrop(items, bridge, TURNIP_SEEDS, "Turnip Seeds");
        registerCrop(items, bridge, SQUASH, "Squash");
        registerCrop(items, bridge, SQUASH_SEEDS, "Squash Seeds");
        registerCrop(items, bridge, SQUASH_STEM, "Squash Stem");
        registerCrop(items, bridge, CELERY, "Celery");
        registerCrop(items, bridge, BOK_CHOY, "Bok Choy");
        registerCrop(items, bridge, BOK_CHOY_SEEDS, "Bok Choy Seeds");
        registerCrop(items, bridge, BROCCOLI, "Broccoli");
        registerCrop(items, bridge, BROCCOLI_SEEDS, "Broccoli Seeds");
        registerCrop(items, bridge, CUCUMBER, "Cucumber");
        registerCrop(items, bridge, CUCUMBER_SEEDS, "Cucumber Seeds");
        registerCrop(items, bridge, BASIL, "Basil");
        registerCrop(items, bridge, BASIL_SEEDS, "Basil Seeds");
        registerCrop(items, bridge, SPINACH, "Spinach");
        registerCrop(items, bridge, SPINACH_SEEDS, "Spinach Seeds");
        registerCrop(items, bridge, BRUSSLES_SPROUTS, "Brussles Sprouts");
        registerCrop(items, bridge, MINT, "Mint");
        registerCrop(items, bridge, MINT_SEEDS, "Mint Seeds");
        registerCrop(items, bridge, CHILI_PEPPER, "Chili Pepper");
        registerCrop(items, bridge, CHILI_PEPPER_SEEDS, "Chili Pepper Seeds");
        registerCrop(items, bridge, PARSLEY, "Parsley");
        registerCrop(items, bridge, PARSLEY_SEEDS, "Parsley Seeds");
        registerCrop(items, bridge, CASSAVA, "Cassava");
        registerCrop(items, bridge, LENTILS, "Lentils");
        registerCrop(items, bridge, PEANUTS, "Peanuts");
        registerCrop(items, bridge, BEANS, "Beans");
        registerCrop(items, bridge, PEAS, "Peas");
        registerCrop(items, bridge, ASPARAGUS, "Asparagus");
        registerCrop(items, bridge, ASPARAGUS_SEEDS, "Asparagus Seeds");
        registerCrop(items, bridge, GREEN_ONION, "Green Onion");
        registerCrop(items, bridge, GREEN_ONION_SEEDS, "Green Onion Seeds");
        registerCrop(items, bridge, CAULIFLOWER, "Cauliflower");
        registerCrop(items, bridge, CAULIFLOWER_SEEDS, "Cauliflower Seeds");
        registerCrop(items, bridge, AVOCADO, "Avocado");
        registerCrop(items, bridge, AVOCADO_PIT, "Avocado Pit");
        registerCrop(items, bridge, TURMERIC, "Turmeric");
        registerCrop(items, bridge, CUMIN_SEEDS, "Cumin Seeds");
        registerCrop(items, bridge, RED_BEANS, "Red Beans");
        registerCrop(items, bridge, CANTALOUPE, "Cantaloupe");
        registerCrop(items, bridge, CANTALOUPE_SEEDS, "Cantaloupe Seeds");
        registerCrop(items, bridge, CANTALOUPE_STEM, "Cantaloupe Stem");
        registerCrop(items, bridge, HONEYDEW_MELON, "Honeydew Melon");
        registerCrop(items, bridge, HONEYDEW_MELON_SEEDS, "Honeydew Melon Seeds");
        registerCrop(items, bridge, HONEYDEW_MELON_STEM, "Honeydew Melon Stem");
        registerCrop(items, bridge, SESAME_SEEDS, "Sesame Seeds");
        registerCrop(items, bridge, VANILLA_BEANS, "Vanilla Beans");
        registerCrop(items, bridge, VANILLA_PLANT, "Vanilla Plant");
        registerCrop(items, bridge, LYCHEE, "Lychee");
        registerCrop(items, bridge, LYCHEE_SAPLING, "Lychee Sapling");
        registerCrop(items, bridge, BANANA, "Banana");
        registerCrop(items, bridge, BANANA_SAPLING, "Banana Sapling");
        registerCrop(items, bridge, FIDDLEHEADS, "Fiddleheads");
        registerCrop(items, bridge, TRUFFLE, "Truffle");
        registerCrop(items, bridge, ENOKI_MUSHROOMS, "Enoki Mushrooms");
        registerCrop(items, bridge, KING_OYSTER_MUSHROOM, "King Oyster Mushroom");
        registerCrop(items, bridge, BUTTON_MUSHROOM, "Button Mushroom");
        registerCrop(items, bridge, CLAM, "Clam");
        registerCrop(items, bridge, RAW_CHEVON, "Raw Chevon");
        registerCrop(items, bridge, COOKED_CHEVON, "Cooked Chevon");
        registerCrop(items, bridge, SALMON_ROE, "Salmon Roe");
        registerCrop(items, bridge, GUARDIAN_FIN, "Guardian Fin");
        registerCrop(items, bridge, RAW_SQUID, "Raw Squid");
        registerCrop(items, bridge, COOKED_SQUID, "Cooked Squid");
        registerCrop(items, bridge, RAW_MACKEREL, "Raw Mackerel");
        registerCrop(items, bridge, COOKED_MACKEREL, "Cooked Mackerel");
        registerCrop(items, bridge, RAW_EEL, "Raw Eel");
        registerCrop(items, bridge, COOKED_EEL, "Cooked Eel");
        registerCrop(items, bridge, RAW_TROUT, "Raw Trout");
        registerCrop(items, bridge, COOKED_TROUT, "Cooked Trout");
        registerCrop(items, bridge, RAW_BASS, "Raw Bass");
        registerCrop(items, bridge, COOKED_BASS, "Cooked Bass");
        registerCrop(items, bridge, RAW_CARP, "Raw Carp");
        registerCrop(items, bridge, COOKED_CARP, "Cooked Carp");
        registerCrop(items, bridge, RAW_PIKE, "Raw Pike");
        registerCrop(items, bridge, COOKED_PIKE, "Cooked Pike");
        registerCrop(items, bridge, RAW_TUNA, "Raw Tuna");
        registerCrop(items, bridge, COOKED_TUNA, "Cooked Tuna");
        registerCrop(items, bridge, SHRIMP, "Shrimp");
        registerCrop(items, bridge, CRAB, "Crab");
        registerCrop(items, bridge, RAW_TURKEY, "Raw Turkey");
        registerCrop(items, bridge, COOKED_TURKEY, "Cooked Turkey");
    }

    private static void registerCrop(
            ItemRegistry items, MinecraftItemBridge bridge, SlimefunItemId id, String name) {
        var item = GastroIds.item(id, name);
        if (WORLDGEN_PLANT_BLOCKS.contains(id) || GastroCropCatalog.EXTRA_PLANT_BLOCKS.contains(id)) {
            bridge.registerBoundBlock(items, item);
        } else {
            bridge.registerBoundItem(items, item);
        }
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(QUINOA, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(OATS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SOYBEANS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BARLEY, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BARLEY_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(RYE, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(RYE_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SORGHUM, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SORGHUM_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TURNIP, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TURNIP_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SQUASH, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SQUASH_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SQUASH_STEM, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CELERY, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BOK_CHOY, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BOK_CHOY_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BROCCOLI, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BROCCOLI_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CUCUMBER, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CUCUMBER_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BASIL, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BASIL_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SPINACH, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SPINACH_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BRUSSLES_SPROUTS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(MINT, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(MINT_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CHILI_PEPPER, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CHILI_PEPPER_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(PARSLEY, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(PARSLEY_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CASSAVA, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(LENTILS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(PEANUTS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BEANS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(PEAS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ASPARAGUS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ASPARAGUS_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(GREEN_ONION, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(GREEN_ONION_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CAULIFLOWER, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CAULIFLOWER_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(AVOCADO, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(AVOCADO_PIT, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TURMERIC, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CUMIN_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(RED_BEANS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CANTALOUPE, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CANTALOUPE_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CANTALOUPE_STEM, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(HONEYDEW_MELON, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(HONEYDEW_MELON_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(HONEYDEW_MELON_STEM, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SESAME_SEEDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(VANILLA_BEANS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(VANILLA_PLANT, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(LYCHEE, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(LYCHEE_SAPLING, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BANANA, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BANANA_SAPLING, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(FIDDLEHEADS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TRUFFLE, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ENOKI_MUSHROOMS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(KING_OYSTER_MUSHROOM, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BUTTON_MUSHROOM, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CLAM, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(RAW_CHEVON, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SALMON_ROE, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(GUARDIAN_FIN, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(RAW_SQUID, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(RAW_MACKEREL, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(RAW_EEL, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(RAW_TROUT, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(RAW_BASS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(RAW_CARP, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(RAW_PIKE, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(RAW_TUNA, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SHRIMP, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CRAB, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(RAW_TURKEY, RecipeType.NULL, Collections.emptyList()));
        registerMultiStoveCooking(recipes);
    }

    private static void registerMultiStoveCooking(RecipeRegistry recipes) {
        registerCook(recipes, RAW_CHEVON, COOKED_CHEVON);
        registerCook(recipes, RAW_SQUID, COOKED_SQUID);
        registerCook(recipes, RAW_MACKEREL, COOKED_MACKEREL);
        registerCook(recipes, RAW_EEL, COOKED_EEL);
        registerCook(recipes, RAW_TROUT, COOKED_TROUT);
        registerCook(recipes, RAW_BASS, COOKED_BASS);
        registerCook(recipes, RAW_CARP, COOKED_CARP);
        registerCook(recipes, RAW_PIKE, COOKED_PIKE);
        registerCook(recipes, RAW_TUNA, COOKED_TUNA);
        registerCook(recipes, RAW_TURKEY, COOKED_TURKEY);
    }

    private static void registerCook(RecipeRegistry recipes, SlimefunItemId raw, SlimefunItemId cooked) {
        recipes.register(new SlimefunRecipe(cooked, Machines.MULTI_STOVE_TYPE, List.of(raw)));
    }
}
