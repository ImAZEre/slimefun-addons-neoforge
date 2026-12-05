package io.github.imazere.fastmachines.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.fastmachines.FastMachines;

/** NeoForge block deferred register for the {@code fastmachines} namespace. */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FastMachines.MOD_ID);

    private ModBlocks() {}
}
