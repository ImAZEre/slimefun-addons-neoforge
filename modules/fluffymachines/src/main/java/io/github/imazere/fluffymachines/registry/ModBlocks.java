package io.github.imazere.fluffymachines.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.fluffymachines.FluffyMachines;

/**
 * NeoForge block deferred register for the {@code fluffymachines} namespace.
 */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(FluffyMachines.MOD_ID);

    private ModBlocks() {}
}
