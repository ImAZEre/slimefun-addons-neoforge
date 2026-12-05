package io.github.imazere.sfcalc.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.sfcalc.SFCalc;

/** NeoForge item deferred register for the {@code sfcalc} namespace. */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SFCalc.MOD_ID);

    private ModItems() {}
}
