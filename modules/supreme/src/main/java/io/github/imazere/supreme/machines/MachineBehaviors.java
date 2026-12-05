package io.github.imazere.supreme.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;

/**
 * Wires Supreme machine logics into the core ticker + energy network.
 * World BlockEntity spawn remains TODO.
 */
public final class MachineBehaviors {
    public static final long CORE_FORGE_CAPACITY = 12_000L;
    public static final long SUPREME_SMELTERY_CAPACITY = 16_000L;

    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, ElectricConsumerLogic> consumers = new LinkedHashMap<>();
    private final Map<String, GeneratorLogic> generators = new LinkedHashMap<>();
    private CoreForgeLogic coreForge;
    private SupremeSmelteryLogic supremeSmeltery;

    public CoreForgeLogic coreForge() { return coreForge; }
    public SupremeSmelteryLogic supremeSmeltery() { return supremeSmeltery; }
    public ElectricConsumerLogic consumer(String name) { return consumers.get(name); }
    public GeneratorLogic generator(String name) { return generators.get(name); }
    public List<Object> behaviors() { return Collections.unmodifiableList(behaviors); }
    public int consumerCount() { return consumers.size(); }
    public int generatorCount() { return generators.size(); }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        EnergyNode coreForgeNode = EnergyNode.create(EnergyNodeType.CONSUMER, CORE_FORGE_CAPACITY);
        api.energy().addNode(coreForgeNode);
        pack.coreForge = new CoreForgeLogic(coreForgeNode);
        api.ticker().register(pack.coreForge);
        pack.behaviors.add(pack.coreForge);

        EnergyNode smelteryNode = EnergyNode.create(EnergyNodeType.CONSUMER, SUPREME_SMELTERY_CAPACITY);
        api.energy().addNode(smelteryNode);
        pack.supremeSmeltery = new SupremeSmelteryLogic(smelteryNode);
        api.ticker().register(pack.supremeSmeltery);
        pack.behaviors.add(pack.supremeSmeltery);

        pack.addConsumer(api, "forge_ingot_i", 8_000L, 64L, 20);
        pack.addConsumer(api, "foundry_i", 10_000L, 96L, 25);
        pack.addConsumer(api, "magic_altar_i", 12_000L, 128L, 30);
        pack.addConsumer(api, "electric_crafter_i", 6_000L, 48L, 15);
        pack.addConsumer(api, "coal_quarry", 14_000L, 160L, 40);
        pack.addConsumer(api, "virtual_garden_i", 7_000L, 56L, 20);
        pack.addConsumer(api, "virtual_aquarium_i", 7_000L, 56L, 20);
        pack.addConsumer(api, "mob_collector_machine_i", 9_000L, 80L, 25);

        pack.addGenerator(api, "basic_aqua_generator", 4_000L, 32L);
        pack.addGenerator(api, "aqua_generator", 8_000L, 128L);
        pack.addGenerator(api, "thornium_generator", 32_000L, 512L);
        pack.addGenerator(api, "supreme_generator", 64_000L, 1024L);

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
