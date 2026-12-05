package io.github.imazere.betternucleargenerator.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.betternucleargenerator.BetterNuclearGenerator;

/** NeoForge item deferred register for the {@code betternucleargenerator} namespace. */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(BetterNuclearGenerator.MOD_ID);

    private ModItems() {}
}
