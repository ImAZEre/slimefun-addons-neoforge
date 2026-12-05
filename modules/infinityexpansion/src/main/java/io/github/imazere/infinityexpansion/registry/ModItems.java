package io.github.imazere.infinityexpansion.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.infinityexpansion.InfinityExpansion;

/**
 * NeoForge item deferred register for the {@code infinityexpansion} namespace.
 */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(InfinityExpansion.MOD_ID);

    private ModItems() {}
}
