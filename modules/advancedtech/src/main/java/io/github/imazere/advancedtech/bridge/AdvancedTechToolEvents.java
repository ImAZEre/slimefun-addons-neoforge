package io.github.imazere.advancedtech.bridge;

import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

import io.github.imazere.advancedtech.AdvancedTech;
import io.github.imazere.advancedtech.tools.HandheldDiggerLogic;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefun.bridge.world.SlimefunBlockBreakHooks;

/**
 * World FX for handheld diggers — breaks the upstream area around the origin block.
 */
@EventBusSubscriber(modid = AdvancedTech.MOD_ID)
public final class AdvancedTechToolEvents {
    private static final ThreadLocal<Boolean> BREAKING = ThreadLocal.withInitial(() -> Boolean.FALSE);

    private AdvancedTechToolEvents() {}

    @SubscribeEvent
    public static void onBreak(BreakBlockEvent event) {
        if (Boolean.TRUE.equals(BREAKING.get()) || event.getLevel().isClientSide()) {
            return;
        }
        Player player = event.getPlayer();
        if (player == null || player.isShiftKeyDown()) {
            return;
        }
        ItemStack stack = player.getMainHandItem();
        Optional<SlimefunItemId> id = LogicalItemStackBridge.fromItemStack(stack).slimefunId();
        if (id.isEmpty() || !HandheldDiggerLogic.isDigger(id.get())) {
            return;
        }
        if (!(event.getLevel() instanceof ServerLevel serverLevel)) {
            return;
        }
        BlockPos origin = event.getPos();
        BREAKING.set(Boolean.TRUE);
        try {
            for (HandheldDiggerLogic.Offset offset : HandheldDiggerLogic.offsets(id.get())) {
                BlockPos at = origin.offset(offset.dx(), offset.dy(), offset.dz());
                BlockState state = serverLevel.getBlockState(at);
                if (!SlimefunBlockBreakHooks.tryBreakArea(serverLevel, at, player)) {
                    continue;
                }
                // Upstream ExplosiveTool* damages the tool once per broken block when enabled.
                if (!stack.isEmpty()) {
                    stack.hurtAndBreak(1, serverLevel, player instanceof net.minecraft.server.level.ServerPlayer sp
                            ? sp
                            : null, broken -> {});
                }
            }
        } finally {
            BREAKING.set(Boolean.FALSE);
        }
    }
}
