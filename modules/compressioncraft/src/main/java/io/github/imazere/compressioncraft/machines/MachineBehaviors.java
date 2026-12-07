package io.github.imazere.compressioncraft.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.compressioncraft.items.Machines;
import io.github.imazere.compressioncraft.items.UpstreamCompressionCraft;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;

/**
 * Wires CompressionCraft machine logics into the core ticker + energy network,
 * and registers {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, ElectricConsumerLogic> consumers = new LinkedHashMap<>();
    private final Map<String, GeneratorLogic> generators = new LinkedHashMap<>();
    private CompactorLogic compactor;

    public ElectricConsumerLogic consumer(String name) { return consumers.get(name); }
    public GeneratorLogic generator(String name) { return generators.get(name); }
    public CompactorLogic compactor() { return compactor; }
    public List<Object> behaviors() { return Collections.unmodifiableList(behaviors); }
    public int consumerCount() { return consumers.size(); }
    public int generatorCount() { return generators.size(); }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();
        pack.addCompactor(api, Machines.COMPACTOR, "compactor", 8000L, 48L, 15);
        pack.addConsumer(api, Machines.DECOMPRESSOR, "decompressor", 10000L, 64L, 20);
        pack.addConsumer(api, Machines.AUTO_COMPRESSOR, "auto_compressor", 12000L, 80L, 25);

        // Upstream JC_COMPRESSOR/DECOMPRESSOR_1..6 — exact lore buffers + powerPerSecond/2.
        long[] caps = {250L, 500L, 750L, 1000L, 1250L, 1500L};
        long[] rates = {25L, 50L, 75L, 100L, 125L, 150L};
        int[] cycleTicks = {8, 16, 24, 32, 40, 48};
        int tier = 0;
        for (SlimefunItemId id : UpstreamCompressionCraft.machineIds()) {
            int idx = tier % 6;
            pack.addConsumer(api, id, id.path(), caps[idx], rates[idx], cycleTicks[idx]);
            tier++;
        }

        return pack;
    }

    private void addCompactor(
            SlimefunApi api,
            SlimefunItemId id,
            String key,
            long capacity,
            long perTick,
            int ticksPerCycle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = MachineLocation.of("compressioncraft", 0, 64, 0);
        CompactorLogic logic =
                new CompactorLogic(node, perTick, ticksPerCycle, () -> api.menus().get(demo));
        api.ticker().register(logic);
        compactor = logic;
        behaviors.add(logic);

        final long ept = perTick;
        final int tpc = ticksPerCycle;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx ->
                                                new CompactorLogic(
                                                        requireEnergy(ctx),
                                                        ept,
                                                        tpc,
                                                        () -> api.menus().get(ctx.location())))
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
