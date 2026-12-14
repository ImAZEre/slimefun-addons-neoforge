package io.github.imazere.exoticgarden.world;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.exoticgarden.items.Tools;
import io.github.imazere.exoticgarden.items.Trees;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Upstream {@code Foods#BREAKING_GRASS} weighted drops when breaking vanilla grass / fern. */
public final class EgBreakingGrassLoot {
    private static final List<Block> GRASS_BLOCKS =
            List.of(Blocks.SHORT_GRASS, Blocks.TALL_GRASS, Blocks.FERN, Blocks.LARGE_FERN);

    private static final EgWeightedLoot TABLE = buildTable();

    private EgBreakingGrassLoot() {}

    private static EgWeightedLoot buildTable() {
        EgWeightedLoot loot = new EgWeightedLoot();
        List<SlimefunItemId> ids = new ArrayList<>();
        ids.addAll(Plants.ALL_BUSHES);
        ids.addAll(Trees.ALL_SAPLINGS);
        ids.add(Tools.GRASS_SEEDS);
        loot.add(ids.toArray(SlimefunItemId[]::new));
        return loot;
    }

    public static boolean isGrassBlock(Block block) {
        return GRASS_BLOCKS.contains(block);
    }

    public static EgWeightedLoot table() {
        return TABLE;
    }

    public static Set<SlimefunItemId> allDropIds() {
        return TABLE.ids();
    }

    public static Set<SlimefunItemId> grassBlocksAsVanillaIds() {
        return Set.of(
                vanillaId(Blocks.SHORT_GRASS),
                vanillaId(Blocks.TALL_GRASS),
                vanillaId(Blocks.FERN),
                vanillaId(Blocks.LARGE_FERN));
    }

    private static SlimefunItemId vanillaId(Block block) {
        Identifier key = BuiltInRegistries.BLOCK.getKey(block);
        return SlimefunItemId.parse(key.toString());
    }
}