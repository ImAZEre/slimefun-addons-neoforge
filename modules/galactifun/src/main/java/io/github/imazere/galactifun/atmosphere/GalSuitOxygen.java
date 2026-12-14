package io.github.imazere.galactifun.atmosphere;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.galactifun.registry.GalModDataComponents;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Oxygen stored on the space suit chestplate (upstream tank), not per-player memory. */
public final class GalSuitOxygen {
    private GalSuitOxygen() {}

    public static int readChestOxygen(Player player) {
        ItemStack chest = player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST);
        if (!isSpaceSuitChest(chest)) {
            return 0;
        }
        ensureComponents(chest);
        return chest.get(GalModDataComponents.SUIT_OXYGEN.get());
    }

    public static void writeChestOxygen(Player player, int amount) {
        ItemStack chest = player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST);
        if (!isSpaceSuitChest(chest)) {
            return;
        }
        ensureComponents(chest);
        int clamped = Math.max(0, Math.min(GalModDataComponents.SUIT_OXYGEN_MAX, amount));
        chest.set(GalModDataComponents.SUIT_OXYGEN.get(), clamped);
    }

    public static void addChestOxygen(Player player, int delta) {
        writeChestOxygen(player, readChestOxygen(player) + delta);
    }

    public static boolean consumeChestOxygen(Player player, int amount) {
        int current = readChestOxygen(player);
        if (current < amount) {
            writeChestOxygen(player, 0);
            return false;
        }
        writeChestOxygen(player, current - amount);
        return true;
    }

    public static void ensureComponents(ItemStack stack) {
        if (stack.isEmpty() || !isSpaceSuitChest(stack)) {
            return;
        }
        if (!stack.has(GalModDataComponents.SUIT_OXYGEN.get())) {
            stack.set(GalModDataComponents.SUIT_OXYGEN.get(), GalModDataComponents.SUIT_OXYGEN_MAX);
        }
        if (!stack.has(GalModDataComponents.HEAT_UPGRADES.get())) {
            stack.set(GalModDataComponents.HEAT_UPGRADES.get(), 0);
        }
        if (!stack.has(GalModDataComponents.COLD_UPGRADES.get())) {
            stack.set(GalModDataComponents.COLD_UPGRADES.get(), 0);
        }
        if (!stack.has(GalModDataComponents.RADIATION_UPGRADES.get())) {
            stack.set(GalModDataComponents.RADIATION_UPGRADES.get(), 0);
        }
    }

    public static boolean isSpaceSuitChest(ItemStack stack) {
        return LogicalItemStackBridge.fromItemStack(stack)
                .slimefunId()
                .map(id -> id.equals(RocketsAndSuits.SPACE_SUIT_CHEST))
                .orElse(false);
    }

}