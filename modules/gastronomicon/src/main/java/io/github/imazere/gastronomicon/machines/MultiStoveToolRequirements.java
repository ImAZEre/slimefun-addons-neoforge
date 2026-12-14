package io.github.imazere.gastronomicon.machines;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.RemainingDishes;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Non-consumed tool in multi-stove slot 10 (upstream recipe tool sets). */
public final class MultiStoveToolRequirements {
    public static final int TOOL_SLOT = 10;

    private static final Map<SlimefunItemId, SlimefunItemId> REQUIRED = new HashMap<>();

    static {
        put(Foods.FRIED_EGG, Tools.FRYING_PAN);
        put(Foods.HARD_BOILED_EGG, Tools.FRYING_PAN);
        put(Foods.SCRAMBLED_EGGS, Tools.FRYING_PAN);
        put(Foods.CUSTARD, Tools.FRYING_PAN);
        put(Foods.CARAMEL, Tools.FRYING_PAN);
        put(Foods.NAAN_BREAD, Tools.ROLLING_PIN);
        put(RemainingDishes.POPPED_SORGHUM, Tools.ROLLING_PIN);
        put(RemainingDishes.RED_BEAN_BUNS, Tools.BAKING_TRAY);
        put(Foods.RED_BEAN_PASTE, Tools.ROLLING_PIN);
    }

    private MultiStoveToolRequirements() {}

    public static boolean hasRequiredTool(BlockMenu menu, SlimefunItemId result) {
        Optional<SlimefunItemId> tool = Optional.ofNullable(REQUIRED.get(result));
        if (tool.isEmpty()) {
            return true;
        }
        LogicalItemStack held = menu.get(TOOL_SLOT);
        return held.slimefunId().filter(id -> id.equals(tool.get())).isPresent();
    }

    private static void put(SlimefunItemId result, SlimefunItemId tool) {
        REQUIRED.put(result, tool);
    }
}