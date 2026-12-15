package io.github.imazere.slimefunwarfare.machines;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.content.WarfareContent;
import io.github.imazere.slimefunwarfare.gameplay.PowerSuitRuntime;
import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefunwarfare.items.PowerSuitModules;
import io.github.imazere.slimefunwarfare.items.PowerSuits;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MachineMenuHook;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class ModuleManipulatorMenuTest {
    @Test
    void installAndUninstallHeatSinksOnChestplate() {
        SlimefunApi api = SlimefunApi.createDefault();
        WarfareContent.register(
                api,
                new MinecraftItemBridge(
                        SlimefunWarfare.MOD_ID,
                        DeferredRegister.createItems(SlimefunWarfare.MOD_ID),
                        DeferredRegister.createBlocks(SlimefunWarfare.MOD_ID)));

        MachineLocation loc = MachineLocation.of("overworld", 2, 64, 2);
        BlockMenu menu = api.menus().create(loc, Machines.MODULE_MANIPULATOR);
        MachineMenuHook hook = api.menus().hook(Machines.MODULE_MANIPULATOR).orElseThrow();

        menu.set(ModuleManipulatorLogic.SUIT_SLOT, LogicalItemStack.ofSlimefun(PowerSuits.POWER_SUIT_CHESTPLATE, 1));
        menu.set(ModuleManipulatorLogic.MODULE_SLOT, LogicalItemStack.ofSlimefun(PowerSuitModules.HEAT_SINKS, 1));

        assertTrue(hook.onOutputActivated(menu, ModuleManipulatorLogic.OUTPUT_SLOT, false));
        PowerSuitRuntime.SuitBinding binding = ModuleManipulatorLogic.binding(menu);
        assertTrue(PowerSuitRuntime.installedModules(binding).contains(PowerSuitModules.HEAT_SINKS));
        assertTrue(menu.get(ModuleManipulatorLogic.MODULE_SLOT).isEmpty());

        assertTrue(hook.onOutputActivated(menu, ModuleManipulatorLogic.OUTPUT_SLOT, false));
        assertTrue(PowerSuitRuntime.installedModules(binding).isEmpty());
        assertEquals(
                PowerSuits.MODULE_CASE,
                menu.get(ModuleManipulatorLogic.OUTPUT_SLOT).slimefunId().orElseThrow());
        assertTrue(ModuleManipulatorLogic.menuProductionWired()); // set when hook is registered at content load
    }
}