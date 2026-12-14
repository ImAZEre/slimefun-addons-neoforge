package io.github.imazere.dynatech.machines;

import java.util.Objects;

import io.github.imazere.slimefun.api.machine.MachineLocation;

/** Nearby player rechargeable item charging for {@link WirelessChargerLogic}. */
public final class DynaPlayerChargeHooks {
  @FunctionalInterface
  public interface Charger {
    /** @return joules applied to player inventories this tick */
    long chargeNearby(MachineLocation origin, int radius, long joulesPerTarget);
  }

  private static volatile Charger charger = (origin, radius, joules) -> 0L;

  private DynaPlayerChargeHooks() {}

  public static void install(Charger hook) {
    charger = hook == null ? (origin, radius, joules) -> 0L : hook;
  }

  public static long chargeNearby(MachineLocation origin, int radius, long joulesPerTarget) {
    Objects.requireNonNull(origin, "origin");
    return charger.chargeNearby(origin, Math.max(1, radius), Math.max(1L, joulesPerTarget));
  }
}