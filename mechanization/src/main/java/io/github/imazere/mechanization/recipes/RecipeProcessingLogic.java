package io.github.imazere.mechanization.recipes;

import java.util.Objects;
import java.util.Optional;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Energy-gated processor that looks up a {@link MechMachineRecipe} by primary input and completes
 * after {@link MechMachineRecipe#ticks()} powered ticks.
 */
public final class RecipeProcessingLogic implements TickingMachine {
    private final EnergyNode energy;
    private final long energyPerTick;
    private final MechRecipeBooks books;
    private final String bookKey;

    private SlimefunItemId queuedInput;
    private MechMachineRecipe active;
    private int progress;
    private int crafts;
    private SlimefunItemId lastOutput;

    public RecipeProcessingLogic(
            EnergyNode energy, long energyPerTick, MechRecipeBooks books, String bookKey) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.books = Objects.requireNonNull(books, "books");
        this.bookKey = Objects.requireNonNull(bookKey, "bookKey");
    }

    public EnergyNode energy() {
        return energy;
    }

    public long energyPerTick() {
        return energyPerTick;
    }

    public boolean offer(SlimefunItemId input) {
        Objects.requireNonNull(input, "input");
        Optional<MechMachineRecipe> recipe = books.find(bookKey, input);
        if (recipe.isEmpty()) {
            return false;
        }
        this.queuedInput = input;
        this.active = recipe.get();
        this.progress = 0;
        return true;
    }

    public Optional<SlimefunItemId> activeOutput() {
        return active == null ? Optional.empty() : Optional.of(active.output());
    }

    public Optional<SlimefunItemId> lastOutput() {
        return Optional.ofNullable(lastOutput);
    }

    public int crafts() {
        return crafts;
    }

    public int progress() {
        return progress;
    }

    public Optional<MechMachineRecipe> activeRecipe() {
        return Optional.ofNullable(active);
    }

    @Override
    public int tick() {
        if (active == null) {
            return 0;
        }
        if (energyPerTick > 0 && energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        progress++;
        if (progress >= active.ticks()) {
            lastOutput = active.output();
            crafts++;
            progress = 0;
            active = null;
            queuedInput = null;
            return 1;
        }
        return 1;
    }

    public SlimefunItemId queuedInput() {
        return queuedInput;
    }
}
