package io.github.imazere.gastronomicon.machines;

import java.util.Objects;
import java.util.Set;

import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.recipe.RecipeType;

/** Catalytic water bucket in fermenter slot 14 (not a recipe ingredient). */
public final class GastroFermenterWater {
    public static final Set<Integer> CATALYST_SLOTS = Set.of(14);
    private static final String WATER_BUCKET = "minecraft:water_bucket";

    private GastroFermenterWater() {}

    public static boolean requiresCatalyst(RecipeType type) {
        return Machines.FERMENTER_TYPE.equals(type);
    }

    public static boolean hasCatalyst(BlockMenu menu, Set<Integer> slots) {
        Objects.requireNonNull(menu, "menu");
        for (int slot : slots) {
            LogicalItemStack stack = menu.get(slot);
            if (stack != null
                    && !stack.isEmpty()
                    && stack.vanillaItemId().filter(WATER_BUCKET::equals).isPresent()) {
                return true;
            }
        }
        return false;
    }
}