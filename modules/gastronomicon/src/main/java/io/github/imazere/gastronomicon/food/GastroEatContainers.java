package io.github.imazere.gastronomicon.food;

import java.util.Optional;

import io.github.imazere.gastronomicon.items.GastroPerfectFoods;
import io.github.imazere.gastronomicon.items.GastroUpstreamStationMetadata;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Bowl / bottle / steel bowl returned when eating upstream gastro foods. */
public final class GastroEatContainers {
    private GastroEatContainers() {}

    public static Optional<LogicalItemStack> container(SlimefunItemId food) {
        SlimefunItemId id = GastroPerfectFoods.baseId(food);
        return GastroUpstreamStationMetadata.containerKey(id).map(GastroEatContainers::stackForKey);
    }

    private static LogicalItemStack stackForKey(String key) {
        int colon = key.indexOf(':');
        if (colon <= 0 || colon == key.length() - 1) {
            return LogicalItemStack.EMPTY;
        }
        String namespace = key.substring(0, colon);
        String path = key.substring(colon + 1);
        if ("minecraft".equals(namespace)) {
            return LogicalItemStack.ofVanilla(path, 1);
        }
        return LogicalItemStack.ofSlimefun(new SlimefunItemId(namespace, path), 1);
    }
}