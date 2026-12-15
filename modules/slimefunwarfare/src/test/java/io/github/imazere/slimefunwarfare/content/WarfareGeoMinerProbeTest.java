package io.github.imazere.slimefunwarfare.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.items.Explosives;
import io.github.imazere.slimefunwarfare.items.RareEarths;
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

class WarfareGeoMinerProbeTest {
    @Test
    void geoMinerExtractsArsenicFromRegisteredSupply() {
        SlimefunApi api = SlimefunApi.createDefault();
        CoreMachineMenus.register(api);
        WarfareContent.register(
                api,
                new MinecraftItemBridge(
                        SlimefunWarfare.MOD_ID,
                        DeferredRegister.createItems(SlimefunWarfare.MOD_ID),
                        DeferredRegister.createBlocks(SlimefunWarfare.MOD_ID)));

        GeoResource arsenic = api.geo().get("arsenic").orElseThrow();
        assertEquals(Explosives.ARSENIC, arsenic.itemId());
        assertTrue(api.geo().get("monazite").isPresent());

        SlimefunItemId minerId = SlimefunItemId.parse("slimefun:geo_miner");
        MachineLocation loc = MachineLocation.of("minecraft:overworld", 64, 64, 64);
        BlockMenu menu = api.menus().create(loc, minerId);

        ChunkGeoSupplies.ChunkKey chunk = new ChunkGeoSupplies.ChunkKey("minecraft:overworld", 4, 4);
        api.geoSupplies().markScanned(chunk, api.geo(), GeoResource.Dimension.OVERWORLD);
        for (GeoResource resource : api.geo().all()) {
            api.geoSupplies().set(chunk, resource.key(), 0);
        }
        api.geoSupplies().set(chunk, "arsenic", 8);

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
        assertEquals(Explosives.ARSENIC, menu.get(14).slimefunId().orElseThrow());
        assertEquals(RareEarths.MONAZITE, api.geo().get("monazite").orElseThrow().itemId());
    }
}