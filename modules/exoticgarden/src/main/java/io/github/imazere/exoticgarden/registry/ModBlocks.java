package io.github.imazere.exoticgarden.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.exoticgarden.ExoticGarden;

/**
 * NeoForge block deferred register for the {@code exoticgarden} namespace.
 */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(ExoticGarden.MOD_ID);

    private ModBlocks() {}
}
