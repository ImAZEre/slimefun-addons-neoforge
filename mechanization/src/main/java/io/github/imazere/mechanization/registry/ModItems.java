package io.github.imazere.mechanization.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.mechanization.Mechanization;

/** NeoForge item deferred register for the {@code mechanization} namespace. */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Mechanization.MOD_ID);

    private ModItems() {}
}
