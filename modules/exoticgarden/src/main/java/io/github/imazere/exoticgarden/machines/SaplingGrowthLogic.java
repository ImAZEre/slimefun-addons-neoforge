package io.github.imazere.exoticgarden.machines;

import java.util.Objects;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical sapling→tree growth ticker for ExoticGarden fruit trees.
 *
 * <p>Mirrors upstream {@code PlantsListener#onGrow}: after {@link #TICKS_PER_TREE} ticks the
 * sapling is considered grown and the structure schematic id is ready for paste. World paste still
 * goes through core {@code StructureTemplate} resolution of {@link #schematicId()}.
 */
public final class SaplingGrowthLogic implements TickingMachine {
    /** Upstream trees grow slower than berry bushes; keep a distinct cadence. */
    public static final int TICKS_PER_TREE = 80;

    private final SlimefunItemId saplingId;
    private final String schematicId;
    private int progress;
    private int treesGrown;

    public SaplingGrowthLogic(SlimefunItemId saplingId, String schematicId) {
        this.saplingId = Objects.requireNonNull(saplingId, "saplingId");
        this.schematicId = Objects.requireNonNull(schematicId, "schematicId");
        if (schematicId.isBlank()) {
            throw new IllegalArgumentException("schematicId must not be blank");
        }
    }

    public SlimefunItemId saplingId() {
        return saplingId;
    }

    /** Datapack structure id ({@code exoticgarden:trees/<sapling>}). */
    public String schematicId() {
        return schematicId;
    }

    public int progress() {
        return progress;
    }

    public int treesGrown() {
        return treesGrown;
    }

    /** True after at least one completed growth cycle (schematic paste candidate). */
    public boolean isTreeReady() {
        return treesGrown > 0;
    }

    @Override
    public int tick() {
        progress++;
        if (progress >= TICKS_PER_TREE) {
            progress = 0;
            treesGrown++;
        }
        return 1;
    }
}
