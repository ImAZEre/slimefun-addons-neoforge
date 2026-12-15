package io.github.imazere.slimefunwarfare.bridge;

import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.gameplay.DummyRuntime;
import io.github.imazere.slimefunwarfare.items.Melee;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

@EventBusSubscriber(modid = SlimefunWarfare.MOD_ID)
public final class WarfareDummyGameEvents {
    private WarfareDummyGameEvents() {}

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide() || event.getHand() != InteractionHand.MAIN_HAND) {
            return;
        }
        Optional<SlimefunItemId> held = slimefunId(event.getItemStack());
        if (held.isEmpty() || !Melee.DUMMY.equals(held.get())) {
            return;
        }
        if (!(event.getLevel() instanceof ServerLevel level) || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        if (DummyRuntime.hasSpawned(player.getUUID())) {
            DummyRuntime.removeTrainingDummy(player.getUUID(), level);
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
            return;
        }
        BlockPos clicked = event.getPos();
        Direction face = event.getFace();
        BlockPos spawn = clicked.relative(face);
        DummyRuntime.spawnTrainingDummy(level, player.getUUID(), spawn);
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
    }

    @SubscribeEvent
    public static void onDummyDamage(LivingIncomingDamageEvent event) {
        if (event.getEntity().level().isClientSide()) {
            return;
        }
        if (!DummyRuntime.isTrainingDummy(event.getEntity().getUUID())) {
            return;
        }
        Entity source = event.getSource().getEntity();
        if (!(source instanceof ServerPlayer attacker)) {
            return;
        }
        event.setCanceled(true);
        DummyRuntime.onTrainingDummyHit(event.getEntity().getUUID(), attacker.getUUID(), event.getAmount());
    }

    @SubscribeEvent
    public static void onInteractRemove(AttackEntityEvent event) {
        if (event.getEntity().level().isClientSide()) {
            return;
        }
        if (!DummyRuntime.isTrainingDummy(event.getTarget().getUUID())) {
            return;
        }
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        Optional<SlimefunItemId> held = slimefunId(player.getMainHandItem());
        if (held.isPresent() && Melee.DUMMY.equals(held.get())) {
            if (player.level() instanceof ServerLevel level) {
                DummyRuntime.removeTrainingDummy(player.getUUID(), level);
            }
            event.setCanceled(true);
        }
    }

    private static Optional<SlimefunItemId> slimefunId(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return Optional.empty();
        }
        return LogicalItemStackBridge.fromItemStack(stack).slimefunId();
    }
}