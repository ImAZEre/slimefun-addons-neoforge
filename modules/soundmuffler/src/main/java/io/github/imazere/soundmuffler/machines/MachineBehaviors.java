package io.github.imazere.soundmuffler.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.soundmuffler.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Wires SoundMuffler machine logics into the core ticker + energy network,
 * and registers {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, ElectricConsumerLogic> consumers = new LinkedHashMap<>();

    public ElectricConsumerLogic consumer(String name) {
        return consumers.get(name);
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public int consumerCount() {
        return consumers.size();
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();
        pack.registerSoundMuffler(api);
        pack.addConsumer(api, Machines.AREA_MUFFLER, "area_muffler", 10_000L, 64L, 20);
        return pack;
    }

    private void registerSoundMuffler(SlimefunApi api) {
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.SOUND_MUFFLER)
                                .energy(EnergyNodeType.CONSUMER, SoundMufflerLogic.ENERGY_CAPACITY)
                                .logic(ctx -> new SoundMufflerLogic(ctx))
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

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}