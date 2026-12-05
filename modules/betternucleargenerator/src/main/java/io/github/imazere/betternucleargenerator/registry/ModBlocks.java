package io.github.imazere.betternucleargenerator.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.betternucleargenerator.BetterNuclearGenerator;

/** NeoForge block deferred register for the {@code betternucleargenerator} namespace. */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(BetterNuclearGenerator.MOD_ID);

    private ModBlocks() {}
}
