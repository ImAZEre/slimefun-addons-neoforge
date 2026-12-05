package io.github.imazere.transcendence.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.transcendence.TranscEndence;

/** NeoForge block deferred register for the {@code transcendence} namespace. */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(TranscEndence.MOD_ID);

    private ModBlocks() {}
}
