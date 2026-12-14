package io.github.imazere.fnamplifications.bridge;

import java.util.Optional;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.fnamplifications.tools.quiver.FnQuiverStorage;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

@EventBusSubscriber(modid = FNAmplifications.MOD_ID)
public final class FnQuiverGameEvents {
    private FnQuiverGameEvents() {}

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onUse(PlayerInteractEvent.RightClickItem event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.level().isClientSide()) {
            return;
        }
        ItemStack main = player.getMainHandItem();
        ItemStack off = player.getOffhandItem();
        Optional<SlimefunItemId> mainId = LogicalItemStackBridge.fromItemStack(main).slimefunId();

        boolean bowEquipped = main.getItem() instanceof BowItem
                || main.getItem() instanceof CrossbowItem
                || off.getItem() instanceof BowItem
                || off.getItem() instanceof CrossbowItem;

        if (bowEquipped && event.getHand() == InteractionHand.MAIN_HAND) {
            if (tryDrawForBow(player)) {
                event.setCanceled(true);
                event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
            }
            return;
        }

        if (main.is(Items.ARROW) || main.is(Items.SPECTRAL_ARROW)) {
            if (depositArrowFromHand(player, main)) {
                event.setCanceled(true);
                event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
            }
            return;
        }

        if (mainId.isEmpty() || !UpstreamFnResidual.allQuiverIds().contains(mainId.get())) {
            return;
        }
        if (!canUse(player, mainId.get())) {
            return;
        }
        FnQuiverStorage.ensureCapacity(main);

        if (player.isShiftKeyDown() && FnQuiverStorage.arrows(main) > 0) {
            if (player.getInventory().add(FnQuiverStorage.arrowStack(main).copy())) {
                FnQuiverStorage.setArrows(main, FnQuiverStorage.arrows(main) - 1);
                player.setItemInHand(InteractionHand.MAIN_HAND, main);
                event.setCanceled(true);
                event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
            }
        }
    }

    private static boolean depositArrowFromHand(ServerPlayer player, ItemStack arrowHand) {
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            Optional<SlimefunItemId> id = LogicalItemStackBridge.fromItemStack(stack).slimefunId();
            if (id.isEmpty() || !UpstreamFnResidual.allQuiverIds().contains(id.get())) {
                continue;
            }
            if (!canUse(player, id.get())) {
                continue;
            }
            FnQuiverStorage.ensureCapacity(stack);
            if (!FnQuiverStorage.acceptsArrow(stack, arrowHand)) {
                continue;
            }
            int stored = FnQuiverStorage.arrows(stack);
            if (stored >= FnQuiverStorage.capacity(stack)) {
                continue;
            }
            FnQuiverStorage.setArrows(stack, stored + 1);
            arrowHand.shrink(1);
            player.setItemInHand(InteractionHand.MAIN_HAND, arrowHand);
            player.getInventory().setItem(i, stack);
            return true;
        }
        return false;
    }

    private static boolean tryDrawForBow(ServerPlayer player) {
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            Optional<SlimefunItemId> id = LogicalItemStackBridge.fromItemStack(stack).slimefunId();
            if (id.isEmpty() || !UpstreamFnResidual.allQuiverIds().contains(id.get())) {
                continue;
            }
            if (!canUse(player, id.get())) {
                continue;
            }
            FnQuiverStorage.ensureCapacity(stack);
            if (FnQuiverStorage.arrows(stack) <= 0) {
                continue;
            }
            ItemStack arrow = FnQuiverStorage.arrowStack(stack);
            if (!player.getInventory().add(arrow.copy())) {
                player.sendSystemMessage(net.minecraft.network.chat.Component.literal("Inventory full — cannot draw from quiver."));
                return true;
            }
            FnQuiverStorage.setArrows(stack, FnQuiverStorage.arrows(stack) - 1);
            player.getInventory().setItem(i, stack);
            return true;
        }
        return false;
    }

    private static boolean canUse(ServerPlayer player, SlimefunItemId id) {
        try {
            GuideIndex guide = Slimefun.api().guide();
            return guide.progress().of(player.getUUID()).canAccessItem(guide.researches(), id);
        } catch (IllegalStateException ex) {
            return true;
        }
    }
}