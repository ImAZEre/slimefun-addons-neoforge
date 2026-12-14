package io.github.imazere.galactifun.atmosphere;

import java.util.Optional;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.galactifun.registry.GalModDataComponents;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** In-hand suit upgrade application (mirrors {@link io.github.imazere.galactifun.machines.GalSpaceSuitUpgraderLogic}). */
public final class GalSpaceSuitUpgrades {
    private GalSpaceSuitUpgrades() {}

    public static boolean tryApplyHeldUpgrade(ServerPlayer player, SlimefunItemId upgradeId) {
        UpgradeType type = typeFor(upgradeId).orElse(null);
        if (type == null) {
            return false;
        }
        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
        if (!GalSuitOxygen.isSpaceSuitChest(chest)) {
            return false;
        }
        GalSuitOxygen.ensureComponents(chest);
        int current = read(chest, type);
        int max = maxFor(type);
        if (current >= max) {
            return false;
        }
        ItemStack held = player.getMainHandItem();
        if (held.isEmpty() || !io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge.fromItemStack(held)
                .slimefunId()
                .filter(upgradeId::equals)
                .isPresent()) {
            return false;
        }
        write(chest, type, current + 1);
        held.shrink(1);
        player.setItemSlot(EquipmentSlot.CHEST, chest);
        return true;
    }

    private static Optional<UpgradeType> typeFor(SlimefunItemId id) {
        if (RocketsAndSuits.HEAT_RESISTANCE_UPGRADE.equals(id)) {
            return Optional.of(UpgradeType.HEAT);
        }
        if (RocketsAndSuits.COLD_RESISTANCE_UPGRADE.equals(id)) {
            return Optional.of(UpgradeType.COLD);
        }
        if (RocketsAndSuits.RADIATION_RESISTANCE_UPGRADE.equals(id)) {
            return Optional.of(UpgradeType.RADIATION);
        }
        return Optional.empty();
    }

    private static int maxFor(UpgradeType type) {
        return switch (type) {
            case HEAT, COLD -> 3;
            case RADIATION -> 2;
        };
    }

    private static int read(ItemStack chest, UpgradeType type) {
        return switch (type) {
            case HEAT -> chest.getOrDefault(GalModDataComponents.HEAT_UPGRADES.get(), 0);
            case COLD -> chest.getOrDefault(GalModDataComponents.COLD_UPGRADES.get(), 0);
            case RADIATION -> chest.getOrDefault(GalModDataComponents.RADIATION_UPGRADES.get(), 0);
        };
    }

    private static void write(ItemStack chest, UpgradeType type, int value) {
        switch (type) {
            case HEAT -> chest.set(GalModDataComponents.HEAT_UPGRADES.get(), value);
            case COLD -> chest.set(GalModDataComponents.COLD_UPGRADES.get(), value);
            case RADIATION -> chest.set(GalModDataComponents.RADIATION_UPGRADES.get(), value);
        }
    }

    private enum UpgradeType {
        HEAT,
        COLD,
        RADIATION
    }
}