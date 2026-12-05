package io.github.imazere.transcendence.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.transcendence.TranscEndence;

/** NeoForge item deferred register for the {@code transcendence} namespace. */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TranscEndence.MOD_ID);

    private ModItems() {}
}
