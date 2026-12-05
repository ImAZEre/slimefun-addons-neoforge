package io.github.imazere.worldeditslimefun.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.worldeditslimefun.WorldEditSlimefun;

/** NeoForge item deferred register for the {@code worldeditslimefun} namespace. */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(WorldEditSlimefun.MOD_ID);

    private ModItems() {}
}
