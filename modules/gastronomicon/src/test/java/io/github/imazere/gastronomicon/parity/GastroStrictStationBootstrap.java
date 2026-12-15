package io.github.imazere.gastronomicon.parity;

import java.util.HashSet;
import java.util.Set;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Strict survival: cross-addon station inputs only after the owning workstation block is
 * recipe-reachable (not full harness {@link GastroStationParityBootstrap} pre-seed).
 */
public final class GastroStrictStationBootstrap {
    private GastroStrictStationBootstrap() {}

    public static Set<SlimefunItemId> ingredientsForReachableWorkstations(Set<SlimefunItemId> reachable) {
        Set<SlimefunItemId> extra = new HashSet<>();
        for (GastroUpstreamStationCatalog.StationExpectation row : GastroUpstreamStationCatalog.allExpectations()) {
            if (!workstationReachable(row.type(), reachable)) {
                continue;
            }
            if (!portInputsReadyForBootstrap(row, reachable)) {
                continue;
            }
            for (String ing : row.ingredients()) {
                if (ing == null || ing.startsWith("gastronomicon:") || ing.startsWith("minecraft:")) {
                    continue;
                }
                if (ing.startsWith("exoticgarden:") || ing.startsWith("slimefun:")) {
                    extra.add(SlimefunItemId.parse(ing));
                }
            }
        }
        return Set.copyOf(extra);
    }

    private static boolean portInputsReadyForBootstrap(
            GastroUpstreamStationCatalog.StationExpectation row, Set<SlimefunItemId> reachable) {
        boolean sawGastro = false;
        for (String ing : row.ingredients()) {
            if (ing == null || !ing.startsWith("gastronomicon:")) {
                continue;
            }
            sawGastro = true;
            if (!reachable.contains(SlimefunItemId.parse(ing))) {
                return false;
            }
        }
        if (sawGastro) {
            return true;
        }
        return allowsExternalOnlyRow(row);
    }

    /** External+vanilla rows that still need strict bootstrap (tail gaps post-#164). */
    private static boolean allowsExternalOnlyRow(GastroUpstreamStationCatalog.StationExpectation row) {
        String result = row.result();
        return switch (row.type()) {
            case "gastronomicon:refrigerator" -> result.endsWith("_ice_cream");
            case "gastronomicon:multi_stove" -> result.startsWith("bbq_") || result.equals("lemon_tart");
            case "gastronomicon:culinary_workbench" ->
                    result.startsWith("enchanted_") || result.equals("lemon_shaved_ice");
            default -> false;
        };
    }

    private static boolean workstationReachable(String recipeType, Set<SlimefunItemId> reachable) {
        return switch (recipeType) {
            case "gastronomicon:culinary_workbench" -> reachable.contains(Machines.CULINARY_WORKBENCH);
            case "gastronomicon:electric_stove" -> reachable.contains(Machines.ELECTRIC_STOVE);
            case "gastronomicon:fermenter" ->
                    reachable.contains(Machines.FERMENTER) || reachable.contains(Machines.LARGE_FERMENTER);
            case "gastronomicon:grain_mill" ->
                    reachable.contains(Machines.GRAIN_MILL) || reachable.contains(Machines.MILL);
            case "gastronomicon:multi_stove" -> reachable.contains(Machines.MULTI_STOVE);
            case "gastronomicon:refrigerator" -> reachable.contains(Machines.REFRIGERATOR);
            case "gastronomicon:electric_kitchen" ->
                    hasAny(
                            reachable,
                            Machines.ELECTRIC_KITCHEN,
                            Machines.ELECTRIC_KITCHEN_I,
                            Machines.ELECTRIC_KITCHEN_II,
                            Machines.ELECTRIC_KITCHEN_III);
            case "gastronomicon:fishing_net" ->
                    hasAny(
                            reachable,
                            Machines.FISHING_NET,
                            Machines.FISHING_NET_I,
                            Machines.FISHING_NET_II,
                            Machines.FISHING_NET_III);
            default -> false;
        };
    }

    private static boolean hasAny(Set<SlimefunItemId> reachable, SlimefunItemId... ids) {
        for (SlimefunItemId id : ids) {
            if (reachable.contains(id)) {
                return true;
            }
        }
        return false;
    }

    static boolean isExternalIngredient(String ingredient) {
        return ingredient != null
                && !ingredient.startsWith(Gastronomicon.MOD_ID + ":")
                && !ingredient.startsWith("minecraft:")
                && (ingredient.startsWith("exoticgarden:") || ingredient.startsWith("slimefun:"));
    }
}