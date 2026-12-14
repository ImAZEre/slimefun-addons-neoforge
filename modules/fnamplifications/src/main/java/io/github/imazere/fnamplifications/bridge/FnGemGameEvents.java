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

        if (UpstreamFnDeepen.allRuneIds().contains(mainId.get())) {
            if (!off.isEmpty()
                    && io.github.imazere.fnamplifications.tools.gem.FnGemSocketRules.isHumanoidArmor(off)
                    && FnGemSockets.addSocket(off, path, player)) {
                main.shrink(1);
                player.setItemInHand(InteractionHand.OFF_HAND, off);
                event.setCanceled(true);
                event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
            }
            return;
        }
        if (UpstreamFnDeepen.allGemIds().contains(mainId.get())) {
            if (!off.isEmpty() && !FnGemSockets.isDisplayOrUtilityGem(path)) {
                if (FnGemSockets.addSocket(off, path, player)) {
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
            if (!off.isEmpty()) {
                var removed = FnGemSockets.removeLastSocketReturning(off);
                if (removed.isPresent()) {
                    if (player.getRandom().nextFloat() < unbindSuccessChance(path)) {
                        giveGem(player, removed.get(), Math.max(1, FnGemSockets.tier(off)));
                    }
                    main.shrink(1);
                    player.setItemInHand(InteractionHand.OFF_HAND, off);
                    event.setCanceled(true);
                    event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
                }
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

    private static float unbindSuccessChance(String unbindPath) {
        return switch (unbindPath) {
            case "fn_gem_precious_unbind" -> 1.0f;
            case "fn_gem_flawless_unbind" -> 0.85f;
            case "fn_gem_damaged_unbind" -> 0.65f;
            case "fn_gem_blemished_unbind" -> 0.45f;
            default -> 0.5f;
        };
    }

    private static void giveGem(ServerPlayer player, String gemPath, int tier) {
        SlimefunItemId id = new SlimefunItemId(FNAmplifications.MOD_ID, gemPath);
        ItemStack stack = LogicalItemStackBridge.toItemStack(
                io.github.imazere.slimefun.api.inventory.LogicalItemStack.ofSlimefun(id, 1));
        FnGemSockets.setTier(stack, tier);
        player.getInventory().add(stack);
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