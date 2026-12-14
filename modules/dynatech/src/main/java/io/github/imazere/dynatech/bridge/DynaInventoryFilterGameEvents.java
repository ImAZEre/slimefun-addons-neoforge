package io.github.imazere.dynatech.bridge;

import java.util.UUID;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.util.TriState;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.dynatech.DynaTech;
import io.github.imazere.dynatech.DynaTechRuntime;
import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefun.bridge.inventory.MachineChestMenu;
import io.github.imazere.slimefun.bridge.inventory.MachineInventory;
import io.github.imazere.slimefun.registry.ModDataComponents;

@EventBusSubscriber(modid = DynaTech.MOD_ID)
public final class DynaInventoryFilterGameEvents {
    private DynaInventoryFilterGameEvents() {}

    @SubscribeEvent
    public static void onOpen(PlayerInteractEvent.RightClickItem event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        DynaTechRuntime runtime = DynaTechRuntime.getOrNull();
        if (runtime == null) {
            return;
        }
        ItemStack stack = event.getItemStack();
        if (LogicalItemStackBridge.fromItemStack(stack).slimefunId().filter(Tools.INVENTORY_FILTER::equals).isEmpty()) {
            return;
        }
        UUID backpackId = ensureBackpackId(stack);
        var menu = runtime.filterBackpacks().openOrCreate(backpackId);
        MachineInventory inventory = new MachineInventory(menu);
        player.openMenu(
                new net.minecraft.world.SimpleMenuProvider(
                        (id, inv, p) ->
                                new MachineChestMenu(MenuType.GENERIC_9x1, id, inv, inventory, 1, null),
                        Component.literal("Inventory Filter")));
        event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onPickup(ItemEntityPickupEvent.Pre event) {
        DynaTechRuntime runtime = DynaTechRuntime.getOrNull();
        if (runtime == null) {
            return;
        }
        Player player = event.getPlayer();
        ItemEntity entity = event.getItemEntity();
        var logical = LogicalItemStackBridge.fromItemStack(entity.getItem());
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (LogicalItemStackBridge.fromItemStack(stack).slimefunId().filter(Tools.INVENTORY_FILTER::equals).isEmpty()) {
                continue;
            }
            UUID id = stack.get(ModDataComponents.BACKPACK_ID.get()) != null
                    ? UUID.fromString(stack.get(ModDataComponents.BACKPACK_ID.get()))
                    : null;
            if (id == null) {
                continue;
            }
            if (runtime.filterBackpacks().wouldReject(id, logical)) {
                entity.discard();
                event.setCanPickup(TriState.FALSE);
                return;
            }
        }
    }

    private static UUID ensureBackpackId(ItemStack stack) {
        String existing = stack.get(ModDataComponents.BACKPACK_ID.get());
        if (existing != null && !existing.isBlank()) {
            return UUID.fromString(existing);
        }
        UUID id = UUID.randomUUID();
        stack.set(ModDataComponents.BACKPACK_ID.get(), id.toString());
        return id;
    }
}