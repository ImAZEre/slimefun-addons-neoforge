package io.github.imazere.slimefunwarfare.gameplay;

import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import io.github.imazere.slimefunwarfare.items.PowerSuitModules;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Applies installed module effects while a power-suit piece is marked worn. */
public final class PowerSuitEffects {
    private static final Map<UUID, Set<SlimefunItemId>> ACTIVE = new ConcurrentHashMap<>();
    private static volatile boolean moduleEffectsWired;

    private PowerSuitEffects() {}

    public static void markWornModuleEffectsPathRegistered() {
        moduleEffectsWired = true;
    }

    public static void refreshWorn(
            UUID player, SlimefunItemId wornPiece, PowerSuitRuntime.SuitBinding binding) {
        if (player == null || wornPiece == null || binding == null) {
            if (player != null) {
                ACTIVE.remove(player);
            }
            return;
        }
        if (!PowerSuitRuntime.isSuitPiece(wornPiece)) {
            ACTIVE.remove(player);
            return;
        }
        Set<SlimefunItemId> effects = ConcurrentHashMap.newKeySet();
        for (SlimefunItemId module : PowerSuitRuntime.installedModules(binding)) {
            if (PowerSuitModuleEffects.forModule(module) != null) {
                effects.add(module);
            }
        }
        if (effects.isEmpty()) {
            ACTIVE.remove(player);
        } else {
            ACTIVE.put(player, Set.copyOf(effects));
            markWornModuleEffectsPathRegistered();
        }
        for (SlimefunItemId module : effects) {
            if (PowerSuitModules.AUXILIARY_GENERATOR.equals(module)) {
                PowerSuitEnergy.addJoules(player, 1L);
            }
        }
    }

    public static boolean hasModuleEffect(UUID player, SlimefunItemId module) {
        Set<SlimefunItemId> effects = ACTIVE.get(player);
        return effects != null && effects.contains(module);
    }

    public static PowerSuitModuleEffects effectKind(UUID player, SlimefunItemId module) {
        if (!hasModuleEffect(player, module)) {
            return null;
        }
        return PowerSuitModuleEffects.forModule(module);
    }

    public static boolean suitModuleEffectsWired() {
        return moduleEffectsWired && PowerSuitModuleEffects.allModulesMapped();
    }

    public static boolean moduleEffectWired(SlimefunItemId moduleId) {
        return suitModuleEffectsWired() && PowerSuitModuleEffects.forModule(moduleId) != null;
    }
}