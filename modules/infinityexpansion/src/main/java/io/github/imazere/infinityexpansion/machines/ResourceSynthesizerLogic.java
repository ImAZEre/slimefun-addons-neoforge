package io.github.imazere.infinityexpansion.machines;

import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;

/** Synthesizes {@link Materials#MAGSTEEL} from void dust (upstream resource synthesizer). */
public final class ResourceSynthesizerLogic extends IeMenuProcessing {
    public static final long ENERGY_PER_TICK = 180L;
    public static final int TICKS_PER_CYCLE = 30;

    public ResourceSynthesizerLogic(EnergyNode energy) {
        this(energy, Optional::empty);
    }

    public ResourceSynthesizerLogic(EnergyNode energy, Supplier<Optional<BlockMenu>> menu) {
        super(energy, ENERGY_PER_TICK, TICKS_PER_CYCLE, menu);
    }

    public int cycles() {
        return operations();
    }

    @Override
    protected boolean runCycle(BlockMenu menu) {
        if (!consumeInput(menu, Materials.VOID_DUST, 8)) {
            return false;
        }
        return emitOutput(menu, Materials.MAGSTEEL, 1);
    }
}