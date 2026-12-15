package io.github.imazere.slimefunwarfare.bridge;

import java.util.Optional;
import java.util.UUID;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

import io.github.imazere.slimefunwarfare.gameplay.PowerSuitRuntime;
import io.github.imazere.slimefunwarfare.items.PowerSuits;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** NeoForge armor equip → {@link PowerSuitRuntime#onEquipBridgeSync} (same runtime tests use). */
public final class PowerSuitArmorSync {
    private static final EquipmentSlot[] SCAN_ORDER = {
        EquipmentSlot.HEAD,
        EquipmentSlot.CHEST,
        EquipmentSlot.LEGS,
        EquipmentSlot.FEET
    };

    private PowerSuitArmorSync() {}

    public static void onEquipmentChange(ServerPlayer player, EquipmentSlot slot, ItemStack from, ItemStack to) {
        if (player == null || slot.getType() != EquipmentSlot.Type.HUMANOID_ARMOR) {
            return;
        }
        refreshWornFromArmor(player);
    }

    /** Re-reads worn armor and updates {@link PowerSuitRuntime} worn state + module effects. */
    public static void refreshWornFromArmor(ServerPlayer player) {
        UUID id = player.getUUID();
        for (EquipmentSlot slot : SCAN_ORDER) {
            ItemStack armor = player.getItemBySlot(slot);
            Optional<SlimefunItemId> piece = slimefunId(armor);
            if (piece.isEmpty() || !PowerSuitRuntime.isSuitPiece(piece.get())) {
                continue;
            }
            if (!slotMatchesPiece(slot, piece.get())) {
                continue;
            }
            LogicalItemStack logical = LogicalItemStackBridge.fromItemStack(armor);
            PowerSuitRuntime.SuitBinding binding = PowerSuitRuntime.bindingForEquippedPiece(logical);
            PowerSuitRuntime.onEquipBridgeSync(id, piece.get(), binding);
            return;
        }
        PowerSuitRuntime.onEquipBridgeClear(id);
    }

    private static boolean slotMatchesPiece(EquipmentSlot slot, SlimefunItemId piece) {
        if (PowerSuits.POWER_SUIT_HELMET.equals(piece)) {
            return slot == EquipmentSlot.HEAD;
        }
        if (PowerSuits.POWER_SUIT_CHESTPLATE.equals(piece)) {
            return slot == EquipmentSlot.CHEST;
        }
        if (PowerSuits.POWER_SUIT_LEGGINGS.equals(piece)) {
            return slot == EquipmentSlot.LEGS;
        }
        if (PowerSuits.POWER_SUIT_BOOTS.equals(piece)) {
            return slot == EquipmentSlot.FEET;
        }
        return false;
    }

    private static Optional<SlimefunItemId> slimefunId(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return Optional.empty();
        }
        return LogicalItemStackBridge.fromItemStack(stack).slimefunId();
    }
}