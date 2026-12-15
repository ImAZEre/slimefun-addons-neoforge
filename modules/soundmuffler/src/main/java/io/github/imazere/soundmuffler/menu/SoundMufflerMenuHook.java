package io.github.imazere.soundmuffler.menu;

import java.util.Optional;

import io.github.imazere.soundmuffler.items.Machines;
import io.github.imazere.soundmuffler.machines.SoundMufflerLogic;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.MachineMenuHook;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;

/** Connects {@link SoundMufflerMenuLogic} to the core {@link MachineMenuHook} bridge. */
public final class SoundMufflerMenuHook implements MachineMenuHook {
    public static final SoundMufflerMenuHook INSTANCE = new SoundMufflerMenuHook();

    private SoundMufflerMenuHook() {}

    @Override
    public void onSlotsChanged(BlockMenu menu) {
        findLogic(menu).ifPresent(logic -> SoundMufflerMenuLogic.paint(menu, logic));
    }

    @Override
    public boolean onOutputActivated(BlockMenu menu, int slotIndex, boolean shiftClick) {
        if (slotIndex != SoundMufflerMenuLogic.VOLUME_SLOT && slotIndex != SoundMufflerMenuLogic.ENABLE_SLOT) {
            return false;
        }
        Optional<SoundMufflerLogic> logic = findLogic(menu);
        if (logic.isEmpty()) {
            return false;
        }
        boolean rightClick = !shiftClick;
        SoundMufflerMenuLogic.onMenuClick(menu, logic.get(), slotIndex, rightClick, shiftClick);
        return true;
    }

    private static Optional<SoundMufflerLogic> findLogic(BlockMenu menu) {
        if (!Slimefun.isLoaded() || !Machines.SOUND_MUFFLER.equals(menu.preset().itemId())) {
            return Optional.empty();
        }
        for (PlacedMachine placed : Slimefun.api().worldMachines().all()) {
            if (!Machines.SOUND_MUFFLER.equals(placed.itemId())) {
                continue;
            }
            MachineLocation loc = placed.location();
            Optional<BlockMenu> live = Slimefun.api().menus().get(loc);
            if (live.isEmpty() || live.get() != menu) {
                continue;
            }
            return placed.logic()
                    .filter(SoundMufflerLogic.class::isInstance)
                    .map(SoundMufflerLogic.class::cast);
        }
        return Optional.empty();
    }
}