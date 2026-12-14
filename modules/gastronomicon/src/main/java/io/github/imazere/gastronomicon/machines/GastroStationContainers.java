package io.github.imazere.gastronomicon.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.gastronomicon.items.GastroCrossAddonIds;
import io.github.imazere.gastronomicon.items.GastroIds;
import io.github.imazere.gastronomicon.items.GastroUpstreamStationMetadata;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Upstream recipe container requirements (reusable catalyst consumed once per craft). */
public final class GastroStationContainers {
    private GastroStationContainers() {}

    public static boolean hasRequiredContainer(
            BlockMenu menu, Set<Integer> containerSlots, SlimefunItemId result) {
        Objects.requireNonNull(menu, "menu");
        Optional<String> key = GastroUpstreamStationMetadata.containerKey(result);
        if (key.isEmpty()) {
            return true;
        }
        for (int slot : containerSlots) {
            if (matchesKey(menu.get(slot), key.get())) {
                return true;
            }
        }
        return false;
    }

    public static boolean consumeContainer(BlockMenu menu, Set<Integer> containerSlots, SlimefunItemId result) {
        Optional<String> key = GastroUpstreamStationMetadata.containerKey(result);
        if (key.isEmpty()) {
            return true;
        }
        for (int slot : containerSlots) {
            LogicalItemStack stack = menu.get(slot);
            if (matchesKey(stack, key.get())) {
                int left = stack.count() - 1;
                menu.set(slot, left <= 0 ? LogicalItemStack.EMPTY : stack.withCount(left));
                return true;
            }
        }
        return false;
    }

    static boolean matchesKey(LogicalItemStack stack, String key) {
        if (stack == null || stack.isEmpty() || key == null || key.isBlank()) {
            return false;
        }
        int colon = key.indexOf(':');
        if (colon <= 0) {
            return false;
        }
        String namespace = key.substring(0, colon);
        String path = key.substring(colon + 1);
        return switch (namespace) {
            case "minecraft" -> stack.vanillaItemId().filter(key::equals).isPresent();
            case "gastronomicon" -> stack.slimefunId().filter(id -> GastroIds.id(path).equals(id)).isPresent();
            case "slimefun" -> stack.slimefunId().filter(id -> GastroCrossAddonIds.slimefun(path).equals(id)).isPresent();
            case "exoticgarden" -> stack.slimefunId().filter(id -> GastroCrossAddonIds.exotic(path).equals(id)).isPresent();
            default -> false;
        };
    }
}