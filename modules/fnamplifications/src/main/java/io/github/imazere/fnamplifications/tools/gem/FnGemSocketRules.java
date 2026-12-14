package io.github.imazere.fnamplifications.tools.gem;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;

/** Upstream drag/socket weapon-type gates (G5). */
public final class FnGemSocketRules {
    private FnGemSocketRules() {}

    public static boolean canSocket(ItemStack gear, String gemPath, Player player) {
        if (gear.isEmpty() || gemPath == null || gemPath.isBlank()) {
            return false;
        }
        if (FnGemSockets.isRunePath(gemPath)) {
            return isHumanoidArmor(gear);
        }
        if (gemPath.contains("unbind") || gemPath.contains("display") || gemPath.equals("fn_gem_fine_jasper_crafting")) {
            return true;
        }
        if (isArmorOnlyGem(gemPath)) {
            return isHumanoidArmor(gear);
        }
        if (isBootsOnlyGem(gemPath)) {
            return equippableSlot(gear) == EquipmentSlot.FEET;
        }
        if (FnGemThrownWeaponRunner.canThrow(gear, gemPath)) {
            return true;
        }
        if (isWeaponGem(gemPath)) {
            return isWeapon(gear);
        }
        return isWeapon(gear) || isHumanoidArmor(gear);
    }

    public static boolean isHumanoidArmor(ItemStack stack) {
        Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
        return equippable != null && equippable.slot().getType() == EquipmentSlot.Type.HUMANOID_ARMOR;
    }

    private static EquipmentSlot equippableSlot(ItemStack stack) {
        Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
        return equippable == null ? null : equippable.slot();
    }

    private static boolean isWeapon(ItemStack stack) {
        return FnGemUpstreamHandlers.isSword(stack)
                || FnGemUpstreamHandlers.isAxe(stack)
                || stack.getItem() instanceof net.minecraft.world.item.BowItem
                || stack.getItem() instanceof net.minecraft.world.item.CrossbowItem
                || stack.getItem() instanceof net.minecraft.world.item.TridentItem;
    }

    private static boolean isWeaponGem(String path) {
        return !isArmorOnlyGem(path) && !isBootsOnlyGem(path);
    }

    private static boolean isArmorOnlyGem(String path) {
        return switch (path) {
            case "fn_gem_adamantine", "fn_gem_stout", "fn_gem_awaken", "fn_gem_arrow_avert",
                    "fn_gem_parry", "fn_gem_shockwave", "fn_gem_celerity", "fn_gem_impostor", "fn_gem_guardian",
                    "fn_gem_smoke_criminal", "fn_gem_thorn_away", "fn_gem_disrupted" -> true;
            default -> false;
        };
    }

    private static boolean isBootsOnlyGem(String path) {
        return "fn_gem_avenge".equals(path);
    }
}