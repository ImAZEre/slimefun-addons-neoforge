package io.github.imazere.supreme.machines;

import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Creates ephemeral {@link BlockMenu} instances for runtime / parity production probes. */
public final class SupremeMachineMenus {
    private SupremeMachineMenus() {}

    public static BlockMenu ephemeral(BlockMenuPreset preset) {
        return new BlockMenu(preset);
    }

    public static BlockMenu ephemeral(io.github.imazere.slimefun.api.inventory.BlockMenuRegistry menus, SlimefunItemId id) {
        return ephemeral(
                menus.getPreset(id).orElseThrow(() -> new IllegalStateException("no menu preset: " + id)));
    }
}