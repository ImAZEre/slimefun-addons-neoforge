package io.github.imazere.supreme.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.supreme.Supreme;

/** NeoForge item deferred register for the {@code supreme} namespace. */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Supreme.MOD_ID);

    private ModItems() {}
}
