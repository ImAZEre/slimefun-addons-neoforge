package io.github.imazere.galactifun.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.fluid.FluidTank;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Wires Galactifun machine logics into the core ticker + energy network, and registers
 * {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    public static final long CIRCUIT_PRESS_CAPACITY = 8_000L;
    public static final long OXYGEN_COLLECTOR_CAPACITY = 6_000L;
    public static final long DIAMOND_ANVIL_CAPACITY = 32_768L;
    public static final long ATMOSPHERIC_HARVESTER_CAPACITY = 512L;
    public static final long CHEMICAL_REACTOR_CAPACITY = 512L;
    public static final long ELECTROLYZER_CAPACITY = 512L;
    public static final long FUSION_REACTOR_CAPACITY = 65_536L;
    public static final long ASSEMBLY_CAPACITY = 16_384L;
    public static final long AREA_MACHINE_CAPACITY = 4_096L;

    private final List<Object> behaviors = new ArrayList<>();
    private GalAtmosphericHarvesterLogic atmosphericHarvester;
    private GalOxygenFillerLogic oxygenFiller;
    private GalSpaceSuitUpgraderLogic suitUpgrader;
    private final Map<String, GalRecipeMachineLogic> recipeMachines = new LinkedHashMap<>();
    private final Map<String, GalMenuMachineLogic> menuMachines = new LinkedHashMap<>();
    private final Map<String, GalAreaProtectionLogic> areaMachines = new LinkedHashMap<>();
    private final Map<String, GeneratorLogic> generators = new LinkedHashMap<>();
    private GalFusionReactorLogic fusionReactor;

    private OxygenCollectorLogic oxygenCollector;
    private int prototypeX;

    public OxygenCollectorLogic oxygenCollector() {
        return oxygenCollector;
    }

    public GalRecipeMachineLogic recipeMachine(String key) {
        return recipeMachines.get(key);
    }

    public GalMenuMachineLogic menuMachine(String key) {
        return menuMachines.get(key);
    }

    public GalAreaProtectionLogic areaMachine(String key) {
        return areaMachines.get(key);
    }

    public GeneratorLogic generator(String key) {
        return generators.get(key);
    }

    public GalFusionReactorLogic fusionReactor() {
        return fusionReactor;
    }

    public GalAtmosphericHarvesterLogic atmosphericHarvester() {
        return atmosphericHarvester;
    }

    public GalOxygenFillerLogic oxygenFiller() {
        return oxygenFiller;
    }

    public GalSpaceSuitUpgraderLogic suitUpgrader() {
        return suitUpgrader;
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();
        RecipeRegistry recipes = api.recipes();

        pack.addOxygenCollector(api, recipes);
        pack.addRecipeMachine(
                api,
                Machines.CIRCUIT_PRESS,
                CIRCUIT_PRESS_CAPACITY,
                64L,
                20,
                recipes,
                Machines.CIRCUIT_PRESS_TYPE);
        pack.addRecipeMachine(
                api,
                Machines.DIAMOND_ANVIL,
                DIAMOND_ANVIL_CAPACITY,
                512L,
                40,
                recipes,
                Machines.DIAMOND_ANVIL_TYPE);
        pack.addRecipeMachine(
                api,
                Machines.ASSEMBLY_TABLE,
                ASSEMBLY_CAPACITY,
                128L,
                30,
                recipes,
                Machines.ASSEMBLY_TABLE_TYPE);
        pack.addAtmosphericHarvester(api);
        pack.addRecipeMachine(
                api,
                Machines.CHEMICAL_REACTOR,
                CHEMICAL_REACTOR_CAPACITY,
                64L,
                25,
                recipes,
                Machines.CHEMICAL_REACTOR_TYPE);
        pack.addOxygenFiller(api, recipes);

        pack.addMenuMachine(
                api,
                Machines.ELECTROLYZER,
                ELECTROLYZER_CAPACITY,
                128L,
                10,
                GalMachineRecipes.electrolyzerRecipes(api.catalog()));
        pack.addMenuMachine(
                api,
                Machines.TECHNOLOGICAL_SALVAGER,
                DIAMOND_ANVIL_CAPACITY,
                256L,
                15,
                GalMachineRecipes.salvagerRecipes(api.catalog()));

        pack.addAreaMachine(api, Machines.COOLING_UNIT_1, "cooling_unit_1", 512L, 1, 1024L);
        pack.addAreaMachine(api, Machines.COOLING_UNIT_2, "cooling_unit_2", 1024L, 1, 2048L);
        pack.addAreaMachine(api, Machines.COOLING_UNIT_3, "cooling_unit_3", 1536L, 1, 3072L);
        pack.addAreaMachine(api, Machines.SPACE_HEATER_1, "space_heater_1", 256L, 1, 512L);
        pack.addAreaMachine(api, Machines.SPACE_HEATER_2, "space_heater_2", 512L, 1, 1024L);
        pack.addAreaMachine(api, Machines.SPACE_HEATER_3, "space_heater_3", 768L, 1, 1536L);
        pack.addAreaMachine(api, Machines.ION_DISPERSER_1, "ion_disperser_1", 256L, 1, 512L);
        pack.addAreaMachine(api, Machines.ION_DISPERSER_2, "ion_disperser_2", 512L, 1, 1024L);
        pack.addAreaMachine(api, Machines.OXYGEN_SEALER, "oxygen_sealer", 64L, 1, 256L);
        pack.addIdle(api, Machines.SUPER_FAN);
        pack.addIdle(api, Machines.LANDING_HATCH);
        pack.addIdle(api, Machines.OBSERVATORY);
        pack.addIdle(api, Machines.PLANETARY_ANALYZER);
        pack.addForcefield(api);
        pack.addSuitUpgrader(api);
        pack.addAutomaticDoor(api);

        pack.addFusionReactor(api);

        return pack;
    }

    private void addAtmosphericHarvester(SlimefunApi api) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, ATMOSPHERIC_HARVESTER_CAPACITY);
        api.energy().addNode(node);
        MachineLocation demo = MachineLocation.of("galactifun:mars@2,64,0");
        atmosphericHarvester =
                new GalAtmosphericHarvesterLogic(node, demo, () -> api.menus().get(demo));
        api.ticker().register(atmosphericHarvester);
        behaviors.add(atmosphericHarvester);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.ATMOSPHERIC_HARVESTER)
                                .energy(EnergyNodeType.CONSUMER, ATMOSPHERIC_HARVESTER_CAPACITY)
                                .logic(
                                        ctx ->
                                                new GalAtmosphericHarvesterLogic(
                                                        requireEnergy(ctx),
                                                        ctx.location(),
                                                        () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addOxygenFiller(SlimefunApi api, RecipeRegistry recipes) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, OXYGEN_COLLECTOR_CAPACITY);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        oxygenFiller = new GalOxygenFillerLogic(node, () -> api.menus().get(demo));
        api.ticker().register(oxygenFiller);
        behaviors.add(oxygenFiller);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.OXYGEN_FILLER)
                                .energy(EnergyNodeType.CONSUMER, OXYGEN_COLLECTOR_CAPACITY)
                                .logic(
                                        ctx ->
                                                new GalOxygenFillerLogic(
                                                        requireEnergy(ctx),
                                                        () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addOxygenCollector(SlimefunApi api, RecipeRegistry recipes) {
        EnergyNode energy = EnergyNode.create(EnergyNodeType.CONSUMER, OXYGEN_COLLECTOR_CAPACITY);
        api.energy().addNode(energy);
        FluidTank tank =
                api.fluids()
                        .addTank(
                                FluidTank.create(
                                        OxygenCollectorLogic.TANK_CAPACITY_MB,
                                        OxygenCollectorLogic.OXYGEN_FLUID_ID));
        MachineLocation demo = nextPrototype();
        oxygenCollector = new OxygenCollectorLogic(energy, tank);
        GalRecipeMachineLogic canisterCraft =
                new GalRecipeMachineLogic(
                        Machines.OXYGEN_COLLECTOR.path(),
                        energy,
                        0L,
                        1,
                        recipes,
                        Machines.OXYGEN_COLLECTOR_TYPE,
                        () -> api.menus().get(demo));
        api.ticker().register(oxygenCollector);
        api.ticker().register(canisterCraft);
        recipeMachines.put(Machines.OXYGEN_COLLECTOR.path(), canisterCraft);
        behaviors.add(oxygenCollector);
        behaviors.add(canisterCraft);

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.OXYGEN_COLLECTOR)
                                .energy(EnergyNodeType.CONSUMER, OXYGEN_COLLECTOR_CAPACITY)
                                .fluidTank(
                                        OxygenCollectorLogic.TANK_CAPACITY_MB,
                                        OxygenCollectorLogic.OXYGEN_FLUID_ID)
                                .logic(
                                        ctx -> {
                                            EnergyNode node = requireEnergy(ctx);
                                            FluidTank placedTank = ctx.requireFluidTank();
                                            OxygenCollectorLogic fluidLogic =
                                                    new OxygenCollectorLogic(node, placedTank);
                                            GalRecipeMachineLogic canisterLogic =
                                                    new GalRecipeMachineLogic(
                                                            Machines.OXYGEN_COLLECTOR.path(),
                                                            node,
                                                            0L,
                                                            1,
                                                            recipes,
                                                            Machines.OXYGEN_COLLECTOR_TYPE,
                                                            () -> api.menus().get(ctx.location()));
                                            return new OxygenCollectorCompositeLogic(fluidLogic, canisterLogic);
                                        })
                                .build());
    }

    private void addRecipeMachine(
            SlimefunApi api,
            SlimefunItemId id,
            long capacity,
            long energyPerTick,
            int ticksPerCycle,
            RecipeRegistry recipes,
            RecipeType recipeType) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        GalRecipeMachineLogic logic =
                new GalRecipeMachineLogic(
                        id.path(),
                        node,
                        energyPerTick,
                        ticksPerCycle,
                        recipes,
                        recipeType,
                        () -> api.menus().get(demo));
        api.ticker().register(logic);
        recipeMachines.put(id.path(), logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        final RecipeType type = recipeType;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx ->
                                                new GalRecipeMachineLogic(
                                                        id.path(),
                                                        requireEnergy(ctx),
                                                        ept,
                                                        tpc,
                                                        recipes,
                                                        type,
                                                        () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addMenuMachine(
            SlimefunApi api,
            SlimefunItemId id,
            long capacity,
            long energyPerTick,
            int ticksPerCycle,
            List<GalMachineRecipe> recipeList) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        GalMenuMachineLogic logic =
                new GalMenuMachineLogic(
                        id.path(),
                        node,
                        energyPerTick,
                        ticksPerCycle,
                        recipeList,
                        () -> api.menus().get(demo));
        api.ticker().register(logic);
        menuMachines.put(id.path(), logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        final List<GalMachineRecipe> recipesCopy = recipeList;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx ->
                                                new GalMenuMachineLogic(
                                                        id.path(),
                                                        requireEnergy(ctx),
                                                        ept,
                                                        tpc,
                                                        recipesCopy,
                                                        () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addSuitUpgrader(SlimefunApi api) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, GalSpaceSuitUpgraderLogic.CAPACITY);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        suitUpgrader =
                new GalSpaceSuitUpgraderLogic(
                        node,
                        () -> api.menus().get(demo),
                        demo,
                        GalSpaceSuitUpgraderLogic.ENERGY_INTERVAL);
        api.ticker().register(suitUpgrader);
        behaviors.add(suitUpgrader);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.SPACE_SUIT_UPGRADER)
                                .energy(EnergyNodeType.CONSUMER, GalSpaceSuitUpgraderLogic.CAPACITY)
                                .logic(
                                        ctx ->
                                                new GalSpaceSuitUpgraderLogic(
                                                        requireEnergy(ctx),
                                                        () -> api.menus().get(ctx.location()),
                                                        ctx.location(),
                                                        GalSpaceSuitUpgraderLogic.ENERGY_INTERVAL))
                                .build());
    }

    private void addAutomaticDoor(SlimefunApi api) {
        MachineLocation demo = nextPrototype();
        GalAutomaticDoorLogic logic = new GalAutomaticDoorLogic(demo, () -> api.menus().get(demo));
        api.ticker().register(logic);
        behaviors.add(logic);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.AUTOMATIC_DOOR)
                                .logic(
                                        ctx ->
                                                new GalAutomaticDoorLogic(
                                                        ctx.location(),
                                                        () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addAreaMachine(
            SlimefunApi api, SlimefunItemId id, String key, long energyPerTick, int ticksPerCycle, long capacity) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        GalAreaProtectionLogic logic =
                new GalAreaProtectionLogic(
                        key, node, energyPerTick, ticksPerCycle, GalAreaProtectionLogic.ENERGY_INTERVAL);
        api.ticker().register(logic);
        areaMachines.put(key, logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        final long cap = capacity;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, cap)
                                .logic(
                                        ctx ->
                                                new GalAreaProtectionLogic(
                                                        key,
                                                        requireEnergy(ctx),
                                                        ept,
                                                        tpc,
                                                        GalAreaProtectionLogic.ENERGY_INTERVAL))
                                .build());
    }

    private void addIdle(SlimefunApi api, SlimefunItemId id) {
        api.machineDefinitions()
                .register(MachineDefinition.builder(id).logic(ctx -> new GalIdleLogic()).build());
    }

    private void addForcefield(SlimefunApi api) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, GalForcefieldLogic.CAPACITY);
        api.energy().addNode(node);
        GalForcefieldLogic logic = new GalForcefieldLogic(node);
        api.ticker().register(logic);
        behaviors.add(logic);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.ENVIRONMENTAL_FORCEFIELD_GENERATOR)
                                .energy(EnergyNodeType.CONSUMER, GalForcefieldLogic.CAPACITY)
                                .logic(ctx -> new GalForcefieldLogic(requireEnergy(ctx)))
                                .build());
    }

    private void addFusionReactor(SlimefunApi api) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, FUSION_REACTOR_CAPACITY);
        api.energy().addNode(node);
        fusionReactor = new GalFusionReactorLogic(node);
        api.ticker().register(fusionReactor);
        behaviors.add(fusionReactor);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.FUSION_REACTOR)
                                .energy(EnergyNodeType.GENERATOR, FUSION_REACTOR_CAPACITY)
                                .logic(ctx -> new GalFusionReactorLogic(requireEnergy(ctx)))
                                .build());
    }

    private void addGenerator(
            SlimefunApi api, SlimefunItemId id, String key, long capacity, long energyPerTick) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        GeneratorLogic logic = new GeneratorLogic(node, energyPerTick);
        api.ticker().register(logic);
        generators.put(key, logic);
        behaviors.add(logic);

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> new GeneratorLogic(requireEnergy(ctx), energyPerTick))
                                .build());
    }

    private MachineLocation nextPrototype() {
        return MachineLocation.of("galactifun:prototype", prototypeX++, 64, 0);
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}