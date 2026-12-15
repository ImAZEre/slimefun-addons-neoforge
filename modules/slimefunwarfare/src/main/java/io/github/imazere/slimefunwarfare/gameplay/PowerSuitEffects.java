package io.github.imazere.slimefunwarfare.gameplay;

import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import io.github.imazere.slimefunwarfare.items.PowerSuitModules;
import io.github.imazere.slimefunwarfare.items.PowerSuits;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Applies module effects while a power-suit piece is marked worn. */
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
        Set<SlimefunItemId> effects = ConcurrentHashMap.newKeySet();
        if (PowerSuits.POWER_SUIT_CHESTPLATE.equals(wornPiece)
                && PowerSuitRuntime.installedModules(binding).contains(PowerSuitModules.HEAT_SINKS)) {
            effects.add(PowerSuitModules.HEAT_SINKS);
        }
        if (effects.isEmpty()) {
            ACTIVE.remove(player);
        } else {
            ACTIVE.put(player, Set.copyOf(effects));
        }
    }

  public static boolean hasModuleEffect(UUID player, SlimefunItemId module) {
    Set<SlimefunItemId> effects = ACTIVE.get(player);
    return effects != null && effects.contains(module);
  }

  public static boolean suitModuleEffectsWired() {
    return moduleEffectsWired;
  }
}