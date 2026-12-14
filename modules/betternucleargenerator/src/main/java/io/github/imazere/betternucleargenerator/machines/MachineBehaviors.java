package io.github.imazere.betternucleargenerator.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;

import io.github.imazere.betternucleargenerator.items.Machines;
import io.github.imazere.betternucleargenerator.items.UpstreamReactor;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Wires BetterNuclearGenerator machine logics into the core ticker + energy network,
 * and registers {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, ElectricConsumerLogic> consumers = new LinkedHashMap<>();
    private final Map<String, GeneratorLogic> generators = new LinkedHashMap<>();
    private final Map<String, SuperFreezerLogic> freezers = new LinkedHashMap<>();
    private final Map<String, ReactorCoreLogic> cores = new LinkedHashMap<>();
    private final Map<String, ReactorStopLogic> stops = new LinkedHashMap<>();
    private final Map<String, ReactorCargoLogic> cargo = new LinkedHashMap<>();

    public ElectricConsumerLogic consumer(String name) {
        return consumers.get(name);
    }

    public GeneratorLogic generator(String name) {
        return generators.get(name);
    }

    public SuperFreezerLogic freezer(String name) {
        return freezers.get(name);
    }

    public ReactorCoreLogic core(String name) {
        return cores.get(name);
    }

    public ReactorStopLogic stop(String name) {
        return stops.get(name);
    }

    public ReactorCargoLogic cargo(String name) {
        return cargo.get(name);
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public int consumerCount() {
        return consumers.size();
    }

    public int generatorCount() {
        return generators.size();
    }

    public int freezerCount() {
        return freezers.size();
    }

    public int coreCount() {
        return cores.size();
    }

    public int stopCount() {
        return stops.size();
    }

    public int cargoCount() {
        return cargo.size();
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();
        // Port-only demo machines
        pack.addConsumer(api, Machines.FUEL_ENRICHER, "fuel_enricher", 8000L, 48L, 15);
        pack.addFluidConsumer(
                api, Machines.COOLANT_INJECTOR, "coolant_injector", 10000L, 64L, 20, 16_000L);
        pack.addGenerator(api, Machines.NUCLEAR_REACTOR, "nuclear_reactor", 4000L, 32L);

        // Upstream structure markers
        pack.addHeatSensor(api);
        pack.addIdleMarker(api, UpstreamReactor.REACTOR_HATCH);
        pack.addIdleMarker(api, UpstreamReactor.BORIUM_ROD);
        pack.addIdleMarker(api, UpstreamReactor.LEAD_BLOCK);
        pack.addIdleMarker(api, UpstreamReactor.LEAD_GLASS);

        pack.addReactorStop(api);
        pack.addSuperFreezer(api);
        pack.addReactorCore(api);
        pack.addCargo(
                api, UpstreamReactor.REACTOR_INPUT, "reactor_input", ReactorCargoLogic.Mode.INPUT);
        pack.addCargo(
                api,
                UpstreamReactor.REACTOR_OUTPUT,
                "reactor_output",
                ReactorCargoLogic.Mode.OUTPUT);

        return pack;
    }

    private void addIdleMarker(SlimefunApi api, SlimefunItemId id) {
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .logic(ctx -> new IdleMarkerLogic(id.path()))
                                .build());
    }

    private void addHeatSensor(SlimefunApi api) {
        MachineLocation prototypeLoc = MachineLocation.of("betternucleargenerator", 1, 70, 0);
        HeatSensorLogic prototype =
                new HeatSensorLogic(() -> prototypeLoc, api.worldMachines());
        api.ticker().register(prototype);
        behaviors.add(prototype);

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(UpstreamReactor.HEAT_SENSOR)
                                .logic(
                                        ctx ->
                                                new HeatSensorLogic(
                                                        ctx::location, api.worldMachines()))
                                .build());
    }

    private void addReactorStop(SlimefunApi api) {
        MachineLocation prototypeLoc = MachineLocation.of("betternucleargenerator", 0, 70, 0);
        ReactorStopLogic prototype =
                new ReactorStopLogic("reactor_stop", () -> api.menus().get(prototypeLoc));
        api.ticker().register(prototype);
        stops.put("reactor_stop", prototype);
        behaviors.add(prototype);

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(UpstreamReactor.REACTOR_STOP)
                                .logic(
                                        ctx ->
                                                new ReactorStopLogic(
                                                        "reactor_stop",
                                                        () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addSuperFreezer(SlimefunApi api) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, SuperFreezerLogic.CAPACITY);
        api.energy().addNode(node);
        MachineLocation prototypeLoc = MachineLocation.of("betternucleargenerator", 2, 70, 0);
        SuperFreezerLogic prototype =
                new SuperFreezerLogic("super_freezer", node, () -> api.menus().get(prototypeLoc));
        api.ticker().register(prototype);
        freezers.put("super_freezer", prototype);
        behaviors.add(prototype);

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(UpstreamReactor.SUPER_FREEZER)
                                .energy(EnergyNodeType.CONSUMER, SuperFreezerLogic.CAPACITY)
                                .logic(
                                        ctx ->
                                                new SuperFreezerLogic(
                                                        "super_freezer",
                                                        requireEnergy(ctx),
                                                        () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addReactorCore(SlimefunApi api) {
        long capacity = (long) ReactorCoreLogic.POWER_PER * UpstreamReactor.URAN_MAX * 2L;
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        MachineLocation prototypeLoc = MachineLocation.of("betternucleargenerator", 4, 70, 0);
        ReactorCoreLogic prototype =
                new ReactorCoreLogic(
                        "reactor_core",
                        node,
                        () -> api.menus().get(prototypeLoc),
                        () -> {
                            ReactorStopLogic stop = stops.get("reactor_stop");
                            return stop != null && stop.isStopping();
                        },
                        () -> true,
                        UpstreamReactor.URAN_MAX);
        api.ticker().register(prototype);
        cores.put("reactor_core", prototype);
        behaviors.add(prototype);

        final long cap = capacity;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(UpstreamReactor.REACTOR_CORE)
                                .energy(EnergyNodeType.GENERATOR, cap)
                                .logic(ctx -> placeCore(api, ctx))
                                .build());
    }

    private static TickingMachine placeCore(SlimefunApi api, PlacedMachineContext ctx) {
        return new ReactorCoreLogic(
                "reactor_core",
                requireEnergy(ctx),
                () -> api.menus().get(ctx.location()),
                () -> findStopEnabled(api, ctx.location()),
                () ->
                        ReactorMultiblockSync.isComplete(
                                api, ctx.location(), ctx.environment()),
                UpstreamReactor.URAN_MAX);
    }

    private static boolean findStopEnabled(SlimefunApi api, MachineLocation loc) {
        for (MachineLocation neighbor : loc.cardinalNeighbors()) {
            if (isStopping(api, neighbor)) {
                return true;
            }
        }
        OptionalInt y = loc.y();
        if (y.isEmpty()) {
            return false;
        }
        // Upstream stop sits on the top layer center (relative y=5).
        for (int dy : new int[] {1, 2, 3, 4, 5}) {
            Optional<MachineLocation> up = loc.offset(0, dy, 0);
            if (up.isPresent() && isStopping(api, up.get())) {
                return true;
            }
        }
        return false;
    }

    private static boolean isStopping(SlimefunApi api, MachineLocation loc) {
        Optional<PlacedMachine> placed = api.worldMachines().get(loc);
        if (placed.isEmpty() || !UpstreamReactor.REACTOR_STOP.equals(placed.get().itemId())) {
            return false;
        }
        Optional<TickingMachine> logic = placed.get().logic();
        return logic.isPresent()
                && logic.get() instanceof ReactorStopLogic stop
                && stop.isStopping();
    }

    private void addCargo(
            SlimefunApi api, SlimefunItemId id, String key, ReactorCargoLogic.Mode mode) {
        int x = mode == ReactorCargoLogic.Mode.INPUT ? 6 : 8;
        MachineLocation prototypeLoc = MachineLocation.of("betternucleargenerator", x, 70, 0);
        ReactorCargoLogic prototype =
                new ReactorCargoLogic(
                        key,
                        mode,
                        () -> prototypeLoc,
                        api.worldMachines(),
                        () -> api.menus().get(prototypeLoc),
                        core -> api.menus().get(core));
        api.ticker().register(prototype);
        cargo.put(key, prototype);
        behaviors.add(prototype);

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .logic(
                                        ctx ->
                                                new ReactorCargoLogic(
                                                        key,
                                                        mode,
                                                        ctx::location,
                                                        api.worldMachines(),
                                                        () -> api.menus().get(ctx.location()),
                                                        core -> api.menus().get(core)))
                                .build());
    }

    private void addConsumer(
            SlimefunApi api,
            SlimefunItemId id,
            String key,
            long capacity,
            long perTick,
            int ticksPerCycle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        ElectricConsumerLogic logic = new ElectricConsumerLogic(key, node, perTick, ticksPerCycle);
        api.ticker().register(logic);
        consumers.put(key, logic);
        behaviors.add(logic);

        final long ept = perTick;
        final int tpc = ticksPerCycle;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx ->
                                                new ElectricConsumerLogic(
                                                        key, requireEnergy(ctx), ept, tpc))
                                .build());
    }

    private void addFluidConsumer(
            SlimefunApi api,
            SlimefunItemId id,
            String key,
            long capacity,
            long perTick,
            int ticksPerCycle,
            long fluidCapacityMb) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        ElectricConsumerLogic logic = new ElectricConsumerLogic(key, node, perTick, ticksPerCycle);
        api.ticker().register(logic);
        consumers.put(key, logic);
        behaviors.add(logic);

        final long ept = perTick;
        final int tpc = ticksPerCycle;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .fluidTank(fluidCapacityMb, "minecraft:water")
                                .logic(
                                        ctx ->
                                                new ElectricConsumerLogic(
                                                        key, requireEnergy(ctx), ept, tpc))
                                .build());
    }

    private void addGenerator(
            SlimefunApi api, SlimefunItemId id, String key, long capacity, long perTick) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        GeneratorLogic logic = new GeneratorLogic(key, node, perTick);
        api.ticker().register(logic);
        generators.put(key, logic);
        behaviors.add(logic);

        final long ept = perTick;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> new GeneratorLogic(key, requireEnergy(ctx), ept))
                                .build());
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}
