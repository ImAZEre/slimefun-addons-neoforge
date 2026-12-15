package io.github.imazere.gastronomicon.machines;

import java.util.Set;

import io.github.imazere.gastronomicon.items.Machines;

/** Recipe-ingredient slots per workstation menu (excludes tools/containers). */
public final class GastroStationInputSlots {
    public static final Set<Integer> WORKBENCH = Set.of(10, 11, 12, 19, 20, 21);
    public static final Set<Integer> COMPACT_TWO = Set.of(10, 11);
    public static final Set<Integer> MILL = Set.of(11);

    private GastroStationInputSlots() {}

    public static Set<Integer> forMachinePath(String path) {
        return switch (path) {
            case "fermenter", "large_fermenter", "electric_stove" -> COMPACT_TWO;
            case "grain_mill", "mill" -> MILL;
            default -> WORKBENCH;
        };
    }

    public static Set<Integer> forMachine(io.github.imazere.slimefun.api.item.SlimefunItemId id) {
        if (Machines.CULINARY_WORKBENCH.equals(id)
                || Machines.ELECTRIC_KITCHEN.equals(id)
                || Machines.ELECTRIC_KITCHEN_I.equals(id)
                || Machines.ELECTRIC_KITCHEN_II.equals(id)
                || Machines.ELECTRIC_KITCHEN_III.equals(id)
                || Machines.REFRIGERATOR.equals(id)) {
            return WORKBENCH;
        }
        return forMachinePath(id.path());
    }
}