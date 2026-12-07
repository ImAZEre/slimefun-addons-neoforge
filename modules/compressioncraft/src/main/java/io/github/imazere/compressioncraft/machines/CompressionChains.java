package io.github.imazere.compressioncraft.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import io.github.imazere.compressioncraft.CompressionCraft;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Upstream CompressionCraft compress / decompress identity chains (8→1 / 1→8) from
 * {@code CcItemCompressor} / {@code CcItemDecompressor}.
 */
public final class CompressionChains {
    public static final int RATIO = 8;
    public static final int TIERS = 6;

    /** One material family: vanilla base → jc_{base}_1..6. */
    public record Family(String base, String vanillaId) {
        public Family {
            Objects.requireNonNull(base, "base");
            Objects.requireNonNull(vanillaId, "vanillaId");
        }

        public SlimefunItemId tier(int n) {
            if (n < 1 || n > TIERS) {
                throw new IllegalArgumentException("tier out of range: " + n);
            }
            return id("jc_" + base + "_" + n);
        }
    }

    public record CompressStep(LogicalItemStack input, SlimefunItemId output) {}

    public record DecompressStep(SlimefunItemId input, LogicalItemStack output) {}

    private static final List<Family> FAMILIES;
    private static final Map<String, CompressStep> COMPRESS_BY_KEY;
    private static final Map<SlimefunItemId, DecompressStep> DECOMPRESS_BY_INPUT;

    static {
        List<Family> families = List.of(
                fam("acacia_log", "minecraft:acacia_log"),
                fam("acacia_planks", "minecraft:acacia_planks"),
                fam("amethyst_block", "minecraft:amethyst_block"),
                fam("amethyst_cluster", "minecraft:amethyst_cluster"),
                fam("amethyst_shard", "minecraft:amethyst_shard"),
                fam("andesite", "minecraft:andesite"),
                fam("birch_log", "minecraft:birch_log"),
                fam("birch_planks", "minecraft:birch_planks"),
                fam("charcoal", "minecraft:charcoal"),
                fam("clay", "minecraft:clay"),
                fam("clay_ball", "minecraft:clay_ball"),
                fam("coal", "minecraft:coal"),
                fam("coal_block", "minecraft:coal_block"),
                fam("cobbled_deepslate", "minecraft:cobbled_deepslate"),
                fam("cobblestone", "minecraft:cobblestone"),
                fam("crying_obsidian", "minecraft:crying_obsidian"),
                fam("dark_oak_log", "minecraft:dark_oak_log"),
                fam("dark_oak_planks", "minecraft:dark_oak_planks"),
                fam("deepslate", "minecraft:deepslate"),
                fam("diamond", "minecraft:diamond"),
                fam("diamond_block", "minecraft:diamond_block"),
                fam("diorite", "minecraft:diorite"),
                fam("dirt", "minecraft:dirt"),
                fam("emerald", "minecraft:emerald"),
                fam("emerald_block", "minecraft:emerald_block"),
                fam("flint", "minecraft:flint"),
                fam("gold_block", "minecraft:gold_block"),
                fam("gold_ingot", "minecraft:gold_ingot"),
                fam("gold_nugget", "minecraft:gold_nugget"),
                fam("granite", "minecraft:granite"),
                fam("gravel", "minecraft:gravel"),
                fam("iron_block", "minecraft:iron_block"),
                fam("iron_ingot", "minecraft:iron_ingot"),
                fam("iron_nugget", "minecraft:iron_nugget"),
                fam("jungle_log", "minecraft:jungle_log"),
                fam("jungle_planks", "minecraft:jungle_planks"),
                fam("lapis_block", "minecraft:lapis_block"),
                fam("lapis_lazuli", "minecraft:lapis_lazuli"),
                fam("large_amethyst_bud", "minecraft:large_amethyst_bud"),
                fam("medium_amethyst_bud", "minecraft:medium_amethyst_bud"),
                fam("oak_log", "minecraft:oak_log"),
                fam("oak_planks", "minecraft:oak_planks"),
                fam("obsidian", "minecraft:obsidian"),
                fam("redstone", "minecraft:redstone"),
                fam("redstone_block", "minecraft:redstone_block"),
                fam("small_amethyst_bud", "minecraft:small_amethyst_bud"),
                fam("snow_ball", "minecraft:snowball"),
                fam("snow_block", "minecraft:snow_block"),
                fam("spruce_log", "minecraft:spruce_log"),
                fam("spruce_planks", "minecraft:spruce_planks"),
                fam("stone", "minecraft:stone"));
        FAMILIES = List.copyOf(families);

        Map<String, CompressStep> compress = new LinkedHashMap<>();
        Map<SlimefunItemId, DecompressStep> decompress = new LinkedHashMap<>();
        for (Family family : families) {
            CompressStep first =
                    new CompressStep(
                            LogicalItemStack.ofVanilla(family.vanillaId(), RATIO), family.tier(1));
            compress.put(keyOf(first.input()), first);
            decompress.put(
                    family.tier(1),
                    new DecompressStep(
                            family.tier(1), LogicalItemStack.ofVanilla(family.vanillaId(), RATIO)));
            for (int tier = 2; tier <= TIERS; tier++) {
                SlimefunItemId prev = family.tier(tier - 1);
                SlimefunItemId cur = family.tier(tier);
                CompressStep step =
                        new CompressStep(LogicalItemStack.ofSlimefun(prev, RATIO), cur);
                compress.put(keyOf(step.input()), step);
                decompress.put(
                        cur, new DecompressStep(cur, LogicalItemStack.ofSlimefun(prev, RATIO)));
            }
        }
        COMPRESS_BY_KEY = Collections.unmodifiableMap(compress);
        DECOMPRESS_BY_INPUT = Collections.unmodifiableMap(decompress);
    }

    private CompressionChains() {}

    public static List<Family> families() {
        return FAMILIES;
    }

    public static int familyCount() {
        return FAMILIES.size();
    }

    public static int materialCount() {
        return FAMILIES.size() * TIERS;
    }

    public static Optional<CompressStep> findCompress(LogicalItemStack stack) {
        if (stack == null || stack.isEmpty() || stack.count() < RATIO) {
            return Optional.empty();
        }
        CompressStep step = COMPRESS_BY_KEY.get(keyOf(stack));
        if (step == null) {
            return Optional.empty();
        }
        return Optional.of(step);
    }

    public static Optional<DecompressStep> findDecompress(LogicalItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return Optional.empty();
        }
        Optional<SlimefunItemId> id = stack.slimefunId();
        if (id.isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(DECOMPRESS_BY_INPUT.get(id.get()));
    }

    public static Map<SlimefunItemId, DecompressStep> decompressSteps() {
        return DECOMPRESS_BY_INPUT;
    }

    private static Family fam(String base, String vanillaId) {
        return new Family(base, vanillaId);
    }

    private static String keyOf(LogicalItemStack stack) {
        if (stack.slimefunId().isPresent()) {
            return "sf:" + stack.slimefunId().get();
        }
        return "van:" + stack.vanillaItemId().orElseThrow();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(CompressionCraft.MOD_ID, path);
    }

    /** All compress steps in registration order (for recipe seeding / tests). */
    public static List<CompressStep> compressSteps() {
        return new ArrayList<>(COMPRESS_BY_KEY.values());
    }
}
