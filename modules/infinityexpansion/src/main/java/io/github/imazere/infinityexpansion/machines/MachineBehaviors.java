package io.github.imazere.infinityexpansion.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.infinityexpansion.items.Generators;
import io.github.imazere.infinityexpansion.items.Machines;
import io.github.imazere.infinityexpansion.items.MobData;
import io.github.imazere.infinityexpansion.items.Quarries;
import io.github.imazere.infinityexpansion.items.SlimefunExtension;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Wires InfinityExpansion generators, consumers, and capacitors into the core ticker + energy
 * network, and registers {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    public static final long VOID_HARVESTER_CAPACITY = 10_000L;
    public static final long INFINITE_VOID_HARVESTER_CAPACITY = 100_000L;
    public static final long COBBLE_PRESS_CAPACITY = 5_000L;
    public static final long QUARRY_CAPACITY = 25_000L;
    public static final long RESOURCE_SYNTH_CAPACITY = 20_000L;
    public static final long SINGULARITY_CONSTRUCTOR_CAPACITY = 15_000L;
    public static final long VIRTUAL_FARM_CAPACITY = 8_000L;
    public static final long GEO_QUARRY_CAPACITY = 30_000L;
    public static final long MOB_SIM_CAPACITY = 40_000L;

    public static final long HYDRO_CAPACITY = 500L;
    public static final long REINFORCED_HYDRO_CAPACITY = 4_500L;
    public static final long GEO_CAPACITY = 3_500L;
    public static final long REINFORCED_GEO_CAPACITY = 21_000L;
    public static final long BASIC_PANEL_CAPACITY = 900L;
    public static final long ADVANCED_PANEL_CAPACITY = 15_000L;
    public static final long CELESTIAL_PANEL_CAPACITY = 75_000L;
    public static final long VOID_PANEL_CAPACITY = 300_000L;
    public static final long INFINITE_PANEL_CAPACITY = 6_000_000L;
    public static final long INFINITY_REACTOR_CAPACITY = 120_000_000L;
    public static final long VOID_CAPACITOR_CAPACITY = 16_000_000L;
    public static final long INFINITY_CAPACITOR_CAPACITY = Long.MAX_VALUE / 4;

    public static final long HYDRO_RATE = 5L;
    public static final long REINFORCED_HYDRO_RATE = 45L;
    public static final long GEO_RATE = 35L;
    public static final long REINFORCED_GEO_RATE = 210L;
    public static final long BASIC_PANEL_RATE = 9L;
    public static final long ADVANCED_PANEL_RATE = 150L;
    public static final long CELESTIAL_PANEL_RATE = 750L;
    public static final long VOID_PANEL_RATE = 3_000L;
    public static final long INFINITE_PANEL_RATE = 60_000L;
    public static final long INFINITY_REACTOR_RATE = 120_000L;

    public static final long SINGULARITY_ENERGY = 120L;
    public static final int SINGULARITY_TICKS = 20;
    public static final long VIRTUAL_FARM_ENERGY = 18L;
    public static final int VIRTUAL_FARM_TICKS = 40;
    public static final long GEO_QUARRY_ENERGY = 450L;
    public static final int GEO_QUARRY_TICKS = 40;
    public static final long MOB_SIM_ENERGY = 300L;
    public static final int MOB_SIM_TICKS = 20;

    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, EnergyGeneratorLogic> generators = new LinkedHashMap<>();
    private final Map<String, EnergyNode> capacitors = new LinkedHashMap<>();

    private VoidHarvesterLogic voidHarvester;
    private VoidHarvesterLogic infiniteVoidHarvester;
    private CobblePressLogic cobblePress;
    private QuarryLogic quarry;
    private ResourceSynthesizerLogic resourceSynthesizer;
    private EnergyConsumerLogic singularityConstructor;
    private EnergyConsumerLogic virtualFarm;
    private EnergyConsumerLogic geoQuarry;
    private EnergyConsumerLogic mobSimulation;

    public VoidHarvesterLogic voidHarvester() {
        return voidHarvester;
    }

    public VoidHarvesterLogic infiniteVoidHarvester() {
        return infiniteVoidHarvester;
    }

    public CobblePressLogic cobblePress() {
        return cobblePress;
    }

    public QuarryLogic quarry() {
        return quarry;
    }

    public ResourceSynthesizerLogic resourceSynthesizer() {
        return resourceSynthesizer;
    }

    public EnergyConsumerLogic singularityConstructor() {
        return singularityConstructor;
    }

    public EnergyConsumerLogic virtualFarm() {
        return virtualFarm;
    }

    public EnergyConsumerLogic geoQuarry() {
        return geoQuarry;
    }

    public EnergyConsumerLogic mobSimulation() {
        return mobSimulation;
    }

    public Map<String, EnergyGeneratorLogic> generators() {
        return Collections.unmodifiableMap(generators);
    }

    public Map<String, EnergyNode> capacitors() {
        return Collections.unmodifiableMap(capacitors);
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        EnergyNode vh = EnergyNode.create(EnergyNodeType.CONSUMER, VOID_HARVESTER_CAPACITY);
        api.energy().addNode(vh);
        pack.voidHarvester = new VoidHarvesterLogic(vh);
        api.ticker().register(pack.voidHarvester);
        pack.behaviors.add(pack.voidHarvester);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.VOID_HARVESTER)
                                .energy(EnergyNodeType.CONSUMER, VOID_HARVESTER_CAPACITY)
                                .logic(ctx -> new VoidHarvesterLogic(requireEnergy(ctx)))
                                .build());

        EnergyNode ivh = EnergyNode.create(EnergyNodeType.CONSUMER, INFINITE_VOID_HARVESTER_CAPACITY);
        api.energy().addNode(ivh);
        pack.infiniteVoidHarvester = new VoidHarvesterLogic(ivh);
        api.ticker().register(pack.infiniteVoidHarvester);
        pack.behaviors.add(pack.infiniteVoidHarvester);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.INFINITE_VOID_HARVESTER)
                                .energy(EnergyNodeType.CONSUMER, INFINITE_VOID_HARVESTER_CAPACITY)
                                .logic(ctx -> new VoidHarvesterLogic(requireEnergy(ctx)))
                                .build());

        EnergyNode cp = EnergyNode.create(EnergyNodeType.CONSUMER, COBBLE_PRESS_CAPACITY);
        api.energy().addNode(cp);
        MachineLocation cobbleDemo = MachineLocation.of("infinityexpansion", 0, 64, 0);
        pack.cobblePress = new CobblePressLogic(cp, () -> api.menus().get(cobbleDemo));
        api.ticker().register(pack.cobblePress);
        pack.behaviors.add(pack.cobblePress);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.COBBLE_PRESS)
                                .energy(EnergyNodeType.CONSUMER, COBBLE_PRESS_CAPACITY)
                                .logic(
                                        ctx ->
                                                new CobblePressLogic(
                                                        requireEnergy(ctx),
                                                        () -> api.menus().get(ctx.location())))
                                .build());

        EnergyNode q = EnergyNode.create(EnergyNodeType.CONSUMER, QUARRY_CAPACITY);
        api.energy().addNode(q);
        pack.quarry = new QuarryLogic(q);
        api.ticker().register(pack.quarry);
        pack.behaviors.add(pack.quarry);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Quarries.BASIC_QUARRY)
                                .energy(EnergyNodeType.CONSUMER, QUARRY_CAPACITY)
                                .logic(ctx -> new QuarryLogic(requireEnergy(ctx)))
                                .build());

        EnergyNode rs = EnergyNode.create(EnergyNodeType.CONSUMER, RESOURCE_SYNTH_CAPACITY);
        api.energy().addNode(rs);
        pack.resourceSynthesizer = new ResourceSynthesizerLogic(rs);
        api.ticker().register(pack.resourceSynthesizer);
        pack.behaviors.add(pack.resourceSynthesizer);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.RESOURCE_SYNTHESIZER)
                                .energy(EnergyNodeType.CONSUMER, RESOURCE_SYNTH_CAPACITY)
                                .logic(ctx -> new ResourceSynthesizerLogic(requireEnergy(ctx)))
                                .build());

        pack.singularityConstructor =
                pack.addConsumer(
                        api,
                        Machines.SINGULARITY_CONSTRUCTOR,
                        SINGULARITY_CONSTRUCTOR_CAPACITY,
                        SINGULARITY_ENERGY,
                        SINGULARITY_TICKS);
        pack.virtualFarm =
                pack.addConsumer(
                        api,
                        Machines.BASIC_VIRTUAL_FARM,
                        VIRTUAL_FARM_CAPACITY,
                        VIRTUAL_FARM_ENERGY,
                        VIRTUAL_FARM_TICKS);
        pack.geoQuarry =
                pack.addConsumer(
                        api, Machines.GEO_QUARRY, GEO_QUARRY_CAPACITY, GEO_QUARRY_ENERGY, GEO_QUARRY_TICKS);
        pack.mobSimulation =
                pack.addConsumer(
                        api,
                        MobData.MOB_SIMULATION_CHAMBER,
                        MOB_SIM_CAPACITY,
                        MOB_SIM_ENERGY,
                        MOB_SIM_TICKS);

        pack.addHydroGenerator(api, Generators.HYDRO_GENERATOR, HYDRO_CAPACITY, HYDRO_RATE);
        pack.addHydroGenerator(
                api, Generators.REINFORCED_HYDRO_GENERATOR, REINFORCED_HYDRO_CAPACITY, REINFORCED_HYDRO_RATE);
        pack.addGeothermalGenerator(api, Generators.GEOTHERMAL_GENERATOR, GEO_CAPACITY, GEO_RATE);
        pack.addGeothermalGenerator(
                api,
                Generators.REINFORCED_GEOTHERMAL_GENERATOR,
                REINFORCED_GEO_CAPACITY,
                REINFORCED_GEO_RATE);
        pack.addSolarGenerator(api, Generators.BASIC_PANEL, BASIC_PANEL_CAPACITY, BASIC_PANEL_RATE);
        pack.addSolarGenerator(api, Generators.ADVANCED_PANEL, ADVANCED_PANEL_CAPACITY, ADVANCED_PANEL_RATE);
        pack.addSolarGenerator(
                api, Generators.CELESTIAL_PANEL, CELESTIAL_PANEL_CAPACITY, CELESTIAL_PANEL_RATE);
        pack.addVoidPanel(api, Generators.VOID_PANEL, VOID_PANEL_CAPACITY, VOID_PANEL_RATE);
        pack.addInfinitePanel(api, Generators.INFINITE_PANEL, INFINITE_PANEL_CAPACITY, INFINITE_PANEL_RATE);
        pack.addGenerator(api, Generators.INFINITY_REACTOR, INFINITY_REACTOR_CAPACITY, INFINITY_REACTOR_RATE);

        pack.addCapacitor(api, SlimefunExtension.VOID_CAPACITOR, VOID_CAPACITOR_CAPACITY);
        pack.addCapacitor(api, SlimefunExtension.INFINITY_CAPACITOR, INFINITY_CAPACITOR_CAPACITY);

        return pack;
    }

    private EnergyConsumerLogic addConsumer(
            SlimefunApi api, SlimefunItemId id, long capacity, long energyPerTick, int ticksPerCycle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        EnergyConsumerLogic logic = new EnergyConsumerLogic(node, energyPerTick, ticksPerCycle);
        api.ticker().register(logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx -> new EnergyConsumerLogic(requireEnergy(ctx), ept, tpc))
                                .build());
        return logic;
    }

    private void addGenerator(SlimefunApi api, SlimefunItemId id, long capacity, long rate) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        EnergyGeneratorLogic logic = new EnergyGeneratorLogic(node, rate);
        api.ticker().register(logic);
        generators.put(id.path(), logic);
        behaviors.add(logic);

        final long energyPerTick = rate;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> placeGenerator(ctx, energyPerTick))
                                .build());
    }

    private void addHydroGenerator(SlimefunApi api, SlimefunItemId id, long capacity, long rate) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        EnergyGeneratorLogic logic = new EnergyGeneratorLogic(node, rate);
        api.ticker().register(logic);
        generators.put(id.path(), logic);
        behaviors.add(logic);

        final long energyPerTick = rate;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> placeHydro(ctx, energyPerTick))
                                .build());
    }

    private void addGeothermalGenerator(SlimefunApi api, SlimefunItemId id, long capacity, long rate) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        EnergyGeneratorLogic logic = new EnergyGeneratorLogic(node, rate);
        api.ticker().register(logic);
        generators.put(id.path(), logic);
        behaviors.add(logic);

        final long energyPerTick = rate;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> placeGeothermal(ctx, energyPerTick))
                                .build());
    }

    private void addSolarGenerator(SlimefunApi api, SlimefunItemId id, long capacity, long rate) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        EnergyGeneratorLogic logic = new EnergyGeneratorLogic(node, rate);
        api.ticker().register(logic);
        generators.put(id.path(), logic);
        behaviors.add(logic);

        final long energyPerTick = rate;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> placeSolar(ctx, energyPerTick))
                                .build());
    }

    private void addVoidPanel(SlimefunApi api, SlimefunItemId id, long capacity, long rate) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        EnergyGeneratorLogic logic = new EnergyGeneratorLogic(node, rate);
        api.ticker().register(logic);
        generators.put(id.path(), logic);
        behaviors.add(logic);

        final long energyPerTick = rate;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> placeVoid(ctx, energyPerTick))
                                .build());
    }

    private void addInfinitePanel(SlimefunApi api, SlimefunItemId id, long capacity, long rate) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        EnergyGeneratorLogic logic = new EnergyGeneratorLogic(node, rate);
        api.ticker().register(logic);
        generators.put(id.path(), logic);
        behaviors.add(logic);

        final long energyPerTick = rate;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> placeInfinite(ctx, energyPerTick))
                                .build());
    }

    private void addCapacitor(SlimefunApi api, SlimefunItemId id, long capacity) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CAPACITOR, capacity);
        api.energy().addNode(node);
        capacitors.put(id.path(), node);

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CAPACITOR, capacity)
                                .build());
    }

    private static TickingMachine placeGenerator(PlacedMachineContext ctx, long energyPerTick) {
        return new EnergyGeneratorLogic(requireEnergy(ctx), energyPerTick);
    }

    private static TickingMachine placeHydro(PlacedMachineContext ctx, long energyPerTick) {
        WorldEnvironmentView env = ctx.requireEnvironment();
        MachineLocation loc = ctx.location();
        return new HydroGeneratorLogic(
                requireEnergy(ctx),
                env,
                loc.x().orElse(0),
                loc.y().orElse(64),
                loc.z().orElse(0),
                energyPerTick);
    }

    private static TickingMachine placeGeothermal(PlacedMachineContext ctx, long energyPerTick) {
        WorldEnvironmentView env = ctx.requireEnvironment();
        MachineLocation loc = ctx.location();
        return new GeothermalGeneratorLogic(
                requireEnergy(ctx),
                env,
                loc.x().orElse(0),
                loc.y().orElse(64),
                loc.z().orElse(0),
                energyPerTick);
    }

    private static TickingMachine placeSolar(PlacedMachineContext ctx, long energyPerTick) {
        WorldEnvironmentView env = ctx.requireEnvironment();
        MachineLocation loc = ctx.location();
        return new SolarPanelLogic(
                requireEnergy(ctx),
                env,
                loc.x().orElse(0),
                loc.y().orElse(64),
                loc.z().orElse(0),
                energyPerTick);
    }

    private static TickingMachine placeVoid(PlacedMachineContext ctx, long energyPerTick) {
        WorldEnvironmentView env = ctx.requireEnvironment();
        MachineLocation loc = ctx.location();
        return new VoidPanelLogic(
                requireEnergy(ctx),
                env,
                loc.x().orElse(0),
                loc.y().orElse(64),
                loc.z().orElse(0),
                energyPerTick);
    }

    private static TickingMachine placeInfinite(PlacedMachineContext ctx, long energyPerTick) {
        return new InfinitePanelLogic(requireEnergy(ctx), ctx.requireEnvironment(), energyPerTick);
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}
