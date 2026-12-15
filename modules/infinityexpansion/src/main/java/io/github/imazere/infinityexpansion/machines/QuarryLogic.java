package io.github.imazere.infinityexpansion.machines;

import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.infinityexpansion.items.Quarries;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Quarry: consumes energy and rolls ore outputs into the quarry menu. */
public final class QuarryLogic extends IeMenuProcessing {
    public static final long ENERGY_PER_TICK = 300L;
    public static final int TICKS_PER_CYCLE = 40;

    private final SlimefunItemId oreBias;

    public QuarryLogic(EnergyNode energy) {
        this(energy, Quarries.BASIC_QUARRY, Optional::empty);
    }

    public QuarryLogic(EnergyNode energy, SlimefunItemId quarryId, Supplier<Optional<BlockMenu>> menu) {
        super(energy, ENERGY_PER_TICK, TICKS_PER_CYCLE, menu);
        this.oreBias = quarryId;
    }

    public int cycles() {
        return operations();
    }

    @Override
    protected boolean runCycle(BlockMenu menu) {
        Optional<SlimefunItemId> oscillator = firstInputSlimefun(menu);
        if (oscillator.isPresent()) {
            Optional<SlimefunItemId> biased = IeQuarryOscillators.slimefunOutput(oscillator.get());
            if (biased.isPresent()) {
                return emitOutput(menu, biased.get(), 1);
            }
        }
        SlimefunItemId roll = rollOre();
        if (roll != null) {
            return emitOutput(menu, roll, 1);
        }
        return emitOutput(menu, "minecraft:iron_ore", 1);
    }

    private SlimefunItemId rollOre() {
        if (oreBias.equals(Quarries.INFINITY_QUARRY)) {
            return Materials.INFINITY_INGOT;
        }
        if (oreBias.equals(Quarries.VOID_QUARRY)) {
            return Materials.VOID_INGOT;
        }
        if (oreBias.equals(Quarries.ADVANCED_QUARRY)) {
            return Materials.MYTHRIL;
        }
        return Materials.TITANIUM;
    }
}