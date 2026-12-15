package io.github.imazere.simpleutils.machines;

import io.github.imazere.simpleutils.items.UpstreamUtils;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.MachineMenuHook;

/** Wires Simple Workbench GUI clicks to {@link SimpleWorkbenchLogic}. */
public final class SimpleWorkbenchMenuHook implements MachineMenuHook {
    public static final SimpleWorkbenchMenuHook INSTANCE = new SimpleWorkbenchMenuHook();

    private SimpleWorkbenchMenuHook() {}

    @Override
    public void onSlotsChanged(BlockMenu menu) {
        if (!UpstreamUtils.SIMPLE_WORKBENCH.equals(menu.preset().itemId())) {
            return;
        }
        SimpleWorkbenchLogic.refreshPreview(menu, Slimefun.api().recipes());
    }

    @Override
    public boolean onOutputActivated(BlockMenu menu, int slotIndex, boolean shiftClick) {
        if (!UpstreamUtils.SIMPLE_WORKBENCH.equals(menu.preset().itemId())) {
            return false;
        }
        if (slotIndex != SimpleWorkbenchLogic.OUTPUT_SLOT) {
            return false;
        }
        return SimpleWorkbenchLogic.onMenuOutputClick(menu, Slimefun.api().recipes(), shiftClick);
    }
}