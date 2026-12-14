package io.github.imazere.fnamplifications.bridge;

import java.util.Optional;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.items.UpstreamFnDeepen;
import io.github.imazere.fnamplifications.registry.FnModDataComponents;
import io.github.imazere.fnamplifications.tools.gem.FnGemSockets;
import io.github.imazere.fnamplifications.tools.gem.FnGemUpstreamHandlers;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

@EventBusSubscriber(modid = FNAmplifications.MOD_ID)
public final class FnGemGameEvents {
    private FnGemGameEvents() {}

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onUse(PlayerInteractEvent.RightClickItem event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.level().isClientSide()) {
            return;
        }
        if (event.getHand() != InteractionHand.MAIN_HAND) {
            return;
        }
        ItemStack main = player.getMainHandItem();
        ItemStack off = player.getOffhandItem();
        Optional<SlimefunItemId> mainId = LogicalItemStackBridge.fromItemStack(main).slimefunId();
        if (mainId.isEmpty() || !canUse(player, mainId.get())) {
            return;
        }
        String path = mainId.get().path();

        if (UpstreamFnDeepen.allGemIds().contains(mainId.get()) || UpstreamFnDeepen.allRuneIds().contains(mainId.get())) {
            if (!off.isEmpty() && !FnGemSockets.isDisplayOrUtilityGem(path)) {
                if (FnGemSockets.addSocket(off, path)) {
                    FnGemSockets.setTier(off, Math.max(FnGemSockets.tier(off), FnGemSockets.tier(main)));
                    if ("fn_gem_retaliate".equals(path) && FnGemUpstreamHandlers.hasThrowGem(off)) {
                        off.set(FnModDataComponents.GEM_RETURN_WEAPON.get(), true);
                    }
                    main.shrink(1);
                    player.setItemInHand(InteractionHand.OFF_HAND, off);
                    event.setCanceled(true);
                    event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
                }
            }
            return;
        }

        if (path.contains("unbind") && path.startsWith("fn_gem_")) {
            if (!off.isEmpty() && FnGemSockets.removeLastSocket(off)) {
                main.shrink(1);
                player.setItemInHand(InteractionHand.OFF_HAND, off);
                event.setCanceled(true);
                event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
            }
            return;
        }

        if (mainId.get().equals(UpstreamFnDeepen.FN_GEM_UPGRADES_DISPLAY_ITEM) && isGemOrRune(off)) {
            int tier = FnGemSockets.tier(off);
            FnGemSockets.setTier(off, tier + 1);
            main.shrink(1);
            player.setItemInHand(InteractionHand.OFF_HAND, off);
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
            return;
        }

        if (mainId.get().equals(UpstreamFnDeepen.FN_GEM_DOWNGRADE_DISPLAY_ITEM) && isGemOrRune(off)) {
            int tier = FnGemSockets.tier(off);
            if (tier > 0) {
                FnGemSockets.setTier(off, tier - 1);
                main.shrink(1);
                player.setItemInHand(InteractionHand.OFF_HAND, off);
            }
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
        }
    }

    private static boolean isGemOrRune(ItemStack stack) {
        return LogicalItemStackBridge.fromItemStack(stack)
                .slimefunId()
                .map(id -> UpstreamFnDeepen.allGemIds().contains(id) || UpstreamFnDeepen.allRuneIds().contains(id))
                .orElse(false);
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