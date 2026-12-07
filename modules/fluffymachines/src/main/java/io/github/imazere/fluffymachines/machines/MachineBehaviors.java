package io.github.imazere.fluffymachines.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.recipe.RecipeType;

/**
 * Wires FluffyMachines electric logics into the core ticker + energy network, and registers
 * {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    public static final long DUST_FABRICATOR_CAPACITY = 5_000L;
    public static final long CHARGING_BENCH_CAPACITY = 10_000L;
    public static final long GENERATOR_CORE_CAPACITY = 8_000L;
    public static final long WATER_SPRINKLER_CAPACITY = 1_000L;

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
    private final Map<String, AutoRecipePullLogic> recipePullers = new LinkedHashMap<>();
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

    public AutoRecipePullLogic recipePuller(String name) {
        return recipePullers.get(name);
    }

    public Map<String, ElectricConsumerLogic> consumers() {
        return Collections.unmodifiableMap(consumers);
    }

    public Map<String, AutoRecipePullLogic> recipePullers() {
        return Collections.unmodifiableMap(recipePullers);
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
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.DUST_FABRICATOR)
                                .energy(EnergyNodeType.CONSUMER, DUST_FABRICATOR_CAPACITY)
                                .logic(ctx -> new DustFabricatorLogic(requireEnergy(ctx)))
                                .build());

        EnergyNode bench = EnergyNode.create(EnergyNodeType.CONSUMER, CHARGING_BENCH_CAPACITY);
        api.energy().addNode(bench);
        MachineLocation benchDemo = MachineLocation.of("fluffymachines", 0, 64, 0);
        pack.chargingBench = new ChargingBenchLogic(bench, () -> api.menus().get(benchDemo));
        api.ticker().register(pack.chargingBench);
        pack.behaviors.add(pack.chargingBench);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.CHARGING_BENCH)
                                .energy(EnergyNodeType.CONSUMER, CHARGING_BENCH_CAPACITY)
                                .logic(
                                        ctx ->
                                                new ChargingBenchLogic(
                                                        requireEnergy(ctx),
                                                        () -> api.menus().get(ctx.location())))
                                .build());

        EnergyNode generator = EnergyNode.create(EnergyNodeType.GENERATOR, GENERATOR_CORE_CAPACITY);
        api.energy().addNode(generator);
        pack.generatorCore = new GeneratorCoreLogic(generator);
        api.ticker().register(pack.generatorCore);
        pack.behaviors.add(pack.generatorCore);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.GENERATOR_CORE)
                                .energy(EnergyNodeType.GENERATOR, GENERATOR_CORE_CAPACITY)
                                .logic(ctx -> new GeneratorCoreLogic(requireEnergy(ctx)))
                                .build());

        EnergyNode sprinkler = EnergyNode.create(EnergyNodeType.CONSUMER, WATER_SPRINKLER_CAPACITY);
        api.energy().addNode(sprinkler);
        pack.waterSprinkler = new WaterSprinklerLogic(sprinkler);
        api.ticker().register(pack.waterSprinkler);
        pack.behaviors.add(pack.waterSprinkler);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.WATER_SPRINKLER)
                                .energy(EnergyNodeType.CONSUMER, WATER_SPRINKLER_CAPACITY)
                                .logic(ctx -> new WaterSprinklerLogic(requireEnergy(ctx)))
                                .build());

        pack.registerConsumer(
                api, Machines.AUTO_CRAFTING_TABLE, AUTO_CRAFTER_CAPACITY, AUTO_CRAFTER_ENERGY, 1);
        pack.registerConsumer(
                api, Machines.AUTO_ENHANCED_CRAFTING_TABLE, AUTO_CRAFTER_CAPACITY, AUTO_CRAFTER_ENERGY, 1);
        pack.registerRecipePull(
                api,
                Machines.AUTO_MAGIC_WORKBENCH,
                RecipeType.MAGIC_WORKBENCH,
                AUTO_CRAFTER_CAPACITY,
                AUTO_CRAFTER_ENERGY,
                1);
        pack.registerRecipePull(
                api,
                Machines.AUTO_ARMOR_FORGE,
                RecipeType.ARMOR_FORGE,
                AUTO_CRAFTER_CAPACITY,
                AUTO_CRAFTER_ENERGY,
                1);
        pack.registerRecipePull(
                api,
                Machines.AUTO_ANCIENT_ALTAR,
                RecipeType.ANCIENT_ALTAR,
                AUTO_CRAFTER_CAPACITY,
                AUTO_CRAFTER_ENERGY,
                1);
        pack.registerConsumer(api, Machines.TABLE_SAW, AUTO_CRAFTER_CAPACITY, AUTO_CRAFTER_ENERGY, 1);
        pack.registerConsumer(api, Machines.BACKPACK_LOADER, BACKPACK_CAPACITY, BACKPACK_ENERGY, 1);
        pack.registerConsumer(api, Machines.BACKPACK_UNLOADER, BACKPACK_CAPACITY, BACKPACK_ENERGY, 1);
        pack.registerConsumer(
                api, Machines.ADVANCED_AUTO_DISENCHANTER, DISENCHANTER_CAPACITY, DISENCHANTER_ENERGY, 1);
        pack.registerConsumer(
                api, Machines.DUST_RECYCLER, DUST_RECYCLER_CAPACITY, DUST_RECYCLER_ENERGY, 1);
        pack.registerConsumer(
                api, Machines.SMART_FACTORY, SMART_FACTORY_CAPACITY, SMART_FACTORY_ENERGY, 1);

        return pack;
    }

    private void registerConsumer(
            SlimefunApi api, SlimefunItemId id, long capacity, long energyPerTick, int ticksPerCycle) {
        String name = id.path();
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        ElectricConsumerLogic logic = new ElectricConsumerLogic(name, node, energyPerTick, ticksPerCycle);
        api.ticker().register(logic);
        consumers.put(name, logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx -> new ElectricConsumerLogic(name, requireEnergy(ctx), ept, tpc))
                                .build());
    }

    private void registerRecipePull(
            SlimefunApi api,
            SlimefunItemId id,
            RecipeType recipeType,
            long capacity,
            long energyPerTick,
            int ticksPerCycle) {
        String name = id.path();
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        // Offline/demo instance keyed at origin until a real placement spawns its own logic.
        MachineLocation offline = MachineLocation.of("overworld", 0, 64, 0);
        AutoRecipePullLogic logic =
                new AutoRecipePullLogic(
                        name,
                        node,
                        energyPerTick,
                        ticksPerCycle,
                        recipeType,
                        api.recipes(),
                        api.menus(),
                        offline);
        api.ticker().register(logic);
        recipePullers.put(name, logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        final RecipeType type = recipeType;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx -> new AutoRecipePullLogic(
                                        name,
                                        requireEnergy(ctx),
                                        ept,
                                        tpc,
                                        type,
                                        api.recipes(),
                                        api.menus(),
                                        ctx.location()))
                                .build());
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}
