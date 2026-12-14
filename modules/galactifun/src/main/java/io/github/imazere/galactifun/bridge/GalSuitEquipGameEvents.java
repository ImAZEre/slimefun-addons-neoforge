package io.github.imazere.galactifun.bridge;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.atmosphere.GalSuitOxygen;
import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

@EventBusSubscriber(modid = Galactifun.MOD_ID)
public final class GalSuitEquipGameEvents {
    private GalSuitEquipGameEvents() {}

    @SubscribeEvent
    public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        ItemStack stack = event.getItemStack();
        EquipmentSlot slot = slotFor(stack);
        if (slot == null) {
            return;
        }
        if (!event.getHand().equals(InteractionHand.MAIN_HAND)) {
            return;
        }
        ItemStack current = player.getItemBySlot(slot);
        if (!current.isEmpty()) {
            return;
        }
        GalSuitOxygen.ensureComponents(stack);
        ItemStack toEquip = stack.copyWithCount(1);
        player.setItemSlot(slot, toEquip);
        stack.shrink(1);
        event.setCanceled(true);
    }

    private static EquipmentSlot slotFor(ItemStack stack) {
        return LogicalItemStackBridge.fromItemStack(stack)
                .slimefunId()
                .map(
                        id -> {
                            if (id.equals(RocketsAndSuits.SPACE_SUIT_HELMET)) {
                                return EquipmentSlot.HEAD;
                            }
                            if (id.equals(RocketsAndSuits.SPACE_SUIT_CHEST)) {
                                return EquipmentSlot.CHEST;
                            }
                            if (id.equals(RocketsAndSuits.SPACE_SUIT_PANTS)) {
                                return EquipmentSlot.LEGS;
                            }
                            if (id.equals(RocketsAndSuits.SPACE_SUIT_BOOTS)) {
                                return EquipmentSlot.FEET;
                            }
                            return null;
                        })
                .orElse(null);
    }
}