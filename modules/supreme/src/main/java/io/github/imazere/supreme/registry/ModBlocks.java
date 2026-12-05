package io.github.imazere.supreme.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.supreme.Supreme;

/** NeoForge block deferred register for the {@code supreme} namespace. */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Supreme.MOD_ID);

    private ModBlocks() {}
}
