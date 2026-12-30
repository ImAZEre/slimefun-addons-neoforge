package io.github.imazere.supreme.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Tech Generator — consumes a production card and grants the mapped resource stack. */
public final class TechGeneratorLogic implements TickingMachine {
    private static final int TICKS_PER_CYCLE = 10;

    private final EnergyNode energy;
    private final long energyPerTick;
    private final Supplier<Optional<BlockMenu>> menu;
    private int progress;
    private int produced;

    public TechGeneratorLogic(
            EnergyNode energy, long energyPerTick, Supplier<Optional<BlockMenu>> menu) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.menu = Objects.requireNonNull(menu, "menu");
    }

    public int produced() {
        return produced;
    }

    public EnergyNode energy() {
        return energy;
    }

    @Override
    public int tick() {
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty()) {
            return 0;
        }
        Optional<SlimefunItemId> card = findCard(live.get());
        if (card.isEmpty()) {
            return 0;
        }
        Optional<LogicalItemStack> output = SupremeTechGeneratorOutputs.outputForCard(card.get());
        if (output.isEmpty()) {
            return 0;
        }
        if (energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        progress++;
        if (progress < TICKS_PER_CYCLE) {
            return 1;
        }
        progress = 0;
        if (!consumeOneCard(live.get(), card.get())) {
            return 1;
        }
        if (MenuProcessing.insertOutput(live.get(), output.get()) == 0) {
            produced++;
            return 1;
        }
        return 1;
    }

    private static Optional<SlimefunItemId> findCard(BlockMenu menu) {
        for (int slot = 0; slot < menu.size(); slot++) {
            Optional<SlimefunItemId> id = menu.get(slot).slimefunId();
            if (id.isPresent() && SupremeTechGeneratorOutputs.isCard(id.get())) {
                return id;
            }
        }
        return Optional.empty();
    }

    private static boolean consumeOneCard(BlockMenu menu, SlimefunItemId cardId) {
        for (int slot = 0; slot < menu.size(); slot++) {
            LogicalItemStack stack = menu.get(slot);
            if (stack.slimefunId().filter(cardId::equals).isEmpty()) {
                continue;
            }
            if (stack.count() <= 1) {
                menu.set(slot, LogicalItemStack.EMPTY);
            } else {
                menu.set(slot, stack.withCount(stack.count() - 1));
            }
            return true;
        }
        return false;
    }
}