package io.github.imazere.soundmuffler.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.soundmuffler.SoundMuffler;

/** NeoForge item deferred register for the {@code soundmuffler} namespace. */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SoundMuffler.MOD_ID);

    private ModItems() {}
}
