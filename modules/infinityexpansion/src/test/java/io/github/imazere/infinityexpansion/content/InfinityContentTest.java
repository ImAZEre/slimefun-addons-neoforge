package io.github.imazere.infinityexpansion.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.infinityexpansion.InfinityExpansion;
import io.github.imazere.infinityexpansion.items.Machines;
import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-slice content pack against an in-memory {@link SlimefunApi} and deferred
 * registers (no game bootstrap required for the logical registries).
 */
class InfinityContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(InfinityExpansion.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(InfinityExpansion.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(InfinityExpansion.MOD_ID, items, blocks);

        InfinityContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.VOID_BIT));
        assertTrue(api.items().contains(Materials.VOID_INGOT));
        assertTrue(api.items().contains(Materials.MAGSTEEL));
        assertTrue(api.items().contains(Machines.VOID_HARVESTER));
        assertTrue(api.items().contains(Machines.COBBLE_PRESS));
        // 10 materials + 2 machines
        assertEquals(12, api.items().size());
        assertEquals(12, bridge.size());
        assertTrue(api.recipes().getType(Machines.VOID_HARVESTER_TYPE.id()).isPresent());
        assertTrue(api.recipes().size() >= 6);
    }
}
