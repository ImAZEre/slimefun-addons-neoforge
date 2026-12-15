package io.github.imazere.gastronomicon.parity;

import java.util.List;

import io.github.imazere.gastronomicon.items.GastroPerfectFoods;
import io.github.imazere.gastronomicon.items.GastroUpstreamStationMetadata;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.gastronomicon.machines.GastroFermenterWater;
import io.github.imazere.gastronomicon.machines.GastroMachineRecipes;
import io.github.imazere.gastronomicon.machines.MultiStoveRecipeTemperatures;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeType;

/** Upstream workstation gameplay gates for independent mechanics overlay (beyond analyzer FULL). */
final class GastroParityGameplay {
    private GastroParityGameplay() {}

    static boolean satisfiesMechanics(SlimefunItemId id, SlimefunApi api) {
        if (GastroPerfectFoods.isPerfect(id)) {
            SlimefunItemId base = GastroPerfectFoods.baseId(id);
            return satisfiesMechanics(base, api);
        }
        if (isPassiveMachine(id)) {
            return passiveMachineWired(id, api);
        }
        if (isWorkstationBlock(id)) {
            return api.items().contains(id) && hasCraftRegistration(api, id);
        }
        var station = GastroUpstreamStationCatalog.forPortId(id);
        if (station.isPresent()) {
            return stationRecipeMechanicsOk(id, station.get(), api);
        }
        if (GastroUpstreamCraftCatalog.forPortId(id).isPresent()) {
            return true;
        }
        return api.recipes().recipes().stream().anyMatch(r -> r.result().equals(id));
    }

    private static boolean stationRecipeMechanicsOk(
            SlimefunItemId id, GastroUpstreamStationCatalog.StationExpectation row, SlimefunApi api) {
        if (!api.recipes().recipes().stream().anyMatch(r -> r.result().equals(id))) {
            return false;
        }
        for (String tool : row.tools()) {
            if (tool != null && tool.startsWith("gastronomicon:") && !api.items().contains(SlimefunItemId.parse(tool))) {
                return false;
            }
        }
        if (row.container() != null && GastroUpstreamStationMetadata.containerKey(id).isEmpty()) {
            return false;
        }
        return switch (row.type()) {
            case "gastronomicon:fermenter" -> GastroFermenterWater.requiresCatalyst(Machines.FERMENTER_TYPE);
            case "gastronomicon:multi_stove" -> MultiStoveRecipeTemperatures.required(id) != null;
            case "gastronomicon:fishing_net" ->
                    api.machineDefinitions().isRegistered(Machines.FISHING_NET_I)
                            && !GastroMachineRecipes.fishingLoot().isEmpty();
            case "gastronomicon:electric_kitchen" -> api.machineDefinitions().isRegistered(Machines.ELECTRIC_KITCHEN);
            default -> true;
        };
    }

    private static boolean passiveMachineWired(SlimefunItemId id, SlimefunApi api) {
        if (!api.machineDefinitions().isRegistered(id)) {
            return false;
        }
        if (id.equals(Machines.HUNTING_TRAP)) {
            return GastroMachineRecipes.huntingTrapLoot().iterator().hasNext();
        }
        if (id.equals(Tools.CRAB_TRAP)) {
            return api.items().contains(io.github.imazere.gastronomicon.items.Crops.CRAB);
        }
        if (List.of(Machines.FISHING_NET, Machines.FISHING_NET_I, Machines.FISHING_NET_II, Machines.FISHING_NET_III)
                .contains(id)) {
            return !GastroMachineRecipes.fishingLoot().isEmpty();
        }
        return true;
    }

    private static boolean isPassiveMachine(SlimefunItemId id) {
        return id.equals(Machines.HUNTING_TRAP)
                || id.equals(Tools.CRAB_TRAP)
                || id.equals(Machines.FISHING_NET)
                || id.equals(Machines.FISHING_NET_I)
                || id.equals(Machines.FISHING_NET_II)
                || id.equals(Machines.FISHING_NET_III);
    }

    private static boolean isWorkstationBlock(SlimefunItemId id) {
        return id.equals(Machines.CULINARY_WORKBENCH)
                || id.equals(Machines.ELECTRIC_STOVE)
                || id.equals(Machines.FERMENTER)
                || id.equals(Machines.LARGE_FERMENTER)
                || id.equals(Machines.GRAIN_MILL)
                || id.equals(Machines.MILL)
                || id.equals(Machines.REFRIGERATOR)
                || id.equals(Machines.MULTI_STOVE)
                || id.equals(Machines.ELECTRIC_KITCHEN)
                || id.equals(Machines.ELECTRIC_KITCHEN_I)
                || id.equals(Machines.ELECTRIC_KITCHEN_II)
                || id.equals(Machines.ELECTRIC_KITCHEN_III);
    }

    private static boolean hasCraftRegistration(SlimefunApi api, SlimefunItemId id) {
        return api.recipes().recipes().stream()
                .anyMatch(
                        r -> r.result().equals(id) && r.type() == RecipeType.ENHANCED_CRAFTING_TABLE);
    }

}