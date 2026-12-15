package io.github.imazere.slimefunwarfare.gameplay;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.content.WarfareContent;
import io.github.imazere.slimefunwarfare.items.PowerSuitModules;
import io.github.imazere.slimefunwarfare.items.PowerSuits;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class PowerSuitEffectsTest {
    @Test
    void heatSinksEffectWhenChestplateWornWithModuleInstalled() {
        SlimefunApi api = SlimefunApi.createDefault();
        WarfareContent.register(
                api,
                new MinecraftItemBridge(
                        SlimefunWarfare.MOD_ID,
                        DeferredRegister.createItems(SlimefunWarfare.MOD_ID),
                        DeferredRegister.createBlocks(SlimefunWarfare.MOD_ID)));

        UUID player = UUID.randomUUID();
        BlockMenu menu =
                api.menus()
                        .create(MachineLocation.of("overworld", 0, 64, 0), io.github.imazere.slimefunwarfare.items.Machines.MODULE_MANIPULATOR);
        PowerSuitRuntime.SuitBinding binding = PowerSuitRuntime.SuitBinding.of(menu, 11);
        PowerSuitRuntime.installModuleOnBinding(
                binding, PowerSuits.POWER_SUIT_CHESTPLATE, PowerSuitModules.HEAT_SINKS);
        PowerSuitRuntime.markWorn(player, PowerSuits.POWER_SUIT_CHESTPLATE, binding);

        assertTrue(PowerSuitEffects.hasModuleEffect(player, PowerSuitModules.HEAT_SINKS));
        assertTrue(PowerSuitEffects.suitModuleEffectsWired());
    }
}