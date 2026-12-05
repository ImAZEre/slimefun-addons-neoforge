package io.github.imazere.electricspawners.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.electricspawners.ElectricSpawners;

/** NeoForge block deferred register for the {@code electricspawners} namespace. */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ElectricSpawners.MOD_ID);

    private ModBlocks() {}
}
