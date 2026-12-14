package io.github.imazere.fnamplifications.menu;

import io.github.imazere.fnamplifications.items.Machines;
import io.github.imazere.fnamplifications.items.UpstreamFnDeepen;
import io.github.imazere.fnamplifications.items.UpstreamFnMaterials;
import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** BlockMenu presets for FNAmplifications machines. */
public final class FNAmplificationsMenus {
    private FNAmplificationsMenus() {}

    public static void register(BlockMenuRegistry menus) {
        machinePreset(menus, Machines.SCRAP_RECYCLER, "Scrap Recycler");
        machinePreset(menus, Machines.AMPLIFIER_STATION, "Amplifier Station");
        machinePreset(menus, Machines.FAL_GENERATOR, "FAL Generator");
        machinePreset(menus, UpstreamFnMaterials.FN_SCRAP_RECYCLER, "FN Scrap Recycler");
        machinePreset(menus, UpstreamFnMaterials.FN_ASSEMBLY_STATION, "FN Assembly Station");
        machinePreset(menus, UpstreamFnMaterials.FN_FAL_GENERATOR_TIER1, "FN Generator Tier I");
        machinePreset(menus, UpstreamFnMaterials.FN_FAL_GENERATOR_TIER2, "FN Generator Tier II");

        machinePreset(menus, UpstreamFnDeepen.FN_GEM_ALTAR, "FN Gem Altar");
        machinePreset(menus, UpstreamFnDeepen.FN_GEM_UPGRADER, "FN Gem Upgrader");
        machinePreset(menus, UpstreamFnDeepen.FN_GEM_DOWNGRADER, "FN Gem Downgrader");
        for (SlimefunItemId id : new SlimefunItemId[] {
            UpstreamFnDeepen.FN_FAL_TRANSFORMER_1,
            UpstreamFnDeepen.FN_FAL_TRANSFORMER_2,
            UpstreamFnDeepen.FN_FAL_TRANSFORMER_3,
            UpstreamFnDeepen.FN_FAL_COMPRESSOR_1,
            UpstreamFnDeepen.FN_FAL_COMPRESSOR_2,
            UpstreamFnDeepen.FN_FAL_COMPRESSOR_3,
            UpstreamFnDeepen.FN_FAL_CONDENSER_1,
            UpstreamFnDeepen.FN_FAL_CONDENSER_2,
            UpstreamFnDeepen.FN_FAL_CONDENSER_3,
            UpstreamFnDeepen.FN_FAL_RECYCLER_1,
            UpstreamFnDeepen.FN_FAL_RECYCLER_2,
            UpstreamFnDeepen.FN_FAL_RECYCLER_3,
            UpstreamFnDeepen.FN_FAL_DOWNGRADER,
            UpstreamFnDeepen.FN_BLOCK_BREAKER_I,
            UpstreamFnDeepen.FN_BLOCK_BREAKER_II,
            UpstreamFnDeepen.FN_BLOCK_BREAKER_III,
            UpstreamFnDeepen.FN_BLOCK_ROTATOR,
            UpstreamFnDeepen.FN_AUTO_LADDER,
            UpstreamFnDeepen.FN_FAL_GENERATOR_TIER3,
            UpstreamFnDeepen.FN_FAL_GENERATOR_TIER4,
            UpstreamFnDeepen.FN_FAL_GENERATOR_TIER5,
            UpstreamFnDeepen.FN_FAL_GENERATOR_TIER6,
            UpstreamFnDeepen.FN_FAL_GENERATOR_TIER7,
            UpstreamFnDeepen.FN_FAL_GENERATOR_TIER8
        }) {
            machinePreset(menus, id, id.path());
        }
        machinePreset(menus, UpstreamFnResidual.FN_MAGIC_ALTAR, "FN Magic Altar");
        machinePreset(menus, UpstreamFnResidual.FN_STICK_ALTAR, "FN Stick Altar");
        for (SlimefunItemId jukebox :
                new SlimefunItemId[] {
                    UpstreamFnResidual.FN_JUKEBOX_I,
                    UpstreamFnResidual.FN_JUKEBOX_II,
                    UpstreamFnResidual.FN_JUKEBOX_III
                }) {
            machinePreset(menus, jukebox, jukebox.path());
        }
        for (SlimefunItemId gen : UpstreamFnResidual.allMaterialGeneratorIds()) {
            machinePreset(menus, gen, gen.path());
        }
        for (SlimefunItemId cap : UpstreamFnResidual.allPowerExpansionIds()) {
            machinePreset(menus, cap, cap.path());
        }
    }

    private static void machinePreset(BlockMenuRegistry menus, SlimefunItemId id, String title) {
        menus.registerPreset(
                BlockMenuPreset.builder(id)
                        .title(title)
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
    }
}