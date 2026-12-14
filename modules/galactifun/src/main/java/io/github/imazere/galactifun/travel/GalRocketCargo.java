package io.github.imazere.galactifun.travel;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Packs rocket cargo from player inventory before launch. */
public final class GalRocketCargo {
    private GalRocketCargo() {}

    public static List<LogicalItemStack> collect(ServerPlayer player, int maxStacks, SlimefunItemId rocketId) {
        List<LogicalItemStack> cargo = new ArrayList<>();
        for (int slot = 0; slot < player.getInventory().getContainerSize() && cargo.size() < maxStacks; slot++) {
            ItemStack stack = player.getInventory().getItem(slot);
            if (stack.isEmpty()) {
                continue;
            }
            LogicalItemStack logical = LogicalItemStackBridge.fromItemStack(stack);
            if (logical.slimefunId().map(id -> id.equals(rocketId) || isRocket(id)).orElse(false)) {
                continue;
            }
            cargo.add(logical);
            player.getInventory().setItem(slot, ItemStack.EMPTY);
        }
        return cargo;
    }

    private static boolean isRocket(SlimefunItemId id) {
        return GalRocketProfile.forRocket(id).isPresent();
    }
}