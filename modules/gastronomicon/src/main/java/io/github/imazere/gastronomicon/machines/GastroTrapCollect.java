package io.github.imazere.gastronomicon.machines;

import java.util.Objects;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Shift-free collect of trap/net output slots into a player inventory. */
public final class GastroTrapCollect {
    private GastroTrapCollect() {}

    public static int collectToPlayer(ServerPlayer player, BlockMenu menu) {
        Objects.requireNonNull(player, "player");
        Objects.requireNonNull(menu, "menu");
        int moved = 0;
        for (int slot = 0; slot < menu.size(); slot++) {
            if (!isOutputSlot(menu, slot)) {
                continue;
            }
            LogicalItemStack stack = menu.get(slot);
            if (stack.isEmpty()) {
                continue;
            }
            ItemStack item = LogicalItemStackBridge.toItemStack(stack);
            int before = item.getCount();
            player.getInventory().add(item);
            int inserted = before - item.getCount();
            if (inserted <= 0) {
                continue;
            }
            moved += inserted;
            menu.set(slot, item.isEmpty() ? LogicalItemStack.EMPTY : stack.withCount(item.getCount()));
        }
        return moved;
    }

    private static boolean isOutputSlot(BlockMenu menu, int slot) {
        MenuSlotRole role = menu.preset().slot(slot).orElseThrow().role();
        return role == MenuSlotRole.OUTPUT || role == MenuSlotRole.BOTH;
    }
}