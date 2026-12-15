package io.github.imazere.simpleutils.machines;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.simpleutils.SimpleUtils;
import io.github.imazere.simpleutils.content.SimpleUtilsContent;
import io.github.imazere.simpleutils.items.UpstreamUtils;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MachineMenuHook;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Simulates NeoForge {@link MachineMenuHook} output click → {@link SimpleWorkbenchLogic#onMenuOutputClick}. */
class SimpleWorkbenchMenuHookTest {
    @BeforeEach
    void reset() {
        SimpleWorkbenchLogic.CRAFTS.set(0);
    }

    @Test
    void outputSlotHookCraftsSticksFromPreviewedGrid() {
        SlimefunApi api = register();
        MachineMenuHook hook =
                api.menus().hook(UpstreamUtils.SIMPLE_WORKBENCH).orElseThrow();
        var menu = api.menus().create(MachineLocation.of("overworld", 8, 64, 0), UpstreamUtils.SIMPLE_WORKBENCH);
        menu.set(11, LogicalItemStack.ofVanilla("minecraft:oak_planks", 4));
        menu.set(20, LogicalItemStack.ofVanilla("minecraft:oak_planks", 4));

        hook.onSlotsChanged(menu);
        assertEquals(
                "minecraft:stick",
                menu.get(SimpleWorkbenchLogic.OUTPUT_SLOT).vanillaItemId().orElseThrow());

        assertTrue(hook.onOutputActivated(menu, SimpleWorkbenchLogic.OUTPUT_SLOT, false));
        assertEquals(4, menu.get(SimpleWorkbenchLogic.OUTPUT_SLOT).count());
        assertTrue(SimpleWorkbenchLogic.CRAFTS.get() >= 1);
    }

    @Test
    void shiftOutputUsesCraftMaxPath() {
        SlimefunApi api = register();
        MachineMenuHook hook =
                api.menus().hook(UpstreamUtils.SIMPLE_WORKBENCH).orElseThrow();
        var menu = api.menus().create(MachineLocation.of("overworld", 9, 64, 0), UpstreamUtils.SIMPLE_WORKBENCH);
        menu.set(11, LogicalItemStack.ofVanilla("minecraft:oak_planks", 2));
        menu.set(20, LogicalItemStack.ofVanilla("minecraft:oak_planks", 2));

        assertTrue(hook.onOutputActivated(menu, SimpleWorkbenchLogic.OUTPUT_SLOT, true));
        assertEquals(8, menu.get(SimpleWorkbenchLogic.OUTPUT_SLOT).count());
        assertEquals(2, SimpleWorkbenchLogic.CRAFTS.get());
    }

    private static SlimefunApi register() {
        SlimefunApi api = SlimefunApi.createDefault();
        SimpleUtilsContent.register(
                api,
                new MinecraftItemBridge(
                        SimpleUtils.MOD_ID,
                        DeferredRegister.createItems(SimpleUtils.MOD_ID),
                        DeferredRegister.createBlocks(SimpleUtils.MOD_ID)));
        return api;
    }
}