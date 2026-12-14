package io.github.imazere.fnamplifications.machines;

import java.util.ArrayList;
import java.util.List;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.items.Materials;
import io.github.imazere.fnamplifications.items.Machines;
import io.github.imazere.fnamplifications.items.UpstreamFnDeepen;
import io.github.imazere.fnamplifications.items.UpstreamFnMaterials;
import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Runtime machine recipe maps + {@link ProcessingConsumerLogic} recipe types. */
public final class FnMachineRecipes {
    public static final RecipeType FN_SCRAP_RECYCLE =
            new RecipeType(FNAmplifications.MOD_ID, "fn_scrap_recycle");
    public static final RecipeType FN_ASSEMBLY = new RecipeType(FNAmplifications.MOD_ID, "fn_assembly");
    public static final RecipeType FN_COMPRESSOR = new RecipeType(FNAmplifications.MOD_ID, "fn_compressor");
    public static final RecipeType FN_CONDENSER = new RecipeType(FNAmplifications.MOD_ID, "fn_condenser");
    public static final RecipeType FN_RECYCLER = new RecipeType(FNAmplifications.MOD_ID, "fn_recycler");
    public static final RecipeType FN_TRANSFORMER = new RecipeType(FNAmplifications.MOD_ID, "fn_transformer");
    public static final RecipeType FN_DOWNGRADER = new RecipeType(FNAmplifications.MOD_ID, "fn_downgrader");
    public static final RecipeType FN_GEM_BIND = new RecipeType(FNAmplifications.MOD_ID, "fn_gem_bind");
    public static final RecipeType FN_MAGIC_ALTAR = new RecipeType(FNAmplifications.MOD_ID, "fn_magic_altar");
    public static final RecipeType FN_STICK_ALTAR = new RecipeType(FNAmplifications.MOD_ID, "fn_stick_altar");
    public static final RecipeType FN_JUKEBOX = new RecipeType(FNAmplifications.MOD_ID, "fn_jukebox");

    private FnMachineRecipes() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(FN_SCRAP_RECYCLE);
        recipes.registerType(FN_ASSEMBLY);
        recipes.registerType(FN_COMPRESSOR);
        recipes.registerType(FN_CONDENSER);
        recipes.registerType(FN_RECYCLER);
        recipes.registerType(FN_TRANSFORMER);
        recipes.registerType(FN_DOWNGRADER);
        recipes.registerType(FN_GEM_BIND);
        recipes.registerType(FN_MAGIC_ALTAR);
        recipes.registerType(FN_STICK_ALTAR);
        recipes.registerType(FN_JUKEBOX);
    }

    public static void registerProcessingRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        recipes.register(new SlimefunRecipe(
                UpstreamFnMaterials.FN_MACHINERY_MACHINE_PART_SCRAP,
                FN_SCRAP_RECYCLE,
                List.of(UpstreamFnMaterials.FN_METAL_SCRAPS)));
        recipes.register(new SlimefunRecipe(
                Materials.METAL_SCRAP,
                Machines.SCRAP_RECYCLE_TYPE,
                List.of(Materials.SCRAP)));
        recipes.register(new SlimefunRecipe(
                UpstreamFnMaterials.FN_MACHINERY_MACHINE_PART,
                FN_ASSEMBLY,
                List.of(UpstreamFnMaterials.FN_MACHINERY_MACHINE_PART_SCRAP, motor)));
        recipes.register(new SlimefunRecipe(
                Materials.AMPLIFIER_CHIP,
                Machines.AMPLIFIER_TYPE,
                List.of(Materials.METAL_SCRAP, motor)));
        recipes.register(new SlimefunRecipe(
                UpstreamFnMaterials.FN_MACHINERY_COMPONENT_PART,
                FN_ASSEMBLY,
                List.of(UpstreamFnMaterials.FN_MACHINERY_MACHINE_PART)));
        recipes.register(new SlimefunRecipe(
                UpstreamFnResidual.FN_MACHINERY_COMPRESSOR_PART,
                FN_ASSEMBLY,
                List.of(UpstreamFnMaterials.FN_MACHINERY_MACHINE_PART, motor)));
    }

    public static List<FnMachineRecipe> compressorRecipes(IngredientCatalog catalog) {
        SlimefunItemId aluminum = catalogId(catalog, "aluminum_ingot");
        List<FnMachineRecipe> list = new ArrayList<>();
        list.add(recipe(
                RecipeIngredient.ofSlimefun(aluminum, 4),
                LogicalItemStack.ofVanilla("minecraft:iron_block", 1)));
        list.add(recipe(
                RecipeIngredient.ofVanilla("minecraft:cobblestone", 4),
                LogicalItemStack.ofVanilla("minecraft:stone", 1)));
        return list;
    }

    public static List<FnMachineRecipe> condenserRecipes(IngredientCatalog catalog) {
        SlimefunItemId goldDust = catalogId(catalog, "gold_dust");
        return List.of(recipe(
                RecipeIngredient.ofSlimefun(goldDust, 1),
                LogicalItemStack.ofVanilla("minecraft:gold_ingot", 1)));
    }

    public static List<FnMachineRecipe> recyclerRecipes() {
        return List.of(
                recipe(
                        RecipeIngredient.ofSlimefun(UpstreamFnMaterials.FN_MACHINERY_MACHINE_PART, 1),
                        LogicalItemStack.ofSlimefun(UpstreamFnMaterials.FN_METAL_SCRAPS, 2)),
                recipe(
                        RecipeIngredient.ofSlimefun(UpstreamFnMaterials.FN_MACHINERY_GEAR_PART, 1),
                        LogicalItemStack.ofSlimefun(UpstreamFnMaterials.FN_METAL_SCRAPS, 1)));
    }

    public static List<FnMachineRecipe> transformerRecipes(IngredientCatalog catalog) {
        SlimefunItemId copper = catalogId(catalog, "copper_ingot");
        SlimefunItemId zinc = catalogId(catalog, "zinc_ingot");
        return List.of(recipe(
                RecipeIngredient.ofSlimefun(copper, 1),
                LogicalItemStack.ofSlimefun(zinc, 1)));
    }

    public static List<FnMachineRecipe> downgraderRecipes() {
        return List.of(recipe(
                RecipeIngredient.ofSlimefun(UpstreamFnMaterials.FN_MACHINERY_HIGHTECH_MACHINE_BLOCK, 1),
                LogicalItemStack.ofSlimefun(UpstreamFnMaterials.FN_MACHINERY_BASIC_MACHINE_BLOCK, 1)));
    }

    public static List<FnMachineRecipe> gemAltarRecipes(IngredientCatalog catalog) {
        SlimefunItemId blankRune = catalogId(catalog, "blank_rune");
        List<FnMachineRecipe> list = new ArrayList<>();
        for (SlimefunItemId gem : combatGemIds()) {
            list.add(recipe(
                    List.of(
                            RecipeIngredient.ofSlimefun(gem, 1),
                            RecipeIngredient.ofSlimefun(blankRune, 1)),
                    LogicalItemStack.ofSlimefun(gem, 1)));
        }
        return list;
    }

    public static List<FnMachineRecipe> gemUpgraderRecipes() {
        List<FnMachineRecipe> list = new ArrayList<>();
        for (SlimefunItemId gem : combatGemIds()) {
            list.add(recipe(
                    List.of(
                            RecipeIngredient.ofSlimefun(gem, 1),
                            RecipeIngredient.ofSlimefun(UpstreamFnDeepen.FN_GEM_UPGRADES_DISPLAY_ITEM, 1)),
                    LogicalItemStack.ofSlimefun(gem, 1)));
        }
        return list;
    }

    public static List<FnMachineRecipe> gemDowngraderRecipes() {
        List<FnMachineRecipe> list = new ArrayList<>();
        for (SlimefunItemId gem : combatGemIds()) {
            list.add(recipe(
                    List.of(RecipeIngredient.ofSlimefun(gem, 1)),
                    LogicalItemStack.ofSlimefun(UpstreamFnDeepen.FN_GEM_DOWNGRADE_DISPLAY_ITEM, 1)));
        }
        return list;
    }

    private static List<SlimefunItemId> combatGemIds() {
        return UpstreamFnDeepen.allGemIds().stream()
                .filter(id -> !id.path().contains("display"))
                .toList();
    }

    public static List<FnMachineRecipe> magicAltarRecipes(IngredientCatalog catalog) {
        SlimefunItemId blankRune = catalogId(catalog, "blank_rune");
        List<FnMachineRecipe> list = new ArrayList<>();
        for (SlimefunItemId rune : UpstreamFnDeepen.allRuneIds()) {
            list.add(recipe(List.of(RecipeIngredient.ofSlimefun(blankRune, 2)), LogicalItemStack.ofSlimefun(rune, 1)));
        }
        return list;
    }

    public static List<FnMachineRecipe> stickAltarRecipes(IngredientCatalog catalog) {
        SlimefunItemId blankRune = catalogId(catalog, "blank_rune");
        List<FnMachineRecipe> list = new ArrayList<>();
        for (SlimefunItemId stick : UpstreamFnResidual.allMysteryStickIds()) {
            list.add(recipe(
                    List.of(RecipeIngredient.ofSlimefun(blankRune, 1)),
                    LogicalItemStack.ofSlimefun(stick, 1)));
        }
        return list;
    }

    public static List<FnMachineRecipe> jukeboxRecipes() {
        return List.of(recipe(
                RecipeIngredient.ofVanilla("minecraft:music_disc_13", 1),
                LogicalItemStack.ofVanilla("minecraft:music_disc_13", 1)));
    }

    public static LogicalItemStack materialGeneratorOutput(SlimefunItemId id) {
        String path = id.path();
        if (path.contains("dirt")) {
            return LogicalItemStack.ofVanilla("minecraft:dirt", 1);
        }
        if (path.contains("clay")) {
            return LogicalItemStack.ofVanilla("minecraft:clay", 1);
        }
        if (path.contains("bone")) {
            return LogicalItemStack.ofVanilla("minecraft:bone", 1);
        }
        if (path.contains("quartz")) {
            return LogicalItemStack.ofVanilla("minecraft:quartz", 1);
        }
        if (path.contains("terracotta")) {
            return LogicalItemStack.ofVanilla("minecraft:terracotta", 1);
        }
        if (path.contains("warped")) {
            return LogicalItemStack.ofVanilla("minecraft:warped_stem", 1);
        }
        if (path.contains("honeycomb")) {
            return LogicalItemStack.ofVanilla("minecraft:honeycomb", 1);
        }
        if (path.contains("amethyst")) {
            return LogicalItemStack.ofVanilla("minecraft:amethyst_shard", 1);
        }
        if (path.contains("diamond")) {
            return LogicalItemStack.ofVanilla("minecraft:diamond", 1);
        }
        if (path.contains("emerald")) {
            return LogicalItemStack.ofVanilla("minecraft:emerald", 1);
        }
        return LogicalItemStack.ofVanilla("minecraft:cobblestone", 1);
    }

    private static FnMachineRecipe recipe(List<RecipeIngredient> inputs, LogicalItemStack output) {
        return new FnMachineRecipe(inputs, output);
    }

    private static FnMachineRecipe recipe(RecipeIngredient single, LogicalItemStack output) {
        return new FnMachineRecipe(List.of(single), output);
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }
}