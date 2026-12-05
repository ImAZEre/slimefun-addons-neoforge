package io.github.imazere.gastronomicon.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;

/** NeoForge block deferred register for the {@code gastronomicon} namespace. */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Gastronomicon.MOD_ID);

    private ModBlocks() {}
}
