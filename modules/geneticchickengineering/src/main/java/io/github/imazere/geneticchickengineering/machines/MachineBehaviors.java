package io.github.imazere.geneticchickengineering.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import io.github.imazere.geneticchickengineering.items.Machines;
import io.github.imazere.geneticchickengineering.items.UpstreamGce;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Wires GeneticChickengineering machine logics into the core ticker + energy network,
 * and registers {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, ElectricConsumerLogic> demoConsumers = new LinkedHashMap<>();
    private final Map<String, GceChickenMachineLogic> upstreamMachines = new LinkedHashMap<>();
    private int protoX;

    public ElectricConsumerLogic demoConsumer(String name) {
        return demoConsumers.get(name);
    }

    public GceChickenMachineLogic upstream(String name) {
        return upstreamMachines.get(name);
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public int consumerCount() {
        return demoConsumers.size() + upstreamMachines.size();
    }

    public int generatorCount() {
        return 0;
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();
        pack.addDemoConsumer(api, Machines.GENE_SEQUENCER, "gene_sequencer", 8000L, 48L, 15);
        pack.addDemoConsumer(api, Machines.CHICK_INCUBATOR, "chick_incubator", 10000L, 64L, 20);
        pack.addDemoConsumer(api, Machines.MUTATION_CHAMBER, "mutation_chamber", 12000L, 80L, 25);

        pack.addChickenMachine(api, UpstreamGce.GENETIC_SEQUENCER, "genetic_sequencer", 180L,
                GceChickenMachineLogic.Kind.GENETIC_SEQUENCER);
        pack.addChickenMachine(api, UpstreamGce.EXCITATION_CHAMBER, "excitation_chamber", 250L,
                GceChickenMachineLogic.Kind.EXCITATION_CHAMBER);
        pack.addChickenMachine(api, UpstreamGce.EXCITATION_CHAMBER_2, "excitation_chamber_2", 1000L,
                GceChickenMachineLogic.Kind.EXCITATION_CHAMBER_2);
        pack.addChickenMachine(api, UpstreamGce.EXCITATION_CHAMBER_3, "excitation_chamber_3", 5000L,
                GceChickenMachineLogic.Kind.EXCITATION_CHAMBER_3);
        pack.addChickenMachine(api, UpstreamGce.PRIVATE_COOP, "private_coop", 30L,
                GceChickenMachineLogic.Kind.PRIVATE_COOP);
        pack.addChickenMachine(api, UpstreamGce.RESTORATION_CHAMBER, "restoration_chamber", 30L,
                GceChickenMachineLogic.Kind.RESTORATION_CHAMBER);
        pack.addChickenMachine(api, UpstreamGce.GROWTH_CHAMBER, "growth_chamber", 200L,
                GceChickenMachineLogic.Kind.GROWTH_CHAMBER);

        return pack;
    }

    private void addDemoConsumer(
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
        demoConsumers.put(key, logic);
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

    private void addChickenMachine(
            SlimefunApi api,
            SlimefunItemId id,
            String key,
            long capacity,
            GceChickenMachineLogic.Kind kind) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextProto();
        GceChickenMachineLogic logic =
                new GceChickenMachineLogic(key, kind, node, () -> menuAt(api, demo, id), 20);
        api.ticker().register(logic);
        upstreamMachines.put(key, logic);
        behaviors.add(logic);

        final GceChickenMachineLogic.Kind machineKind = kind;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx ->
                                                new GceChickenMachineLogic(
                                                        key,
                                                        machineKind,
                                                        requireEnergy(ctx),
                                                        () -> menuAt(api, ctx.location(), id),
                                                        20))
                                .build());
    }

    private MachineLocation nextProto() {
        return MachineLocation.of("geneticchickengineering:proto", protoX++, 64, 0);
    }

    private static Optional<BlockMenu> menuAt(SlimefunApi api, MachineLocation location, SlimefunItemId id) {
        return api.menus().get(location);
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}