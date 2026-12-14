package io.github.imazere.galactifun.bridge;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Equip space suit pieces from hand (upstream helmet right-click equip). */
@EventBusSubscriber(modid = Galactifun.MOD_ID)
public final class GalSuitGameEvents {
    private GalSuitGameEvents() {}

    @SubscribeEvent
    public static void onEquipSuit(PlayerInteractEvent.RightClickItem event) {
        if (event.getLevel().isClientSide() || event.getHand() != InteractionHand.MAIN_HAND) {
            return;
        }
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        var id = LogicalItemStackBridge.fromItemStack(event.getItemStack()).slimefunId();
        if (id.isEmpty()) {
            return;
        }
        EquipmentSlot slot = slotFor(id.get());
        if (slot == null) {
            return;
        }
        ItemStack current = player.getItemBySlot(slot);
        if (!current.isEmpty()) {
            return;
        }
        ItemStack piece = event.getItemStack().copyWithCount(1);
        player.setItemSlot(slot, piece);
        event.getItemStack().shrink(1);
        event.setCanceled(true);
    }

    private static EquipmentSlot slotFor(io.github.imazere.slimefun.api.item.SlimefunItemId id) {
        if (RocketsAndSuits.SPACE_SUIT_HELMET.equals(id)) {
            return EquipmentSlot.HEAD;
        }
        if (RocketsAndSuits.SPACE_SUIT_CHEST.equals(id)) {
            return EquipmentSlot.CHEST;
        }
        if (RocketsAndSuits.SPACE_SUIT_PANTS.equals(id)) {
            return EquipmentSlot.LEGS;
        }
        if (RocketsAndSuits.SPACE_SUIT_BOOTS.equals(id)) {
            return EquipmentSlot.FEET;
        }
        return null;
    }
}