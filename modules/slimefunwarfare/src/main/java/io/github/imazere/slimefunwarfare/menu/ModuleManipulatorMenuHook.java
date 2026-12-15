package io.github.imazere.slimefunwarfare.menu;

import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefunwarfare.machines.ModuleManipulatorLogic;
import io.github.imazere.slimefunwarfare.machines.WarfareMenuMachineLogic;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.MachineMenuHook;

public final class ModuleManipulatorMenuHook implements MachineMenuHook {
    private final WarfareMenuMachineLogic logic;

    public ModuleManipulatorMenuHook(WarfareMenuMachineLogic logic) {
        this.logic = logic;
        logic.markMenuHook();
        ModuleManipulatorLogic.markMenuProductionHookRegistered();
    }

    @Override
    public boolean onOutputActivated(BlockMenu menu, int slotIndex, boolean shiftClick) {
        if (!Machines.MODULE_MANIPULATOR.equals(menu.preset().itemId())) {
            return false;
        }
        return ModuleManipulatorLogic.onOutputActivated(menu, slotIndex, shiftClick);
    }
}