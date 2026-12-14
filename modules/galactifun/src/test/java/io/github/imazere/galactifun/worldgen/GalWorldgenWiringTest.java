package io.github.imazere.galactifun.worldgen;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.imazere.galactifun.content.GalactifunContent;
import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.galactifun.items.Relics;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;
import io.github.imazere.galactifun.Galactifun;
import net.neoforged.neoforge.registries.DeferredRegister;

class GalWorldgenWiringTest {
    @Test
    void registersRelicAndMeteorFeatures() {
        SlimefunApi api = SlimefunApi.createDefault();
        GalactifunContent.register(api, bridge());
        assertTrue(api.worldgen().getStructure(Relics.FALLEN_SATELLITE_RELIC).isPresent());
        assertTrue(api.worldgen().getStructure(Relics.BROKEN_SOLAR_PANEL_RELIC).isPresent());
        assertTrue(api.worldgen().getOre(Materials.FALLEN_METEOR).isPresent());
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                Galactifun.MOD_ID,
                DeferredRegister.createItems(Galactifun.MOD_ID),
                DeferredRegister.createBlocks(Galactifun.MOD_ID));
    }
}