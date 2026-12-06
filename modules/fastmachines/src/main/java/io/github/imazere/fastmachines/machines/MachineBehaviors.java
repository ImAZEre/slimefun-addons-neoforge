package io.github.imazere.fastmachines.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.fastmachines.items.Machines;
import io.github.imazere.fastmachines.items.UpstreamFastMachines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Wires FastMachines machine logics into the core ticker + energy network,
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
        pack.addConsumer(api, Machines.FAST_FURNACE, "fast_furnace", 8000L, 48L, 15);
        pack.addConsumer(api, Machines.FAST_CRUSHER, "fast_crusher", 10000L, 64L, 20);
        pack.addConsumer(api, Machines.FAST_SMELTERY, "fast_smeltery", 12000L, 80L, 25);
        pack.addConsumer(api, Machines.FAST_PRESS, "fast_press", 14000L, 96L, 30);


        pack.addConsumer(api, UpstreamFastMachines.FAST_CRAFTING_TABLE, "fast_crafting_table", 1024L, 8L, 1);
        pack.addConsumer(api, UpstreamFastMachines.FAST_ENHANCED_CRAFTING_TABLE, "fast_enhanced_crafting_table", 1024L, 8L, 1);
        pack.addConsumer(api, UpstreamFastMachines.FAST_GRIND_STONE, "fast_grind_stone", 1024L, 8L, 1);
        pack.addConsumer(api, UpstreamFastMachines.FAST_JUICER, "fast_juicer", 1024L, 8L, 1);
        pack.addConsumer(api, UpstreamFastMachines.FAST_ORE_CRUSHER, "fast_ore_crusher", 1024L, 8L, 1);
        pack.addConsumer(api, UpstreamFastMachines.FAST_ORE_WASHER, "fast_ore_washer", 1024L, 8L, 1);
        pack.addConsumer(api, UpstreamFastMachines.FAST_COMPRESSOR, "fast_compressor", 1024L, 8L, 1);
        pack.addConsumer(api, UpstreamFastMachines.FAST_PRESSURE_CHAMBER, "fast_pressure_chamber", 1024L, 8L, 1);
        pack.addConsumer(api, UpstreamFastMachines.FAST_ANCIENT_ALTAR, "fast_ancient_altar", 1024L, 8L, 1);
        pack.addConsumer(api, UpstreamFastMachines.FAST_ARMOR_FORGE, "fm_fast_armor_forge", 1024L, 8L, 1);
        pack.addConsumer(api, UpstreamFastMachines.FAST_MAGIC_WORKBENCH, "fm_fast_magic_workbench", 1024L, 8L, 1);
        pack.addConsumer(api, UpstreamFastMachines.FAST_TABLE_SAW, "fm_fast_table_saw", 1024L, 8L, 1);
        pack.addConsumer(api, UpstreamFastMachines.FAST_COMPOSTER, "fm_fast_composter", 1024L, 8L, 1);
        pack.addConsumer(api, UpstreamFastMachines.FAST_PANNING_MACHINE, "fm_fast_panning_machine", 1024L, 8L, 1);
        pack.addConsumer(api, UpstreamFastMachines.FAST_INFINITY_WORKBENCH, "fm_fast_infinity_workbench", 1024L, 8L, 1);
        pack.addConsumer(api, UpstreamFastMachines.FAST_MOB_DATA_INFUSER, "fm_fast_mob_data_infuser", 1024L, 8L, 1);
        pack.addConsumer(api, UpstreamFastMachines.FAST_SLIMEFRAME_FOUNDRY, "fm_fast_slimeframe_foundry", 1024L, 8L, 1);
        pack.addConsumer(api, UpstreamFastMachines.FAST_INFINITY_WORKBENCH_2, "fm_fast_infinity_workbench_2", 1024L, 8L, 1);
        pack.addConsumer(api, UpstreamFastMachines.FAST_MOB_DATA_INFUSER_2, "fm_fast_mob_data_infuser_2", 1024L, 8L, 1);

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
