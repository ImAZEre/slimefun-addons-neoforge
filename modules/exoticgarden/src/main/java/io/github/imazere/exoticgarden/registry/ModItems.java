package io.github.imazere.exoticgarden.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.exoticgarden.ExoticGarden;

/**
 * NeoForge item deferred register for the {@code exoticgarden} namespace.
 */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(ExoticGarden.MOD_ID);

    private ModItems() {}
}
