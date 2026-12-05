package io.github.imazere.fluffymachines.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;

/**
 * Wires full-catalog electric machine logics into the core ticker + energy network.
 *
 * <p>Call {@link #register(SlimefunApi)} once during content registration. Returns the live
 * behavior handles for tests; world placement still does not auto-spawn instances.
 *
 * <p>Multiblocks that are click-driven upstream ({@code CRANK_GENERATOR}, foundry, exp dispenser)
 * are registered as items only — no continuous ticker until interaction APIs exist.
 */
public final class MachineBehaviors {
    // Deepen-slice capacities retained for existing Logic classes
    public static final long DUST_FABRICATOR_CAPACITY = 5_000L;
    public static final long CHARGING_BENCH_CAPACITY = 10_000L;
    public static final long GENERATOR_CORE_CAPACITY = 8_000L;
    public static final long WATER_SPRINKLER_CAPACITY = 1_000L;

    // Upstream-aligned capacities for additional consumers (consumption × 3 where applicable)
    public static final long AUTO_CRAFTER_CAPACITY = 384L;
    public static final long AUTO_CRAFTER_ENERGY = 128L;
    public static final long BACKPACK_CAPACITY = 48L;
    public static final long BACKPACK_ENERGY = 16L;
    public static final long DISENCHANTER_CAPACITY = 4096L;
    public static final long DISENCHANTER_ENERGY = 1024L;
    public static final long DUST_RECYCLER_CAPACITY = 96L;
    public static final long DUST_RECYCLER_ENERGY = 32L;
    public static final long SMART_FACTORY_CAPACITY = 3072L;
    public static final long SMART_FACTORY_ENERGY = 1024L;

    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, ElectricConsumerLogic> consumers = new LinkedHashMap<>();
    private DustFabricatorLogic dustFabricator;
    private ChargingBenchLogic chargingBench;
    private GeneratorCoreLogic generatorCore;
    private WaterSprinklerLogic waterSprinkler;

    public DustFabricatorLogic dustFabricator() {
        return dustFabricator;
    }

    public ChargingBenchLogic chargingBench() {
        return chargingBench;
    }

    public GeneratorCoreLogic generatorCore() {
        return generatorCore;
    }

    public WaterSprinklerLogic waterSprinkler() {
        return waterSprinkler;
    }

    public ElectricConsumerLogic consumer(String name) {
        return consumers.get(name);
    }

    public Map<String, ElectricConsumerLogic> consumers() {
        return Collections.unmodifiableMap(consumers);
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        EnergyNode dust = EnergyNode.create(EnergyNodeType.CONSUMER, DUST_FABRICATOR_CAPACITY);
        api.energy().addNode(dust);
        pack.dustFabricator = new DustFabricatorLogic(dust);
        api.ticker().register(pack.dustFabricator);
        pack.behaviors.add(pack.dustFabricator);

        EnergyNode bench = EnergyNode.create(EnergyNodeType.CONSUMER, CHARGING_BENCH_CAPACITY);
        api.energy().addNode(bench);
        pack.chargingBench = new ChargingBenchLogic(bench);
        api.ticker().register(pack.chargingBench);
        pack.behaviors.add(pack.chargingBench);

        EnergyNode generator = EnergyNode.create(EnergyNodeType.GENERATOR, GENERATOR_CORE_CAPACITY);
        api.energy().addNode(generator);
        pack.generatorCore = new GeneratorCoreLogic(generator);
        api.ticker().register(pack.generatorCore);
        pack.behaviors.add(pack.generatorCore);

        EnergyNode sprinkler = EnergyNode.create(EnergyNodeType.CONSUMER, WATER_SPRINKLER_CAPACITY);
        api.energy().addNode(sprinkler);
        pack.waterSprinkler = new WaterSprinklerLogic(sprinkler);
        api.ticker().register(pack.waterSprinkler);
        pack.behaviors.add(pack.waterSprinkler);

        // Additional electric consumers from the full upstream catalog
        pack.registerConsumer(api, "auto_crafting_table", AUTO_CRAFTER_CAPACITY, AUTO_CRAFTER_ENERGY, 1);
        pack.registerConsumer(api, "auto_enhanced_crafting_table", AUTO_CRAFTER_CAPACITY, AUTO_CRAFTER_ENERGY, 1);
        pack.registerConsumer(api, "auto_magic_workbench", AUTO_CRAFTER_CAPACITY, AUTO_CRAFTER_ENERGY, 1);
        pack.registerConsumer(api, "auto_armor_forge", AUTO_CRAFTER_CAPACITY, AUTO_CRAFTER_ENERGY, 1);
        pack.registerConsumer(api, "auto_ancient_altar", AUTO_CRAFTER_CAPACITY, AUTO_CRAFTER_ENERGY, 1);
        pack.registerConsumer(api, "table_saw", AUTO_CRAFTER_CAPACITY, AUTO_CRAFTER_ENERGY, 1);
        pack.registerConsumer(api, "backpack_loader", BACKPACK_CAPACITY, BACKPACK_ENERGY, 1);
        pack.registerConsumer(api, "backpack_unloader", BACKPACK_CAPACITY, BACKPACK_ENERGY, 1);
        pack.registerConsumer(api, "advanced_auto_disenchanter", DISENCHANTER_CAPACITY, DISENCHANTER_ENERGY, 1);
        pack.registerConsumer(api, "dust_recycler", DUST_RECYCLER_CAPACITY, DUST_RECYCLER_ENERGY, 1);
        pack.registerConsumer(api, "smart_factory", SMART_FACTORY_CAPACITY, SMART_FACTORY_ENERGY, 1);

        return pack;
    }

    private void registerConsumer(
            SlimefunApi api, String name, long capacity, long energyPerTick, int ticksPerCycle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        ElectricConsumerLogic logic = new ElectricConsumerLogic(name, node, energyPerTick, ticksPerCycle);
        api.ticker().register(logic);
        consumers.put(name, logic);
        behaviors.add(logic);
    }
}
