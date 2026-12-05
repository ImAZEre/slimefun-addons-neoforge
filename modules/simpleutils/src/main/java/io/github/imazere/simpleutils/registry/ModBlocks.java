package io.github.imazere.simpleutils.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.simpleutils.SimpleUtils;

/** NeoForge block deferred register for the {@code simpleutils} namespace. */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(SimpleUtils.MOD_ID);

    private ModBlocks() {}
}
