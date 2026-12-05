package io.github.imazere.galactifun.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;

/** Wires Galactifun machine logics into the core ticker + energy network. */
public final class MachineBehaviors {
    public static final long CIRCUIT_PRESS_CAPACITY = 8_000L;
    public static final long OXYGEN_COLLECTOR_CAPACITY = 6_000L;
    public static final long DIAMOND_ANVIL_CAPACITY = 32_768L;
    public static final long ATMOSPHERIC_HARVESTER_CAPACITY = 128L;
    public static final long CHEMICAL_REACTOR_CAPACITY = 512L;
    public static final long ELECTROLYZER_CAPACITY = 512L;
    public static final long FUSION_REACTOR_CAPACITY = 65_536L;

    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, ConsumerLogic> consumers = new LinkedHashMap<>();
    private final Map<String, GeneratorLogic> generators = new LinkedHashMap<>();

    private CircuitPressLogic circuitPress;
    private OxygenCollectorLogic oxygenCollector;

    public CircuitPressLogic circuitPress() {
        return circuitPress;
    }

    public OxygenCollectorLogic oxygenCollector() {
        return oxygenCollector;
    }

    public ConsumerLogic consumer(String key) {
        return consumers.get(key);
    }

    public GeneratorLogic generator(String key) {
        return generators.get(key);
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        EnergyNode press = EnergyNode.create(EnergyNodeType.CONSUMER, CIRCUIT_PRESS_CAPACITY);
        api.energy().addNode(press);
        pack.circuitPress = new CircuitPressLogic(press);
        api.ticker().register(pack.circuitPress);
        pack.behaviors.add(pack.circuitPress);

        EnergyNode oxygen = EnergyNode.create(EnergyNodeType.CONSUMER, OXYGEN_COLLECTOR_CAPACITY);
        api.energy().addNode(oxygen);
        pack.oxygenCollector = new OxygenCollectorLogic(oxygen);
        api.ticker().register(pack.oxygenCollector);
        pack.behaviors.add(pack.oxygenCollector);

        pack.addConsumer(api, "diamond_anvil", DIAMOND_ANVIL_CAPACITY, 512L, 40);
        pack.addConsumer(api, "atmospheric_harvester", ATMOSPHERIC_HARVESTER_CAPACITY, 16L, 30);
        pack.addConsumer(api, "chemical_reactor", CHEMICAL_REACTOR_CAPACITY, 64L, 25);
        pack.addConsumer(api, "electrolyzer", ELECTROLYZER_CAPACITY, 64L, 25);
        pack.addGenerator(api, "fusion_reactor", FUSION_REACTOR_CAPACITY, 1024L);

        return pack;
    }

    private void addConsumer(
            SlimefunApi api, String key, long capacity, long energyPerTick, int ticksPerCycle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        ConsumerLogic logic = new ConsumerLogic(node, energyPerTick, ticksPerCycle);
        api.ticker().register(logic);
        consumers.put(key, logic);
        behaviors.add(logic);
    }

    private void addGenerator(SlimefunApi api, String key, long capacity, long energyPerTick) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        GeneratorLogic logic = new GeneratorLogic(node, energyPerTick);
        api.ticker().register(logic);
        generators.put(key, logic);
        behaviors.add(logic);
    }
}