package io.github.imazere.slimefunwarfare.worldgen;

import java.util.Objects;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.worldgen.OreFeatureDefinition;
import io.github.imazere.slimefun.api.worldgen.WorldgenRegistry;
import io.github.imazere.slimefunwarfare.items.RareEarths;

/** Registers Warfare monazite into {@link WorldgenRegistry} for core ore feature placement. */
public final class WarfareWorldgenWiring {
    private WarfareWorldgenWiring() {}

    public static void register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        WorldgenRegistry worldgen = api.worldgen();
        worldgen.registerOre(
                OreFeatureDefinition.builder(RareEarths.MONAZITE)
                        .oreBlock(RareEarths.MONAZITE)
                        .replaceBlock("minecraft:stone")
                        .veinSize(3)
                        .countPerChunk(4)
                        .yRange(-48, 32)
                        .dimension("minecraft:overworld")
                        .build());
    }
}
