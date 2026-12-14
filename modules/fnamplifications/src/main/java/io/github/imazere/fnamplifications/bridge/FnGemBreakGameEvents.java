package io.github.imazere.fnamplifications.bridge;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Prediction;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.tools.gem.FnGemSockets;

@EventBusSubscriber(modid = FNAmplifications.MOD_ID)
public final class FnGemBreakGameEvents {
    private static final double VACUUM_RADIUS = 2.5;

    private FnGemBreakGameEvents() {}

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onBreak(BreakBlockEvent event) {
        if (!(event.getPlayer() instanceof ServerPlayer player) || !(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        if (!hasTelepathy(player.getMainHandItem()) && !hasTelepathy(player.getOffhandItem())) {
            return;
        }
        AABB box = new AABB(event.getPos()).inflate(VACUUM_RADIUS);
        for (ItemEntity entity : level.getEntitiesOfClass(ItemEntity.class, box)) {
            if (!entity.isAlive()) {
                continue;
            }
            ItemStack stack = entity.getItem();
            if (stack.isEmpty()) {
                continue;
            }
            if (player.addItem(stack)) {
                entity.discard();
            } else {
                player.drop(stack, false, Prediction.PREDICTED);
                entity.discard();
            }
        }
    }

    private static boolean hasTelepathy(ItemStack stack) {
        return FnGemSockets.socketedPaths(stack).contains("fn_gem_telepathy");
    }
}