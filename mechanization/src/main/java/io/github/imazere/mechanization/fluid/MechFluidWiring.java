package io.github.imazere.mechanization.fluid;

import java.util.Objects;

import io.github.imazere.mechanization.items.Machines;
import io.github.imazere.mechanization.items.Nuclear;
import io.github.imazere.mechanization.nuclear.ReactorHeatLogic;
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
 * edges, plus a nuclear steam loop (heat exchanger ↔ steam condenser) and place→BE
 * {@link MachineDefinition#fluidTank} (Fluid.BLOCK caps via core).
 */
public final class MechFluidWiring {
    public static final long WOODEN_CAPACITY_MB = 8_000L;
    public static final long HARDENED_CAPACITY_MB = 32_000L;
    public static final long PRESSURIZED_CAPACITY_MB = 128_000L;
    public static final long PIPE_BUFFER_MB = 1_000L;
    public static final long HEAT_EXCHANGER_CAPACITY_MB = 16_000L;
    public static final long STEAM_CONDENSER_CAPACITY_MB = 16_000L;

    private final FluidNetwork network;
    private final FluidTank wooden;
    private final FluidTank hardened;
    private final FluidTank pressurized;
    private final FluidTank pipe;
    private final FluidTank pipeX2;
    private final FluidTank heatExchanger;
    private final FluidTank steamCondenser;
    private FluidTransferResult lastTransfer = FluidTransferResult.NONE;
    private long lastSteamExchangedMb;

    private MechFluidWiring(
            FluidNetwork network,
            FluidTank wooden,
            FluidTank hardened,
            FluidTank pressurized,
            FluidTank pipe,
            FluidTank pipeX2,
            FluidTank heatExchanger,
            FluidTank steamCondenser) {
        this.network = network;
        this.wooden = wooden;
        this.hardened = hardened;
        this.pressurized = pressurized;
        this.pipe = pipe;
        this.pipeX2 = pipeX2;
        this.heatExchanger = heatExchanger;
        this.steamCondenser = steamCondenser;
    }

    public static MechFluidWiring register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        FluidNetwork fluids = api.fluids();

        FluidTank wooden = fluids.addTank(FluidTank.create(WOODEN_CAPACITY_MB, "minecraft:water"));
        FluidTank hardened = fluids.addTank(FluidTank.create(HARDENED_CAPACITY_MB));
        FluidTank pressurized = fluids.addTank(FluidTank.create(PRESSURIZED_CAPACITY_MB));
        FluidTank pipe = fluids.addTank(FluidTank.create(PIPE_BUFFER_MB));
        FluidTank pipeX2 = fluids.addTank(FluidTank.create(PIPE_BUFFER_MB * 2));
        FluidTank heatExchanger =
                fluids.addTank(FluidTank.create(HEAT_EXCHANGER_CAPACITY_MB, "minecraft:water"));
        FluidTank steamCondenser =
                fluids.addTank(
                        FluidTank.create(STEAM_CONDENSER_CAPACITY_MB, ReactorHeatLogic.STEAM_FLUID_ID));

        fluids.connect(wooden.id(), pipe.id(), FluidPipeProperties.PIPE);
        fluids.connect(pipe.id(), hardened.id(), FluidPipeProperties.PIPE);
        fluids.connect(hardened.id(), pipeX2.id(), FluidPipeProperties.PIPE);
        fluids.connect(pipeX2.id(), pressurized.id(), FluidPipeProperties.PRESSURIZED);
        // Nuclear steam loop: coolant tank ↔ condenser via pressurized segment.
        fluids.connect(heatExchanger.id(), steamCondenser.id(), FluidPipeProperties.PRESSURIZED);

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
        // Ensure nuclear fluid hosts are registered even before MachineBehaviors merges energy.
        Objects.requireNonNull(Nuclear.HEAT_EXCHANGER);
        Objects.requireNonNull(Nuclear.STEAM_CONDENSER);

        return new MechFluidWiring(
                fluids, wooden, hardened, pressurized, pipe, pipeX2, heatExchanger, steamCondenser);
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

    /**
     * Datapack heat-exchanger exchange: consume coolant water, emit steam into the condenser tank.
     *
     * @return milli-buckets of steam produced
     */
    public long exchangeSteam(long amountMb) {
        if (amountMb <= 0) {
            lastSteamExchangedMb = 0;
            return 0;
        }
        long move = Math.min(amountMb, heatExchanger.storedMb());
        move = Math.min(move, steamCondenser.freeCapacityMb());
        if (move <= 0) {
            lastSteamExchangedMb = 0;
            return 0;
        }
        FluidStack extracted = heatExchanger.extract(move);
        if (extracted.isEmpty()) {
            lastSteamExchangedMb = 0;
            return 0;
        }
        long inserted =
                steamCondenser.insert(
                        FluidStack.of(ReactorHeatLogic.STEAM_FLUID_ID, extracted.amountMb()));
        if (inserted < extracted.amountMb()) {
            heatExchanger.insert(extracted.withAmount(extracted.amountMb() - inserted));
        }
        lastSteamExchangedMb = inserted;
        return inserted;
    }

    /** Condenses steam back to water into the wooden tank (steam → water recycle). */
    public long condenseSteam(long amountMb) {
        if (amountMb <= 0 || steamCondenser.storedMb() <= 0) {
            return 0;
        }
        long move = Math.min(amountMb, steamCondenser.storedMb());
        move = Math.min(move, wooden.freeCapacityMb());
        FluidStack extracted = steamCondenser.extract(move);
        if (extracted.isEmpty()) {
            return 0;
        }
        long inserted = wooden.insert(FluidStack.water(extracted.amountMb()));
        if (inserted < extracted.amountMb()) {
            steamCondenser.insert(extracted.withAmount(extracted.amountMb() - inserted));
        }
        return inserted;
    }

    /** Drains a portable container into the wooden tank (item ↔ world tank UX). */
    public long drainPortableIntoWooden(PortableFluidContents portable, long amountMb) {
        Objects.requireNonNull(portable, "portable");
        return portable.drainInto(wooden, amountMb);
    }

    public FluidTransferResult lastTransfer() {
        return lastTransfer;
    }

    public long lastSteamExchangedMb() {
        return lastSteamExchangedMb;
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

    public FluidTank heatExchanger() {
        return heatExchanger;
    }

    public FluidTank steamCondenser() {
        return steamCondenser;
    }
}
