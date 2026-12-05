package io.github.imazere.sfcalc.registry;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.sfcalc.SFCalc;

/** NeoForge block deferred register for the {@code sfcalc} namespace. */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(SFCalc.MOD_ID);

    private ModBlocks() {}
}
