package io.github.imazere.fnamplifications.bridge;

import java.util.Optional;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.fnamplifications.tools.stick.FnMysteryStickEffects;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

@EventBusSubscriber(modid = FNAmplifications.MOD_ID)
public final class FnMysteryStickGameEvents {
    private FnMysteryStickGameEvents() {}

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onUse(PlayerInteractEvent.RightClickItem event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.level().isClientSide()) {
            return;
        }
        if (event.getHand() != InteractionHand.MAIN_HAND) {
            return;
        }
        ItemStack stack = player.getMainHandItem();
        Optional<SlimefunItemId> id = LogicalItemStackBridge.fromItemStack(stack).slimefunId();
        if (id.isEmpty() || !UpstreamFnResidual.allMysteryStickIds().contains(id.get())) {
            return;
        }
        if (!canUse(player, id.get())) {
            return;
        }
        if (FnMysteryStickEffects.onUse(player, id.get(), stack)) {
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
        }
    }

    @SubscribeEvent
    public static void onDamage(LivingIncomingDamageEvent event) {
        if (event.getEntity().level().isClientSide()) {
            return;
        }
        var source = event.getSource();
        if (!(source.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        ItemStack hand = player.getMainHandItem();
        if (!FnMysteryStickEffects.isTransformedWeapon(hand)) {
            return;
        }
        String origin = hand.get(io.github.imazere.fnamplifications.registry.FnModDataComponents.MYSTERY_STICK_ORIGIN.get());
        SlimefunItemId stickId = new SlimefunItemId(FNAmplifications.MOD_ID, origin);
        FnMysteryStickEffects.onHit(player, event.getEntity(), stickId);
        boolean projectile = io.github.imazere.fnamplifications.tools.stick.FnMysteryStickHighTier.isArrowProjectile(
                event.getSource());
        FnMysteryStickEffects.onSwingCombat(
                player, event.getEntity(), origin, event.getAmount(), projectile);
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