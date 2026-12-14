package io.github.imazere.exoticgarden.bridge;

import java.util.Optional;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.BlockState;

import io.github.imazere.exoticgarden.ExoticGarden;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.machine.MachineBlock;

/** Resolves Slimefun ids from placed NeoForge blocks (machines + addon-bound blocks). */
public final class EgBoundBlockIds {
    private EgBoundBlockIds() {}

    public static Optional<SlimefunItemId> fromState(BlockState state) {
        if (state == null || state.isAir()) {
            return Optional.empty();
        }
        if (state.getBlock() instanceof MachineBlock machineBlock) {
            return Optional.of(machineBlock.slimefunId());
        }
        Identifier key = BuiltInRegistries.BLOCK.getKey(state.getBlock());
        SlimefunItemId candidate = new SlimefunItemId(key.getNamespace(), key.getPath());
        if (!ExoticGarden.MOD_ID.equals(candidate.namespace())) {
            return Optional.empty();
        }
        try {
            if (Slimefun.getInstance().itemBridge().isBound(candidate)) {
                return Optional.of(candidate);
            }
        } catch (IllegalStateException ignored) {
            // Unit tests without mod instance.
        }
        return Optional.empty();
    }
}