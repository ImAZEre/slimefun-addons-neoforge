package io.github.imazere.fnamplifications.bridge;

import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.items.UpstreamFnDeepen;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

@EventBusSubscriber(modid = FNAmplifications.MOD_ID)
public final class FnHandheldWorkerGameEvents {
    private static final boolean HANDHELD_WORKER_WIRED = true;

    private FnHandheldWorkerGameEvents() {}

    public static boolean handheldWorkerWired() {
        return HANDHELD_WORKER_WIRED;
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onBlockUse(PlayerInteractEvent.RightClickBlock event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.level().isClientSide()) {
            return;
        }
        ItemStack stack = event.getItemStack();
        Optional<SlimefunItemId> id = LogicalItemStackBridge.fromItemStack(stack).slimefunId();
        if (id.isEmpty() || !canUse(player, id.get())) {
            return;
        }
        if (event.getHand() != InteractionHand.MAIN_HAND) {
            return;
        }
        ServerLevel level = (ServerLevel) player.level();
        BlockPos target = event.getPos();
        BlockState state = level.getBlockState(target);
        if (id.get().equals(UpstreamFnDeepen.FN_BLOCK_ROTATOR)) {
            if (!state.isAir() && state.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) {
                level.setBlock(target, state.rotate(Rotation.CLOCKWISE_90), 3);
                event.setCanceled(true);
                event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
            }
        } else if (id.get().equals(UpstreamFnDeepen.FN_AUTO_LADDER)) {
            Direction face = event.getFace();
            BlockPos place = target.relative(face);
            if (level.getBlockState(place).isAir()
                    && Blocks.LADDER.defaultBlockState().canSurvive(level, place)) {
                level.setBlock(
                        place,
                        Blocks.LADDER
                                .defaultBlockState()
                                .setValue(BlockStateProperties.HORIZONTAL_FACING, face.getOpposite()),
                        3);
                event.setCanceled(true);
                event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
            }
        }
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