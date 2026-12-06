package io.github.imazere.dynatech.fluid;

import java.util.Objects;

import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.fluid.FluidNetwork;
import io.github.imazere.slimefun.api.fluid.FluidStack;
import io.github.imazere.slimefun.api.fluid.FluidTank;

/**
 * Portable DynaTech fluid / liquid tank demo wiring via core {@link FluidTank} nodes (BoundItem
 * tools — not placeable MachineDefinitions; portable item fluid UX remains NEEDS-CORE).
 */
public final class DynaFluidWiring {
    public static final long FLUID_TANK_CAPACITY_MB = 8_000L;
    public static final long LIQUID_TANK_CAPACITY_MB = 32_000L;

    private final FluidNetwork network;
    private final FluidTank fluidTank;
    private final FluidTank liquidTank;

    private DynaFluidWiring(FluidNetwork network, FluidTank fluidTank, FluidTank liquidTank) {
        this.network = network;
        this.fluidTank = fluidTank;
        this.liquidTank = liquidTank;
    }

    public static DynaFluidWiring register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        Objects.requireNonNull(Tools.FLUID_TANK);
        Objects.requireNonNull(Tools.LIQUID_TANK);
        FluidNetwork fluids = api.fluids();
        FluidTank fluid = fluids.addTank(FluidTank.create(FLUID_TANK_CAPACITY_MB, "minecraft:water"));
        FluidTank liquid = fluids.addTank(FluidTank.create(LIQUID_TANK_CAPACITY_MB));
        fluids.connect(fluid.id(), liquid.id());
        return new DynaFluidWiring(fluids, fluid, liquid);
    }

    /** Seeds the portable fluid tank with water (item-use gameplay path). */
    public long fillFluidTank(long amountMb) {
        return fluidTank.insert(FluidStack.water(amountMb));
    }

    /** Seeds the portable liquid tank with lava (item-use gameplay path). */
    public long fillLiquidTank(long amountMb) {
        return liquidTank.insert(FluidStack.lava(amountMb));
    }

    /** Pumps water from the fluid tank into the liquid tank buffer. */
    public long transferToLiquid(long amountMb) {
        return network.transfer(fluidTank.id(), liquidTank.id(), amountMb);
    }

    public FluidNetwork network() {
        return network;
    }

    public FluidTank fluidTank() {
        return fluidTank;
    }

    public FluidTank liquidTank() {
        return liquidTank;
    }
}
