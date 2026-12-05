package io.github.imazere.worldeditslimefun.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.worldeditslimefun.WorldEditSlimefun;

/** NeoForge block deferred register for the {@code worldeditslimefun} namespace. */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(WorldEditSlimefun.MOD_ID);

    private ModBlocks() {}
}
