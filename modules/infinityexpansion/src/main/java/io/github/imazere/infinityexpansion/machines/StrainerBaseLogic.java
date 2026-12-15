package io.github.imazere.infinityexpansion.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;
import io.github.imazere.slimefun.api.world.FluidKind;

/** Strainer multiblock: requires flowing water adjacent and a strainer item in the menu. */
public final class StrainerBaseLogic extends IeMenuProcessing {
    private final WorldEnvironmentView environment;
    private final MachineLocation location;

    public StrainerBaseLogic(
            EnergyNode energy,
            WorldEnvironmentView environment,
            MachineLocation location,
            Supplier<Optional<BlockMenu>> menu) {
        super(energy, 24L, 30, menu);
        this.environment = Objects.requireNonNull(environment, "environment");
        this.location = Objects.requireNonNull(location, "location");
    }

    public boolean hasFlowingWater() {
        int x = location.x().orElse(0);
        int y = location.y().orElse(64);
        int z = location.z().orElse(0);
        return environment.hasFluid(x, y, z, FluidKind.WATER)
                || environment.isWaterlogged(x, y - 1, z)
                || environment.isWaterlogged(x + 1, y, z)
                || environment.isWaterlogged(x - 1, y, z);
    }

    @Override
    protected boolean runCycle(BlockMenu menu) {
        if (!hasFlowingWater()) {
            return false;
        }
        Optional<SlimefunItemId> strainer = firstInputSlimefun(menu);
        if (strainer.isEmpty()) {
            return false;
        }
        SlimefunItemId id = strainer.get();
        if (id.equals(Materials.REINFORCED_STRAINER)) {
            emitOutput(menu, Materials.VOID_DUST, 2);
            return true;
        }
        if (id.equals(Materials.ADVANCED_STRAINER)) {
            emitOutput(menu, Materials.MAGSTEEL, 1);
            return true;
        }
        if (id.equals(Materials.BASIC_STRAINER)) {
            emitOutput(menu, "minecraft:kelp", 4);
            return true;
        }
        return false;
    }
}