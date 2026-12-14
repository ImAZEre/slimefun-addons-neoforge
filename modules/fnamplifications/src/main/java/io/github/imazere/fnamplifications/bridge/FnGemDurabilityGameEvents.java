package io.github.imazere.fnamplifications.bridge;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.tools.gem.FnGemSockets;
import io.github.imazere.fnamplifications.tools.gem.FnGemUpstreamHandlers;

@EventBusSubscriber(modid = FNAmplifications.MOD_ID)
public final class FnGemDurabilityGameEvents {
    private static final Map<UUID, Map<EquipmentSlot, Integer>> SNAPSHOT = new HashMap<>();

    private FnGemDurabilityGameEvents() {}

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void snapshot(LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.level().isClientSide()) {
            return;
        }
        if (event.getAmount() <= 0) {
            return;
        }
        Map<EquipmentSlot, Integer> slots = new EnumMap<>(EquipmentSlot.class);
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            ItemStack stack = player.getItemBySlot(slot);
            if (!stack.isEmpty() && stack.isDamageableItem()) {
                slots.put(slot, stack.getDamageValue());
            }
        }
        SNAPSHOT.put(player.getUUID(), slots);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void restoreIfProtected(LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.level().isClientSide()) {
            return;
        }
        Map<EquipmentSlot, Integer> before = SNAPSHOT.remove(player.getUUID());
        if (before == null || event.isCanceled()) {
            return;
        }
        boolean protectTools = false;
        boolean protectArmor = false;
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            ItemStack stack = player.getItemBySlot(slot);
            for (String path : FnGemSockets.socketedPaths(stack)) {
                if ("fn_gem_adamantine".equals(path) && slot.getType() == EquipmentSlot.Type.HAND) {
                    protectTools |= FnGemUpstreamHandlers.rollProc(path, FnGemSockets.tier(stack), player.getRandom());
                }
                if ("fn_gem_stout".equals(path) && slot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR) {
                    protectArmor |= FnGemUpstreamHandlers.rollProc(path, FnGemSockets.tier(stack), player.getRandom());
                }
            }
        }
        if (!protectTools && !protectArmor) {
            return;
        }
        for (var entry : before.entrySet()) {
            EquipmentSlot slot = entry.getKey();
            if (slot.getType() == EquipmentSlot.Type.HAND && !protectTools) {
                continue;
            }
            if (slot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR && !protectArmor) {
                continue;
            }
            ItemStack stack = player.getItemBySlot(slot);
            if (!stack.isEmpty() && stack.isDamageableItem()) {
                stack.setDamageValue(entry.getValue());
            }
        }
    }
}
