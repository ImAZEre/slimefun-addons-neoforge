package io.github.imazere.supreme.gameplay;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.slimefun.api.machine.MachineLocation;

/** Per probe-id bookkeeping: survival placements vs probe-opened menus. */
public final class SupremeSurvivalProbeSession {
    private static final ThreadLocal<State> STATE = ThreadLocal.withInitial(State::new);

    private SupremeSurvivalProbeSession() {}

    /** Clears per-item probe state but keeps harness-level simulator / level bindings. */
    public static void resetPerItem() {
        STATE.get().clearPerItem();
    }

    public static void resetHarness() {
        STATE.get().clearAll();
    }

    public static void setMobDeathSimulator(SupremeMobDeathSimulator simulator) {
        STATE.get().mobDeathSimulator = Optional.ofNullable(simulator);
    }

    public static Optional<SupremeMobDeathSimulator> mobDeathSimulator() {
        return STATE.get().mobDeathSimulator;
    }

    public static void markSurvivalPlacement(MachineLocation location) {
        STATE.get().survivalPlacements.add(location);
    }

    public static boolean isSurvivalPlacement(MachineLocation location) {
        return STATE.get().survivalPlacements.contains(location);
    }

    public static void markProbeOpenedMenu(MachineLocation location) {
        STATE.get().probeOpenedMenus.add(location);
    }

    public static void markSyntheticLivingDeathDelivered() {
        STATE.get().syntheticLivingDeathDelivered = true;
    }

    public static boolean syntheticLivingDeathDelivered() {
        return STATE.get().syntheticLivingDeathDelivered;
    }

    public static boolean probeDidNotOpenMenu(MachineLocation location) {
        return !STATE.get().probeOpenedMenus.contains(location);
    }

    private static final class State {
        private final Set<MachineLocation> survivalPlacements = new HashSet<>();
        private final Set<MachineLocation> probeOpenedMenus = new HashSet<>();
        private Optional<SupremeMobDeathSimulator> mobDeathSimulator = Optional.empty();
        private boolean syntheticLivingDeathDelivered;

        void clearPerItem() {
            survivalPlacements.clear();
            probeOpenedMenus.clear();
            syntheticLivingDeathDelivered = false;
        }

        void clearAll() {
            clearPerItem();
            mobDeathSimulator = Optional.empty();
        }
    }
}