package io.github.imazere.soundmuffler.menu;

import io.github.imazere.soundmuffler.machines.SoundMufflerLogic;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;

/** Upstream {@code SoundMufflerMachine} volume paper + enable toggle (slots 0 and 8). */
public final class SoundMufflerMenuLogic {
    public static final int VOLUME_SLOT = 0;
    public static final int ENABLE_SLOT = 8;
    public static final int[] BORDER_SLOTS = {1, 2, 3, 4, 5, 6, 7};

    private SoundMufflerMenuLogic() {}

    public static void paint(BlockMenu menu, SoundMufflerLogic logic) {
        menu.set(VOLUME_SLOT, LogicalItemStack.ofVanilla("minecraft:paper", 1));
        menu.set(
                ENABLE_SLOT,
                LogicalItemStack.ofVanilla(logic.enabled() ? "minecraft:redstone" : "minecraft:gunpowder", 1));
        for (int border : BORDER_SLOTS) {
            menu.set(border, LogicalItemStack.ofVanilla("minecraft:gray_stained_glass_pane", 1));
        }
    }

    /**
     * @param rightClick true when the player right-clicks (upstream {@code arg3.isRightClicked()})
     * @return true when the click mutated machine state
     */
    public static boolean handleClick(SoundMufflerLogic logic, int slot, boolean rightClick, boolean shift) {
        if (slot == VOLUME_SLOT) {
            int delta;
            if (rightClick) {
                delta = shift ? 1 : 10;
            } else {
                delta = shift ? -1 : -10;
            }
            logic.setVolume(logic.volume() + delta);
            return true;
        }
        if (slot == ENABLE_SLOT) {
            logic.setEnabled(!logic.enabled());
            return true;
        }
        return false;
    }

    public static void onMenuClick(BlockMenu menu, SoundMufflerLogic logic, int slot, boolean rightClick, boolean shift) {
        if (handleClick(logic, slot, rightClick, shift)) {
            paint(menu, logic);
        }
    }
}