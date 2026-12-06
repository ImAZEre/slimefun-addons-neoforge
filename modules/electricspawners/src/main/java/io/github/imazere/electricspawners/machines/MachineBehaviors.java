package io.github.imazere.electricspawners.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.electricspawners.items.Machines;
import io.github.imazere.electricspawners.items.UpstreamSpawners;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Wires ElectricSpawners machine logics into the core ticker + energy network,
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
        pack.addConsumer(api, Machines.ELECTRIC_SPAWNER_ZOMBIE, "electric_spawner_zombie", 8000L, 48L, 15);
        pack.addConsumer(api, Machines.ELECTRIC_SPAWNER_SKELETON, "electric_spawner_skeleton", 10000L, 64L, 20);
        pack.addConsumer(api, Machines.ELECTRIC_SPAWNER_COW, "electric_spawner_cow", 12000L, 80L, 25);
        pack.addConsumer(api, Machines.ESSENCE_EXTRACTOR, "essence_extractor", 14000L, 96L, 30);


        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_BLAZE, "electric_spawner_blaze", 8000L, 48L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_CAVE_SPIDER, "electric_spawner_cave_spider", 8500L, 50L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_CHICKEN, "electric_spawner_chicken", 9000L, 52L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_CREEPER, "electric_spawner_creeper", 9500L, 54L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_ENDERMAN, "electric_spawner_enderman", 10000L, 56L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_ENDERMITE, "electric_spawner_endermite", 10500L, 58L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_GHAST, "electric_spawner_ghast", 11000L, 60L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_GUARDIAN, "electric_spawner_guardian", 11500L, 62L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_HORSE, "electric_spawner_horse", 12000L, 64L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_IRON_GOLEM, "electric_spawner_iron_golem", 12500L, 66L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_MAGMA_CUBE, "electric_spawner_magma_cube", 13000L, 68L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_MUSHROOM_COW, "electric_spawner_mushroom_cow", 13500L, 70L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_OCELOT, "electric_spawner_ocelot", 14000L, 72L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_PIG, "electric_spawner_pig", 14500L, 74L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_RABBIT, "electric_spawner_rabbit", 15000L, 76L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_SHEEP, "electric_spawner_sheep", 15500L, 78L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_SILVERFISH, "electric_spawner_silverfish", 16000L, 80L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_SLIME, "electric_spawner_slime", 16500L, 82L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_SPIDER, "electric_spawner_spider", 17000L, 84L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_SQUID, "electric_spawner_squid", 17500L, 86L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_VILLAGER, "electric_spawner_villager", 18000L, 88L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_WITHER_SKELETON, "electric_spawner_wither_skeleton", 18500L, 90L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_WITCH, "electric_spawner_witch", 19000L, 92L, 20);
        pack.addConsumer(api, UpstreamSpawners.ELECTRIC_SPAWNER_WOLF, "electric_spawner_wolf", 19500L, 94L, 20);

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
