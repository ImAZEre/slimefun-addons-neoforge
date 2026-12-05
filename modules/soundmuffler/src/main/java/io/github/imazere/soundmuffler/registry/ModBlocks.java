package io.github.imazere.soundmuffler.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.soundmuffler.SoundMuffler;

/** NeoForge block deferred register for the {@code soundmuffler} namespace. */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(SoundMuffler.MOD_ID);

    private ModBlocks() {}
}
