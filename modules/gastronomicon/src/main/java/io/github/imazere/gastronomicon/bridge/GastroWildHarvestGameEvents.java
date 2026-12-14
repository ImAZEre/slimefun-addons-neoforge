package io.github.imazere.gastronomicon.bridge;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Climate-tinted wild block drops (upstream {@code WildHarvestListener}). */
@EventBusSubscriber(modid = Gastronomicon.MOD_ID)
public final class GastroWildHarvestGameEvents {
    private static final float CHANCE = 0.12f;

    private GastroWildHarvestGameEvents() {}

    @SubscribeEvent
    public static void onBreak(BreakBlockEvent event) {
        if (event.getLevel().isClientSide() || !(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        BlockState state = event.getState();
        if (!state.is(Blocks.SHORT_GRASS) && !state.is(Blocks.TALL_GRASS) && !state.is(Blocks.FERN)) {
            return;
        }
        if (level.getRandom().nextFloat() > CHANCE) {
            return;
        }
        BlockPos pos = event.getPos();
        boolean cold = level.getBiome(pos).value().getBaseTemperature() < 0.35f;
        LogicalItemStack drop = LogicalItemStack.ofSlimefun(cold ? Crops.FIDDLEHEADS : Crops.ASPARAGUS, 1);
        var stack = LogicalItemStackBridge.toItemStack(drop);
        if (!stack.isEmpty()) {
            BlockPos dropAt = pos;
            level.addFreshEntity(
                    new net.minecraft.world.entity.item.ItemEntity(
                            level,
                            dropAt.getX() + 0.5,
                            dropAt.getY() + 0.5,
                            dropAt.getZ() + 0.5,
                            stack));
        }
    }
}