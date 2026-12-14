package io.github.imazere.fnamplifications.bridge;

import java.util.Optional;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.fnamplifications.tools.staff.FnStaffEffects;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

@EventBusSubscriber(modid = FNAmplifications.MOD_ID)
public final class FnStaffGameEvents {
    private FnStaffGameEvents() {}

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.level().isClientSide()) {
            return;
        }
        if (event.getHand() != InteractionHand.MAIN_HAND) {
            return;
        }
        ItemStack stack = event.getItemStack();
        Optional<SlimefunItemId> id = staffId(stack);
        if (id.isEmpty() || !isStaff(id.get())) {
            return;
        }
        if (!canUse(player, id.get())) {
            return;
        }
        if (UpstreamFnResidual.FN_STAFF_LOCOMOTION.equals(id.get())) {
            return;
        }
        if (UpstreamFnResidual.FN_STAFF_FORCE.equals(id.get()) || FnStaffEffects.cast(player, id.get(), stack, false)) {
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onLeftClick(PlayerInteractEvent.LeftClickEmpty event) {
        handleLeft(playerFrom(event), event.getHand());
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        handleLeft(playerFrom(event), event.getHand());
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.level().isClientSide()) {
            return;
        }
        if (event.getHand() != InteractionHand.MAIN_HAND) {
            return;
        }
        if (!(event.getTarget() instanceof LivingEntity living)) {
            return;
        }
        ItemStack stack = player.getItemInHand(event.getHand());
        if (!UpstreamFnResidual.FN_STAFF_LOCOMOTION.equals(staffId(stack).orElse(null))) {
            return;
        }
        if (!canUse(player, UpstreamFnResidual.FN_STAFF_LOCOMOTION)) {
            return;
        }
        if (FnStaffEffects.captureEntity(player, stack, living)) {
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
        }
    }

    private static void handleLeft(ServerPlayer player, InteractionHand hand) {
        if (player == null || hand != InteractionHand.MAIN_HAND) {
            return;
        }
        ItemStack stack = player.getItemInHand(hand);
        Optional<SlimefunItemId> id = staffId(stack);
        if (id.isEmpty() || !isStaff(id.get()) || !canUse(player, id.get())) {
            return;
        }
        if (!UpstreamFnResidual.FN_STAFF_LOCOMOTION.equals(id.get())) {
            return;
        }
        FnStaffEffects.cast(player, id.get(), stack, true);
    }

    private static ServerPlayer playerFrom(PlayerInteractEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.level().isClientSide()) {
            return null;
        }
        return player;
    }

    private static Optional<SlimefunItemId> staffId(ItemStack stack) {
        return LogicalItemStackBridge.fromItemStack(stack).slimefunId();
    }

    private static boolean isStaff(SlimefunItemId id) {
        return UpstreamFnResidual.allStaffIds().contains(id);
    }

    private static boolean canUse(ServerPlayer player, SlimefunItemId itemId) {
        GuideIndex guide;
        try {
            guide = Slimefun.api().guide();
        } catch (IllegalStateException ex) {
            return true;
        }
        return guide.progress().of(player.getUUID()).canAccessItem(guide.researches(), itemId);
    }
}