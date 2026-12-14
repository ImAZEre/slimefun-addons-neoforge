package io.github.imazere.gastronomicon.items;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Gastronomicon workstation tools and sickles (upstream ItemSetup recipes). */
public final class Tools {
    public static final SlimefunItemId ROLLING_PIN = GastroIds.id("rolling_pin");
    public static final SlimefunItemId BLENDER = GastroIds.id("blender");
    public static final SlimefunItemId MORTAR_AND_PESTLE = GastroIds.id("mortar_and_pestle");
    public static final SlimefunItemId PEELER = GastroIds.id("peeler");
    public static final SlimefunItemId WHISK = GastroIds.id("whisk");
    public static final SlimefunItemId DISTILLATION_CHAMBER = GastroIds.id("distillation_chamber");
    public static final SlimefunItemId BAKING_TRAY = GastroIds.id("baking_tray");
    public static final SlimefunItemId FRYING_PAN = GastroIds.id("frying_pan");
    public static final SlimefunItemId STEEL_POT = GastroIds.id("steel_pot");
    public static final SlimefunItemId STEEL_BOWL = GastroIds.id("steel_bowl");
    public static final SlimefunItemId STEEL_WIRE = GastroIds.id("steel_wire");
    public static final SlimefunItemId STEEL_SPRING = GastroIds.id("steel_spring");
    public static final SlimefunItemId CRAB_TRAP = GastroIds.id("crab_trap");
    public static final SlimefunItemId CHEFS_HAT = GastroIds.id("chefs_hat");
    public static final SlimefunItemId WOODEN_SICKLE = GastroIds.id("wooden_sickle");
    public static final SlimefunItemId STEEL_SICKLE = GastroIds.id("steel_sickle");
    public static final SlimefunItemId REINFORCED_SICKLE = GastroIds.id("reinforced_sickle");

    private Tools() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, GastroIds.item(ROLLING_PIN, "Rolling Pin"));
        bridge.registerBoundItem(items, GastroIds.item(BLENDER, "Blender"));
        bridge.registerBoundItem(items, GastroIds.item(MORTAR_AND_PESTLE, "Mortar and Pestle"));
        bridge.registerBoundItem(items, GastroIds.item(PEELER, "Peeler"));
        bridge.registerBoundItem(items, GastroIds.item(WHISK, "Whisk"));
        bridge.registerBoundItem(items, GastroIds.item(DISTILLATION_CHAMBER, "Distillation Chamber"));
        bridge.registerBoundItem(items, GastroIds.item(BAKING_TRAY, "Baking Tray"));
        bridge.registerBoundItem(items, GastroIds.item(FRYING_PAN, "Frying Pan"));
        bridge.registerBoundItem(items, GastroIds.item(STEEL_POT, "Steel Pot"));
        bridge.registerBoundItem(items, GastroIds.item(STEEL_BOWL, "Steel Bowl"));
        bridge.registerBoundItem(items, GastroIds.item(STEEL_WIRE, "Steel Wire"));
        bridge.registerBoundItem(items, GastroIds.item(STEEL_SPRING, "Steel Spring"));
        bridge.registerBoundItem(items, GastroIds.item(CRAB_TRAP, "Crab Trap"));
        bridge.registerBoundItem(items, GastroIds.item(CHEFS_HAT, "Chef's Hat"));
        bridge.registerBoundItem(items, GastroIds.item(WOODEN_SICKLE, "Wooden Sickle"));
        bridge.registerBoundItem(items, GastroIds.item(STEEL_SICKLE, "Steel Sickle"));
        bridge.registerBoundItem(items, GastroIds.item(REINFORCED_SICKLE, "Reinforced Sickle"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        GastroCraftGrid.registerEct(
                recipes,
                ROLLING_PIN,
                null,
                null,
                null,
                v("stick"),
                v("stick"),
                v("stick"),
                null,
                null,
                null);
        GastroCraftGrid.registerEct(
                recipes,
                BLENDER,
                null,
                sf(GastroCrossAddonIds.ELECTRIC_MOTOR),
                null,
                null,
                v("iron_bars"),
                null,
                null,
                v("bucket"),
                null);
        GastroCraftGrid.registerEct(
                recipes,
                MORTAR_AND_PESTLE,
                null,
                null,
                null,
                null,
                sf(GastroCrossAddonIds.STEEL_INGOT),
                null,
                null,
                v("bowl"),
                null);
        GastroCraftGrid.registerEct(
                recipes,
                PEELER,
                null,
                v("iron_nugget"),
                null,
                null,
                v("iron_nugget"),
                null,
                null,
                v("stick"),
                null);
        GastroCraftGrid.registerEct(
                recipes,
                WHISK,
                null,
                sf(STEEL_WIRE),
                null,
                null,
                sf(STEEL_WIRE),
                null,
                null,
                v("stick"),
                null);
        GastroCraftGrid.registerEct(
                recipes,
                DISTILLATION_CHAMBER,
                sf(GastroCrossAddonIds.STEEL_PLATE),
                sf(GastroCrossAddonIds.STEEL_PLATE),
                sf(GastroCrossAddonIds.STEEL_PLATE),
                sf(GastroCrossAddonIds.STEEL_PLATE),
                null,
                sf(GastroCrossAddonIds.STEEL_PLATE),
                sf(GastroCrossAddonIds.STEEL_PLATE),
                sf(GastroCrossAddonIds.STEEL_PLATE),
                sf(GastroCrossAddonIds.STEEL_PLATE));
        GastroCraftGrid.registerEct(
                recipes,
                BAKING_TRAY,
                null,
                null,
                null,
                sf(GastroCrossAddonIds.STEEL_INGOT),
                sf(GastroCrossAddonIds.STEEL_PLATE),
                sf(GastroCrossAddonIds.STEEL_INGOT),
                null,
                null,
                null);
        GastroCraftGrid.registerEct(
                recipes,
                FRYING_PAN,
                null,
                null,
                null,
                sf(GastroCrossAddonIds.STEEL_INGOT),
                sf(GastroCrossAddonIds.STEEL_PLATE),
                sf(GastroCrossAddonIds.STEEL_PLATE),
                null,
                null,
                null);
        GastroCraftGrid.registerEct(
                recipes,
                STEEL_POT,
                sf(GastroCrossAddonIds.STEEL_INGOT),
                null,
                sf(GastroCrossAddonIds.STEEL_INGOT),
                sf(GastroCrossAddonIds.STEEL_PLATE),
                null,
                sf(GastroCrossAddonIds.STEEL_PLATE),
                sf(GastroCrossAddonIds.STEEL_PLATE),
                sf(GastroCrossAddonIds.STEEL_PLATE),
                sf(GastroCrossAddonIds.STEEL_PLATE));
        GastroCraftGrid.registerEct(
                recipes,
                STEEL_BOWL,
                null,
                null,
                null,
                sf(GastroCrossAddonIds.STEEL_INGOT),
                null,
                sf(GastroCrossAddonIds.STEEL_INGOT),
                null,
                sf(GastroCrossAddonIds.STEEL_INGOT),
                null);
        GastroCraftGrid.registerEct(
                recipes,
                STEEL_WIRE,
                null,
                null,
                null,
                sf(GastroCrossAddonIds.STEEL_INGOT),
                sf(GastroCrossAddonIds.STEEL_INGOT),
                sf(GastroCrossAddonIds.STEEL_INGOT),
                null,
                null,
                null);
        GastroCraftGrid.registerEct(
                recipes,
                STEEL_SPRING,
                null,
                sf(STEEL_WIRE),
                null,
                sf(STEEL_WIRE),
                null,
                sf(STEEL_WIRE),
                null,
                sf(STEEL_WIRE),
                null);
        GastroCraftGrid.registerEct(
                recipes,
                CRAB_TRAP,
                v("stick"),
                v("stick"),
                v("stick"),
                v("stick"),
                sf(STEEL_WIRE),
                v("stick"),
                v("oak_slab"),
                v("oak_slab"),
                v("oak_slab"));
        GastroCraftGrid.registerArmorForge(
                recipes,
                CHEFS_HAT,
                sf(GastroCrossAddonIds.CLOTH),
                sf(GastroCrossAddonIds.CLOTH),
                sf(GastroCrossAddonIds.CLOTH),
                sf(GastroCrossAddonIds.CLOTH),
                sf(GastroCrossAddonIds.CLOTH),
                sf(GastroCrossAddonIds.CLOTH),
                sf(GastroCrossAddonIds.CLOTH),
                null,
                sf(GastroCrossAddonIds.CLOTH));
        GastroCraftGrid.registerEct(
                recipes,
                WOODEN_SICKLE,
                null,
                v("oak_planks"),
                v("oak_planks"),
                null,
                v("stick"),
                null,
                v("stick"),
                null,
                null);
        GastroCraftGrid.registerEct(
                recipes,
                STEEL_SICKLE,
                null,
                sf(GastroCrossAddonIds.STEEL_PLATE),
                sf(GastroCrossAddonIds.STEEL_PLATE),
                null,
                v("stick"),
                null,
                v("stick"),
                null,
                null);
        GastroCraftGrid.registerEct(
                recipes,
                REINFORCED_SICKLE,
                null,
                sf(GastroCrossAddonIds.REINFORCED_PLATE),
                sf(GastroCrossAddonIds.REINFORCED_PLATE),
                null,
                v("stick"),
                null,
                v("stick"),
                null,
                null);
    }

    private static RecipeIngredient v(String minecraftPath) {
        return RecipeIngredient.ofVanilla("minecraft:" + minecraftPath);
    }

    private static RecipeIngredient sf(io.github.imazere.slimefun.api.item.SlimefunItemId id) {
        return RecipeIngredient.ofSlimefun(id);
    }
}