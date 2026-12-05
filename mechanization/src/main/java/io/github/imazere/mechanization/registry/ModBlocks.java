package io.github.imazere.mechanization.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.mechanization.Mechanization;

/** NeoForge block deferred register for the {@code mechanization} namespace. */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Mechanization.MOD_ID);

    private ModBlocks() {}
}
