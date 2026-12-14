package io.github.imazere.galactifun.bridge;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockDropsEvent;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.world.GalWorldMaterialMappings;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

@EventBusSubscriber(modid = Galactifun.MOD_ID)
public final class GalWorldMaterialGameEvents {
    private GalWorldMaterialGameEvents() {}

    @SubscribeEvent
    public static void onBlockDrops(BlockDropsEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        String dimension = level.dimension().identifier().toString();
        String blockId =
                BuiltInRegistries.BLOCK.getKey(event.getState().getBlock()).toString();
        GalWorldMaterialMappings.dropFor(dimension, blockId).ifPresent(drop -> replaceDrops(event, drop));
    }

    private static void replaceDrops(BlockDropsEvent event, SlimefunItemId drop) {
        ItemStack stack = LogicalItemStackBridge.toItemStack(
                io.github.imazere.slimefun.api.inventory.LogicalItemStack.of(drop, drop.toString(), 1));
        if (stack.isEmpty()) {
            return;
        }
        event.getDrops().clear();
        var pos = event.getPos();
        event.getDrops()
                .add(new net.minecraft.world.entity.item.ItemEntity(
                        event.getLevel(),
                        pos.getX() + 0.5,
                        pos.getY() + 0.5,
                        pos.getZ() + 0.5,
                        stack));
    }
}