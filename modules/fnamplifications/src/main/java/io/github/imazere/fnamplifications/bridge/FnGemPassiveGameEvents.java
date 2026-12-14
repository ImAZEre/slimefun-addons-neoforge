package io.github.imazere.fnamplifications.bridge;

import net.neoforged.fml.common.EventBusSubscriber;

import io.github.imazere.fnamplifications.FNAmplifications;

/**
 * Reserved for upstream-accurate socket passives. Magical runes are crafting materials upstream;
 * they do not grant potion passives when socketed (see parity recheck G6).
 */
@EventBusSubscriber(modid = FNAmplifications.MOD_ID)
public final class FnGemPassiveGameEvents {
    private FnGemPassiveGameEvents() {}
}