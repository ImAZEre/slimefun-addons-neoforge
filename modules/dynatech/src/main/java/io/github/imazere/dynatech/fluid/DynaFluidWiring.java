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
 * tools). Live UX is NeoForge {@code Capabilities.Fluid.ITEM} in
 * {@link io.github.imazere.dynatech.bridge.DynaPortableFluidEvents} — this class keeps API helpers
 * and an ephemeral demo buffer (not registered on {@link FluidNetwork}).
 */
public final class DynaFluidWiring {
    public static final long FLUID_TANK_CAPACITY_MB = 8_000L;
    public static final long LIQUID_TANK_CAPACITY_MB = 32_000L;

    private final FluidNetwork network;
    private final PortableFluidContents fluidTank;
    private final PortableFluidContents liquidTank;
    private final FluidTank demoBuffer;

    private DynaFluidWiring(
            FluidNetwork network,
            PortableFluidContents fluidTank,
            PortableFluidContents liquidTank,
            FluidTank demoBuffer) {
        this.network = network;
        this.fluidTank = fluidTank;
        this.liquidTank = liquidTank;
        this.demoBuffer = demoBuffer;
    }

    public static DynaFluidWiring register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        Objects.requireNonNull(Tools.FLUID_TANK);
        Objects.requireNonNull(Tools.LIQUID_TANK);
        // Ephemeral buffer for unit-test helpers only — Cap.ITEM ↔ Fluid.BLOCK is the live path.
        FluidTank demoBuffer = FluidTank.create(LIQUID_TANK_CAPACITY_MB);
        PortableFluidContents fluid =
                PortableFluidContents.create(FLUID_TANK_CAPACITY_MB, "minecraft:water");
        PortableFluidContents liquid = PortableFluidContents.create(LIQUID_TANK_CAPACITY_MB);
        return new DynaFluidWiring(api.fluids(), fluid, liquid, demoBuffer);
    }

    /** Seeds the portable fluid tank with water (API / unit-test helper). */
    public long fillFluidTank(long amountMb) {
        return fluidTank.insert(FluidStack.water(amountMb));
    }

    /** Seeds the portable liquid tank with lava (API / unit-test helper). */
    public long fillLiquidTank(long amountMb) {
        return liquidTank.insert(FluidStack.lava(amountMb));
    }

    /** Moves water from the portable fluid tank into the portable liquid tank via the demo buffer. */
    public long transferToLiquid(long amountMb) {
        long drained = fluidTank.drainInto(demoBuffer, amountMb);
        if (drained <= 0) {
            return 0;
        }
        return liquidTank.fillFrom(demoBuffer, drained);
    }

    /** Empties the portable fluid tank into the ephemeral demo buffer. */
    public long drainFluidIntoWorld(long amountMb) {
        return fluidTank.drainInto(demoBuffer, amountMb);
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

    /** Ephemeral demo buffer (not on {@link FluidNetwork}). */
    public FluidTank worldBuffer() {
        return demoBuffer;
    }
}
