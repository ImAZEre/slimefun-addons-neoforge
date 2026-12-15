package io.github.imazere.infinityexpansion.machines;

import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;

/** Geo quarry extracts {@link Materials#ENDER_ESSENCE} from the void. */
public final class GeoQuarryLogic extends IeMenuProcessing {
    public GeoQuarryLogic(
            EnergyNode energy, long energyPerTick, int ticksPerCycle, Supplier<Optional<BlockMenu>> menu) {
        super(energy, energyPerTick, ticksPerCycle, menu);
    }

    public int cycles() {
        return operations();
    }

    @Override
    protected boolean runCycle(BlockMenu menu) {
        return emitOutput(menu, Materials.ENDER_ESSENCE, 1);
    }
}