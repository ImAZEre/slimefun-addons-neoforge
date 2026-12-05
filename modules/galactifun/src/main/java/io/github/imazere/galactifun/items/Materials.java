package io.github.imazere.galactifun.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * First-slice Galactifun workshop materials (sheets, circuits, rocket components).
 *
 * <p>Ported from upstream Galactifun workshop progression. Full craft trees need Slimefun core
 * alloys — stubbed for now.
 */
public final class Materials {
    public static final SlimefunItemId ALUMINUM_COMPOSITE = id("aluminum_composite");
    public static final SlimefunItemId ALUMINUM_COMPOSITE_SHEET = id("aluminum_composite_sheet");
    public static final SlimefunItemId HEAVY_DUTY_SHEET = id("heavy_duty_sheet");
    public static final SlimefunItemId REDSTONE_CIRCUIT = id("redstone_circuit");
    public static final SlimefunItemId DIAMOND_CIRCUIT = id("diamond_circuit");
    public static final SlimefunItemId REINFORCED_CHANNEL = id("reinforced_channel");
    public static final SlimefunItemId NOZZLE = id("nozzle");
    public static final SlimefunItemId FUEL_TANK = id("fuel_tank");
    public static final SlimefunItemId NOSE_CONE = id("nose_cone");
    public static final SlimefunItemId OXYGEN_CANISTER = id("oxygen_canister");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(ALUMINUM_COMPOSITE, "Aluminum Composite"));
        bridge.registerBoundItem(items, item(ALUMINUM_COMPOSITE_SHEET, "Aluminum Composite Sheet"));
        bridge.registerBoundItem(items, item(HEAVY_DUTY_SHEET, "Heavy Duty Sheet"));
        bridge.registerBoundItem(items, item(REDSTONE_CIRCUIT, "Redstone Circuit"));
        bridge.registerBoundItem(items, item(DIAMOND_CIRCUIT, "Diamond Circuit"));
        bridge.registerBoundItem(items, item(REINFORCED_CHANNEL, "Reinforced Channel"));
        bridge.registerBoundItem(items, item(NOZZLE, "Nozzle"));
        bridge.registerBoundItem(items, item(FUEL_TANK, "Fuel Tank"));
        bridge.registerBoundItem(items, item(NOSE_CONE, "Nose Cone"));
        bridge.registerBoundItem(items, item(OXYGEN_CANISTER, "Oxygen Canister"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(
                ALUMINUM_COMPOSITE, RecipeType.SMELTERY, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                ALUMINUM_COMPOSITE_SHEET,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                nineOf(ALUMINUM_COMPOSITE)));
        recipes.register(new SlimefunRecipe(
                HEAVY_DUTY_SHEET,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                nineOf(ALUMINUM_COMPOSITE_SHEET)));

        recipes.register(new SlimefunRecipe(
                REDSTONE_CIRCUIT, Machines.CIRCUIT_PRESS_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                DIAMOND_CIRCUIT, Machines.CIRCUIT_PRESS_TYPE, List.of(REDSTONE_CIRCUIT)));

        recipes.register(new SlimefunRecipe(
                REINFORCED_CHANNEL,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(HEAVY_DUTY_SHEET, HEAVY_DUTY_SHEET)));
        recipes.register(new SlimefunRecipe(
                NOZZLE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(REINFORCED_CHANNEL)));
        recipes.register(new SlimefunRecipe(
                FUEL_TANK,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(HEAVY_DUTY_SHEET, REINFORCED_CHANNEL)));
        recipes.register(new SlimefunRecipe(
                NOSE_CONE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(HEAVY_DUTY_SHEET, DIAMOND_CIRCUIT)));

        recipes.register(new SlimefunRecipe(
                OXYGEN_CANISTER, Machines.OXYGEN_COLLECTOR_TYPE, Collections.emptyList()));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Galactifun.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }

    private static List<SlimefunItemId> nineOf(SlimefunItemId id) {
        return List.of(id, id, id, id, id, id, id, id, id);
    }
}
