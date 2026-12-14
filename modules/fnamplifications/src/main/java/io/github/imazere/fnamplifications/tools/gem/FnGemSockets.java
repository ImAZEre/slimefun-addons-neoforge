package io.github.imazere.fnamplifications.tools.gem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import net.minecraft.world.item.ItemStack;

import io.github.imazere.fnamplifications.registry.FnModDataComponents;

public final class FnGemSockets {
    public static final int MAX_SOCKETS = 5;

    private FnGemSockets() {}

    public static List<String> socketedPaths(ItemStack stack) {
        if (stack.isEmpty() || !stack.has(FnModDataComponents.GEM_SOCKETS.get())) {
            return List.of();
        }
        String raw = stack.get(FnModDataComponents.GEM_SOCKETS.get());
        if (raw == null || raw.isBlank()) {
            return List.of();
        }
        return Arrays.stream(raw.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }

    public static int tier(ItemStack stack) {
        if (stack.isEmpty()) {
            return 0;
        }
        return stack.getOrDefault(FnModDataComponents.GEM_TIER.get(), 0);
    }

    public static void setTier(ItemStack stack, int tier) {
        stack.set(FnModDataComponents.GEM_TIER.get(), Math.max(0, tier));
    }

    public static boolean addSocket(ItemStack gear, String gemPath) {
        return addSocket(gear, gemPath, null);
    }

    public static boolean addSocket(ItemStack gear, String gemPath, net.minecraft.world.entity.player.Player player) {
        if (gear.isEmpty() || gemPath == null || gemPath.isBlank()) {
            return false;
        }
        if (player != null && !FnGemSocketRules.canSocket(gear, gemPath, player)) {
            return false;
        }
        if (FnGemSockets.isRunePath(gemPath) && isWeapon(gear)) {
            return false;
        }
        List<String> paths = new ArrayList<>(socketedPaths(gear));
        if (paths.size() >= MAX_SOCKETS || paths.contains(gemPath)) {
            return false;
        }
        paths.add(gemPath);
        gear.set(FnModDataComponents.GEM_SOCKETS.get(), String.join(",", paths));
        return true;
    }

    public static boolean removeLastSocket(ItemStack gear) {
        return removeLastSocketReturning(gear).isPresent();
    }

    public static java.util.Optional<String> removeLastSocketReturning(ItemStack gear) {
        List<String> paths = new ArrayList<>(socketedPaths(gear));
        if (paths.isEmpty()) {
            return java.util.Optional.empty();
        }
        String removed = paths.remove(paths.size() - 1);
        if (paths.isEmpty()) {
            gear.remove(FnModDataComponents.GEM_SOCKETS.get());
        } else {
            gear.set(FnModDataComponents.GEM_SOCKETS.get(), String.join(",", paths));
        }
        return java.util.Optional.of(removed);
    }

    private static boolean isWeapon(ItemStack stack) {
        return FnGemUpstreamHandlers.isSword(stack) || FnGemUpstreamHandlers.isAxe(stack);
    }

    public static boolean isDisplayOrUtilityGem(String path) {
        return path.contains("display") || path.equals("fn_gem_fine_jasper_crafting") || path.equals("fn_gem_downgrader") || path.equals("fn_gem_upgrader");
    }

    public static boolean isRunePath(String path) {
        return path.startsWith("fn_magical_items_");
    }
}