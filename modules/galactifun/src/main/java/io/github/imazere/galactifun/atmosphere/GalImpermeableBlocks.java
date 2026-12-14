package io.github.imazere.galactifun.atmosphere;

import java.util.Set;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.state.BlockState;

/** Upstream {@code Util.IMPERMEABLE_BLOCKS}. */
public final class GalImpermeableBlocks {
    private static final Set<String> EXPLICIT =
            Set.of(
                    "minecraft:iron_door",
                    "minecraft:iron_trapdoor",
                    "minecraft:obsidian",
                    "minecraft:crying_obsidian",
                    "minecraft:iron_block",
                    "minecraft:gold_block",
                    "minecraft:diamond_block",
                    "minecraft:netherite_block",
                    "minecraft:sea_lantern",
                    "minecraft:quartz_block",
                    "minecraft:smooth_quartz",
                    "minecraft:light",
                    "minecraft:bedrock",
                    "minecraft:barrier",
                    "minecraft:command_block",
                    "minecraft:chain_command_block",
                    "minecraft:repeating_command_block",
                    "minecraft:end_portal",
                    "minecraft:end_portal_frame",
                    "minecraft:nether_portal",
                    "minecraft:structure_void",
                    "minecraft:structure_block",
                    "minecraft:jigsaw",
                    "minecraft:moving_piston",
                    "minecraft:end_gateway");

    private GalImpermeableBlocks() {}

    public static boolean isImpermeable(BlockState state) {
        return isImpermeable(BuiltInRegistries.BLOCK.getKey(state.getBlock()).toString());
    }

    public static boolean isImpermeable(String blockId) {
        if (blockId == null || blockId.isBlank()) {
            return false;
        }
        String id = blockId.contains(":") ? blockId : "minecraft:" + blockId;
        if (EXPLICIT.contains(id)) {
            return true;
        }
        String path = id.substring(id.indexOf(':') + 1);
        if (path.contains("glass")) {
            return true;
        }
        if (path.equals("terracotta")
                || path.endsWith("_terracotta")
                || path.endsWith("_glazed_terracotta")) {
            return true;
        }
        if (path.startsWith("waxed")) {
            return true;
        }
        return path.endsWith("_concrete") && !path.endsWith("_concrete_powder");
    }
}
