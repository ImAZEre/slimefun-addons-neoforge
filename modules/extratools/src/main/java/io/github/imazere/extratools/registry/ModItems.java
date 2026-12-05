package io.github.imazere.extratools.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.extratools.ExtraTools;

/** NeoForge item deferred register for the {@code extratools} namespace. */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ExtraTools.MOD_ID);

    private ModItems() {}
}
