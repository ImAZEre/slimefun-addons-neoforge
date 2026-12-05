package io.github.imazere.dynatech.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.dynatech.DynaTech;
import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.dynatech.items.Materials;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-slice content pack against an in-memory {@link SlimefunApi} and deferred
 * registers (no game bootstrap required for the logical registries).
 */
class DynaContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(DynaTech.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(DynaTech.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(DynaTech.MOD_ID, items, blocks);

        DynaContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.WOOD_MACHINE_CORE));
        assertTrue(api.items().contains(Materials.STAINLESS_STEEL_ROTOR));
        assertTrue(api.items().contains(Materials.BEE));
        assertTrue(api.items().contains(Machines.WATER_MILL));
        assertTrue(api.items().contains(Machines.GROWTH_CHAMBER));
        // 7 materials + 3 machines
        assertEquals(10, api.items().size());
        assertEquals(10, bridge.size());
        assertTrue(api.recipes().size() >= 10);
    }
}
