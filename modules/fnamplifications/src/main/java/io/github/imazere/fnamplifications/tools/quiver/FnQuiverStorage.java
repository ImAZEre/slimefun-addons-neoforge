package io.github.imazere.fnamplifications.tools.quiver;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import io.github.imazere.fnamplifications.registry.FnModDataComponents;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

public final class FnQuiverStorage {
    private FnQuiverStorage() {}

    public static int capacity(ItemStack quiver) {
        return quiver.getOrDefault(FnModDataComponents.QUIVER_CAPACITY.get(), defaultCapacity(quiver));
    }

    public static int arrows(ItemStack quiver) {
        return quiver.getOrDefault(FnModDataComponents.QUIVER_ARROWS.get(), 0);
    }

    public static void setArrows(ItemStack quiver, int count) {
        int cap = capacity(quiver);
        int clamped = Math.max(0, Math.min(cap, count));
        if (clamped == 0) {
            quiver.remove(FnModDataComponents.QUIVER_ARROWS.get());
        } else {
            quiver.set(FnModDataComponents.QUIVER_ARROWS.get(), clamped);
        }
    }

    public static boolean acceptsArrow(ItemStack quiver, ItemStack arrow) {
        if (quiver.isEmpty() || arrow.isEmpty()) {
            return false;
        }
        return switch (expectedArrowPath(quiver)) {
            case "minecraft:arrow" -> arrow.is(Items.ARROW);
            case "minecraft:spectral_arrow" -> arrow.is(Items.SPECTRAL_ARROW);
            default -> false;
        };
    }

    public static ItemStack arrowStack(ItemStack quiver) {
        return switch (expectedArrowPath(quiver)) {
            case "minecraft:spectral_arrow" -> new ItemStack(Items.SPECTRAL_ARROW);
            default -> new ItemStack(Items.ARROW);
        };
    }

    public static void ensureCapacity(ItemStack quiver) {
        if (!quiver.has(FnModDataComponents.QUIVER_CAPACITY.get())) {
            quiver.set(FnModDataComponents.QUIVER_CAPACITY.get(), defaultCapacity(quiver));
        }
    }

    private static int defaultCapacity(ItemStack quiver) {
        return LogicalItemStackBridge.fromItemStack(quiver)
                .slimefunId()
                .map(FnQuiverStorage::capacityForId)
                .orElse(192);
    }

    private static int capacityForId(SlimefunItemId id) {
        return switch (id.path()) {
            case "fn_upgraded_quiver", "fn_upgraded_spectral_quiver" -> 288;
            default -> 192;
        };
    }

    private static String expectedArrowPath(ItemStack quiver) {
        return LogicalItemStackBridge.fromItemStack(quiver)
                .slimefunId()
                .map(id -> id.path())
                .map(path -> path.contains("spectral") ? "minecraft:spectral_arrow" : "minecraft:arrow")
                .orElse("minecraft:arrow");
    }
}