package io.github.imazere.geneticchickengineering.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.geneticchickengineering.items.Machines;
import io.github.imazere.geneticchickengineering.items.UpstreamGce;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Wires GeneticChickengineering machine logics into the core ticker + energy network,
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
        pack.addConsumer(api, Machines.GENE_SEQUENCER, "gene_sequencer", 8000L, 48L, 15);
        pack.addConsumer(api, Machines.CHICK_INCUBATOR, "chick_incubator", 10000L, 64L, 20);
        pack.addConsumer(api, Machines.MUTATION_CHAMBER, "mutation_chamber", 12000L, 80L, 25);


        pack.addConsumer(api, UpstreamGce.GENETIC_SEQUENCER, "genetic_sequencer", 8000L, 48L, 15);
        pack.addConsumer(api, UpstreamGce.EXCITATION_CHAMBER, "excitation_chamber", 8000L, 48L, 15);
        pack.addConsumer(api, UpstreamGce.EXCITATION_CHAMBER_2, "excitation_chamber_2", 10000L, 64L, 12);
        pack.addConsumer(api, UpstreamGce.EXCITATION_CHAMBER_3, "excitation_chamber_3", 12000L, 80L, 10);
        pack.addConsumer(api, UpstreamGce.PRIVATE_COOP, "private_coop", 6000L, 32L, 20);
        pack.addConsumer(api, UpstreamGce.RESTORATION_CHAMBER, "restoration_chamber", 8000L, 48L, 15);
        pack.addConsumer(api, UpstreamGce.GROWTH_CHAMBER, "growth_chamber", 10000L, 64L, 15);

        return pack;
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
