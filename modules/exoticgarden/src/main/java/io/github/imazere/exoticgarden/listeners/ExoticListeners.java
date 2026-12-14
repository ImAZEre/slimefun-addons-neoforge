package io.github.imazere.exoticgarden.listeners;

import java.util.UUID;

import io.github.imazere.exoticgarden.items.MagicalPlants;
import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.exoticgarden.items.Tools;
import io.github.imazere.exoticgarden.items.Trees;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Registers item-use / tool-break / block-interact listeners for ExoticGarden tools, bushes, and
 * fruit-tree saplings. Kitchen / magical unlocks are gated through {@code guide().progress()}.
 */
public final class ExoticListeners {
    private ExoticListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onItemUse(Tools.CROOK, ctx -> true);
        listeners.onItemUse(Tools.GRASS_SEEDS, ctx -> true);

        listeners.onToolBreak(Tools.CROOK, ctx -> true);

        listeners.onBlockInteract(
                Tools.KITCHEN, ctx -> !canUse(guide, ctx.playerId(), Tools.KITCHEN));

        for (SlimefunItemId bush : Plants.ALL_BUSHES) {
            listeners.onBlockInteract(bush, ctx -> true);
            listeners.onSlimefunBlockBreak(bush, ctx -> true);
        }

        for (SlimefunItemId plant : MagicalPlants.ALL_PLANTS) {
            listeners.onBlockInteract(
                    plant, ctx -> !canUse(guide, ctx.playerId(), plant));
            listeners.onSlimefunBlockBreak(plant, ctx -> false);
        }

        // Sapling place / bonemeal-style interact — mirrors upstream PlantsListener grow path.
        for (SlimefunItemId sapling : Trees.ALL_SAPLINGS) {
            listeners.onItemUse(sapling, ctx -> true);
            listeners.onBlockInteract(sapling, ctx -> true);
            listeners.onSlimefunBlockBreak(sapling, ctx -> true);
        }

        // Fruit BoundBlocks — harvest / break claims for tree NBT fruit heads.
        for (SlimefunItemId fruit : Trees.ALL_FRUIT_BLOCKS) {
            listeners.onBlockInteract(fruit, ctx -> true);
            listeners.onSlimefunBlockBreak(fruit, ctx -> true);
        }
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}