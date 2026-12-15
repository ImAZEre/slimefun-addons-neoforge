package io.github.imazere.infinityexpansion.tools;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;

import net.minecraft.core.BlockPos;

import io.github.imazere.slimefun.api.catalog.gameplay.VeinMiningLogic;
import io.github.imazere.slimefun.api.event.BlockBreakContext;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/** Breaks adjacent same-type blocks and records loot (vein miner tools). */
public final class IeVeinMining {
    public record Result(int extraBlocksCleared, List<BlockPos> clearedPositions, List<LogicalItemStack> loot) {}

    private static volatile Function<BlockBreakContext, Optional<WorldEnvironmentView>> environmentLookup =
            ctx -> Optional.empty();

    private IeVeinMining() {}

    public static void installEnvironmentLookup(
            Function<BlockBreakContext, Optional<WorldEnvironmentView>> lookup) {
        environmentLookup = lookup == null ? ctx -> Optional.empty() : lookup;
    }

    public static Result mineVein(BlockBreakContext ctx, int maxBlocks, int maxSpread) {
        Objects.requireNonNull(ctx, "ctx");
        if (ctx.toolSlimefunId().isEmpty()) {
            return empty();
        }
        Optional<WorldEnvironmentView> env = environmentLookup.apply(ctx);
        if (env.isEmpty()) {
            return empty();
        }
        WorldEnvironmentView world = env.get();
        String broken = ctx.brokenBlockId();
        BlockPos origin = new BlockPos(ctx.x(), ctx.y(), ctx.z());
        List<BlockPos> vein =
                VeinMiningLogic.collectVein(
                        origin,
                        pos -> matchesBlock(world, pos, broken),
                        maxBlocks,
                        maxSpread);
        int cleared = 0;
        List<BlockPos> clearedPositions = new ArrayList<>();
        List<LogicalItemStack> loot = new ArrayList<>();
        for (BlockPos pos : vein) {
            if (pos.equals(origin)) {
                continue;
            }
            if (!matchesBlock(world, pos, broken)) {
                continue;
            }
            if (world.setBlockIdAt(pos.getX(), pos.getY(), pos.getZ(), "minecraft:air")) {
                cleared++;
                clearedPositions.add(pos.immutable());
                lootFor(broken).ifPresent(loot::add);
            }
        }
        return new Result(cleared, List.copyOf(clearedPositions), List.copyOf(loot));
    }

    private static boolean matchesBlock(WorldEnvironmentView world, BlockPos pos, String blockId) {
        return world.blockIdAt(pos.getX(), pos.getY(), pos.getZ())
                .filter(blockId::equals)
                .isPresent();
    }

    private static Optional<LogicalItemStack> lootFor(String blockId) {
        if ("minecraft:stone".equals(blockId)) {
            return Optional.of(LogicalItemStack.ofVanilla("minecraft:cobblestone", 1));
        }
        if ("minecraft:oak_log".equals(blockId)) {
            return Optional.of(LogicalItemStack.ofVanilla("minecraft:oak_log", 1));
        }
        if ("minecraft:dirt".equals(blockId)) {
            return Optional.of(LogicalItemStack.ofVanilla("minecraft:dirt", 1));
        }
        return Optional.of(LogicalItemStack.ofVanilla(blockId, 1));
    }

    private static Result empty() {
        return new Result(0, List.of(), Collections.emptyList());
    }
}