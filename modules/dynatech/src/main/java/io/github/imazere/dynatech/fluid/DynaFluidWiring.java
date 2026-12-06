package io.github.imazere.dynatech.fluid;

import java.util.Objects;

import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.fluid.FluidNetwork;
import io.github.imazere.slimefun.api.fluid.FluidStack;
import io.github.imazere.slimefun.api.fluid.FluidTank;
import io.github.imazere.slimefun.api.fluid.PortableFluidContents;

/**
 * Portable DynaTech fluid / liquid tank wiring via core {@link PortableFluidContents} (BoundItem
 * tools). NeoForge {@code Capabilities.Fluid.ITEM} is registered in
 * {@link io.github.imazere.dynatech.bridge.DynaPortableFluidEvents}.
 */
public final class DynaFluidWiring {
    public static final long FLUID_TANK_CAPACITY_MB = 8_000L;
    public static final long LIQUID_TANK_CAPACITY_MB = 32_000L;

    private final FluidNetwork network;
    private final PortableFluidContents fluidTank;
    private final PortableFluidContents liquidTank;
    private final FluidTank worldBuffer;

    private DynaFluidWiring(
            FluidNetwork network,
            PortableFluidContents fluidTank,
            PortableFluidContents liquidTank,
            FluidTank worldBuffer) {
        this.network = network;
        this.fluidTank = fluidTank;
        this.liquidTank = liquidTank;
        this.worldBuffer = worldBuffer;
    }

    public static DynaFluidWiring register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        Objects.requireNonNull(Tools.FLUID_TANK);
        Objects.requireNonNull(Tools.LIQUID_TANK);
        FluidNetwork fluids = api.fluids();
        // Shared world buffer so portable items can drainInto / fillFrom Fluid.BLOCK tanks.
        FluidTank worldBuffer = fluids.addTank(FluidTank.create(LIQUID_TANK_CAPACITY_MB));
        PortableFluidContents fluid =
                PortableFluidContents.create(FLUID_TANK_CAPACITY_MB, "minecraft:water");
        PortableFluidContents liquid = PortableFluidContents.create(LIQUID_TANK_CAPACITY_MB);
        return new DynaFluidWiring(fluids, fluid, liquid, worldBuffer);
    }

    /** Seeds the portable fluid tank with water (item-use / API gameplay path). */
    public long fillFluidTank(long amountMb) {
        return fluidTank.insert(FluidStack.water(amountMb));
    }

    /** Seeds the portable liquid tank with lava (item-use / API gameplay path). */
    public long fillLiquidTank(long amountMb) {
        return liquidTank.insert(FluidStack.lava(amountMb));
    }

    /** Moves water from the portable fluid tank into the portable liquid tank via the world buffer. */
    public long transferToLiquid(long amountMb) {
        long drained = fluidTank.drainInto(worldBuffer, amountMb);
        if (drained <= 0) {
            return 0;
        }
        return liquidTank.fillFrom(worldBuffer, drained);
    }

    /** Empties the portable fluid tank into the shared world Fluid.BLOCK buffer. */
    public long drainFluidIntoWorld(long amountMb) {
        return fluidTank.drainInto(worldBuffer, amountMb);
    }

    public FluidNetwork network() {
        return network;
    }

    public PortableFluidContents fluidTank() {
        return fluidTank;
    }

    public PortableFluidContents liquidTank() {
        return liquidTank;
    }

    public FluidTank worldBuffer() {
        return worldBuffer;
    }
}
