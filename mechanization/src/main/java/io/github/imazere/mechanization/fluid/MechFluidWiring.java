package io.github.imazere.mechanization.fluid;

import java.util.Objects;

import io.github.imazere.mechanization.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.fluid.FluidNetwork;
import io.github.imazere.slimefun.api.fluid.FluidPipeProperties;
import io.github.imazere.slimefun.api.fluid.FluidStack;
import io.github.imazere.slimefun.api.fluid.FluidTank;
import io.github.imazere.slimefun.api.fluid.FluidTransferResult;
import io.github.imazere.slimefun.api.fluid.PortableFluidContents;
import io.github.imazere.slimefun.api.machine.MachineDefinition;

/**
 * Registers Mechanization wooden / hardened / pressurized tanks and fluid pipes onto
 * {@link FluidNetwork} with {@link FluidPipeProperties#PIPE}/{@link FluidPipeProperties#PRESSURIZED}
 * edges, plus place→BE {@link MachineDefinition#fluidTank} (Fluid.BLOCK caps via core).
 */
public final class MechFluidWiring {
    public static final long WOODEN_CAPACITY_MB = 8_000L;
    public static final long HARDENED_CAPACITY_MB = 32_000L;
    public static final long PRESSURIZED_CAPACITY_MB = 128_000L;
    public static final long PIPE_BUFFER_MB = 1_000L;

    private final FluidNetwork network;
    private final FluidTank wooden;
    private final FluidTank hardened;
    private final FluidTank pressurized;
    private final FluidTank pipe;
    private final FluidTank pipeX2;
    private FluidTransferResult lastTransfer = FluidTransferResult.NONE;

    private MechFluidWiring(
            FluidNetwork network,
            FluidTank wooden,
            FluidTank hardened,
            FluidTank pressurized,
            FluidTank pipe,
            FluidTank pipeX2) {
        this.network = network;
        this.wooden = wooden;
        this.hardened = hardened;
        this.pressurized = pressurized;
        this.pipe = pipe;
        this.pipeX2 = pipeX2;
    }

    public static MechFluidWiring register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        FluidNetwork fluids = api.fluids();

        FluidTank wooden = fluids.addTank(FluidTank.create(WOODEN_CAPACITY_MB, "minecraft:water"));
        FluidTank hardened = fluids.addTank(FluidTank.create(HARDENED_CAPACITY_MB));
        FluidTank pressurized = fluids.addTank(FluidTank.create(PRESSURIZED_CAPACITY_MB));
        FluidTank pipe = fluids.addTank(FluidTank.create(PIPE_BUFFER_MB));
        FluidTank pipeX2 = fluids.addTank(FluidTank.create(PIPE_BUFFER_MB * 2));

        fluids.connect(wooden.id(), pipe.id(), FluidPipeProperties.PIPE);
        fluids.connect(pipe.id(), hardened.id(), FluidPipeProperties.PIPE);
        fluids.connect(hardened.id(), pipeX2.id(), FluidPipeProperties.PIPE);
        fluids.connect(pipeX2.id(), pressurized.id(), FluidPipeProperties.PRESSURIZED);

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.WOODEN_FLUID_TANK)
                                .fluidTank(WOODEN_CAPACITY_MB, "minecraft:water")
                                .build());
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.HARDENED_FLUID_TANK)
                                .fluidTank(HARDENED_CAPACITY_MB)
                                .build());
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.PRESSURIZED_FLUID_TANK)
                                .fluidTank(PRESSURIZED_CAPACITY_MB)
                                .build());
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.FLUID_PIPE)
                                .fluidTank(PIPE_BUFFER_MB)
                                .build());
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.FLUID_PIPE_X2)
                                .fluidTank(PIPE_BUFFER_MB * 2)
                                .build());

        return new MechFluidWiring(fluids, wooden, hardened, pressurized, pipe, pipeX2);
    }

    /**
     * Seeds the wooden tank and pumps water along the shortest pipe path into the pressurized
     * tank (per-edge loss + throughput caps).
     */
    public long pushWater(long amountMb) {
        wooden.insert(FluidStack.water(amountMb));
        lastTransfer = network.transferAlongPath(wooden.id(), pressurized.id(), amountMb);
        return lastTransfer.deliveredMb();
    }

    /**
     * Pressure-aware push: only flows when source fill pressure exceeds sink pressure.
     */
    public FluidTransferResult pushWaterWithPressure(long amountMb) {
        wooden.insert(FluidStack.water(amountMb));
        lastTransfer = network.transferWithPressure(wooden.id(), pressurized.id(), amountMb);
        return lastTransfer;
    }

    /** Drains a portable container into the wooden tank (item ↔ world tank UX). */
    public long drainPortableIntoWooden(PortableFluidContents portable, long amountMb) {
        Objects.requireNonNull(portable, "portable");
        return portable.drainInto(wooden, amountMb);
    }

    public FluidTransferResult lastTransfer() {
        return lastTransfer;
    }

    public FluidNetwork network() {
        return network;
    }

    public FluidTank wooden() {
        return wooden;
    }

    public FluidTank hardened() {
        return hardened;
    }

    public FluidTank pressurized() {
        return pressurized;
    }

    public FluidTank pipe() {
        return pipe;
    }

    public FluidTank pipeX2() {
        return pipeX2;
    }
}
