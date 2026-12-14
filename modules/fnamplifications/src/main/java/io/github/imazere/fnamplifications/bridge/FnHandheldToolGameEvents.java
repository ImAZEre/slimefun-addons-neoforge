package io.github.imazere.fnamplifications.bridge;

import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.fnamplifications.tools.FnToolBehaviors;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

@EventBusSubscriber(modid = FNAmplifications.MOD_ID)
public final class FnHandheldToolGameEvents {
    private FnHandheldToolGameEvents() {}

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onUse(PlayerInteractEvent.RightClickItem event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.level().isClientSide()) {
            return;
        }
        ItemStack stack = event.getItemStack();
        Optional<SlimefunItemId> id = LogicalItemStackBridge.fromItemStack(stack).slimefunId();
        if (id.isEmpty() || !canUse(player, id.get())) {
            return;
        }
        if (id.get().equals(UpstreamFnResidual.FN_ORIENT_PEARL)) {
            Items.ENDER_PEARL.use(player.level(), player, InteractionHand.MAIN_HAND);
            stack.shrink(1);
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
        } else if (id.get().equals(UpstreamFnResidual.FN_THROWABLE_TORCH)) {
            BlockHitResult hit = raycast(player, 8);
            if (hit != null && hit.getType() == HitResult.Type.BLOCK) {
                BlockPos place = hit.getBlockPos().relative(hit.getDirection());
                ServerLevel level = (ServerLevel) player.level();
                if (level.getBlockState(place).isAir()) {
                    level.setBlockAndUpdate(place, Blocks.TORCH.defaultBlockState());
                }
            }
            stack.shrink(1);
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onBreak(BreakBlockEvent event) {
        if (event.getLevel().isClientSide() || !(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        if (!(event.getPlayer() instanceof ServerPlayer player)) {
            return;
        }
        ItemStack tool = player.getMainHandItem();
        Optional<SlimefunItemId> id = LogicalItemStackBridge.fromItemStack(tool).slimefunId();
        if (id.isEmpty() || !canUse(player, id.get())) {
            return;
        }
        boolean autoPlant = id.get().equals(UpstreamFnResidual.FN_HOE_5X5_AUTO_PLANT);
        if (!id.get().equals(UpstreamFnResidual.FN_HOE_5X5) && !autoPlant) {
            return;
        }
        BlockPos origin = event.getPos();
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                BlockPos pos = origin.offset(dx, 0, dz);
                BlockState state = level.getBlockState(pos);
                if (state.getBlock() instanceof CropBlock crop && crop.isMaxAge(state)) {
                    level.destroyBlock(pos, true, player);
                    FnToolBehaviors.HOE_HARVESTS.incrementAndGet();
                    if (autoPlant) {
                        level.setBlock(pos, crop.getStateForAge(0), 3);
                    }
                }
            }
        }
    }

    private static BlockHitResult raycast(ServerPlayer player, double range) {
        return (BlockHitResult) player.pick(range, 0f, false);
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