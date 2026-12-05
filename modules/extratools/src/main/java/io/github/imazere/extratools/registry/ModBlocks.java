package io.github.imazere.extratools.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.extratools.ExtraTools;

/** NeoForge block deferred register for the {@code extratools} namespace. */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ExtraTools.MOD_ID);

    private ModBlocks() {}
}
