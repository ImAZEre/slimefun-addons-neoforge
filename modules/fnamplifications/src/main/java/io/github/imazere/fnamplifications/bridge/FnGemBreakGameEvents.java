package io.github.imazere.fnamplifications.bridge;

import java.util.Iterator;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockDropsEvent;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.tools.gem.FnGemSockets;
import io.github.imazere.fnamplifications.tools.gem.FnGemUpstreamHandlers;

@EventBusSubscriber(modid = FNAmplifications.MOD_ID)
public final class FnGemBreakGameEvents {
    private FnGemBreakGameEvents() {}

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onBlockDrops(BlockDropsEvent event) {
        if (!(event.getBreaker() instanceof ServerPlayer player)) {
            return;
        }
        ItemStack main = player.getMainHandItem();
        FnGemUpstreamHandlers.onBlockBreak(player, main, event.getState());
        if (!hasTelepathy(main) && !hasTelepathy(player.getOffhandItem())) {
            return;
        }
        Iterator<ItemEntity> drops = event.getDrops().iterator();
        while (drops.hasNext()) {
            ItemEntity entity = drops.next();
            ItemStack stack = entity.getItem();
            if (stack.isEmpty()) {
                continue;
            }
            ItemStack copy = stack.copy();
            if (player.addItem(copy)) {
                drops.remove();
                entity.discard();
            }
        }
    }

    private static boolean hasTelepathy(ItemStack stack) {
        return FnGemSockets.socketedPaths(stack).contains("fn_gem_telepathy");
    }
}