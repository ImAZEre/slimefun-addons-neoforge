package io.github.imazere.slimefunwarfare.machines;

import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;

/** Bullet press: {@link Machines#BULLET_PRESS_TYPE}. */
public final class BulletPressMachineLogic {
    public static final int[] INPUT_SLOTS = WarfareMachineCraftLogic.INPUT_SLOTS;
    public static final int OUTPUT_SLOT = WarfareMachineCraftLogic.OUTPUT_SLOT;
    public static final long ENERGY_PER_CRAFT = WarfareMachineEnergy.BULLET_PRESS_CRAFT;

    private BulletPressMachineLogic() {}

    public static void refreshPreview(BlockMenu menu, RecipeRegistry recipes) {
        WarfareMachineCraftLogic.refreshPreview(menu, recipes, Machines.BULLET_PRESS_TYPE);
    }

    public static boolean craftOnce(BlockMenu menu, RecipeRegistry recipes, BulletPressLogic logic) {
        return WarfareMachineCraftLogic.craftOnce(
                menu,
                recipes,
                Machines.BULLET_PRESS_TYPE,
                logic.energy(),
                ENERGY_PER_CRAFT,
                logic::recordCraft);
    }
}