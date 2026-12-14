package io.github.imazere.gastronomicon.machines;

import java.util.Set;

/** Dedicated tool slots on workstation menus (up to three upstream tools). */
public final class GastroStationToolSlots {
    public static final Set<Integer> WORKBENCH = Set.of(9, 22, 23);
    public static final Set<Integer> COMPACT = Set.of(9, 10, 16);
    public static final Set<Integer> FERMENTER = Set.of(9);

    private GastroStationToolSlots() {}
}