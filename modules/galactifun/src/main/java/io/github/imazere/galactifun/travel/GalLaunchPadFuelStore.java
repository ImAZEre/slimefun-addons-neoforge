package io.github.imazere.galactifun.travel;

import java.util.concurrent.ConcurrentHashMap;

public final class GalLaunchPadFuelStore {
    private final ConcurrentHashMap<String, GalLaunchPadFuelTank> tanks = new ConcurrentHashMap<>();

    public GalLaunchPadFuelTank tank(String padKey) {
        return tanks.computeIfAbsent(padKey, ignored -> new GalLaunchPadFuelTank());
    }
}