package io.github.imazere.infinityexpansion.machines;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;

/** Static machine input/output tables mirrored from upstream InfinityExpansion. */
public final class IeMachineRecipes {
    private static final Map<SlimefunItemId, LogicalItemStack> SINGULARITY_INPUTS = new LinkedHashMap<>();

    static {
        regSingularity(Materials.IRON_SINGULARITY, "minecraft:iron_block", 8);
        regSingularity(Materials.GOLD_SINGULARITY, "minecraft:gold_block", 8);
        regSingularity(Materials.COPPER_SINGULARITY, "minecraft:copper_block", 8);
        regSingularity(Materials.TIN_SINGULARITY, "minecraft:brick", 64);
        regSingularity(Materials.ZINC_SINGULARITY, "minecraft:raw_iron", 64);
        regSingularity(Materials.ALUMINUM_SINGULARITY, "minecraft:gold_block", 16);
        regSingularity(Materials.SILVER_SINGULARITY, "minecraft:raw_gold", 64);
        regSingularity(Materials.LEAD_SINGULARITY, "minecraft:raw_copper", 64);
        regSingularity(Materials.MAGNESIUM_SINGULARITY, "minecraft:amethyst_block", 8);
        regSingularity(Materials.DIAMOND_SINGULARITY, "minecraft:diamond_block", 8);
        regSingularity(Materials.EMERALD_SINGULARITY, "minecraft:emerald_block", 8);
        regSingularity(Materials.NETHERITE_SINGULARITY, "minecraft:netherite_block", 1);
        regSingularity(Materials.COAL_SINGULARITY, "minecraft:coal_block", 8);
        regSingularity(Materials.REDSTONE_SINGULARITY, "minecraft:redstone_block", 8);
        regSingularity(Materials.LAPIS_SINGULARITY, "minecraft:lapis_block", 8);
        regSingularity(Materials.QUARTZ_SINGULARITY, "minecraft:quartz_block", 8);
        regSingularity(Materials.INFINITY_SINGULARITY, Materials.VOID_INGOT, 64);
    }

    private IeMachineRecipes() {}

    public static Map<SlimefunItemId, LogicalItemStack> singularityInputsView() {
        return Map.copyOf(SINGULARITY_INPUTS);
    }

    public static Optional<LogicalItemStack> singularityInput(SlimefunItemId result) {
        return Optional.ofNullable(SINGULARITY_INPUTS.get(result));
    }

    public static List<RecipeIngredient> singularityRecipeIngredients(SlimefunItemId result) {
        return singularityInput(result)
                .map(stack -> List.of(RecipeIngredient.of(stack)))
                .orElse(List.of());
    }

    private static void regSingularity(SlimefunItemId result, String vanilla, int count) {
        SINGULARITY_INPUTS.put(result, LogicalItemStack.ofVanilla(vanilla, count));
    }

    private static void regSingularity(SlimefunItemId result, SlimefunItemId input, int count) {
        SINGULARITY_INPUTS.put(result, LogicalItemStack.ofSlimefun(input, count));
    }
}