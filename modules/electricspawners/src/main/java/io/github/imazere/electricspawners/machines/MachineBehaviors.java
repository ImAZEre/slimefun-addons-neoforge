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
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Wires ElectricSpawners machine logics into the core ticker + energy network,
 * and registers {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, ElectricSpawnerLogic> spawners = new LinkedHashMap<>();
    private final Map<String, ElectricConsumerLogic> consumers = new LinkedHashMap<>();

    public ElectricSpawnerLogic spawner(String name) {
        return spawners.get(name);
    }

    public ElectricConsumerLogic consumer(String name) {
        return consumers.get(name);
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public int spawnerCount() {
        return spawners.size();
    }

    public int consumerCount() {
        return consumers.size();
    }

    public int generatorCount() {
        return 0;
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        TickingMachine clock = ElectricSpawnerGlobalClock.instance();
        api.ticker().register(clock);
        pack.behaviors.add(clock);

        for (String mob : SpawnerEntityIds.configMobs()) {
            SlimefunItemId itemId = UpstreamSpawners.forMob(mob);
            String key = SpawnerEntityIds.logicKey(mob);
            String entityId = SpawnerEntityIds.entityId(mob);
            pack.addSpawner(api, itemId, key, entityId);
        }

        pack.addConsumer(api, Machines.ESSENCE_EXTRACTOR, "essence_extractor", 2048L, 240L, 1);

        return pack;
    }

    private void addSpawner(SlimefunApi api, SlimefunItemId id, String key, String entityId) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, ElectricSpawnerLogic.ENERGY_CAPACITY);
        api.energy().addNode(node);
        MachineLocation offline = MachineLocation.of("minecraft:overworld", 0, 64, 0);
        ElectricSpawnerLogic logic =
                new ElectricSpawnerLogic(key, node, entityId, () -> offline, ElectricSpawnerWorld::trySpawn);
        api.ticker().register(logic);
        spawners.put(key, logic);
        behaviors.add(logic);

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, ElectricSpawnerLogic.ENERGY_CAPACITY)
                                .logic(ctx -> placeSpawner(ctx, key, entityId))
                                .build());
    }

    private static TickingMachine placeSpawner(PlacedMachineContext ctx, String key, String entityId) {
        return new ElectricSpawnerLogic(
                key,
                ctx.requireEnergy(),
                entityId,
                () -> ctx.location(),
                ElectricSpawnerWorld::trySpawn);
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
}