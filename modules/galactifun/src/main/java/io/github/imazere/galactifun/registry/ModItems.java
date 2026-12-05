package io.github.imazere.galactifun.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.galactifun.Galactifun;

/** NeoForge item deferred register for the {@code galactifun} namespace. */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Galactifun.MOD_ID);

    private ModItems() {}
}
