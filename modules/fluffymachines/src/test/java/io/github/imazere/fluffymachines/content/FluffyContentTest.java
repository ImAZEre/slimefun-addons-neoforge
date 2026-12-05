package io.github.imazere.fluffymachines.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.fluffymachines.FluffyMachines;
import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.fluffymachines.items.ToolsAndMisc;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-slice content pack against an in-memory {@link SlimefunApi} and deferred
 * registers (no game bootstrap required for the logical registries).
 */
class FluffyContentTest {
    @Test
    void registersToolsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(FluffyMachines.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(FluffyMachines.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(FluffyMachines.MOD_ID, items, blocks);

        FluffyContent.register(api, bridge);

        assertTrue(api.items().contains(ToolsAndMisc.WATERING_CAN));
        assertTrue(api.items().contains(ToolsAndMisc.ANCIENT_BOOK));
        assertTrue(api.items().contains(Machines.AUTO_CRAFTING_TABLE));
        assertTrue(api.items().contains(Machines.WATER_SPRINKLER));
        // 6 tools/misc + 4 machines
        assertEquals(10, api.items().size());
        assertEquals(10, bridge.size());
        assertTrue(api.recipes().size() >= 10);
    }
}
