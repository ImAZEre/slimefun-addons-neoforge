package io.github.imazere.fluffymachines.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.fluffymachines.FluffyMachines;

/**
 * NeoForge item deferred register for the {@code fluffymachines} namespace.
 */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(FluffyMachines.MOD_ID);

    private ModItems() {}
}
