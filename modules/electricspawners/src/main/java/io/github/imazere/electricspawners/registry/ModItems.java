package io.github.imazere.electricspawners.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.electricspawners.ElectricSpawners;

/** NeoForge item deferred register for the {@code electricspawners} namespace. */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ElectricSpawners.MOD_ID);

    private ModItems() {}
}
