package io.github.imazere.gastronomicon.world;

import java.util.Set;

import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Machine blocks and gastro tools that may bootstrap cross-addon inputs when port ingredients are ready. */
public final class GastroStrictPendingCraftTargets {
    private static final Set<SlimefunItemId> TOOLS =
            Set.of(
                    Tools.ROLLING_PIN,
                    Tools.BLENDER,
                    Tools.MORTAR_AND_PESTLE,
                    Tools.PEELER,
                    Tools.WHISK,
                    Tools.DISTILLATION_CHAMBER,
                    Tools.BAKING_TRAY,
                    Tools.FRYING_PAN,
                    Tools.STEEL_POT,
                    Tools.STEEL_BOWL,
                    Tools.STEEL_WIRE,
                    Tools.STEEL_SPRING,
                    Tools.CRAB_TRAP,
                    Tools.CHEFS_HAT,
                    Tools.WOODEN_SICKLE,
                    Tools.STEEL_SICKLE,
                    Tools.REINFORCED_SICKLE,
                    Machines.CHEF_ANDROID,
                    Machines.CHEF_ANDROID_TRAINER);

    private GastroStrictPendingCraftTargets() {}

    public static boolean allowsPendingBootstrap(SlimefunApi api, SlimefunItemId result) {
        return api.machineDefinitions().isRegistered(result) || TOOLS.contains(result);
    }
}