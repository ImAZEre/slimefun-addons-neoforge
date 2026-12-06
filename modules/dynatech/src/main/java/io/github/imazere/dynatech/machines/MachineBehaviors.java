package io.github.imazere.dynatech.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.network.NetworkChannelType;
import io.github.imazere.slimefun.api.network.WirelessEndpoint;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Wires DynaTech generators and consumers into the core ticker + energy network, and registers
 * {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    public static final long WATER_MILL_CAPACITY = 5_000L;
    public static final long WIND_MILL_CAPACITY = 5_000L;
    public static final long HYDRO_TURBINE_CAPACITY = 16_000L;
    public static final long WIND_MILL_2_CAPACITY = 16_000L;
    public static final long EGG_MILL_CAPACITY = 5_000L;
    public static final long EGG_MILL_2_CAPACITY = 16_000L;
    public static final long CHIPPING_CAPACITY = 2_560L;
    public static final long CULINARY_CAPACITY = 2_560L;
    public static final long STARDUST_CAPACITY = 32_676L;
    public static final long GROWTH_CHAMBER_CAPACITY = 8_000L;
    public static final long GROWTH_CHAMBER_MK2_CAPACITY = 12_000L;
    public static final long MACHINE_CAPACITY = 8_192L;

    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, GeneratorLogic> generators = new LinkedHashMap<>();
    private final Map<String, ConsumerLogic> consumers = new LinkedHashMap<>();

    private WaterMillLogic waterMill;
    private WindMillLogic windMill;
    private HydroTurbineLogic hydroTurbine;
    private GrowthChamberLogic growthChamber;
    private GrowthChamberLogic growthChamberMk2;

    public WaterMillLogic waterMill() {
        return waterMill;
    }

    public WindMillLogic windMill() {
        return windMill;
    }

    public HydroTurbineLogic hydroTurbine() {
        return hydroTurbine;
    }

    public GrowthChamberLogic growthChamber() {
        return growthChamber;
    }

    public GrowthChamberLogic growthChamberMk2() {
        return growthChamberMk2;
    }

    public GeneratorLogic generator(String key) {
        return generators.get(key);
    }

    public ConsumerLogic consumer(String key) {
        return consumers.get(key);
    }

    public Map<String, GeneratorLogic> generators() {
        return Collections.unmodifiableMap(generators);
    }

    public Map<String, ConsumerLogic> consumers() {
        return Collections.unmodifiableMap(consumers);
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        EnergyNode water = EnergyNode.create(EnergyNodeType.GENERATOR, WATER_MILL_CAPACITY);
        api.energy().addNode(water);
        pack.waterMill = new WaterMillLogic(water);
        api.ticker().register(pack.waterMill);
        pack.behaviors.add(pack.waterMill);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.WATER_MILL)
                                .energy(EnergyNodeType.GENERATOR, WATER_MILL_CAPACITY)
                                .logic(ctx ->
                                        envMill(
                                                ctx,
                                                EnvironmentAwareMillLogic.Mode.WATER,
                                                WaterMillLogic.ENERGY_PER_TICK))
                                .build());

        EnergyNode wind = EnergyNode.create(EnergyNodeType.GENERATOR, WIND_MILL_CAPACITY);
        api.energy().addNode(wind);
        pack.windMill = new WindMillLogic(wind);
        api.ticker().register(pack.windMill);
        pack.behaviors.add(pack.windMill);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.WIND_MILL)
                                .energy(EnergyNodeType.GENERATOR, WIND_MILL_CAPACITY)
                                .logic(ctx ->
                                        envMill(
                                                ctx,
                                                EnvironmentAwareMillLogic.Mode.WIND,
                                                WindMillLogic.ENERGY_PER_TICK))
                                .build());

        EnergyNode hydro = EnergyNode.create(EnergyNodeType.GENERATOR, HYDRO_TURBINE_CAPACITY);
        api.energy().addNode(hydro);
        pack.hydroTurbine = new HydroTurbineLogic(hydro);
        api.ticker().register(pack.hydroTurbine);
        pack.behaviors.add(pack.hydroTurbine);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.HYDRO_TURBINE)
                                .energy(EnergyNodeType.GENERATOR, HYDRO_TURBINE_CAPACITY)
                                .logic(ctx ->
                                        envMill(
                                                ctx,
                                                EnvironmentAwareMillLogic.Mode.HYDRO,
                                                HydroTurbineLogic.ENERGY_PER_TICK))
                                .build());

        pack.addEnvGenerator(
                api, Machines.WIND_MILL_2, WIND_MILL_2_CAPACITY, 64L, EnvironmentAwareMillLogic.Mode.WIND);
        pack.addGenerator(api, Machines.EGG_MILL, EGG_MILL_CAPACITY, 16L);
        pack.addGenerator(api, Machines.EGG_MILL_2, EGG_MILL_2_CAPACITY, 64L);
        pack.addGenerator(api, Machines.CHIPPING_GENERATOR, CHIPPING_CAPACITY, 8L);
        pack.addGenerator(api, Machines.CULINARY_GENERATOR, CULINARY_CAPACITY, 16L);
        pack.addGenerator(api, Machines.STARDUST_REACTOR, STARDUST_CAPACITY, 1024L);

        EnergyNode growth = EnergyNode.create(EnergyNodeType.CONSUMER, GROWTH_CHAMBER_CAPACITY);
        api.energy().addNode(growth);
        pack.growthChamber = GrowthChamberLogic.mk1(growth);
        api.ticker().register(pack.growthChamber);
        pack.behaviors.add(pack.growthChamber);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.GROWTH_CHAMBER)
                                .energy(EnergyNodeType.CONSUMER, GROWTH_CHAMBER_CAPACITY)
                                .logic(ctx -> GrowthChamberLogic.mk1(requireEnergy(ctx)))
                                .build());

        EnergyNode growthMk2 = EnergyNode.create(EnergyNodeType.CONSUMER, GROWTH_CHAMBER_MK2_CAPACITY);
        api.energy().addNode(growthMk2);
        pack.growthChamberMk2 = GrowthChamberLogic.mk2(growthMk2);
        api.ticker().register(pack.growthChamberMk2);
        pack.behaviors.add(pack.growthChamberMk2);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.GROWTH_CHAMBER_MK2)
                                .energy(EnergyNodeType.CONSUMER, GROWTH_CHAMBER_MK2_CAPACITY)
                                .logic(ctx -> GrowthChamberLogic.mk2(requireEnergy(ctx)))
                                .build());

        pack.addConsumer(api, Machines.GROWTH_CHAMBER_OCEAN, GROWTH_CHAMBER_CAPACITY, 32L, 20);
        pack.addConsumer(api, Machines.GROWTH_CHAMBER_NETHER, GROWTH_CHAMBER_CAPACITY, 32L, 20);
        pack.addConsumer(api, Machines.GROWTH_CHAMBER_END, GROWTH_CHAMBER_CAPACITY, 32L, 20);
        pack.addConsumer(api, Machines.GROWTH_CHAMBER_MK2_OCEAN, GROWTH_CHAMBER_MK2_CAPACITY, 48L, 10);
        pack.addConsumer(api, Machines.GROWTH_CHAMBER_MK2_NETHER, GROWTH_CHAMBER_MK2_CAPACITY, 48L, 10);
        pack.addConsumer(api, Machines.GROWTH_CHAMBER_MK2_END, GROWTH_CHAMBER_MK2_CAPACITY, 48L, 10);

        pack.addConsumer(api, Machines.MATERIAL_HIVE, MACHINE_CAPACITY, 64L, 40);
        pack.addConsumer(api, Machines.COAL_COKE_OVEN, 1_024L, 16L, 20);
        pack.addConsumer(api, Machines.AUTO_KITCHEN, 1_024L, 16L, 20);
        pack.addConsumer(api, Machines.KITCHEN_AUTO_CRAFTER, 1_024L, 32L, 20);
        pack.addConsumer(api, Machines.ANTIGRAVITY_BUBBLE, 1_024L, 32L, 10);
        pack.addConsumer(api, Machines.WEATHER_CONTROLLER, 512L, 32L, 40);
        pack.addConsumer(api, Machines.POTION_SPRINKLER, 512L, 16L, 20);
        pack.addConsumer(api, Machines.BARBED_WIRE, 256L, 8L, 10);
        pack.addConsumer(api, Machines.SEED_PLUCKER, 1_024L, 16L, 20);
        pack.addConsumer(api, Machines.BANDAID_MANAGER, 1_024L, 16L, 20);
        pack.addConsumer(api, Machines.ORECHID, 16_384L, 64L, 40);
        pack.addConsumer(api, Machines.EXTERNAL_HEATER, 2_048L, 32L, 10);
        pack.addConsumer(api, Machines.PETAL_APOTHECARY, 512L, 8L, 20);
        pack.addWirelessCharger(api, Machines.WIRELESS_CHARGER, 1_024L, 16L, 10);

        return pack;
    }

    private void addWirelessCharger(
            SlimefunApi api, SlimefunItemId id, long capacity, long energyPerTick, int ticksPerCycle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        ConsumerLogic logic = new ConsumerLogic(node, energyPerTick, ticksPerCycle);
        api.ticker().register(logic);
        consumers.put(id.path(), logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .wireless(NetworkChannelType.ENERGY, WirelessEndpoint.Role.BIDIRECTIONAL)
                                .logic(ctx -> new ConsumerLogic(requireEnergy(ctx), ept, tpc))
                                .build());
    }

    private void addGenerator(SlimefunApi api, SlimefunItemId id, long capacity, long energyPerTick) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        GeneratorLogic logic = new GeneratorLogic(node, energyPerTick);
        api.ticker().register(logic);
        generators.put(id.path(), logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> new GeneratorLogic(requireEnergy(ctx), ept))
                                .build());
    }

    private void addEnvGenerator(
            SlimefunApi api,
            SlimefunItemId id,
            long capacity,
            long energyPerTick,
            EnvironmentAwareMillLogic.Mode mode) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        GeneratorLogic logic = new GeneratorLogic(node, energyPerTick);
        api.ticker().register(logic);
        generators.put(id.path(), logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final EnvironmentAwareMillLogic.Mode millMode = mode;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> envMill(ctx, millMode, ept))
                                .build());
    }

    private void addConsumer(
            SlimefunApi api, SlimefunItemId id, long capacity, long energyPerTick, int ticksPerCycle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        ConsumerLogic logic = new ConsumerLogic(node, energyPerTick, ticksPerCycle);
        api.ticker().register(logic);
        consumers.put(id.path(), logic);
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

    /**
     * Place→BE factory: requires a live {@link WorldEnvironmentView} from core
     * {@link PlacedMachineContext#requireEnvironment()}.
     */
    static TickingMachine envMill(
            PlacedMachineContext ctx, EnvironmentAwareMillLogic.Mode mode, long baseEnergy) {
        WorldEnvironmentView env = ctx.requireEnvironment();
        MachineLocation loc = ctx.location();
        int x = loc.x().orElse(0);
        int y = loc.y().orElse(64);
        int z = loc.z().orElse(0);
        return new EnvironmentAwareMillLogic(requireEnergy(ctx), env, x, y, z, mode, baseEnergy);
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}
