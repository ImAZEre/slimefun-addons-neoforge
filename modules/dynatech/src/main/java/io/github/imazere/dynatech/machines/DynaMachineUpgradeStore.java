package io.github.imazere.dynatech.machines;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;

/**
 * Per-machine upgrade metadata (upstream {@code BlockStorage} {@code upgrades} string).
 */
public final class DynaMachineUpgradeStore {
    private final ConcurrentHashMap<String, String> upgradesByLocation = new ConcurrentHashMap<>();

    public boolean apply(MachineLocation location, String upgradeId, String face) {
        Objects.requireNonNull(location, "location");
        Objects.requireNonNull(upgradeId, "upgradeId");
        Objects.requireNonNull(face, "face");
        if (face.isBlank() || "invalid".equals(face)) {
            return false;
        }
        String token = "{id:" + upgradeId + ",face:" + face + "}";
        String key = location.key();
        return upgradesByLocation.compute(
                key,
                (k, existing) -> {
                    if (existing != null && existing.contains("id:" + upgradeId)) {
                        return existing;
                    }
                    if (existing == null || existing.isBlank()) {
                        return token;
                    }
                    return existing + "," + token;
                })
                != null;
    }

    public Optional<String> upgrades(MachineLocation location) {
        return Optional.ofNullable(upgradesByLocation.get(location.key()));
    }

    public boolean hasUpgrade(MachineLocation location, String upgradeId) {
        return upgrades(location).map(s -> s.contains("id:" + upgradeId)).orElse(false);
    }

    public Optional<String> faceFor(MachineLocation location, String upgradeId) {
        return upgrades(location).flatMap(raw -> parseFace(raw, upgradeId));
    }

    public Map<String, String> upgradesByLocationSnapshot() {
        return Map.copyOf(upgradesByLocation);
    }

    public List<SlimefunItemId> clearAndDrop(MachineLocation location) {
        String raw = upgradesByLocation.remove(location.key());
        if (raw == null || raw.isBlank()) {
            return List.of();
        }
        List<SlimefunItemId> drops = new ArrayList<>();
        if (raw.contains("auto_input")) {
            drops.add(Tools.AUTO_INPUT_UPGRADE);
        }
        if (raw.contains("auto_output")) {
            drops.add(Tools.AUTO_OUTPUT_UPGRADE);
        }
        return drops;
    }

    public MachineLocation adjacent(MachineLocation origin, String face) {
        int x = origin.x().orElse(0);
        int y = origin.y().orElse(64);
        int z = origin.z().orElse(0);
        String dim = origin.dimension().orElse("minecraft:overworld");
        return switch (face) {
            case "up" -> MachineLocation.of(dim, x, y + 1, z);
            case "down" -> MachineLocation.of(dim, x, y - 1, z);
            case "north" -> MachineLocation.of(dim, x, y, z - 1);
            case "south" -> MachineLocation.of(dim, x, y, z + 1);
            case "east" -> MachineLocation.of(dim, x + 1, y, z);
            case "west" -> MachineLocation.of(dim, x - 1, y, z);
            default -> origin;
        };
    }

    static Optional<String> parseFace(String upgrades, String upgradeId) {
        int idx = upgrades.indexOf("{id:" + upgradeId);
        if (idx < 0) {
            return Optional.empty();
        }
        int end = upgrades.indexOf('}', idx);
        if (end < 0) {
            return Optional.empty();
        }
        String token = upgrades.substring(idx, end + 1);
        int faceIdx = token.indexOf("face:");
        if (faceIdx < 0) {
            return Optional.empty();
        }
        return Optional.of(token.substring(faceIdx + 5, token.length() - 1));
    }

    public static String faceName(net.minecraft.core.Direction direction) {
        return switch (direction) {
            case UP -> "up";
            case DOWN -> "down";
            case NORTH -> "north";
            case SOUTH -> "south";
            case EAST -> "east";
            case WEST -> "west";
            default -> "invalid";
        };
    }

    /** Test hook: deposit upgrade drops as logical items at a location menu output. */
    public static void depositDrop(
            io.github.imazere.slimefun.api.inventory.BlockMenu menu, SlimefunItemId id, int slot) {
        menu.set(slot, LogicalItemStack.ofSlimefun(id, 1));
    }
}