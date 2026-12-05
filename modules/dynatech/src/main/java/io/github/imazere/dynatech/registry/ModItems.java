package io.github.imazere.dynatech.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.dynatech.DynaTech;

/**
 * NeoForge item deferred register for the {@code dynatech} namespace.
 */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(DynaTech.MOD_ID);

    private ModItems() {}
}
