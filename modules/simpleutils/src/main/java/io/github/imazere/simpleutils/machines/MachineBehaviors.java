package io.github.imazere.simpleutils.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.simpleutils.items.Machines;
import io.github.imazere.simpleutils.items.UpstreamUtils;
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
 * Wires SimpleUtils machine logics into the core ticker + energy network,
 * and registers {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, ElectricConsumerLogic> consumers = new LinkedHashMap<>();
    private final Map<String, GeneratorLogic> generators = new LinkedHashMap<>();

    public ElectricConsumerLogic consumer(String name) { return consumers.get(name); }
    public GeneratorLogic generator(String name) { return generators.get(name); }
    public List<Object> behaviors() { return Collections.unmodifiableList(behaviors); }
    public int consumerCount() { return consumers.size(); }
    public int generatorCount() { return generators.size(); }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();
        pack.addConsumer(api, Machines.AUTO_CRAFTER, "auto_crafter", 8000L, 48L, 15);
        pack.addConsumer(api, Machines.BLOCK_PLACER, "block_placer", 10000L, 64L, 20);
        pack.addConsumer(api, Machines.BLOCK_BREAKER, "block_breaker", 12000L, 80L, 25);

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(UpstreamUtils.SIMPLE_WORKBENCH)
                                .logic(ctx -> noopTicker())
                                .build());
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(UpstreamUtils.SIMPLE_SIEVE)
                                .logic(ctx -> noopTicker())
                                .build());
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(UpstreamUtils.SIMPLE_ELEVATOR)
                                .logic(ctx -> pack.elevatorTicker(ctx))
                                .build());

        return pack;
    }

    private TickingMachine elevatorTicker(PlacedMachineContext ctx) {
        MachineLocation loc = ctx.location();
        WorldEnvironmentView world =
                ctx.environment()
                        .orElseGet(
                                () ->
                                        new StaticWorldEnvironmentView(
                                                        loc.dimension().orElse("minecraft:overworld"))
                                                .setBlockId(
                                                        loc.x().orElse(0),
                                                        loc.y().orElse(64),
                                                        loc.z().orElse(0),
                                                        UpstreamUtils.SIMPLE_ELEVATOR.toString()));
        return new SimpleElevatorTicker(loc, () -> world, 0);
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
                                .logic(placed -> new ElectricConsumerLogic(key, requireEnergy(placed), ept, tpc))
                                .build());
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }

    private static TickingMachine noopTicker() {
        return () -> 0;
    }
}