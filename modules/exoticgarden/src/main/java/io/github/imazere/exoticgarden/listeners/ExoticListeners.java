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
        listeners.onBlockInteract(Plants.GRAPE_BUSH, ctx -> true);
        listeners.onBlockInteract(Plants.STRAWBERRY_BUSH, ctx -> true);
        listeners.onBlockInteract(Plants.TOMATO_BUSH, ctx -> true);
        listeners.onBlockInteract(Plants.COWBERRY_BUSH, ctx -> true);
        listeners.onBlockInteract(
                MagicalPlants.DIRT_PLANT,
                ctx -> canUse(guide, ctx.playerId(), MagicalPlants.DIRT_PLANT));
        listeners.onBlockInteract(
                MagicalPlants.NETHERITE_PLANT,
                ctx -> canUse(guide, ctx.playerId(), MagicalPlants.NETHERITE_PLANT));

        // Sapling place / bonemeal-style interact — mirrors upstream PlantsListener grow path.
        for (SlimefunItemId sapling : Trees.ALL_SAPLINGS) {
            listeners.onItemUse(sapling, ctx -> true);
            listeners.onBlockInteract(sapling, ctx -> true);
            listeners.onSlimefunBlockBreak(sapling, ctx -> true);
        }

        listeners.onSlimefunBlockBreak(Plants.GRAPE_BUSH, ctx -> true);
        listeners.onSlimefunBlockBreak(Plants.BLUEBERRY_BUSH, ctx -> true);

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
