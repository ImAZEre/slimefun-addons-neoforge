package io.github.imazere.fnamplifications.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.fnamplifications.items.Machines;
import io.github.imazere.fnamplifications.items.UpstreamFnDeepen;
import io.github.imazere.fnamplifications.items.UpstreamFnMaterials;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Wires FNAmplifications machine logics into the core ticker + energy network,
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
        pack.addConsumer(api, Machines.SCRAP_RECYCLER, "scrap_recycler", 8000L, 48L, 15);
        pack.addConsumer(api, Machines.AMPLIFIER_STATION, "amplifier_station", 10000L, 64L, 20);
        pack.addGenerator(api, Machines.FAL_GENERATOR, "fal_generator", 4000L, 32L);


        pack.addConsumer(api, UpstreamFnMaterials.FN_SCRAP_RECYCLER, "fn_scrap_recycler", 8000L, 48L, 15);
        pack.addConsumer(api, UpstreamFnMaterials.FN_ASSEMBLY_STATION, "fn_assembly_station", 10000L, 64L, 15);
        pack.addGenerator(api, UpstreamFnMaterials.FN_FAL_GENERATOR_TIER1, "fn_fal_generator_tier1", 8000L, 64L);
        pack.addGenerator(api, UpstreamFnMaterials.FN_FAL_GENERATOR_TIER2, "fn_fal_generator_tier2", 16000L, 128L);

        pack.addGenerator(api, UpstreamFnDeepen.FN_FAL_GENERATOR_TIER3, "fn_fal_generator_tier3", 8000L, 64L);
        pack.addGenerator(api, UpstreamFnDeepen.FN_FAL_GENERATOR_TIER4, "fn_fal_generator_tier4", 16000L, 128L);
        pack.addGenerator(api, UpstreamFnDeepen.FN_FAL_GENERATOR_TIER5, "fn_fal_generator_tier5", 32000L, 256L);
        pack.addGenerator(api, UpstreamFnDeepen.FN_FAL_GENERATOR_TIER6, "fn_fal_generator_tier6", 64000L, 512L);
        pack.addGenerator(api, UpstreamFnDeepen.FN_FAL_GENERATOR_TIER7, "fn_fal_generator_tier7", 128000L, 1024L);
        pack.addGenerator(api, UpstreamFnDeepen.FN_FAL_GENERATOR_TIER8, "fn_fal_generator_tier8", 256000L, 2048L);

        pack.addConsumer(api, UpstreamFnDeepen.FN_FAL_TRANSFORMER_1, "fn_fal_transformer_1", 10000L, 64L, 15);
        pack.addConsumer(api, UpstreamFnDeepen.FN_FAL_TRANSFORMER_2, "fn_fal_transformer_2", 10000L, 64L, 15);
        pack.addConsumer(api, UpstreamFnDeepen.FN_FAL_TRANSFORMER_3, "fn_fal_transformer_3", 10000L, 64L, 15);
        pack.addConsumer(api, UpstreamFnDeepen.FN_FAL_COMPRESSOR_1, "fn_fal_compressor_1", 10000L, 64L, 15);
        pack.addConsumer(api, UpstreamFnDeepen.FN_FAL_COMPRESSOR_2, "fn_fal_compressor_2", 10000L, 64L, 15);
        pack.addConsumer(api, UpstreamFnDeepen.FN_FAL_COMPRESSOR_3, "fn_fal_compressor_3", 10000L, 64L, 15);
        pack.addConsumer(api, UpstreamFnDeepen.FN_FAL_CONDENSER_1, "fn_fal_condenser_1", 10000L, 64L, 15);
        pack.addConsumer(api, UpstreamFnDeepen.FN_FAL_CONDENSER_2, "fn_fal_condenser_2", 10000L, 64L, 15);
        pack.addConsumer(api, UpstreamFnDeepen.FN_FAL_CONDENSER_3, "fn_fal_condenser_3", 10000L, 64L, 15);
        pack.addConsumer(api, UpstreamFnDeepen.FN_FAL_RECYCLER_1, "fn_fal_recycler_1", 10000L, 64L, 15);
        pack.addConsumer(api, UpstreamFnDeepen.FN_FAL_RECYCLER_2, "fn_fal_recycler_2", 10000L, 64L, 15);
        pack.addConsumer(api, UpstreamFnDeepen.FN_FAL_RECYCLER_3, "fn_fal_recycler_3", 10000L, 64L, 15);
        pack.addConsumer(api, UpstreamFnDeepen.FN_FAL_DOWNGRADER, "fn_fal_downgrader", 10000L, 64L, 15);
        pack.addConsumer(api, UpstreamFnDeepen.FN_BLOCK_BREAKER_I, "fn_block_breaker_i", 10000L, 64L, 15);
        pack.addConsumer(api, UpstreamFnDeepen.FN_BLOCK_BREAKER_II, "fn_block_breaker_ii", 10000L, 64L, 15);
        pack.addConsumer(api, UpstreamFnDeepen.FN_BLOCK_BREAKER_III, "fn_block_breaker_iii", 10000L, 64L, 15);
        pack.addConsumer(api, UpstreamFnDeepen.FN_BLOCK_ROTATOR, "fn_block_rotator", 10000L, 64L, 15);
        pack.addConsumer(api, UpstreamFnDeepen.FN_AUTO_LADDER, "fn_auto_ladder", 10000L, 64L, 15);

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
