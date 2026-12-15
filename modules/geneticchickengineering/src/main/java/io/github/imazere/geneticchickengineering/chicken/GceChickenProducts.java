package io.github.imazere.geneticchickengineering.chicken;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

import io.github.imazere.geneticchickengineering.items.UpstreamGce;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Typing → product stacks (ported from upstream {@code ChickenTypes}). */
public final class GceChickenProducts {
  private static final Map<Integer, LogicalItemStack> BY_TYPING;

  static {
    Map<Integer, LogicalItemStack> map = new LinkedHashMap<>();
    map.put(63, vanilla("minecraft:feather"));
    map.put(31, vanilla("minecraft:bone"));
    map.put(47, vanilla("minecraft:cobblestone"));
    map.put(55, vanilla("minecraft:dirt"));
    map.put(59, vanilla("minecraft:flint"));
    map.put(61, vanilla("minecraft:sand"));
    map.put(62, slimefun(UpstreamGce.WATER_EGG));
    map.put(15, vanilla("minecraft:coal"));
    map.put(23, vanilla("minecraft:string"));
    map.put(27, vanilla("minecraft:leather"));
    map.put(29, vanilla("minecraft:sugar"));
    map.put(30, vanilla("minecraft:sponge"));
    map.put(39, vanilla("minecraft:diorite"));
    map.put(43, vanilla("minecraft:andesite"));
    map.put(45, vanilla("minecraft:gravel"));
    map.put(46, vanilla("minecraft:ice"));
    map.put(51, vanilla("minecraft:granite"));
    map.put(53, vanilla("minecraft:clay"));
    map.put(54, vanilla("minecraft:oak_log"));
    map.put(57, vanilla("minecraft:gunpowder"));
    map.put(58, vanilla("minecraft:kelp"));
    map.put(60, vanilla("minecraft:slime_ball"));
    map.put(7, vanilla("minecraft:gold_ingot"));
    map.put(11, vanilla("minecraft:netherrack"));
    map.put(13, vanilla("minecraft:glass"));
    map.put(14, vanilla("minecraft:lapis_lazuli"));
    map.put(19, vanilla("minecraft:iron_ingot"));
    map.put(21, slimefun("slimefun:iron_dust"));
    map.put(22, slimefun("slimefun:gold_dust"));
    map.put(25, slimefun("slimefun:silver_dust"));
    map.put(26, slimefun("slimefun:zinc_dust"));
    map.put(28, vanilla("minecraft:cake"));
    map.put(35, vanilla("minecraft:obsidian"));
    map.put(37, slimefun("slimefun:copper_dust"));
    map.put(38, slimefun("slimefun:magnesium_dust"));
    map.put(41, slimefun(UpstreamGce.LAVA_EGG));
    map.put(42, slimefun("slimefun:tin_dust"));
    map.put(44, vanilla("minecraft:snowball"));
    map.put(49, vanilla("minecraft:redstone"));
    map.put(50, vanilla("minecraft:cactus"));
    map.put(52, slimefun("slimefun:aluminum_dust"));
    map.put(56, slimefun("slimefun:lead_dust"));
    map.put(3, vanilla("minecraft:blackstone"));
    map.put(5, vanilla("minecraft:soul_soil"));
    map.put(9, vanilla("minecraft:blaze_rod"));
    map.put(17, vanilla("minecraft:ghast_tear"));
    map.put(33, slimefun("slimefun:sulfate"));
    map.put(6, vanilla("minecraft:shroomlight"));
    map.put(10, vanilla("minecraft:quartz"));
    map.put(18, vanilla("minecraft:basalt"));
    map.put(34, vanilla("minecraft:crying_obsidian"));
    map.put(12, vanilla("minecraft:soul_sand"));
    map.put(20, vanilla("minecraft:ender_pearl"));
    map.put(36, vanilla("minecraft:nether_wart"));
    map.put(24, vanilla("minecraft:phantom_membrane"));
    map.put(40, vanilla("minecraft:magma_cream"));
    map.put(48, vanilla("minecraft:glowstone_dust"));
    map.put(1, vanilla("minecraft:diamond"));
    map.put(2, vanilla("minecraft:end_stone"));
    map.put(4, vanilla("minecraft:prismarine_crystals"));
    map.put(8, vanilla("minecraft:prismarine_shard"));
    map.put(16, vanilla("minecraft:experience_bottle"));
    map.put(32, vanilla("minecraft:emerald"));
    map.put(0, vanilla("minecraft:netherite_ingot"));
    BY_TYPING = Collections.unmodifiableMap(map);
  }

  private GceChickenProducts() {}

  public static LogicalItemStack productForTyping(int typing) {
    return BY_TYPING.getOrDefault(typing, vanilla("minecraft:egg"));
  }

  private static LogicalItemStack vanilla(String id) {
    return LogicalItemStack.ofVanilla(id, 1);
  }

  private static LogicalItemStack slimefun(SlimefunItemId id) {
    return LogicalItemStack.ofSlimefun(id, 1);
  }

  private static LogicalItemStack slimefun(String id) {
    return LogicalItemStack.ofSlimefun(SlimefunItemId.parse(id), 1);
  }
}