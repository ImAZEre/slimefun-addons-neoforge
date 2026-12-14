package io.github.imazere.gastronomicon.crops;

import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Swaps planted gastro crop blocks when growth age crosses stage thresholds. */
public final class GastroCropStageApplier {
    private GastroCropStageApplier() {}

    public static void applyIfNeeded(ServerLevel level, MachineLocation plant, int age) {
        Optional<SlimefunItemId> seed = CropGrowthTracker.seedAt(plant);
        if (seed.isEmpty()) {
            return;
        }
        Optional<GastroCropCatalog.Spec> spec = GastroCropCatalog.spec(seed.get());
        if (spec.isEmpty()) {
            return;
        }
        GastroCropCatalog.Spec crop = spec.get();
        if (crop.kind() == GastroCropCatalog.Kind.CROP_SEED || crop.kind() == GastroCropCatalog.Kind.SIMPLE) {
            return;
        }
        SlimefunItemId target = GastroCropGrowthStages.blockFor(crop, age);
        if (plant.x().isEmpty() || plant.y().isEmpty() || plant.z().isEmpty()) {
            return;
        }
        BlockPos pos = new BlockPos(plant.x().getAsInt(), plant.y().getAsInt(), plant.z().getAsInt());
        if (!level.dimension().identifier().toString().equals(plant.dimension().orElse(""))) {
            return;
        }
        SlimefunItemId current = blockIdAt(level, pos);
        if (current != null && current.equals(target)) {
            return;
        }
        ItemStack stack = LogicalItemStackBridge.toItemStack(io.github.imazere.slimefun.api.inventory.LogicalItemStack.ofSlimefun(target, 1));
        if (!(stack.getItem() instanceof net.minecraft.world.item.BlockItem blockItem)) {
            return;
        }
        BlockState state = blockItem.getBlock().defaultBlockState();
        if (state.canSurvive(level, pos)) {
            level.setBlock(pos, state, 3);
        }
    }

    private static SlimefunItemId blockIdAt(ServerLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (state.is(Blocks.AIR)) {
            return null;
        }
        var key = net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(state.getBlock());
        return new SlimefunItemId(key.getNamespace(), key.getPath());
    }
}