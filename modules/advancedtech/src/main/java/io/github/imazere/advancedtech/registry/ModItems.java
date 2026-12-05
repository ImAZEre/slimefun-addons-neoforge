package io.github.imazere.advancedtech.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.advancedtech.AdvancedTech;

/** NeoForge item deferred register for the {@code advancedtech} namespace. */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AdvancedTech.MOD_ID);

    private ModItems() {}
}
