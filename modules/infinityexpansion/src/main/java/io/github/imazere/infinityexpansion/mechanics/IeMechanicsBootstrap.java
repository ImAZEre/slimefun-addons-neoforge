package io.github.imazere.infinityexpansion.mechanics;

import java.util.Set;

import io.github.imazere.infinityexpansion.items.Blocks;
import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.infinityexpansion.items.Machines;
import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.infinityexpansion.items.MobData;
import io.github.imazere.infinityexpansion.items.Quarries;
import io.github.imazere.infinityexpansion.items.SlimefunExtension;
import io.github.imazere.infinityexpansion.items.Storage;
import io.github.imazere.infinityexpansion.items.UpstreamIe;

/** Marks baseline FULL mechanics from post-#169 independent confirm (108 ids). */
public final class IeMechanicsBootstrap {
    private static final Set<String> POST_169_PARTIAL =
            Set.of(
                    Blocks.INFINITY_FORGE.path(),
                    Blocks.STRAINER_BASE.path(),
                    Materials.BASIC_STRAINER.path(),
                    Materials.ADVANCED_STRAINER.path(),
                    Materials.REINFORCED_STRAINER.path(),
                    Machines.INFINITY_CONSTRUCTOR.path(),
                    Machines.GEAR_TRANSFORMER.path(),
                    Machines.POWERED_BEDROCK.path(),
                    Machines.BASIC_TREE_GROWER.path(),
                    Machines.ADVANCED_TREE_GROWER.path(),
                    Machines.INFINITY_TREE_GROWER.path(),
                    Gear.INFINITY_CROWN.path(),
                    Gear.INFINITY_CHESTPLATE.path(),
                    Gear.INFINITY_LEGGINGS.path(),
                    Gear.INFINITY_BOOTS.path(),
                    Gear.INFINITY_MATRIX.path(),
                    Gear.INFINITY_BOW.path(),
                    Gear.INFINITY_SHIELD.path(),
                    Gear.INFINITY_BLADE.path(),
                    Gear.INFINITY_AXE.path(),
                    Gear.INFINITY_SHOVEL.path(),
                    Quarries.DIAMOND_OSCILLATOR.path(),
                    Quarries.REDSTONE_OSCILLATOR.path(),
                    Quarries.LAPIS_OSCILLATOR.path(),
                    Quarries.QUARTZ_OSCILLATOR.path(),
                    Quarries.EMERALD_OSCILLATOR.path(),
                    MobData.DATA_INFUSER.path(),
                    Storage.STORAGE_FORGE.path(),
                    Blocks.ADVANCED_ANVIL.path(),
                    SlimefunExtension.ADVANCED_GEO_MINER.path(),
                    SlimefunExtension.ADVANCED_SMELTERY.path(),
                    SlimefunExtension.ADVANCED_CHARGER.path(),
                    SlimefunExtension.INFINITY_CHARGER.path(),
                    SlimefunExtension.ADVANCED_NETHER_STAR_REACTOR.path(),
                    SlimefunExtension.ADVANCED_ENCHANTER.path(),
                    SlimefunExtension.ADVANCED_DISENCHANTER.path(),
                    SlimefunExtension.INFINITY_ENCHANTER.path(),
                    SlimefunExtension.INFINITY_DISENCHANTER.path());

    private IeMechanicsBootstrap() {}

    public static void markPost169Baseline() {
        for (var id : UpstreamIe.ALL) {
            if (!POST_169_PARTIAL.contains(id.path())) {
                IeMechanicsCatalog.markFull(id);
            }
        }
    }
}