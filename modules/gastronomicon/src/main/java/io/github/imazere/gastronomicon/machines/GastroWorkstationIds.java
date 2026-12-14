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

    private static final Set<SlimefunItemId> PASSIVE_COLLECT =
            Set.of(
                    Machines.HUNTING_TRAP,
                    Machines.FISHING_NET,
                    Machines.FISHING_NET_I,
                    Machines.FISHING_NET_II,
                    Machines.FISHING_NET_III,
                    io.github.imazere.gastronomicon.items.Tools.CRAB_TRAP);

    private GastroWorkstationIds() {}

    public static boolean isStation(SlimefunItemId id) {
        return STATIONS.contains(id);
    }

    public static boolean isPassiveCollect(SlimefunItemId id) {
        return PASSIVE_COLLECT.contains(id);
    }
}