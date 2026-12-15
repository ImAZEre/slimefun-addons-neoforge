package io.github.imazere.slimefunorechunks.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.slimefunorechunks.SlimefunOreChunks;
import io.github.imazere.slimefunorechunks.items.UpstreamOreChunks;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.catalog.gameplay.CoreMachineMenus;
import io.github.imazere.slimefun.api.catalog.gameplay.GeoMinerLogic;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.geo.ChunkGeoSupplies;
import io.github.imazere.slimefun.api.geo.GeoResource;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class OreChunksGeoMinerProbeTest {
    @Test
    void geoMinerExtractsIronOreChunkAfterScan() {
        SlimefunApi api = SlimefunApi.createDefault();
        CoreMachineMenus.register(api);
        SlimefunOreChunksContent.register(
                api,
                new MinecraftItemBridge(
                        SlimefunOreChunks.MOD_ID,
                        DeferredRegister.createItems(SlimefunOreChunks.MOD_ID),
                        DeferredRegister.createBlocks(SlimefunOreChunks.MOD_ID)));

        GeoResource iron = api.geo().get("iron_ore_chunk").orElseThrow();
        assertEquals(UpstreamOreChunks.IRON_ORE_CHUNK, iron.itemId());
        assertEquals(21, iron.defaultSupply(GeoResource.Dimension.OVERWORLD));

        SlimefunItemId minerId = SlimefunItemId.parse("slimefun:geo_miner");
        MachineLocation loc = MachineLocation.of("minecraft:overworld", 32, 64, 32);
        BlockMenu menu = api.menus().create(loc, minerId);

        ChunkGeoSupplies.ChunkKey chunk = new ChunkGeoSupplies.ChunkKey("minecraft:overworld", 2, 2);
        api.geoSupplies().markScanned(chunk, api.geo(), GeoResource.Dimension.OVERWORLD);
        for (GeoResource resource : api.geo().all()) {
            api.geoSupplies().set(chunk, resource.key(), 0);
        }
        api.geoSupplies().set(chunk, "iron_ore_chunk", 8);

        EnergyNode energy = EnergyNode.create(EnergyNodeType.CONSUMER, 512L);
        energy.setStored(512L);
        GeoMinerLogic logic = new GeoMinerLogic(
                "geo_miner",
                energy,
                24L,
                1,
                api.geo(),
                api.geoSupplies(),
                () -> Optional.of(menu),
                () -> loc,
                () -> GeoResource.Dimension.OVERWORLD);

        for (int i = 0; i < GeoMinerLogic.PROCESSING_TIME + 4; i++) {
            logic.tick();
        }
        assertTrue(logic.mined() >= 1);
        assertEquals(
                UpstreamOreChunks.IRON_ORE_CHUNK,
                menu.get(14).slimefunId().orElseThrow());
    }

    @Test
    void frozenBarDenominatorIsEleven() {
        assertEquals(11, UpstreamOreChunks.ITEM_COUNT);
        assertEquals(11, UpstreamOreChunks.ALL.size());
    }
}