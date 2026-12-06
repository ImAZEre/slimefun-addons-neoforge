package io.github.imazere.exoticgarden.machines;

import java.util.Objects;
import java.util.Optional;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical sapling→tree growth ticker for ExoticGarden fruit trees.
 *
 * <p>Mirrors upstream {@code PlantsListener#onGrow}: after {@link #TICKS_PER_TREE} ticks the
 * sapling is considered grown and the structure schematic id is ready for paste. When bound to a
 * {@link MachineLocation}, growth cycles set {@link #pendingPaste()} for {@code SaplingStructurePasteEvents}.
 */
public final class SaplingGrowthLogic implements TickingMachine {
    /** Upstream trees grow slower than berry bushes; keep a distinct cadence. */
    public static final int TICKS_PER_TREE = 80;

    private final SlimefunItemId saplingId;
    private final String schematicId;
    private final MachineLocation location;
    private int progress;
    private int treesGrown;
    private boolean pendingPaste;

    public SaplingGrowthLogic(SlimefunItemId saplingId, String schematicId) {
        this(saplingId, schematicId, null);
    }

    public SaplingGrowthLogic(SlimefunItemId saplingId, String schematicId, MachineLocation location) {
        this.saplingId = Objects.requireNonNull(saplingId, "saplingId");
        this.schematicId = Objects.requireNonNull(schematicId, "schematicId");
        if (schematicId.isBlank()) {
            throw new IllegalArgumentException("schematicId must not be blank");
        }
        this.location = location;
    }

    public SlimefunItemId saplingId() {
        return saplingId;
    }

    /** Datapack structure id ({@code exoticgarden:trees/<sapling>}). */
    public String schematicId() {
        return schematicId;
    }

    public Optional<MachineLocation> location() {
        return Optional.ofNullable(location);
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

    public boolean pendingPaste() {
        return pendingPaste;
    }

    public void clearPendingPaste() {
        pendingPaste = false;
    }

    @Override
    public int tick() {
        progress++;
        if (progress >= TICKS_PER_TREE) {
            progress = 0;
            treesGrown++;
            if (location != null) {
                pendingPaste = true;
            }
        }
        return 1;
    }
}