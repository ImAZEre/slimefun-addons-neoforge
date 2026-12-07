package io.github.imazere.galactifun.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.fluid.FluidTank;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Wires Galactifun machine logics into the core ticker + energy network, and registers
 * {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    public static final long CIRCUIT_PRESS_CAPACITY = 8_000L;
    public static final long OXYGEN_COLLECTOR_CAPACITY = 6_000L;
    public static final long DIAMOND_ANVIL_CAPACITY = 32_768L;
    public static final long ATMOSPHERIC_HARVESTER_CAPACITY = 128L;
    public static final long CHEMICAL_REACTOR_CAPACITY = 512L;
    public static final long ELECTROLYZER_CAPACITY = 512L;
    public static final long FUSION_REACTOR_CAPACITY = 65_536L;

    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, ConsumerLogic> consumers = new LinkedHashMap<>();
    private final Map<String, GeneratorLogic> generators = new LinkedHashMap<>();

    private CircuitPressLogic circuitPress;
    private OxygenCollectorLogic oxygenCollector;

    public CircuitPressLogic circuitPress() {
        return circuitPress;
    }

    public OxygenCollectorLogic oxygenCollector() {
        return oxygenCollector;
    }

    public ConsumerLogic consumer(String key) {
        return consumers.get(key);
    }

    public GeneratorLogic generator(String key) {
        return generators.get(key);
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        EnergyNode press = EnergyNode.create(EnergyNodeType.CONSUMER, CIRCUIT_PRESS_CAPACITY);
        api.energy().addNode(press);
        pack.circuitPress = new CircuitPressLogic(press);
        api.ticker().register(pack.circuitPress);
        pack.behaviors.add(pack.circuitPress);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.CIRCUIT_PRESS)
                                .energy(EnergyNodeType.CONSUMER, CIRCUIT_PRESS_CAPACITY)
                                .logic(ctx -> new CircuitPressLogic(requireEnergy(ctx)))
                                .build());

        EnergyNode oxygen = EnergyNode.create(EnergyNodeType.CONSUMER, OXYGEN_COLLECTOR_CAPACITY);
        api.energy().addNode(oxygen);
        FluidTank oxygenTank =
                api.fluids()
                        .addTank(
                                FluidTank.create(
                                        OxygenCollectorLogic.TANK_CAPACITY_MB,
                                        OxygenCollectorLogic.OXYGEN_FLUID_ID));
        pack.oxygenCollector = new OxygenCollectorLogic(oxygen, oxygenTank);
        api.ticker().register(pack.oxygenCollector);
        pack.behaviors.add(pack.oxygenCollector);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.OXYGEN_COLLECTOR)
                                .energy(EnergyNodeType.CONSUMER, OXYGEN_COLLECTOR_CAPACITY)
                                .fluidTank(
                                        OxygenCollectorLogic.TANK_CAPACITY_MB,
                                        OxygenCollectorLogic.OXYGEN_FLUID_ID)
                                .logic(
                                        ctx ->
                                                new OxygenCollectorLogic(
                                                        requireEnergy(ctx), ctx.requireFluidTank()))
                                .build());

        pack.addConsumer(api, Machines.DIAMOND_ANVIL, "diamond_anvil", DIAMOND_ANVIL_CAPACITY, 512L, 40);
        pack.addConsumer(
                api,
                Machines.ATMOSPHERIC_HARVESTER,
                "atmospheric_harvester",
                ATMOSPHERIC_HARVESTER_CAPACITY,
                16L,
                30);
        pack.addConsumer(
                api, Machines.CHEMICAL_REACTOR, "chemical_reactor", CHEMICAL_REACTOR_CAPACITY, 64L, 25);
        pack.addConsumer(api, Machines.ELECTROLYZER, "electrolyzer", ELECTROLYZER_CAPACITY, 64L, 25);
        pack.addGenerator(api, Machines.FUSION_REACTOR, "fusion_reactor", FUSION_REACTOR_CAPACITY, 1024L);

        return pack;
    }

    private void addConsumer(
            SlimefunApi api,
            SlimefunItemId id,
            String key,
            long capacity,
            long energyPerTick,
            int ticksPerCycle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        ConsumerLogic logic = new ConsumerLogic(node, energyPerTick, ticksPerCycle);
        api.ticker().register(logic);
        consumers.put(key, logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx -> new ConsumerLogic(requireEnergy(ctx), ept, tpc))
                                .build());
    }

    private void addGenerator(
            SlimefunApi api, SlimefunItemId id, String key, long capacity, long energyPerTick) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        GeneratorLogic logic = new GeneratorLogic(node, energyPerTick);
        api.ticker().register(logic);
        generators.put(key, logic);
        behaviors.add(logic);

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> placeGenerator(ctx, energyPerTick))
                                .build());
    }

    private static TickingMachine placeGenerator(PlacedMachineContext ctx, long energyPerTick) {
        return new GeneratorLogic(requireEnergy(ctx), energyPerTick);
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}
