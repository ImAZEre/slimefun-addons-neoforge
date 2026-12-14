package io.github.imazere.foxymachines.items;

import io.github.imazere.foxymachines.items.Gear;
import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.foxymachines.items.Materials;
import io.github.imazere.foxymachines.items.Tools;
import io.github.imazere.foxymachines.machines.FoxyMachineRecipes;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Setup.java recipes the generator does not yet scrape from upstream class bodies. */
public final class FoxyUpstreamRecipeExtras {
    private FoxyUpstreamRecipeExtras() {}

    public static void register(RecipeRegistry recipes, IngredientCatalog catalog) {
        registerPortSlice(recipes, catalog);
        registerBasics(recipes, catalog);
        registerFrames(recipes, catalog);
        registerForgeUpgrades(recipes);
    }

    private static void registerPortSlice(RecipeRegistry recipes, IngredientCatalog catalog) {
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.HEAT_COIL,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.EMPTY_SLOT,
                cat(catalog, "heating_coil"),
                RecipeIngredient.EMPTY_SLOT,
                cat(catalog, "copper_wire"),
                cat(catalog, "heating_coil"),
                cat(catalog, "copper_wire"),
                RecipeIngredient.EMPTY_SLOT,
                cat(catalog, "copper_wire"),
                RecipeIngredient.EMPTY_SLOT));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.STABILITY_CRYSTAL,
                RecipeType.SMELTERY,
                RecipeIngredient.ofVanilla("minecraft:quartz"),
                RecipeIngredient.ofVanilla("minecraft:glass"),
                RecipeIngredient.ofVanilla("minecraft:amethyst_shard"),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.BOOSTED_INGOT,
                Machines.ELECTRIC_FURNACE_TYPE,
                cat(catalog, "lead_ingot"),
                cat(catalog, "copper_wire"),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT));
    }

    private static void registerBasics(RecipeRegistry recipes, IngredientCatalog catalog) {
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.MAGIC_LUMP_4,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                cat(catalog, "magic_lump_3"),
                cat(catalog, "magic_lump_3"),
                RecipeIngredient.EMPTY_SLOT,
                cat(catalog, "magic_lump_3"),
                cat(catalog, "magic_lump_3"),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.MAGIC_LUMP_5,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                sf(Materials.MAGIC_LUMP_4),
                sf(Materials.MAGIC_LUMP_4),
                RecipeIngredient.EMPTY_SLOT,
                sf(Materials.MAGIC_LUMP_4),
                sf(Materials.MAGIC_LUMP_4),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.REINFORCED_STRING,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:string"),
                cat(catalog, "reinforced_alloy_ingot"),
                RecipeIngredient.ofVanilla("minecraft:string"),
                cat(catalog, "reinforced_alloy_ingot"),
                RecipeIngredient.ofVanilla("minecraft:string"),
                cat(catalog, "reinforced_alloy_ingot"),
                RecipeIngredient.ofVanilla("minecraft:string"),
                cat(catalog, "reinforced_alloy_ingot"),
                RecipeIngredient.ofVanilla("minecraft:string")));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.STABILIZED_BLISTERING_BLOCK,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                cat(catalog, "hardened_metal_ingot"),
                cat(catalog, "reinforced_alloy_ingot"),
                cat(catalog, "hardened_metal_ingot"),
                cat(catalog, "reinforced_alloy_ingot"),
                cat(catalog, "blistering_ingot_3"),
                cat(catalog, "reinforced_alloy_ingot"),
                cat(catalog, "hardened_metal_ingot"),
                cat(catalog, "reinforced_alloy_ingot"),
                cat(catalog, "hardened_metal_ingot")));
        recipes.register(SlimefunRecipe.ofIngredients(
                Machines.FORCEFIELD_ENGINE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                sf(Materials.AQUATIC_NETHERITE_INGOT),
                cat(catalog, "electric_motor"),
                sf(Materials.AQUATIC_NETHERITE_INGOT),
                sf(Materials.DEMONIC_PLATE),
                sf(Materials.STABILIZED_BLISTERING_BLOCK),
                sf(Materials.DEMONIC_PLATE),
                sf(Materials.AQUATIC_NETHERITE_INGOT),
                cat(catalog, "electric_motor"),
                sf(Materials.AQUATIC_NETHERITE_INGOT)));
        recipes.register(SlimefunRecipe.ofIngredients(
                Machines.FORCEFIELD_STABILIZER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                sf(Materials.SWEET_INGOT),
                sf(Materials.DAMIENIUM),
                sf(Materials.SWEET_INGOT),
                sf(Materials.DAMIENIUM),
                sf(Materials.STABILIZED_BLISTERING_BLOCK),
                sf(Materials.DAMIENIUM),
                sf(Materials.STABILIZED_BLISTERING_BLOCK),
                sf(Materials.STABILIZED_BLISTERING_BLOCK),
                sf(Materials.STABILIZED_BLISTERING_BLOCK)));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.WIRELESS_TRANSMITTER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                cat(catalog, "redstone_alloy"),
                sf(Materials.DAMIENIUM),
                cat(catalog, "redstone_alloy"),
                sf(Materials.DAMIENIUM),
                cat(catalog, "electric_motor"),
                sf(Materials.DAMIENIUM),
                sf(Materials.DAMIENIUM),
                cat(catalog, "battery"),
                sf(Materials.DAMIENIUM)));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.NUCLEAR_SALT,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.EMPTY_SLOT,
                cat(catalog, "boosted_uranium"),
                RecipeIngredient.EMPTY_SLOT,
                cat(catalog, "boosted_uranium"),
                cat(catalog, "salt"),
                cat(catalog, "boosted_uranium"),
                RecipeIngredient.EMPTY_SLOT,
                cat(catalog, "boosted_uranium"),
                RecipeIngredient.EMPTY_SLOT));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.COMPRESSED_SPONGE,
                RecipeType.MACHINE,
                RecipeIngredient.ofVanilla("minecraft:sponge", 24),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.DEMONIC_INGOT,
                RecipeType.SMELTERY,
                cat(catalog, "lava_crystal"),
                cat(catalog, "blistering_ingot_3"),
                RecipeIngredient.ofVanilla("minecraft:ghast_tear"),
                cat(catalog, "reinforced_alloy_ingot"),
                cat(catalog, "necrotic_skull"),
                cat(catalog, "strange_nether_goo"),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.AQUATIC_NETHERITE_INGOT,
                RecipeType.SMELTERY,
                cat(catalog, "damascus_steel_ingot"),
                RecipeIngredient.ofVanilla("minecraft:netherite_ingot"),
                RecipeIngredient.ofVanilla("minecraft:prismarine_shard"),
                RecipeIngredient.ofVanilla("minecraft:prismarine_crystals"),
                RecipeIngredient.ofVanilla("minecraft:nautilus_shell"),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.DAMIENIUM,
                RecipeType.SMELTERY,
                cat(catalog, "damascus_steel_ingot"),
                cat(catalog, "gold_24k"),
                RecipeIngredient.ofVanilla("minecraft:gold_ingot"),
                cat(catalog, "hardened_metal_ingot"),
                cat(catalog, "corinthian_bronze_ingot"),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.SWEET_INGOT,
                RecipeType.SMELTERY,
                cat(catalog, "damascus_steel_ingot"),
                cat(catalog, "cobalt_ingot"),
                cat(catalog, "billon_ingot"),
                RecipeIngredient.ofVanilla("minecraft:honeycomb_block"),
                RecipeIngredient.ofVanilla("minecraft:sweet_berries"),
                RecipeIngredient.ofVanilla("minecraft:honey_block"),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.SWEETENED_SWEET_INGOT,
                RecipeType.SMELTERY,
                sf(Materials.SWEET_INGOT),
                cat(catalog, "damascus_steel_ingot"),
                cat(catalog, "cobalt_ingot"),
                RecipeIngredient.ofVanilla("minecraft:sweet_berries"),
                RecipeIngredient.ofVanilla("minecraft:sugar"),
                RecipeIngredient.ofVanilla("minecraft:honey_block"),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.DEMONIC_PLATE,
                RecipeType.MACHINE,
                sf(Materials.DEMONIC_INGOT, 8),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.BLOOD_INFUSED_SKULL,
                RecipeType.ANCIENT_ALTAR,
                sf(Materials.MAGIC_LUMP_4),
                sf(Materials.BLOOD),
                sf(Materials.MAGIC_LUMP_4),
                sf(Materials.BLOOD),
                sf(Materials.HUMAN_SKULL),
                sf(Materials.BLOOD),
                sf(Materials.MAGIC_LUMP_4),
                sf(Materials.BLOOD),
                sf(Materials.MAGIC_LUMP_4)));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.PURIFIED_BONE,
                RecipeType.ANCIENT_ALTAR,
                RecipeIngredient.ofVanilla("minecraft:blue_orchid"),
                RecipeIngredient.ofVanilla("minecraft:allium"),
                RecipeIngredient.ofVanilla("minecraft:oxeye_daisy"),
                RecipeIngredient.ofVanilla("minecraft:poppy"),
                sf(Materials.UNHOLY_WITHER_SKELETON_BONE),
                RecipeIngredient.ofVanilla("minecraft:red_tulip"),
                RecipeIngredient.ofVanilla("minecraft:lily_of_the_valley"),
                RecipeIngredient.ofVanilla("minecraft:pink_tulip"),
                RecipeIngredient.ofVanilla("minecraft:cornflower")));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.PURE_BONE_DUST,
                RecipeType.MACHINE,
                sf(Materials.PURIFIED_BONE, 6),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.BUCKET_OF_BLOOD,
                RecipeType.MAGIC_WORKBENCH,
                sf(Materials.BLOOD),
                sf(Materials.BLOOD),
                sf(Materials.BLOOD),
                sf(Materials.BLOOD),
                RecipeIngredient.ofVanilla("minecraft:bucket"),
                sf(Materials.BLOOD),
                sf(Materials.BLOOD),
                sf(Materials.BLOOD),
                sf(Materials.BLOOD)));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.PIXIE_DUST,
                RecipeType.GRIND_STONE,
                sf(Materials.PIXIE_QUEEN_HEART),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT));
        recipes.register(SlimefunRecipe.ofIngredients(
                Gear.HEALING_BOW,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.EMPTY_SLOT,
                cat(catalog, "synthetic_diamond"),
                sf(Materials.REINFORCED_STRING),
                cat(catalog, "synthetic_diamond"),
                cat(catalog, "essence_of_afterlife"),
                sf(Materials.REINFORCED_STRING),
                RecipeIngredient.EMPTY_SLOT,
                cat(catalog, "synthetic_diamond"),
                sf(Materials.REINFORCED_STRING)));
        recipes.register(SlimefunRecipe.ofIngredients(
                Tools.FILL_WAND,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                sf(Materials.AQUATIC_NETHERITE_INGOT),
                sf(Materials.WIRELESS_TRANSMITTER),
                sf(Materials.AQUATIC_NETHERITE_INGOT),
                sf(Materials.DEMONIC_PLATE),
                cat(catalog, "programmable_android_2"),
                sf(Materials.DEMONIC_PLATE),
                sf(Materials.SWEETENED_SWEET_INGOT),
                sf(Materials.WIRELESS_TRANSMITTER),
                sf(Materials.SWEETENED_SWEET_INGOT)));
        recipes.register(
                new io.github.imazere.slimefun.api.recipe.SlimefunRecipe(
                        Materials.POSEIDONS_BLESSING, RecipeType.NULL, java.util.List.of()));
        recipes.register(
                new io.github.imazere.slimefun.api.recipe.SlimefunRecipe(
                        Materials.CURSED_SHARD, RecipeType.ANCIENT_ALTAR, java.util.List.of(Materials.BLOOD)));
        recipes.register(
                new io.github.imazere.slimefun.api.recipe.SlimefunRecipe(
                        Materials.CELESTIAL_SHARD,
                        RecipeType.ANCIENT_ALTAR,
                        java.util.List.of(Materials.POSEIDONS_BLESSING)));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.VILE_SEEDS,
                RecipeType.GRIND_STONE,
                sf(Materials.VILE_PUMPKIN),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT));
        recipes.register(SlimefunRecipe.ofIngredients(
                Tools.SPONGE_WAND,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                sf(Materials.COMPRESSED_SPONGE),
                sf(Tools.POSITION_SELECTOR),
                sf(Materials.AQUATIC_NETHERITE_INGOT),
                sf(Materials.COMPRESSED_SPONGE),
                sf(Materials.WIRELESS_TRANSMITTER),
                sf(Materials.COMPRESSED_SPONGE),
                sf(Materials.SWEETENED_SWEET_INGOT),
                sf(Materials.WIRELESS_TRANSMITTER),
                sf(Materials.COMPRESSED_SPONGE)));
    }

    private static void registerFrames(RecipeRegistry recipes, IngredientCatalog catalog) {
        recipes.register(SlimefunRecipe.ofIngredients(
                Gear.HELMET_FRAME,
                RecipeType.ARMOR_FORGE,
                sf(Materials.AQUATIC_NETHERITE_INGOT),
                sf(Materials.AQUATIC_NETHERITE_INGOT),
                sf(Materials.AQUATIC_NETHERITE_INGOT),
                sf(Materials.AQUATIC_NETHERITE_INGOT),
                RecipeIngredient.EMPTY_SLOT,
                sf(Materials.AQUATIC_NETHERITE_INGOT),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT));
        recipes.register(SlimefunRecipe.ofIngredients(
                Gear.RESISTANT_CHESTPLATE_FRAME,
                RecipeType.ARMOR_FORGE,
                sf(Materials.DAMIENIUM),
                RecipeIngredient.EMPTY_SLOT,
                sf(Materials.DAMIENIUM),
                sf(Materials.DEMONIC_INGOT),
                sf(Materials.DEMONIC_INGOT),
                sf(Materials.DEMONIC_INGOT),
                sf(Materials.DEMONIC_INGOT),
                sf(Materials.DEMONIC_INGOT),
                sf(Materials.DEMONIC_INGOT)));
        recipes.register(SlimefunRecipe.ofIngredients(
                Gear.FIERY_LEGGINGS_FRAME,
                RecipeType.ARMOR_FORGE,
                sf(Materials.DEMONIC_INGOT),
                sf(Materials.DAMIENIUM),
                sf(Materials.DEMONIC_INGOT),
                sf(Materials.DEMONIC_INGOT),
                RecipeIngredient.EMPTY_SLOT,
                sf(Materials.DEMONIC_INGOT),
                sf(Materials.DAMIENIUM),
                RecipeIngredient.EMPTY_SLOT,
                sf(Materials.DAMIENIUM)));
        recipes.register(SlimefunRecipe.ofIngredients(
                Gear.LIGHT_BOOTS_FRAME,
                RecipeType.ARMOR_FORGE,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                sf(Materials.SWEETENED_SWEET_INGOT),
                RecipeIngredient.EMPTY_SLOT,
                sf(Materials.SWEETENED_SWEET_INGOT),
                sf(Materials.DAMIENIUM),
                RecipeIngredient.EMPTY_SLOT,
                sf(Materials.DAMIENIUM)));
    }

    private static void registerForgeUpgrades(RecipeRegistry recipes) {
        for (var menuRecipe : FoxyMachineRecipes.improvementForgeRecipes()) {
            if (menuRecipe.outputs().isEmpty()) {
                continue;
            }
            LogicalItemStack out = menuRecipe.outputs().get(0);
            if (out.slimefunId().isEmpty()) {
                continue;
            }
            if (out.slimefunId().get().equals(Gear.ELUCIDATOR)) {
                continue;
            }
            var inputs = menuRecipe.inputs();
            if (inputs.size() == 2) {
                recipes.register(SlimefunRecipe.ofIngredients(
                        out.slimefunId().get(),
                        Machines.IMPROVEMENT_FORGE_TYPE,
                        inputs.get(0),
                        inputs.get(1)));
            }
        }
    }

    private static RecipeIngredient sf(io.github.imazere.slimefun.api.item.SlimefunItemId id) {
        return RecipeIngredient.ofSlimefun(id);
    }

    private static RecipeIngredient sf(io.github.imazere.slimefun.api.item.SlimefunItemId id, int count) {
        return RecipeIngredient.ofSlimefun(id, count);
    }

    private static RecipeIngredient cat(IngredientCatalog catalog, String path) {
        return RecipeIngredient.ofSlimefun(
                catalog.get(
                                io.github.imazere.slimefun.api.item.SlimefunItemId.parse(
                                        "slimefun:" + FoxyCatalogPaths.resolve(path)))
                        .orElseThrow()
                        .id());
    }
}