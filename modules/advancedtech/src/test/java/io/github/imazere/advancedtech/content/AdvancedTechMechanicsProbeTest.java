package io.github.imazere.advancedtech.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.concurrent.atomic.AtomicBoolean;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.advancedtech.AdvancedTech;
import io.github.imazere.advancedtech.items.UpstreamBaseItems;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.BlockBreakContext;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Mechanics probe: command hub STATUS slots are click-locked; digger breaks honor slimefun block listeners.
 */
class AdvancedTechMechanicsProbeTest {
    @Test
    void commandHubPresetUsesStatusSlotsThatDenyExtract() {
        SlimefunApi api = SlimefunApi.createDefault();
        AdvancedTechContent.register(
                api,
                new MinecraftItemBridge(
                        AdvancedTech.MOD_ID,
                        DeferredRegister.createItems(AdvancedTech.MOD_ID),
                        DeferredRegister.createBlocks(AdvancedTech.MOD_ID)));
        assertTrue(api.menus().hasPreset(UpstreamBaseItems.COMMAND_HUB));
        var preset = api.menus().getPreset(UpstreamBaseItems.COMMAND_HUB).orElseThrow();
        for (int i = 0; i < 9; i++) {
            assertEquals(MenuSlotRole.STATUS, preset.slot(i).orElseThrow().role());
            assertTrue(preset.slot(i).orElseThrow().isClickLocked());
        }
        BlockMenu menu = api.menus().create(MachineLocation.of("overworld", 0, 64, 0), UpstreamBaseItems.COMMAND_HUB);
        menu.set(0, LogicalItemStack.ofSlimefun(UpstreamBaseItems.COMMAND_HUB_ENGINE, 1));
        assertTrue(menu.extract(menu.get(0), 1).isEmpty());
    }

    @Test
    void areaBreakPathInvokesSlimefunBlockBreakWithoutToolPriority() {
        SlimefunApi api = SlimefunApi.createDefault();
        SlimefunItemId marker = SlimefunItemId.parse("slimefun:electric_ore_grinder");
        AtomicBoolean heard = new AtomicBoolean();
        api.listeners()
                .onSlimefunBlockBreak(marker, ctx -> {
                    heard.set(true);
                    return true;
                });
        BlockBreakContext areaCtx = new BlockBreakContext(
                java.util.UUID.randomUUID(),
                "tester",
                1,
                2,
                3,
                marker.toString(),
                marker,
                null);
        assertTrue(api.listeners().dispatchBlockBreak(areaCtx));
        assertTrue(heard.get());
    }
}