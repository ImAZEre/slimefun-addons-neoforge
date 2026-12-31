package io.github.imazere.supreme.machines;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import io.github.imazere.supreme.items.Materials;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Default quarry drops from upstream {@code config.yml#quarry-custom-output} (vanilla materials). */
public final class SupremeQuarryOutputs {
    public record Drop(String vanillaId, int weight) {}

    private static final Map<SlimefunItemId, List<Drop>> DEFAULTS = Map.ofEntries(
            Map.entry(
                    Machines.STONE_QUARRY,
                    List.of(new Drop("minecraft:cobblestone", 80), new Drop("minecraft:stone", 20))),
            Map.entry(
                    Machines.COAL_QUARRY,
                    List.of(
                            new Drop("minecraft:coal", 20),
                            new Drop("minecraft:mycelium", 10),
                            new Drop("minecraft:gravel", 20),
                            new Drop("minecraft:sand", 10),
                            new Drop("minecraft:clay_ball", 20),
                            new Drop("minecraft:snowball", 20))),
            Map.entry(
                    Machines.IRON_QUARRY,
                    List.of(
                            new Drop("minecraft:iron_ingot", 20),
                            new Drop("minecraft:copper_ingot", 10),
                            new Drop("minecraft:ice", 10),
                            new Drop("minecraft:granite", 20),
                            new Drop("minecraft:andesite", 20),
                            new Drop("minecraft:diorite", 20))),
            Map.entry(
                    Machines.GOLD_QUARRY,
                    List.of(
                            new Drop("minecraft:gold_ingot", 20),
                            new Drop("minecraft:glowstone_dust", 5),
                            new Drop("minecraft:lapis_lazuli", 20),
                            new Drop("minecraft:redstone", 20))),
            Map.entry(
                    Machines.DIAMOND_QUARRY,
                    List.of(
                            new Drop("minecraft:diamond", 15),
                            new Drop("minecraft:emerald", 5),
                            new Drop("minecraft:coal", 40),
                            new Drop("minecraft:quartz", 40))),
            Map.entry(
                    Machines.THORNIUM_QUARRY,
                    List.of(new Drop("supreme:thornium_bit", 100))),
            Map.entry(
                    Machines.SUPREME_NUGGETS_QUARRY,
                    List.of(new Drop("supreme:supreme_nugget", 100))));

    private SupremeQuarryOutputs() {}

    public static Optional<List<Drop>> dropsFor(SlimefunItemId quarryId) {
        return Optional.ofNullable(DEFAULTS.get(quarryId));
    }

    public static boolean hasOutputs(SlimefunItemId quarryId) {
        return DEFAULTS.containsKey(quarryId);
    }

    /** Products whose FULL bar requires a quarry multiblock in the world (not harness {@code produced()}). */
    public static boolean dropProductRequiresQuarryMultiblock(SlimefunItemId productId) {
        String productKey = productId.toString();
        for (List<Drop> drops : DEFAULTS.values()) {
            for (Drop drop : drops) {
                if (drop.vanillaId().equals(productKey)) {
                    return true;
                }
            }
        }
        return false;
    }
}