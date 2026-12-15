package io.github.imazere.infinityexpansion.machines;

import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;

/**
 * Void Harvester: drains SF energy and outputs {@link Materials#VOID_BIT} into the machine menu.
 */
public final class VoidHarvesterLogic extends IeMenuProcessing {
    public static final long ENERGY_PER_TICK = 120L;
    public static final int TICKS_PER_BIT = 20;

    public VoidHarvesterLogic(EnergyNode energy) {
        this(energy, Optional::empty);
    }

    public VoidHarvesterLogic(EnergyNode energy, Supplier<Optional<BlockMenu>> menu) {
        super(energy, ENERGY_PER_TICK, TICKS_PER_BIT, menu);
    }

    /** Legacy test hook: bits successfully inserted into a menu this session. */
    public int bitsProduced() {
        return operations();
    }

    @Override
    protected boolean runCycle(BlockMenu menu) {
        return emitOutput(menu, Materials.VOID_BIT, 1);
    }
}