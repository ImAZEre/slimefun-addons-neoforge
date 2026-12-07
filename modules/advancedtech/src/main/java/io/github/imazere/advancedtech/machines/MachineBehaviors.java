package io.github.imazere.advancedtech.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.advancedtech.items.Machines;
import io.github.imazere.advancedtech.items.UpstreamBaseItems;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Wires AdvancedTech machine logics into the core ticker + energy network,
 * and registers {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, ElectricConsumerLogic> consumers = new LinkedHashMap<>();
    private final Map<String, GeneratorLogic> generators = new LinkedHashMap<>();
    private final Map<String, CommandHubLogic> hubs = new LinkedHashMap<>();
    private final Map<String, AdvancedSolarGenLogic> solarGens = new LinkedHashMap<>();

    public ElectricConsumerLogic consumer(String name) {
        return consumers.get(name);
    }

    public GeneratorLogic generator(String name) {
        return generators.get(name);
    }

    public CommandHubLogic hub(String name) {
        return hubs.get(name);
    }

    public AdvancedSolarGenLogic solar(String name) {
        return solarGens.get(name);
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

    public int hubCount() {
        return hubs.size();
    }

    public int solarCount() {
        return solarGens.size();
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();
        // Port-only demo machines
        pack.addConsumer(api, Machines.ADVANCED_ASSEMBLER, "advanced_assembler", 8000L, 48L, 15);
        pack.addConsumer(api, Machines.MATTER_FABRICATOR, "matter_fabricator", 10000L, 64L, 20);
        pack.addGenerator(api, Machines.QUANTUM_GENERATOR, "quantum_generator", 4000L, 32L);

        // Upstream Command Hub + Engine marker + Advanced Solar Gen
        pack.addCommandHubEngine(api);
        pack.addCommandHub(api);
        pack.addAdvancedSolar(api);

        return pack;
    }

    private void addCommandHubEngine(SlimefunApi api) {
        // Placeable marker so WorldMachineTracker neighbor scans can see the engine block.
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(UpstreamBaseItems.COMMAND_HUB_ENGINE)
                                .logic(ctx -> new IdleMarkerLogic("command_hub_engine"))
                                .build());
    }

    private void addCommandHub(SlimefunApi api) {
        MachineLocation prototypeLoc = MachineLocation.of("advancedtech", 0, 64, 0);
        CommandHubLogic prototype =
                new CommandHubLogic(
                        "command_hub",
                        () -> prototypeLoc,
                        api.worldMachines(),
                        api.namedStorage(),
                        () -> api.menus().get(prototypeLoc));
        api.ticker().register(prototype);
        hubs.put("command_hub", prototype);
        behaviors.add(prototype);

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(UpstreamBaseItems.COMMAND_HUB)
                                .logic(ctx -> new CommandHubLogic(
                                        "command_hub",
                                        ctx::location,
                                        api.worldMachines(),
                                        api.namedStorage(),
                                        () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addAdvancedSolar(SlimefunApi api) {
        // Capacity large enough to accept day burst; upstream lore buffer is 0 but net still needs a node.
        long capacity = Math.max(AdvancedSolarGenLogic.DAY_ENERGY * 8L, 16_000L);
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);

        MachineLocation prototypeLoc = MachineLocation.of("advancedtech", 8, 64, 0);
        WorldEnvironmentView env =
                new StaticWorldEnvironmentView("minecraft:overworld")
                        .setCell(
                                8,
                                64,
                                0,
                                StaticWorldEnvironmentView.Cell.EMPTY.withSeeSky(true).withLight(15));
        AdvancedSolarGenLogic prototype =
                new AdvancedSolarGenLogic(
                        node, env, api.worldMachines(), () -> prototypeLoc, 8, 64, 0);
        api.ticker().register(prototype);
        solarGens.put("advanced_solar_gen", prototype);
        behaviors.add(prototype);

        final long cap = capacity;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(UpstreamBaseItems.ADVANCED_SOLAR_GEN)
                                .energy(EnergyNodeType.GENERATOR, cap)
                                .logic(ctx -> placeSolar(api, ctx))
                                .build());
    }

    private static TickingMachine placeSolar(SlimefunApi api, PlacedMachineContext ctx) {
        WorldEnvironmentView env = ctx.environment()
                .orElseGet(() -> new StaticWorldEnvironmentView("minecraft:overworld")
                        .setCell(
                                0,
                                64,
                                0,
                                StaticWorldEnvironmentView.Cell.EMPTY.withSeeSky(true).withLight(15)));
        MachineLocation loc = ctx.location();
        return new AdvancedSolarGenLogic(
                requireEnergy(ctx),
                env,
                api.worldMachines(),
                ctx::location,
                loc.x().orElse(0),
                loc.y().orElse(64),
                loc.z().orElse(0));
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
                                .logic(ctx -> new ElectricConsumerLogic(key, requireEnergy(ctx), ept, tpc))
                                .build());
    }

    private void addGenerator(SlimefunApi api, SlimefunItemId id, String key, long capacity, long perTick) {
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
