package io.github.imazere.dynatech.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.dynatech.DynaTech;

/**
 * NeoForge block deferred register for the {@code dynatech} namespace.
 */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(DynaTech.MOD_ID);

    private ModBlocks() {}
}
