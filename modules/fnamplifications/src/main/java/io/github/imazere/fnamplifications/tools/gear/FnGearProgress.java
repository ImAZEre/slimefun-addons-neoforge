package io.github.imazere.fnamplifications.tools.gear;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

import io.github.imazere.fnamplifications.registry.FnModDataComponents;
import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

public final class FnGearProgress {
    private static final int MAX_LEVEL = 30;
    private static final int START_XP_MAX = 50;
    private static final int XP_INCREMENT = 25;

    private FnGearProgress() {}

    public static boolean isFnGear(ItemStack stack) {
        return LogicalItemStackBridge.fromItemStack(stack)
                .slimefunId()
                .map(UpstreamFnResidual.allGearIds()::contains)
                .orElse(false);
    }

    public static void ensureDefaults(ItemStack stack) {
        if (!isFnGear(stack)) {
            return;
        }
        if (!stack.has(FnModDataComponents.FN_GEAR_LEVEL.get())) {
            stack.set(FnModDataComponents.FN_GEAR_LEVEL.get(), 1);
        }
        if (!stack.has(FnModDataComponents.FN_GEAR_PROGRESS_MAX.get())) {
            stack.set(FnModDataComponents.FN_GEAR_PROGRESS_MAX.get(), START_XP_MAX);
        }
        if (!stack.has(FnModDataComponents.FN_GEAR_PROGRESS.get())) {
            stack.set(FnModDataComponents.FN_GEAR_PROGRESS.get(), 0);
        }
    }

    public static void onDefenderHit(ServerPlayer player, ItemStack armor) {
        if (!isFnGear(armor)) {
            return;
        }
        ensureDefaults(armor);
        int level = armor.get(FnModDataComponents.FN_GEAR_LEVEL.get());
        if (level >= MAX_LEVEL) {
            return;
        }
        int progress = armor.get(FnModDataComponents.FN_GEAR_PROGRESS.get());
        int max = armor.get(FnModDataComponents.FN_GEAR_PROGRESS_MAX.get());
        progress++;
        if (progress >= max) {
            final int newLevel = level + 1;
            progress = 0;
            max += XP_INCREMENT;
            armor.set(FnModDataComponents.FN_GEAR_LEVEL.get(), newLevel);
            armor.set(FnModDataComponents.FN_GEAR_PROGRESS_MAX.get(), max);
            player.playSound(SoundEvents.UI_TOAST_CHALLENGE_COMPLETE, 1f, 1f);
            player.sendSystemMessage(Component.literal("FN gear leveled up! (level " + newLevel + ")"));
            gearPath(armor).ifPresent(path -> FnGearLevelLadder.syncPiece(armor, path, newLevel, player.registryAccess()));
            if (newLevel % 5 == 0) {
                player.sendSystemMessage(Component.literal("FN Gear attributes has been increased!"));
            }
        }
        armor.set(FnModDataComponents.FN_GEAR_PROGRESS.get(), progress);
        player.setItemSlot(slotFor(armor, player), armor);
    }

    public static boolean tieredPassivesWired() {
        return FnGearLevelLadder.isLoaded("fn_gear_boots")
                && FnGearLevelLadder.isLoaded("fn_gear_chestplate")
                && FnGearLevelLadder.isLoaded("fn_gear_helmet")
                && FnGearLevelLadder.isLoaded("fn_gear_leggings")
                && FnGearLevelLadder.attributesWired();
    }

    public static void applyPassiveBonuses(ServerPlayer player) {
        boolean fullSet = wearingFullFnSet(player);
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (slot.getType() != EquipmentSlot.Type.HUMANOID_ARMOR) {
                continue;
            }
            ItemStack armor = player.getItemBySlot(slot);
            if (!isFnGear(armor)) {
                continue;
            }
            ensureDefaults(armor);
            int level = armor.get(FnModDataComponents.FN_GEAR_LEVEL.get());
            gearPath(armor).ifPresent(path -> FnGearLevelLadder.syncPiece(armor, path, level, player.registryAccess()));
            if (level >= 3 && slot == EquipmentSlot.FEET) {
                player.addEffect(new MobEffectInstance(MobEffects.SPEED, 80, Math.min(2, level / 12), false, true));
            }
            if (level >= 6 && slot == EquipmentSlot.LEGS) {
                player.addEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 80, Math.min(1, level / 15), false, true));
            }
            if (level >= 9 && slot == EquipmentSlot.HEAD) {
                player.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 80, 0, false, true));
            }
            if (level >= 5) {
                player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 80, Math.min(2, level / 10), false, true));
            }
            if (level >= 15 && slot == EquipmentSlot.CHEST) {
                player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 80, Math.min(1, level / 20), false, true));
            }
            if (level >= 15) {
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 80, 0, false, true));
            }
            if (level >= 30 && slot == EquipmentSlot.CHEST) {
                player.addEffect(new MobEffectInstance(MobEffects.SATURATION, 80, 0, false, false));
            }
        }
        if (fullSet) {
            player.addEffect(new MobEffectInstance(MobEffects.SATURATION, 40, 0, false, false));
        }
    }

    private static boolean wearingFullFnSet(ServerPlayer player) {
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (slot.getType() != EquipmentSlot.Type.HUMANOID_ARMOR) {
                continue;
            }
            if (!isFnGear(player.getItemBySlot(slot))) {
                return false;
            }
        }
        return true;
    }

    private static java.util.Optional<String> gearPath(ItemStack armor) {
        return LogicalItemStackBridge.fromItemStack(armor).slimefunId().map(SlimefunItemId::path);
    }

    private static EquipmentSlot slotFor(ItemStack armor, ServerPlayer player) {
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (player.getItemBySlot(slot) == armor) {
                return slot;
            }
        }
        return EquipmentSlot.CHEST;
    }
}