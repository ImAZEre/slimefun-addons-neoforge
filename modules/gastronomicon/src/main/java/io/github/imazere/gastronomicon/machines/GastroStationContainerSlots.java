package io.github.imazere.gastronomicon.machines;

import java.util.Set;

/** Container slots on workstation menus (upstream GastroWorkstation slots 15–16; port uses 13–14). */
public final class GastroStationContainerSlots {
    public static final Set<Integer> WORKBENCH = Set.of(13, 14);
    public static final Set<Integer> COMPACT = Set.of(14);

    private GastroStationContainerSlots() {}
}