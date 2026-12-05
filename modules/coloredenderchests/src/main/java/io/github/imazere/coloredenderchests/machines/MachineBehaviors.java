package io.github.imazere.coloredenderchests.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;

/**
 * Wires ColoredEnderChests machine logics into the core ticker + energy network.
 * World BlockEntity spawn remains TODO (use core place→BE when wiring world).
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
        pack.addConsumer(api, "white_ender_chest", 8000L, 48L, 15);
        pack.addConsumer(api, "red_ender_chest", 10000L, 64L, 20);
        pack.addConsumer(api, "blue_ender_chest", 12000L, 80L, 25);
        pack.addConsumer(api, "green_ender_chest", 14000L, 96L, 30);
        pack.addConsumer(api, "ender_chest_linker", 16000L, 112L, 35);

        return pack;
    }

    private void addConsumer(SlimefunApi api, String name, long capacity, long perTick, int ticksPerCycle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        ElectricConsumerLogic logic = new ElectricConsumerLogic(name, node, perTick, ticksPerCycle);
        api.ticker().register(logic);
        consumers.put(name, logic);
        behaviors.add(logic);
    }

    private void addGenerator(SlimefunApi api, String name, long capacity, long perTick) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        GeneratorLogic logic = new GeneratorLogic(name, node, perTick);
        api.ticker().register(logic);
        generators.put(name, logic);
        behaviors.add(logic);
    }
}
