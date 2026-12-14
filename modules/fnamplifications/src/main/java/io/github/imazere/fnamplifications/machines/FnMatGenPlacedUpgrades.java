package io.github.imazere.fnamplifications.machines;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import io.github.imazere.slimefun.api.machine.MachineLocation;

/** Per-placed material-generator upgrade state (fast produce / repaired). */
public final class FnMatGenPlacedUpgrades {
    private static final Map<String, State> BY_LOCATION = new ConcurrentHashMap<>();

    private FnMatGenPlacedUpgrades() {}

    public static void applyFastProduce(MachineLocation location) {
        if (location == null) {
            return;
        }
        BY_LOCATION.compute(key(location), (k, state) -> {
            State next = state == null ? new State() : state;
            next.fastProduce = true;
            return next;
        });
    }

    public static void repair(MachineLocation location) {
        if (location == null) {
            return;
        }
        BY_LOCATION.compute(key(location), (k, state) -> {
            State next = state == null ? new State() : state;
            next.repaired = true;
            return next;
        });
    }

    public static boolean fastProduce(MachineLocation location) {
        State state = BY_LOCATION.get(key(location));
        return state != null && state.fastProduce;
    }

    public static boolean repaired(MachineLocation location) {
        State state = BY_LOCATION.get(key(location));
        return state != null && state.repaired;
    }

    private static String key(MachineLocation location) {
        return location.key();
    }

    private static final class State {
        boolean fastProduce;
        boolean repaired;
    }
}