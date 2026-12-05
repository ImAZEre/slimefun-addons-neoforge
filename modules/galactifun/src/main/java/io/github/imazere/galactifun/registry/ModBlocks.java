package io.github.imazere.galactifun.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.galactifun.Galactifun;

/** NeoForge block deferred register for the {@code galactifun} namespace. */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Galactifun.MOD_ID);

    private ModBlocks() {}
}
