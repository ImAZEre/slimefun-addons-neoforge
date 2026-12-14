package io.github.imazere.gastronomicon.machines;

import java.util.Set;

/** Upstream GastroWorkstation ingredient grid (3×3) plus tool-belt slots. */
public final class GastroWorkstationSlots {
    public static final Set<Integer> INGREDIENTS = Set.of(10, 11, 12, 19, 20, 21, 28, 29, 30);
    public static final int[] TOOLS = {46, 47, 48, 49, 50, 51};

    private GastroWorkstationSlots() {}
}
