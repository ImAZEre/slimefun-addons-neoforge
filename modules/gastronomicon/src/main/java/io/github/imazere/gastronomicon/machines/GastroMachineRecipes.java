package io.github.imazere.gastronomicon.machines;

import java.util.ArrayList;
import java.util.List;

import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;

/** Passive fishing-net / hunting-trap loot tables. */
public final class GastroMachineRecipes {
    private GastroMachineRecipes() {}

    public static List<GastroMachineRecipe> fishingNetCycles() {
        List<GastroMachineRecipe> cycles = new ArrayList<>();
        for (var fish : fishingLoot()) {
            cycles.add(new GastroMachineRecipe(List.of(), fish));
        }
        return List.copyOf(cycles);
    }

    public static List<LogicalItemStack> fishingLoot() {
        return List.of(
                LogicalItemStack.ofSlimefun(Crops.RAW_BASS, 1),
                LogicalItemStack.ofSlimefun(Crops.RAW_CARP, 1),
                LogicalItemStack.ofSlimefun(Crops.RAW_EEL, 1),
                LogicalItemStack.ofSlimefun(Crops.RAW_MACKEREL, 1),
                LogicalItemStack.ofSlimefun(Crops.RAW_PIKE, 1),
                LogicalItemStack.ofSlimefun(Crops.RAW_SQUID, 1),
                LogicalItemStack.ofSlimefun(Crops.RAW_TROUT, 1),
                LogicalItemStack.ofSlimefun(Crops.RAW_TUNA, 1),
                LogicalItemStack.ofSlimefun(Crops.SHRIMP, 1),
                LogicalItemStack.ofVanilla("minecraft:cod", 1),
                LogicalItemStack.ofVanilla("minecraft:salmon", 1),
                LogicalItemStack.ofVanilla("minecraft:pufferfish", 1),
                LogicalItemStack.ofVanilla("minecraft:tropical_fish", 1));
    }

    public static List<LogicalItemStack> huntingTrapLoot() {
        return List.of(
                LogicalItemStack.ofVanilla("minecraft:beef", 1),
                LogicalItemStack.ofVanilla("minecraft:porkchop", 1),
                LogicalItemStack.ofVanilla("minecraft:mutton", 1),
                LogicalItemStack.ofVanilla("minecraft:chicken", 1),
                LogicalItemStack.ofVanilla("minecraft:rabbit", 1),
                LogicalItemStack.ofSlimefun(Crops.RAW_TURKEY, 1),
                LogicalItemStack.ofSlimefun(Crops.CRAB, 1));
    }

    public static List<GastroMachineRecipe> chefAndroidAssist() {
        return List.of(
                new GastroMachineRecipe(
                        List.of(
                                RecipeIngredient.ofVanilla("minecraft:wheat"),
                                RecipeIngredient.ofVanilla("minecraft:egg")),
                        LogicalItemStack.ofVanilla("minecraft:bread", 1)));
    }
}