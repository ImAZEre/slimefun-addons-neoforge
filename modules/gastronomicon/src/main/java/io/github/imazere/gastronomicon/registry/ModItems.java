package io.github.imazere.gastronomicon.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;

/** NeoForge item deferred register for the {@code gastronomicon} namespace. */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Gastronomicon.MOD_ID);

    private ModItems() {}
}
