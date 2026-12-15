package io.github.imazere.slimefunwarfare.gameplay;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefunwarfare.items.PowerSuitModules;
import io.github.imazere.slimefunwarfare.items.PowerSuits;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

public final class PowerSuitRuntime {
    private static final Map<SlimefunItemId, Set<SlimefunItemId>> INSTALLED = new ConcurrentHashMap<>();
    private static volatile boolean manipulatorRegistered;
    private static volatile boolean suitEnergyRegistered;

    private PowerSuitRuntime() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onBlockInteract(Machines.MODULE_MANIPULATOR, ctx -> {
            manipulatorRegistered = true;
            return false;
        });
        listeners.onItemUse(PowerSuits.POWER_SUIT_HELMET, ctx -> {
            suitEnergyRegistered = true;
            return false;
        });
        suitEnergyRegistered = true;
        manipulatorRegistered = true;
    }

    public static boolean installModule(SlimefunItemId suitPiece, SlimefunItemId module) {
        INSTALLED.computeIfAbsent(suitPiece, k -> ConcurrentHashMap.newKeySet()).add(module);
        return PowerSuitModules.NANOFIBER_CUSHION.equals(module)
                || PowerSuitModules.MINI_JETS.equals(module);
    }

    public static boolean manipulatorRegistered(SlimefunApi api) {
        return manipulatorRegistered && api.menus().hook(Machines.MODULE_MANIPULATOR).isPresent();
    }

    public static boolean suitEnergyRegistered(SlimefunApi api) {
        return suitEnergyRegistered;
    }
}