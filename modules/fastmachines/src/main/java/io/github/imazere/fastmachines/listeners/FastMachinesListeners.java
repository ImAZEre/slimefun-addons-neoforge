package io.github.imazere.fastmachines.listeners;

import java.util.UUID;

import io.github.imazere.fastmachines.items.Machines;
import io.github.imazere.fastmachines.items.UpstreamFastMachines;
import io.github.imazere.fastmachines.machines.StackedAncientPedestalLogic;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact and item-use listeners for fastmachines; researched unlocks gated via guide progress. */
public final class FastMachinesListeners {
    private FastMachinesListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onItemUse(
                UpstreamFastMachines.STACKED_ANCIENT_PEDESTAL,
                ctx -> {
                    if (!canUse(guide, ctx.playerId(), UpstreamFastMachines.STACKED_ANCIENT_PEDESTAL)) {
                        return false;
                    }
                    return StackedAncientPedestalLogic.onUse();
                });

        listeners.onBlockInteract(
                Machines.FAST_CRUSHER, ctx -> !canUse(guide, ctx.playerId(), Machines.FAST_CRUSHER));
        listeners.onBlockInteract(Machines.FAST_PRESS, ctx -> !canUse(guide, ctx.playerId(), Machines.FAST_PRESS));

        for (SlimefunItemId upstreamMachine : upstreamMachines()) {
            listeners.onBlockInteract(upstreamMachine, ctx -> !canUse(guide, ctx.playerId(), upstreamMachine));
        }
    }

    private static SlimefunItemId[] upstreamMachines() {
        return new SlimefunItemId[] {
            UpstreamFastMachines.FAST_CRAFTING_TABLE,
            UpstreamFastMachines.FAST_FURNACE,
            UpstreamFastMachines.FAST_ENHANCED_CRAFTING_TABLE,
            UpstreamFastMachines.FAST_GRIND_STONE,
            UpstreamFastMachines.FAST_JUICER,
            UpstreamFastMachines.FAST_ORE_CRUSHER,
            UpstreamFastMachines.FAST_ORE_WASHER,
            UpstreamFastMachines.FAST_COMPRESSOR,
            UpstreamFastMachines.FAST_SMELTERY,
            UpstreamFastMachines.FAST_PRESSURE_CHAMBER,
            UpstreamFastMachines.FAST_ANCIENT_ALTAR,
            UpstreamFastMachines.FAST_ARMOR_FORGE,
            UpstreamFastMachines.FAST_MAGIC_WORKBENCH,
            UpstreamFastMachines.FAST_TABLE_SAW,
            UpstreamFastMachines.FAST_COMPOSTER,
            UpstreamFastMachines.FAST_PANNING_MACHINE,
            UpstreamFastMachines.FAST_INFINITY_WORKBENCH,
            UpstreamFastMachines.FAST_MOB_DATA_INFUSER,
            UpstreamFastMachines.FAST_SLIMEFRAME_FOUNDRY,
            UpstreamFastMachines.FAST_INFINITY_WORKBENCH_2,
            UpstreamFastMachines.FAST_MOB_DATA_INFUSER_2,
        };
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}