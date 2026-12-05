package io.github.imazere.advancedtech.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.advancedtech.AdvancedTech;

/** NeoForge block deferred register for the {@code advancedtech} namespace. */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(AdvancedTech.MOD_ID);

    private ModBlocks() {}
}
