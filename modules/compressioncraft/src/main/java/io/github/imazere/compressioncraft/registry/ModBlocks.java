package io.github.imazere.compressioncraft.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.compressioncraft.CompressionCraft;

/** NeoForge block deferred register for the {@code compressioncraft} namespace. */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(CompressionCraft.MOD_ID);

    private ModBlocks() {}
}
