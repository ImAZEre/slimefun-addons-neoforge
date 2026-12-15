package io.github.imazere.slimefunwarfare.menu;

import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefunwarfare.machines.BulletPressMachineLogic;
import io.github.imazere.slimefunwarfare.machines.MachineBehaviors;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.MachineMenuHook;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

public final class WarfareMachineMenuHooks {
    private WarfareMachineMenuHooks() {}

    public static void register(BlockMenuRegistry menus, MachineBehaviors behaviors) {
        menus.registerHook(
                Machines.BULLET_PRESS,
                new MachineMenuHook() {
                    @Override
                    public void onSlotsChanged(BlockMenu menu) {
                        behaviors.bulletPress().markMenuHook();
                        BulletPressMachineLogic.refreshPreview(menu, Slimefun.api().recipes());
                    }

                    @Override
                    public boolean onOutputActivated(BlockMenu menu, int slotIndex, boolean shiftClick) {
                        if (slotIndex != BulletPressMachineLogic.OUTPUT_SLOT) {
                            return false;
                        }
                        return BulletPressMachineLogic.craftOnce(
                                menu, Slimefun.api().recipes(), behaviors.bulletPress());
                    }
                });
        menus.registerHook(
                Machines.AIR_LIQUEFIER,
                new MachineMenuHook() {
                    @Override
                    public void onSlotsChanged(BlockMenu menu) {
                        behaviors.airLiquefier().markMenuHook();
                    }
                });
        menus.registerHook(
                Machines.EXPLOSIVE_SYNTHESIZER,
                new MachineMenuHook() {
                    @Override
                    public void onSlotsChanged(BlockMenu menu) {
                        behaviors.explosiveSynthesizer().markMenuHook();
                    }
                });
    }
}