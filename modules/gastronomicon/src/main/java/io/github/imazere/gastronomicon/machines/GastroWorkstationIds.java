package io.github.imazere.gastronomicon.machines;

import java.util.Set;

import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Placeable gastro blocks that run menu-backed station recipes. */
public final class GastroWorkstationIds {
    private static final Set<SlimefunItemId> STATIONS =
            Set.of(
                    Machines.CULINARY_WORKBENCH,
                    Machines.ELECTRIC_STOVE,
                    Machines.FERMENTER,
                    Machines.GRAIN_MILL,
                    Machines.MILL,
                    Machines.REFRIGERATOR,
                    Machines.MULTI_STOVE,
                    Machines.ELECTRIC_KITCHEN,
                    Machines.ELECTRIC_KITCHEN_I,
                    Machines.ELECTRIC_KITCHEN_II,
                    Machines.ELECTRIC_KITCHEN_III,
                    Machines.LARGE_FERMENTER,
                    Machines.CHEF_ANDROID_TRAINER);

    private GastroWorkstationIds() {}

    public static boolean isStation(SlimefunItemId id) {
        return STATIONS.contains(id);
    }
}