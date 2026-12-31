package io.github.imazere.supreme.items;

import java.util.List;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Upstream {@code MobTech.getRoboticStartRecipe} ECT starters plus NULL processor display. */
public final class SupremeMobTechRoboticRecipes {
    private SupremeMobTechRoboticRecipes() {}

    public static void register(RecipeRegistry recipes) {
        roboticStart(recipes, SupremeMobTech.MT_AccelerationBeeI, rune("fire_rune"), vanilla("minecraft:honeycomb"));
        roboticStart(recipes, SupremeMobTech.MT_CloningBeeI, rune("rainbow_rune"), vanilla("minecraft:honeycomb"));
        roboticStart(recipes, SupremeMobTech.MT_EfficiencyBeeI, rune("lightning_rune"), vanilla("minecraft:honeycomb"));
        roboticStart(recipes, SupremeMobTech.MT_AccelerationGolemI, rune("fire_rune"), vanilla("minecraft:poppy"));
        roboticStart(recipes, SupremeMobTech.MT_CloningGolemI, rune("rainbow_rune"), vanilla("minecraft:poppy"));
        roboticStart(recipes, SupremeMobTech.MT_EfficiencyGolemI, rune("lightning_rune"), vanilla("minecraft:poppy"));
        roboticStart(recipes, SupremeMobTech.MT_AccelerationZombieI, rune("fire_rune"), vanilla("minecraft:rotten_flesh"));
        roboticStart(recipes, SupremeMobTech.MT_CloningZombieI, rune("rainbow_rune"), vanilla("minecraft:rotten_flesh"));
        roboticStart(recipes, SupremeMobTech.MT_EfficiencyZombieI, rune("lightning_rune"), vanilla("minecraft:rotten_flesh"));

        nullDisplay(
                recipes,
                SupremeMobTech.MT_AccelerationBeeI,
                SupremeMobTech.MT_CloningBeeI,
                SupremeMobTech.MT_EfficiencyBeeI,
                SupremeMobTech.MT_AccelerationGolemI,
                SupremeMobTech.MT_CloningGolemI,
                SupremeMobTech.MT_EfficiencyGolemI,
                SupremeMobTech.MT_AccelerationZombieI,
                SupremeMobTech.MT_CloningZombieI,
                SupremeMobTech.MT_EfficiencyZombieI);
    }

    private static void roboticStart(
            RecipeRegistry recipes, SlimefunItemId result, RecipeIngredient rune, RecipeIngredient species) {
        RecipeIngredient plastic = sf("slimefun:plastic_sheet");
        RecipeIngredient core = sf("slimefun:android_memory_core");
        RecipeIngredient ruby = RecipeIngredient.ofSlimefun(Materials.SYNTHETIC_RUBY);
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        result,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        plastic,
                        rune,
                        plastic,
                        plastic,
                        core,
                        plastic,
                        ruby,
                        species,
                        ruby));
    }

    private static void nullDisplay(RecipeRegistry recipes, SlimefunItemId... tierI) {
        for (SlimefunItemId id : tierI) {
            recipes.register(new SlimefunRecipe(id, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        }
    }

    private static RecipeIngredient vanilla(String id) {
        return RecipeIngredient.ofVanilla(id);
    }

    private static RecipeIngredient sf(String id) {
        return RecipeIngredient.ofSlimefun(SlimefunItemId.parse(id));
    }

    private static RecipeIngredient rune(String path) {
        return sf("slimefun:" + path);
    }
}