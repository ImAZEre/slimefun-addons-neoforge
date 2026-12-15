package io.github.imazere.slimefunwarfare.bridge;

import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.ExplosionEvent;

import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.gameplay.WarfareNuclearBomb;
import io.github.imazere.slimefunwarfare.items.Explosives;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

@EventBusSubscriber(modid = SlimefunWarfare.MOD_ID)
public final class WarfareNukeGameEvents {
    private WarfareNukeGameEvents() {}

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide() || event.getHand() != InteractionHand.MAIN_HAND) {
            return;
        }
        Optional<SlimefunItemId> held = slimefunId(event.getItemStack());
        if (held.isEmpty() || !Explosives.NUCLEAR_BOMB.equals(held.get())) {
            return;
        }
        if (!(event.getLevel() instanceof ServerLevel level) || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        BlockPos place = event.getPos().relative(event.getFace());
        boolean armed =
                WarfareNuclearBomb.tryPlaceNeoForge(
                        Slimefun.api().guide(), Slimefun.api(), player.getUUID(), level, place);
        if (!armed) {
            return;
        }
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onExplosionStart(ExplosionEvent.Start event) {
        Level level = event.getLevel();
        if (level.isClientSide()) {
            return;
        }
        if (!(event.getExplosion().getDirectSourceEntity() instanceof PrimedTnt tnt)) {
            return;
        }
        if (!WarfareNuclearBomb.isArmedNukeTnt(tnt.getUUID())) {
            return;
        }
        event.setCanceled(true);
        tnt.discard();
        WarfareNuclearBomb.detonateAt(level, tnt.getX(), tnt.getY(), tnt.getZ());
    }

    private static Optional<SlimefunItemId> slimefunId(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return Optional.empty();
        }
        return LogicalItemStackBridge.fromItemStack(stack).slimefunId();
    }
}