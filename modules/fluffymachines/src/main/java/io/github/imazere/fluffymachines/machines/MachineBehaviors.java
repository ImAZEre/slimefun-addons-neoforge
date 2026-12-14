package io.github.imazere.fluffymachines.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.fluffymachines.items.UpstreamFluffyMachines;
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
    public static final long SUPERHEATED_FURNACE_CAPACITY = 16_384L;
    public static final long SUPERHEATED_FURNACE_ENERGY = 64L;

    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, FluffyMenuMachineLogic> menuMachines = new LinkedHashMap<>();
    private final Map<String, FluffyProcessorLogic> processors = new LinkedHashMap<>();
    private final Map<String, AutoRecipePullLogic> recipePullers = new LinkedHashMap<>();
    private ChargingBenchLogic chargingBench;
    private GeneratorCoreLogic generatorCore;
    private WaterSprinklerLogic waterSprinkler;
    private int nextPrototypeX;

    public ChargingBenchLogic chargingBench() {
        return chargingBench;
    }

    public GeneratorCoreLogic generatorCore() {
        return generatorCore;
    }

    public WaterSprinklerLogic waterSprinkler() {
        return waterSprinkler;
    }

    public FluffyMenuMachineLogic menuMachine(String name) {
        return menuMachines.get(name);
    }

    public FluffyProcessorLogic processor(String name) {
        return processors.get(name);
    }

    public AutoRecipePullLogic recipePuller(String name) {
        return recipePullers.get(name);
    }

    public Map<String, FluffyMenuMachineLogic> menuMachines() {
        return Collections.unmodifiableMap(menuMachines);
    }

    public Map<String, FluffyProcessorLogic> processors() {
        return Collections.unmodifiableMap(processors);
    }

    public Map<String, AutoRecipePullLogic> recipePullers() {
        return Collections.unmodifiableMap(recipePullers);
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        EnergyNode bench = EnergyNode.create(EnergyNodeType.CONSUMER, CHARGING_BENCH_CAPACITY);
        api.energy().addNode(bench);
        MachineLocation benchDemo = nextPrototype(pack);
        pack.chargingBench = new ChargingBenchLogic(bench, () -> api.menus().get(benchDemo));
        api.ticker().register(pack.chargingBench);
        pack.behaviors.add(pack.chargingBench);
        registerConsumerDef(api, Machines.CHARGING_BENCH, CHARGING_BENCH_CAPACITY);

        EnergyNode generator = EnergyNode.create(EnergyNodeType.GENERATOR, GENERATOR_CORE_CAPACITY);
        api.energy().addNode(generator);
        pack.generatorCore = new GeneratorCoreLogic(generator);
        api.ticker().register(pack.generatorCore);
        pack.behaviors.add(pack.generatorCore);
        registerGeneratorDef(api, Machines.GENERATOR_CORE, GENERATOR_CORE_CAPACITY, pack.generatorCore);

        EnergyNode sprinkler = EnergyNode.create(EnergyNodeType.CONSUMER, WATER_SPRINKLER_CAPACITY);
        api.energy().addNode(sprinkler);
        pack.waterSprinkler = new WaterSprinklerLogic(sprinkler);
        api.ticker().register(pack.waterSprinkler);
        pack.behaviors.add(pack.waterSprinkler);
        registerSprinklerDef(api, Machines.WATER_SPRINKLER, WATER_SPRINKLER_CAPACITY, pack.waterSprinkler);

        pack.addMenuMachine(
                api,
                Machines.DUST_FABRICATOR,
                DUST_FABRICATOR_CAPACITY,
                DustFabricatorLogic.ENERGY_PER_TICK,
                DustFabricatorLogic.TICKS_PER_FABRICATION,
                FluffyMachineRecipes.dustFabricatorRecipes(api.catalog()));
        pack.addMenuMachine(
                api,
                Machines.DUST_RECYCLER,
                DUST_RECYCLER_CAPACITY,
                DUST_RECYCLER_ENERGY,
                1,
                FluffyMachineRecipes.dustRecyclerRecipes(api.catalog()));
        pack.addMenuMachine(
                api,
                Machines.SMART_FACTORY,
                SMART_FACTORY_CAPACITY,
                SMART_FACTORY_ENERGY,
                1,
                FluffyMachineRecipes.smartFactoryRecipes(api.catalog()));
        pack.addMenuMachine(
                api,
                Machines.ADVANCED_AUTO_DISENCHANTER,
                DISENCHANTER_CAPACITY,
                DISENCHANTER_ENERGY,
                1,
                FluffyMachineRecipes.disenchanterRecipes(api.catalog()));
        pack.addMenuMachine(
                api,
                Machines.BACKPACK_LOADER,
                BACKPACK_CAPACITY,
                BACKPACK_ENERGY,
                1,
                FluffyMachineRecipes.backpackLoaderRecipes());
        pack.addMenuMachine(
                api,
                Machines.BACKPACK_UNLOADER,
                BACKPACK_CAPACITY,
                BACKPACK_ENERGY,
                1,
                FluffyMachineRecipes.backpackUnloaderRecipes());
        pack.addMenuMachine(
                api,
                Machines.SUPERHEATED_FURNACE,
                SUPERHEATED_FURNACE_CAPACITY,
                SUPERHEATED_FURNACE_ENERGY,
                2,
                FluffyMachineRecipes.superheatedFurnaceRecipes(api.catalog()));

        pack.addProcessor(
                api,
                UpstreamFluffyMachines.AUTO_CRAFTING_TABLE,
                AUTO_CRAFTER_CAPACITY,
                AUTO_CRAFTER_ENERGY,
                1,
                RecipeType.ENHANCED_CRAFTING_TABLE);
        pack.addProcessor(
                api,
                UpstreamFluffyMachines.AUTO_ENHANCED_CRAFTING_TABLE,
                AUTO_CRAFTER_CAPACITY,
                AUTO_CRAFTER_ENERGY,
                1,
                RecipeType.ENHANCED_CRAFTING_TABLE);
        pack.addProcessor(
                api,
                UpstreamFluffyMachines.AUTO_TABLE_SAW,
                AUTO_CRAFTER_CAPACITY,
                AUTO_CRAFTER_ENERGY,
                1,
                FluffyMachineRecipes.TABLE_SAW);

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

        return pack;
    }

    private void addMenuMachine(
            SlimefunApi api,
            SlimefunItemId id,
            long capacity,
            long energyPerTick,
            int ticksPerCycle,
            List<FluffyMachineRecipe> recipes) {
        String name = id.path();
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        FluffyMenuMachineLogic logic =
                new FluffyMenuMachineLogic(
                        name, node, energyPerTick, ticksPerCycle, recipes, () -> api.menus().get(demo));
        api.ticker().register(logic);
        menuMachines.put(name, logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        final List<FluffyMachineRecipe> recipeList = recipes;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx ->
                                        new FluffyMenuMachineLogic(
                                                name,
                                                requireEnergy(ctx),
                                                ept,
                                                tpc,
                                                recipeList,
                                                () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addProcessor(
            SlimefunApi api,
            SlimefunItemId id,
            long capacity,
            long energyPerTick,
            int ticksPerCycle,
            RecipeType recipeType) {
        String name = id.path();
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        FluffyProcessorLogic logic =
                new FluffyProcessorLogic(
                        name,
                        node,
                        energyPerTick,
                        ticksPerCycle,
                        api.recipes(),
                        recipeType,
                        () -> api.menus().get(demo));
        api.ticker().register(logic);
        processors.put(name, logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        final RecipeType type = recipeType;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx ->
                                        new FluffyProcessorLogic(
                                                name,
                                                requireEnergy(ctx),
                                                ept,
                                                tpc,
                                                api.recipes(),
                                                type,
                                                () -> api.menus().get(ctx.location())))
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
        MachineLocation offline = nextPrototype();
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

    private static void registerConsumerDef(SlimefunApi api, SlimefunItemId id, long capacity) {
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx ->
                                        new ChargingBenchLogic(
                                                requireEnergy(ctx), () -> api.menus().get(ctx.location())))
                                .build());
    }

    private static void registerGeneratorDef(
            SlimefunApi api, SlimefunItemId id, long capacity, GeneratorCoreLogic prototype) {
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> new GeneratorCoreLogic(requireEnergy(ctx)))
                                .build());
    }

    private static void registerSprinklerDef(
            SlimefunApi api, SlimefunItemId id, long capacity, WaterSprinklerLogic prototype) {
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx -> new WaterSprinklerLogic(requireEnergy(ctx)))
                                .build());
    }

    private MachineLocation nextPrototype() {
        return MachineLocation.of("fluffymachines:prototype", nextPrototypeX++, 64, 0);
    }

    private static MachineLocation nextPrototype(MachineBehaviors pack) {
        return pack.nextPrototype();
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}