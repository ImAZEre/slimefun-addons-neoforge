package io.github.imazere.gastronomicon.world;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.biome.Biome;

/** Upstream {@code Climate} buckets for wild harvest tables. */
public enum GastroClimate {
    DRY,
    TEMPERATE,
    COLD,
    SNOWY,
    NETHER,
    END;

    public static GastroClimate of(ServerLevel level, BlockPos pos) {
        Holder<Biome> holder = level.getBiome(pos);
        Biome biome = holder.value();
        if (holder.getRegisteredName().toString().contains("nether")
                || holder.getRegisteredName().toString().contains("crimson")
                || holder.getRegisteredName().toString().contains("warped")) {
            return NETHER;
        }
        if (holder.getRegisteredName().toString().contains("end")) {
            return END;
        }
        if (biome.getBaseTemperature() > 1.1f) {
            return DRY;
        }
        if (biome.getBaseTemperature() < 0.15f) {
            return SNOWY;
        }
        if (biome.getBaseTemperature() < 0.25f) {
            return COLD;
        }
        return TEMPERATE;
    }
}