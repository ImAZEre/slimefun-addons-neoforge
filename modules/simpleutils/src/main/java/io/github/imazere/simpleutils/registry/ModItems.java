package io.github.imazere.simpleutils.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.simpleutils.SimpleUtils;

/** NeoForge item deferred register for the {@code simpleutils} namespace. */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SimpleUtils.MOD_ID);

    private ModItems() {}
}
