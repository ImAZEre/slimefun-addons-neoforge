package io.github.imazere.gastronomicon.world;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.util.RandomSource;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Upstream {@code LootTable} uniform choice with optional per-entry weights. */
public final class WeightedGastroLoot {
    private final List<Entry> entries = new ArrayList<>();

    public WeightedGastroLoot add(int weight, SlimefunItemId... ids) {
        for (SlimefunItemId id : ids) {
            if (weight <= 0) {
                throw new IllegalArgumentException("weight must be positive");
            }
            entries.add(new Entry(id, weight));
        }
        return this;
    }

    public WeightedGastroLoot add(SlimefunItemId... ids) {
        return add(1, ids);
    }

    public Set<SlimefunItemId> ids() {
        LinkedHashSet<SlimefunItemId> ids = new LinkedHashSet<>();
        for (Entry entry : entries) {
            ids.add(entry.id);
        }
        return Set.copyOf(ids);
    }

    public SlimefunItemId pick(RandomSource random) {
        if (entries.isEmpty()) {
            return null;
        }
        int total = 0;
        for (Entry entry : entries) {
            total += entry.weight;
        }
        int roll = random.nextInt(total);
        int cursor = 0;
        for (Entry entry : entries) {
            cursor += entry.weight;
            if (roll < cursor) {
                return entry.id;
            }
        }
        return entries.getLast().id;
    }

    private record Entry(SlimefunItemId id, int weight) {}
}