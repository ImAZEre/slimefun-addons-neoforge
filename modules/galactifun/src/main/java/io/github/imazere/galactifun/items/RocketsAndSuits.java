package io.github.imazere.galactifun.items;

import java.util.List;

import net.minecraft.world.entity.EquipmentSlot;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Upstream Galactifun rockets + space suits (BaseItems / ChemicalRocket / IonRocket / SpaceSuit).
 *
 * <p>World oxygen / launch FX remain stubs; recipes use existing mats + IngredientCatalog.
 */
public final class RocketsAndSuits {
    public static final int ITEM_COUNT = 11;

    public static final SlimefunItemId ROCKET_TIER_ONE = id("rocket_tier_one");
    public static final SlimefunItemId ROCKET_TIER_TWO = id("rocket_tier_two");
    public static final SlimefunItemId ROCKET_TIER_THREE = id("rocket_tier_three");
    public static final SlimefunItemId ION_ROCKET = id("ion_rocket");

    public static final SlimefunItemId SPACE_SUIT_HELMET = id("space_suit_helmet");
    public static final SlimefunItemId SPACE_SUIT_CHEST = id("space_suit_chest");
    public static final SlimefunItemId SPACE_SUIT_PANTS = id("space_suit_pants");
    public static final SlimefunItemId SPACE_SUIT_BOOTS = id("space_suit_boots");

    public static final SlimefunItemId HEAT_RESISTANCE_UPGRADE = id("heat_resistance_upgrade");
    public static final SlimefunItemId COLD_RESISTANCE_UPGRADE = id("cold_resistance_upgrade");
    public static final SlimefunItemId RADIATION_RESISTANCE_UPGRADE = id("radiation_resistance_upgrade");

    private RocketsAndSuits() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        registerItem(bridge, items, ROCKET_TIER_ONE, "Rocket Tier I");
        registerItem(bridge, items, ROCKET_TIER_TWO, "Rocket Tier II");
        registerItem(bridge, items, ROCKET_TIER_THREE, "Rocket Tier III");
        registerItem(bridge, items, ION_ROCKET, "Ion Rocket");
        registerArmor(bridge, items, SPACE_SUIT_HELMET, "Space Suit Helmet", EquipmentSlot.HEAD);
        registerArmor(bridge, items, SPACE_SUIT_CHEST, "Space Suit Chest", EquipmentSlot.CHEST);
        registerArmor(bridge, items, SPACE_SUIT_PANTS, "Space Suit Pants", EquipmentSlot.LEGS);
        registerArmor(bridge, items, SPACE_SUIT_BOOTS, "Space Suit Boots", EquipmentSlot.FEET);
        registerItem(bridge, items, HEAT_RESISTANCE_UPGRADE, "Heat Resistance Upgrade");
        registerItem(bridge, items, COLD_RESISTANCE_UPGRADE, "Cold Resistance Upgrade");
        registerItem(bridge, items, RADIATION_RESISTANCE_UPGRADE, "Radiation Resistance Upgrade");
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId steelPlate = catalogId(catalog, "steel_plate");
        SlimefunItemId reinforced = catalogId(catalog, "reinforced_alloy_ingot");
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId lead = catalogId(catalog, "lead_ingot");

        recipes.register(new SlimefunRecipe(
                ROCKET_TIER_ONE,
                Machines.ASSEMBLY_TABLE_TYPE,
                List.of(
                        Materials.HEAVY_DUTY_SHEET,
                        Materials.NOSE_CONE,
                        Materials.FUEL_TANK,
                        Materials.ROCKET_ENGINE,
                        Materials.ROCKET_ENGINE,
                        steelPlate)));
        recipes.register(new SlimefunRecipe(
                ROCKET_TIER_TWO,
                Machines.ASSEMBLY_TABLE_TYPE,
                List.of(
                        ROCKET_TIER_ONE,
                        Materials.HEAVY_DUTY_SHEET,
                        Materials.FUEL_TANK_2,
                        Materials.ROCKET_ENGINE_2,
                        Materials.ROCKET_ENGINE_2,
                        reinforced)));
        recipes.register(new SlimefunRecipe(
                ROCKET_TIER_THREE,
                Machines.ASSEMBLY_TABLE_TYPE,
                List.of(
                        ROCKET_TIER_TWO,
                        Materials.ULTRA_DUTY_SHEET,
                        Materials.ROCKET_ENGINE_3,
                        Materials.ROCKET_ENGINE_3,
                        Materials.ADVANCED_PROCESSING_UNIT,
                        reinforced)));
        recipes.register(new SlimefunRecipe(
                ION_ROCKET,
                Machines.ASSEMBLY_TABLE_TYPE,
                List.of(
                        ROCKET_TIER_THREE,
                        Materials.ION_ENGINE,
                        Materials.LIFE_SUPPORT_MODULE,
                        Materials.SPACE_GRADE_PLATE,
                        Materials.FUSION_PELLET,
                        motor)));

        recipes.register(new SlimefunRecipe(
                SPACE_SUIT_HELMET,
                RecipeType.ARMOR_FORGE,
                List.of(Materials.ALUMINUM_COMPOSITE_SHEET, Materials.GOLD_FOIL, Materials.AIR_FILTER)));
        recipes.register(new SlimefunRecipe(
                SPACE_SUIT_CHEST,
                RecipeType.ARMOR_FORGE,
                List.of(
                        Materials.HEAVY_DUTY_SHEET,
                        Materials.OXYGEN_CANISTER,
                        Materials.LIFE_SUPPORT_MODULE,
                        steelPlate)));
        recipes.register(new SlimefunRecipe(
                SPACE_SUIT_PANTS,
                RecipeType.ARMOR_FORGE,
                List.of(Materials.HEAVY_DUTY_SHEET, Materials.ALUMINUM_COMPOSITE_SHEET, steelPlate)));
        recipes.register(new SlimefunRecipe(
                SPACE_SUIT_BOOTS,
                RecipeType.ARMOR_FORGE,
                List.of(Materials.ALUMINUM_COMPOSITE_SHEET, Materials.HEAVY_DUTY_SHEET)));

        recipes.register(new SlimefunRecipe(
                HEAT_RESISTANCE_UPGRADE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.VOLCANIC_INGOT, Materials.GOLD_FOIL, steelPlate)));
        recipes.register(new SlimefunRecipe(
                COLD_RESISTANCE_UPGRADE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.DRY_ICE, Materials.GOLD_FOIL, steelPlate)));
        recipes.register(new SlimefunRecipe(
                RADIATION_RESISTANCE_UPGRADE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(lead, Materials.GOLD_FOIL, reinforced)));
    }

    private static void registerItem(
            MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId id, String name) {
        bridge.registerBoundItem(items, new SlimefunItem(id, name));
    }

    private static void registerArmor(
            MinecraftItemBridge bridge,
            ItemRegistry items,
            SlimefunItemId id,
            String name,
            EquipmentSlot slot) {
        bridge.registerBoundArmor(items, new SlimefunItem(id, name), slot);
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Galactifun.MOD_ID, path);
    }
}
