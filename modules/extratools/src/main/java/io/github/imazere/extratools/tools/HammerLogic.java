package io.github.imazere.extratools.tools;

import java.util.Optional;

import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Upstream {@code Hammer#getDrop} pulverize map (logical drop for tool-break handlers).
 */
public final class HammerLogic {
    private HammerLogic() {}

    public static Optional<LogicalItemStack> pulverizeDrop(
            String brokenBlockId, SlimefunItemId goldDust, SlimefunItemId ironDust, SlimefunItemId copperDust) {
        return switch (brokenBlockId) {
            case "minecraft:stone",
                    "minecraft:granite",
                    "minecraft:diorite",
                    "minecraft:andesite",
                    "minecraft:cobblestone" -> Optional.of(LogicalItemStack.ofVanilla("minecraft:gravel", 1));
            case "minecraft:gravel",
                    "minecraft:grass_block",
                    "minecraft:dirt",
                    "minecraft:coarse_dirt",
                    "minecraft:podzol" -> Optional.of(LogicalItemStack.ofVanilla("minecraft:sand", 1));
            case "minecraft:iron_ore", "minecraft:deepslate_iron_ore" ->
                    Optional.of(LogicalItemStack.ofSlimefun(ironDust, 1));
            case "minecraft:gold_ore", "minecraft:deepslate_gold_ore" ->
                    Optional.of(LogicalItemStack.ofSlimefun(goldDust, 1));
            case "minecraft:copper_ore", "minecraft:deepslate_copper_ore" ->
                    Optional.of(LogicalItemStack.ofSlimefun(copperDust, 1));
            case "minecraft:netherrack" -> Optional.of(LogicalItemStack.ofVanilla("minecraft:soul_sand", 1));
            default -> Optional.empty();
        };
    }
}