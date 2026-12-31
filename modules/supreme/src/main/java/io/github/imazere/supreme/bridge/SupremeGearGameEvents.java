package io.github.imazere.supreme.bridge;

import java.util.Optional;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEquipmentChangeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Survival thornium enchant sync on equip / use (not {@code noteTierUse} counters). */
@EventBusSubscriber(modid = Supreme.MOD_ID)
public final class SupremeGearGameEvents {
    private SupremeGearGameEvents() {}

    @SubscribeEvent
    public static void onEquip(LivingEquipmentChangeEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer)) {
            return;
        }
        syncStack(event.getTo());
    }

    @SubscribeEvent
    public static void onUse(PlayerInteractEvent.RightClickItem event) {
        if (event.getLevel().isClientSide() || event.getHand() != InteractionHand.MAIN_HAND) {
            return;
        }
        syncStack(event.getItemStack());
    }

    static void syncStack(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return;
        }
        Optional<SlimefunItemId> id = LogicalItemStackBridge.fromItemStack(stack).slimefunId();
        if (id.isEmpty() || !SupremeGearEnchantApplicator.tierRequiresEnchant(id.get())) {
            return;
        }
        if (!SupremeGearEnchantApplicator.stackHasEnchantComponents(stack)) {
            SupremeGearEnchantApplicator.applyFabricatorEnchant(id.get(), stack);
        }
    }

    /** Tests and fabricator logic call this for non-event paths. */
    public static void syncEquipped(ServerPlayer player, EquipmentSlot slot) {
        syncStack(player.getItemBySlot(slot));
    }
}