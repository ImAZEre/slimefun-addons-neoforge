package io.github.imazere.fnamplifications.bridge;

import java.util.List;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.tools.gem.FnGemCombatEffects;
import io.github.imazere.fnamplifications.tools.gem.FnGemSockets;

/** Socketed magical runes on worn gear grant passive effects. */
@EventBusSubscriber(modid = FNAmplifications.MOD_ID)
public final class FnGemPassiveGameEvents {
    private FnGemPassiveGameEvents() {}

    @SubscribeEvent
    public static void onTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.level().isClientSide()) {
            return;
        }
        if (player.tickCount % 40 != 0) {
            return;
        }
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (slot.getType() != EquipmentSlot.Type.HUMANOID_ARMOR && slot != EquipmentSlot.MAINHAND && slot != EquipmentSlot.OFFHAND) {
                continue;
            }
            ItemStack stack = player.getItemBySlot(slot);
            for (String path : FnGemSockets.socketedPaths(stack)) {
                if (FnGemSockets.isRunePath(path)) {
                    FnGemCombatEffects.applyRunePassive(player, path);
                }
            }
        }
    }
}