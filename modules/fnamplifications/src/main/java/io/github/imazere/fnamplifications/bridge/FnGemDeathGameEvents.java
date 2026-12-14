package io.github.imazere.fnamplifications.bridge;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.tools.gem.FnGemUpstreamHandlers;

@EventBusSubscriber(modid = FNAmplifications.MOD_ID)
public final class FnGemDeathGameEvents {
    private FnGemDeathGameEvents() {}

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.level().isClientSide()) {
            return;
        }
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (slot.getType() != EquipmentSlot.Type.HUMANOID_ARMOR) {
                continue;
            }
            ItemStack armor = player.getItemBySlot(slot);
            if (FnGemUpstreamHandlers.tryAwakenOnDeath(player, armor)) {
                event.setCanceled(true);
            }
        }
        FnGemUpstreamHandlers.tryAvengeOnDeath(player, player.getItemBySlot(EquipmentSlot.FEET));
    }
}
