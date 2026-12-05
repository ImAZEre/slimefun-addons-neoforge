package io.github.imazere.fnamplifications.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.fnamplifications.FNAmplifications;

/** NeoForge block deferred register for the {@code fnamplifications} namespace. */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FNAmplifications.MOD_ID);

    private ModBlocks() {}
}
