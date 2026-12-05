package io.github.imazere.infinityexpansion.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.infinityexpansion.InfinityExpansion;

/**
 * NeoForge block deferred register for the {@code infinityexpansion} namespace.
 */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(InfinityExpansion.MOD_ID);

    private ModBlocks() {}
}
