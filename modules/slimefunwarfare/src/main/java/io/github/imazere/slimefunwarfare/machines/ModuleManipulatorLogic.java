package io.github.imazere.slimefunwarfare.machines;

import io.github.imazere.slimefunwarfare.gameplay.PowerSuitRuntime;
import io.github.imazere.slimefunwarfare.items.PowerSuitModules;
import io.github.imazere.slimefunwarfare.items.PowerSuits;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Module manipulator: install module on suit piece / uninstall to module case. */
public final class ModuleManipulatorLogic {
    public static final int SUIT_SLOT = 11;
    public static final int MODULE_SLOT = 12;
    public static final int OUTPUT_SLOT = 15;

    private static volatile boolean menuProductionWired;

    private ModuleManipulatorLogic() {}

    public static void markMenuProductionHookRegistered() {
        menuProductionWired = true;
    }

    public static boolean menuProductionWired() {
        return menuProductionWired;
    }

    public static PowerSuitRuntime.SuitBinding binding(BlockMenu menu) {
        return PowerSuitRuntime.SuitBinding.of(menu, SUIT_SLOT);
    }

    public static boolean onOutputActivated(BlockMenu menu, int slotIndex, boolean shiftClick) {
        if (slotIndex != OUTPUT_SLOT) {
            return false;
        }
        if (!menu.get(MODULE_SLOT).isEmpty()) {
            return install(menu);
        }
        return uninstall(menu);
    }

    public static boolean install(BlockMenu menu) {
        LogicalItemStack suit = menu.get(SUIT_SLOT);
        LogicalItemStack module = menu.get(MODULE_SLOT);
        if (suit.isEmpty() || module.isEmpty()) {
            return false;
        }
        SlimefunItemId suitId = suit.slimefunId().orElse(null);
        SlimefunItemId moduleId = module.slimefunId().orElse(null);
        if (!PowerSuitRuntime.isSuitPiece(suitId) || !PowerSuitModules.isModule(moduleId)) {
            return false;
        }
        PowerSuitRuntime.SuitBinding key = binding(menu);
        if (!PowerSuitRuntime.installModuleOnBinding(key, suitId, moduleId)) {
            return false;
        }
        PowerSuitRuntime.duplicateModules(key, PowerSuitRuntime.bindingForEquippedPiece(suit));
        module = module.withCount(module.count() - 1);
        menu.set(MODULE_SLOT, module.count() <= 0 ? LogicalItemStack.EMPTY : module);
        return true;
    }

    public static boolean uninstall(BlockMenu menu) {
        LogicalItemStack suit = menu.get(SUIT_SLOT);
        if (suit.isEmpty()) {
            return false;
        }
        PowerSuitRuntime.SuitBinding key = binding(menu);
        if (!PowerSuitRuntime.uninstallOneModule(key, PowerSuits.MODULE_CASE)) {
            return false;
        }
        menu.set(OUTPUT_SLOT, LogicalItemStack.ofSlimefun(PowerSuits.MODULE_CASE, 1));
        return true;
    }
}