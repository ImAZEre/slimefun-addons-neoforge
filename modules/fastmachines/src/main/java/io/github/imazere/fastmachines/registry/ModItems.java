package io.github.imazere.fastmachines.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.fastmachines.FastMachines;

/** NeoForge item deferred register for the {@code fastmachines} namespace. */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FastMachines.MOD_ID);

    private ModItems() {}
}
