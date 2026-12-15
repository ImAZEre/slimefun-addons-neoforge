package io.github.imazere.slimefunwarfare.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Menu-driven machine with energy buffer (no world ticker). */
public final class WarfareMenuMachineLogic {
    private final EnergyNode energy;
    private int menuCrafts;
    private volatile boolean menuHookRegistered;

    public WarfareMenuMachineLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public void markMenuHook() {
        menuHookRegistered = true;
    }

    public boolean menuHookRegistered() {
        return menuHookRegistered;
    }

    public int menuCrafts() {
        return menuCrafts;
    }

    public void recordMenuCraft(SlimefunItemId result) {
        menuCrafts++;
    }
}