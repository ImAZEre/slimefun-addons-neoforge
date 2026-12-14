package io.github.imazere.galactifun.registry;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.world.GalAlienChunkGenerator;

public final class GalModChunkGenerators {
    public static final DeferredRegister<MapCodec<? extends ChunkGenerator>> CHUNK_GENERATORS =
            DeferredRegister.create(Registries.CHUNK_GENERATOR, Galactifun.MOD_ID);

  private GalModChunkGenerators() {}

    public static void register(IEventBus modEventBus) {
        CHUNK_GENERATORS.register("alien", () -> GalAlienChunkGenerator.CODEC);
        CHUNK_GENERATORS.register(modEventBus);
    }
}