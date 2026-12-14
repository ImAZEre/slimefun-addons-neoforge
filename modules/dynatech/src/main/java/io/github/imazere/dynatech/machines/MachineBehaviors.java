package io.github.imazere.dynatech.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.dynatech.items.UpstreamDynaResidual;
import io.github.imazere.dynatech.network.DynaWirelessWiring;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.network.NetworkChannelType;
import io.github.imazere.slimefun.api.network.WirelessEndpoint;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Wires DynaTech generators and consumers into the core ticker + energy network, and registers
 * {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    public static final long WATER_MILL_CAPACITY = 5_000L;
    public static final long WIND_MILL_CAPACITY = 5_000L;
    public static final long HYDRO_TURBINE_CAPACITY = 16_000L;
    public static final long WIND_MILL_2_CAPACITY = 16_000L;
    public static final long EGG_MILL_CAPACITY = 5_000L;
    public static final long EGG_MILL_2_CAPACITY = 16_000L;
    public static final long CHIPPING_CAPACITY = 2_560L;
    public static final long CULINARY_CAPACITY = 2_560L;
    public static final long STARDUST_CAPACITY = 32_676L;
    public static final long GROWTH_CHAMBER_CAPACITY = 8_000L;
    public static final long GROWTH_CHAMBER_MK2_CAPACITY = 12_000L;
    public static final long MACHINE_CAPACITY = 8_192L;

    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, GeneratorLogic> generators = new LinkedHashMap<>();
    private final Map<String, FuelGeneratorLogic> fuelGenerators = new LinkedHashMap<>();
    private final Map<String, EggMillLogic> eggMills = new LinkedHashMap<>();
    private final Map<String, RecipeMachineLogic> recipeMachines = new LinkedHashMap<>();
    private OrechidLogic orechid;
    private final Map<String, GrowthChamberLogic> growthChambers = new LinkedHashMap<>();
    private final Map<String, MaterialHiveLogic> hives = new LinkedHashMap<>();
    private final Map<String, AreaEffectLogic> areaEffects = new LinkedHashMap<>();
    private final Map<String, BandaidManagerLogic> bandaids = new LinkedHashMap<>();
    private final Map<String, ConsumerLogic> consumers = new LinkedHashMap<>();

    private WaterMillLogic waterMill;
    private WindMillLogic windMill;
    private HydroTurbineLogic hydroTurbine;
    private WirelessChargerLogic wirelessCharger;
    private WirelessTickLogic wirelessTick;

    private final Map<String, MachineLocation> prototypeLocations = new LinkedHashMap<>();
    private int nextPrototypeX;
    private WorldEnvironmentView prototypeEnvironment =
            new StaticWorldEnvironmentView("minecraft:overworld");

    public WaterMillLogic waterMill() {
        return waterMill;
    }

    public WindMillLogic windMill() {
        return windMill;
    }

    public HydroTurbineLogic hydroTurbine() {
        return hydroTurbine;
    }

    public GrowthChamberLogic growthChamber() {
        return growthChambers.get("growth_chamber");
    }

    public GrowthChamberLogic growthChamberMk2() {
        return growthChambers.get("growth_chamber_mk2");
    }

    public GeneratorLogic generator(String key) {
        return generators.get(key);
    }

    public FuelGeneratorLogic fuelGenerator(String key) {
        return fuelGenerators.get(key);
    }

    public EggMillLogic eggMill(String key) {
        return eggMills.get(key);
    }

    public RecipeMachineLogic recipeMachine(String key) {
        return recipeMachines.get(key);
    }

    public OrechidLogic orechid() {
        return orechid;
    }

    public ConsumerLogic consumer(String key) {
        return consumers.get(key);
    }

    public Map<String, FuelGeneratorLogic> fuelGenerators() {
        return Collections.unmodifiableMap(fuelGenerators);
    }

    public Map<String, EggMillLogic> eggMills() {
        return Collections.unmodifiableMap(eggMills);
    }

    public Map<String, GrowthChamberLogic> growthChambers() {
        return Collections.unmodifiableMap(growthChambers);
    }

    public Map<String, RecipeMachineLogic> recipeMachines() {
        return Collections.unmodifiableMap(recipeMachines);
    }

    public Map<String, GeneratorLogic> generators() {
        return Collections.unmodifiableMap(generators);
    }

    public Map<String, ConsumerLogic> consumers() {
        return Collections.unmodifiableMap(consumers);
    }

    public WirelessChargerLogic wirelessCharger() {
        return wirelessCharger;
    }

    public WirelessTickLogic wirelessTick() {
        return wirelessTick;
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api, DynaWirelessWiring wiring) {
        MachineBehaviors pack = new MachineBehaviors();

        EnergyNode water = EnergyNode.create(EnergyNodeType.GENERATOR, WATER_MILL_CAPACITY);
        api.energy().addNode(water);
        pack.waterMill = new WaterMillLogic(water);
        api.ticker().register(pack.waterMill);
        pack.behaviors.add(pack.waterMill);
        registerEnvMill(api, pack, Machines.WATER_MILL, WATER_MILL_CAPACITY, EnvironmentAwareMillLogic.Mode.WATER, WaterMillLogic.ENERGY_PER_TICK);

        EnergyNode wind = EnergyNode.create(EnergyNodeType.GENERATOR, WIND_MILL_CAPACITY);
        api.energy().addNode(wind);
        pack.windMill = new WindMillLogic(wind);
        api.ticker().register(pack.windMill);
        pack.behaviors.add(pack.windMill);
        registerEnvMill(api, pack, Machines.WIND_MILL, WIND_MILL_CAPACITY, EnvironmentAwareMillLogic.Mode.WIND, WindMillLogic.ENERGY_PER_TICK);

        EnergyNode hydro = EnergyNode.create(EnergyNodeType.GENERATOR, HYDRO_TURBINE_CAPACITY);
        api.energy().addNode(hydro);
        pack.hydroTurbine = new HydroTurbineLogic(hydro);
        api.ticker().register(pack.hydroTurbine);
        pack.behaviors.add(pack.hydroTurbine);
        registerEnvMill(api, pack, Machines.HYDRO_TURBINE, HYDRO_TURBINE_CAPACITY, EnvironmentAwareMillLogic.Mode.HYDRO, HydroTurbineLogic.ENERGY_PER_TICK);

        pack.addEnvGenerator(api, Machines.WIND_MILL_2, WIND_MILL_2_CAPACITY, 64L, EnvironmentAwareMillLogic.Mode.WIND);
        pack.addEggMill(api, Machines.EGG_MILL, EGG_MILL_CAPACITY, 16L, true);
        pack.addEggMill(api, Machines.EGG_MILL_2, EGG_MILL_2_CAPACITY, 64L, false);

        pack.addFuelGenerator(api, Machines.CULINARY_GENERATOR, CULINARY_CAPACITY, 16L, FuelGeneratorLogic::culinary);
        pack.addFuelGenerator(api, Machines.CHIPPING_GENERATOR, CHIPPING_CAPACITY, 8L, FuelGeneratorLogic::chipping);
        pack.addFuelGenerator(api, Machines.STARDUST_REACTOR, STARDUST_CAPACITY, 1024L, FuelGeneratorLogic::stardust);

        pack.addGrowth(
                api,
                Machines.GROWTH_CHAMBER,
                GROWTH_CHAMBER_CAPACITY,
                (node, a, menu) -> GrowthChamberLogic.mk1(node, a.recipes(), menu));
        pack.addGrowth(
                api,
                Machines.GROWTH_CHAMBER_MK2,
                GROWTH_CHAMBER_MK2_CAPACITY,
                (node, a, menu) -> GrowthChamberLogic.mk2(node, a.recipes(), menu));
        pack.addGrowth(
                api,
                Machines.GROWTH_CHAMBER_OCEAN,
                GROWTH_CHAMBER_CAPACITY,
                (node, a, menu) -> GrowthChamberLogic.mk1Ocean(node, a.recipes(), menu));
        pack.addGrowth(
                api,
                Machines.GROWTH_CHAMBER_NETHER,
                GROWTH_CHAMBER_CAPACITY,
                (node, a, menu) -> GrowthChamberLogic.mk1Nether(node, a.recipes(), menu));
        pack.addGrowth(
                api,
                Machines.GROWTH_CHAMBER_END,
                GROWTH_CHAMBER_CAPACITY,
                (node, a, menu) -> GrowthChamberLogic.mk1End(node, a.recipes(), menu));
        pack.addGrowth(
                api,
                Machines.GROWTH_CHAMBER_MK2_OCEAN,
                GROWTH_CHAMBER_MK2_CAPACITY,
                (node, a, menu) -> GrowthChamberLogic.mk2Ocean(node, a.recipes(), menu));
        pack.addGrowth(
                api,
                Machines.GROWTH_CHAMBER_MK2_NETHER,
                GROWTH_CHAMBER_MK2_CAPACITY,
                (node, a, menu) -> GrowthChamberLogic.mk2Nether(node, a.recipes(), menu));
        pack.addGrowth(
                api,
                Machines.GROWTH_CHAMBER_MK2_END,
                GROWTH_CHAMBER_MK2_CAPACITY,
                (node, a, menu) -> GrowthChamberLogic.mk2End(node, a.recipes(), menu));

        pack.addHive(api, Machines.MATERIAL_HIVE, MACHINE_CAPACITY, 64L);
        pack.addRecipeMachine(api, Machines.COAL_COKE_OVEN, 1_024L, 16L, 20, RecipeMachineLogic.COKE_OVEN);
        pack.addRecipeMachine(api, Machines.AUTO_KITCHEN, 1_024L, 16L, 20, RecipeMachineLogic.AUTO_KITCHEN);
        pack.addRecipeMachine(api, Machines.KITCHEN_AUTO_CRAFTER, 1_024L, 32L, 20, RecipeMachineLogic.KITCHEN_CRAFTER);
        pack.addOrechid(api, Machines.ORECHID, 16_384L, 64L);
        pack.addRecipeMachine(api, Machines.PETAL_APOTHECARY, 512L, 8L, 20, RecipeMachineLogic.PETAL_APOTHECARY);
        pack.addRecipeMachine(api, Machines.SEED_PLUCKER, 1_024L, 16L, 20, RecipeMachineLogic.SEED_PLUCKER);

        pack.addAreaEffect(api, Machines.WEATHER_CONTROLLER, 512L, 32L, 40, AreaEffectLogic.Kind.WEATHER, 4, 1);
        pack.addAreaEffect(api, Machines.ANTIGRAVITY_BUBBLE, 1_024L, 32L, 10, AreaEffectLogic.Kind.ANTIGRAVITY, -1, 16);
        pack.addAreaEffect(api, Machines.POTION_SPRINKLER, 512L, 16L, 20, AreaEffectLogic.Kind.POTION_SPRINKLER, -1, 12);
        pack.addAreaEffect(api, Machines.BARBED_WIRE, 256L, 8L, 10, AreaEffectLogic.Kind.BARBED_WIRE, -1, 9);
        pack.addAreaEffect(api, Machines.EXTERNAL_HEATER, 2_048L, 32L, 10, AreaEffectLogic.Kind.EXTERNAL_HEATER, -1, 5);

        pack.addBandaid(api, Machines.BANDAID_MANAGER, 1_024L, 16L, 20);
        pack.addWirelessCharger(api, wiring, Machines.WIRELESS_CHARGER, 1_024L, 16L, 10);

        pack.wirelessTick = new WirelessTickLogic(wiring, 64L);
        api.ticker().register(pack.wirelessTick);
        pack.behaviors.add(pack.wirelessTick);

        return pack;
    }

    @FunctionalInterface
    private interface GrowthFactory {
        GrowthChamberLogic create(EnergyNode energy, SlimefunApi api, java.util.function.Supplier<Optional<BlockMenu>> menu);
    }

    @FunctionalInterface
    private interface FuelFactory {
        FuelGeneratorLogic create(EnergyNode energy, java.util.function.Supplier<Optional<BlockMenu>> menu);
    }

    private void addFuelGenerator(
            SlimefunApi api,
            SlimefunItemId id,
            long capacity,
            long energyPerTick,
            FuelFactory factory) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        FuelGeneratorLogic logic = factory.create(node, () -> api.menus().get(demo));
        api.ticker().register(logic);
        fuelGenerators.put(id.path(), logic);
        behaviors.add(logic);

        final FuelFactory fact = factory;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx ->
                                        fact.create(requireEnergy(ctx), () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addEggMill(
            SlimefunApi api, SlimefunItemId id, long capacity, long ept, boolean mk1) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        EggMillLogic logic =
                mk1
                        ? EggMillLogic.mk1(node, eggSupplier(api, demo, this::prototypeEnvironment))
                        : EggMillLogic.mk2(node, eggSupplier(api, demo, this::prototypeEnvironment));
        api.ticker().register(logic);
        eggMills.put(id.path(), logic);
        behaviors.add(logic);

        final boolean tierMk1 = mk1;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx ->
                                        tierMk1
                                                ? EggMillLogic.mk1(
                                                        requireEnergy(ctx),
                                                        eggSupplier(
                                                                api,
                                                                ctx.location(),
                                                                () ->
                                                                        ctx.environment()
                                                                                .orElse(
                                                                                        new StaticWorldEnvironmentView(
                                                                                                "minecraft:overworld"))))
                                                : EggMillLogic.mk2(
                                                        requireEnergy(ctx),
                                                        eggSupplier(
                                                                api,
                                                                ctx.location(),
                                                                () ->
                                                                        ctx.environment()
                                                                                .orElse(
                                                                                        new StaticWorldEnvironmentView(
                                                                                                "minecraft:overworld")))))
                                .build());
    }

    private void addGrowth(
            SlimefunApi api,
            SlimefunItemId id,
            long capacity,
            GrowthFactory factory) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        GrowthChamberLogic logic = factory.create(node, api, () -> api.menus().get(demo));
        api.ticker().register(logic);
        growthChambers.put(id.path(), logic);
        behaviors.add(logic);

        final GrowthFactory fact = factory;
        final long cap = capacity;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, cap)
                                .logic(ctx ->
                                        fact.create(requireEnergy(ctx), api, () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addHive(SlimefunApi api, SlimefunItemId id, long capacity, long ept) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        MaterialHiveLogic logic = new MaterialHiveLogic(node, ept, () -> api.menus().get(demo));
        api.ticker().register(logic);
        hives.put(id.path(), logic);
        behaviors.add(logic);

        final long perTick = ept;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx ->
                                        new MaterialHiveLogic(
                                                requireEnergy(ctx), perTick, () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addRecipeMachine(
            SlimefunApi api,
            SlimefunItemId id,
            long capacity,
            long ept,
            int tpc,
            io.github.imazere.slimefun.api.recipe.RecipeType recipeType) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        RecipeMachineLogic logic =
                new RecipeMachineLogic(
                        id.path(),
                        node,
                        ept,
                        tpc,
                        api.recipes(),
                        recipeType,
                        () -> api.menus().get(demo));
        api.ticker().register(logic);
        recipeMachines.put(id.path(), logic);
        behaviors.add(logic);

        final long energyPerTick = ept;
        final int ticksPerCycle = tpc;
        final io.github.imazere.slimefun.api.recipe.RecipeType type = recipeType;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx ->
                                        new RecipeMachineLogic(
                                                id.path(),
                                                requireEnergy(ctx),
                                                energyPerTick,
                                                ticksPerCycle,
                                                api.recipes(),
                                                type,
                                                () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addOrechid(SlimefunApi api, SlimefunItemId id, long capacity, long energyPerMutation) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        int ox = demo.x().orElse(0);
        int oy = demo.y().orElse(64);
        int oz = demo.z().orElse(0);
        if (prototypeEnvironment instanceof StaticWorldEnvironmentView staticWorld) {
            staticWorld.setBlockId(ox + 1, oy, oz, "minecraft:stone");
        }
        orechid =
                new OrechidLogic(
                        node,
                        energyPerMutation,
                        10,
                        api.recipes(),
                        () -> demo,
                        this::prototypeEnvironment);
        api.ticker().register(orechid);
        behaviors.add(orechid);

        final long cost = energyPerMutation;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx ->
                                                new OrechidLogic(
                                                        requireEnergy(ctx),
                                                        cost,
                                                        10,
                                                        api.recipes(),
                                                        ctx::location,
                                                        () ->
                                                                ctx.environment()
                                                                        .orElse(
                                                                                new StaticWorldEnvironmentView(
                                                                                        "minecraft:overworld"))))
                                .build());
    }

    private WorldEnvironmentView prototypeEnvironment() {
        return prototypeEnvironment;
    }

    private void addAreaEffect(
            SlimefunApi api,
            SlimefunItemId id,
            long capacity,
            long ept,
            int tpc,
            AreaEffectLogic.Kind kind,
            int weatherSlot,
            int radius) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        api.menus().create(demo, id);
        AreaEffectLogic logic =
                new AreaEffectLogic(
                        id.path(),
                        kind,
                        node,
                        ept,
                        tpc,
                        () -> api.menus().get(demo),
                        () -> prototypeEnvironment,
                        () -> demo,
                        weatherSlot,
                        radius);
        api.ticker().register(logic);
        areaEffects.put(id.path(), logic);
        behaviors.add(logic);
        if (kind == AreaEffectLogic.Kind.POTION_SPRINKLER) {
            api.menus()
                    .get(demo)
                    .ifPresent(
                            blockMenu ->
                                    blockMenu.set(
                                            13, LogicalItemStack.ofVanilla("minecraft:potion", 1)));
        }

        final AreaEffectLogic.Kind effectKind = kind;
        final int slot = weatherSlot;
        final int effectRadius = radius;
        final long perTick = ept;
        final int cycle = tpc;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx ->
                                        new AreaEffectLogic(
                                                id.path(),
                                                effectKind,
                                                requireEnergy(ctx),
                                                perTick,
                                                cycle,
                                                () -> api.menus().get(ctx.location()),
                                                () ->
                                                        ctx.environment()
                                                                .orElse(new StaticWorldEnvironmentView("minecraft:overworld")),
                                                ctx::location,
                                                slot,
                                                effectRadius))
                                .build());
    }

    private void addBandaid(SlimefunApi api, SlimefunItemId id, long capacity, long ept, int tpc) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        BandaidManagerLogic logic =
                new BandaidManagerLogic(node, ept, tpc, () -> api.menus().get(demo));
        api.ticker().register(logic);
        bandaids.put(id.path(), logic);
        behaviors.add(logic);

        final long perTick = ept;
        final int cycle = tpc;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx ->
                                        new BandaidManagerLogic(
                                                requireEnergy(ctx),
                                                perTick,
                                                cycle,
                                                () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addWirelessCharger(
            SlimefunApi api,
            DynaWirelessWiring wiring,
            SlimefunItemId id,
            long capacity,
            long ept,
            int tpc) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        wirelessCharger =
                new WirelessChargerLogic(node, ept, tpc, wiring, () -> demo);
        api.ticker().register(wirelessCharger);
        behaviors.add(wirelessCharger);

        final long perTick = ept;
        final int cycle = tpc;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .wireless(NetworkChannelType.ENERGY, WirelessEndpoint.Role.BIDIRECTIONAL)
                                .logic(ctx ->
                                        new WirelessChargerLogic(
                                                requireEnergy(ctx), perTick, cycle, wiring, ctx::location))
                                .build());
    }

    private void addEnvGenerator(
            SlimefunApi api,
            SlimefunItemId id,
            long capacity,
            long energyPerTick,
            EnvironmentAwareMillLogic.Mode mode) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        GeneratorLogic logic = new GeneratorLogic(node, energyPerTick);
        api.ticker().register(logic);
        generators.put(id.path(), logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final EnvironmentAwareMillLogic.Mode millMode = mode;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> envMill(ctx, millMode, ept))
                                .build());
    }

    private static void registerEnvMill(
            SlimefunApi api,
            MachineBehaviors pack,
            SlimefunItemId id,
            long capacity,
            EnvironmentAwareMillLogic.Mode mode,
            long baseEnergy) {
        final long cap = capacity;
        final EnvironmentAwareMillLogic.Mode millMode = mode;
        final long ept = baseEnergy;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, cap)
                                .logic(ctx -> envMill(ctx, millMode, ept))
                                .build());
    }

    static TickingMachine envMill(
            PlacedMachineContext ctx, EnvironmentAwareMillLogic.Mode mode, long baseEnergy) {
        WorldEnvironmentView env = ctx.requireEnvironment();
        MachineLocation loc = ctx.location();
        int x = loc.x().orElse(0);
        int y = loc.y().orElse(64);
        int z = loc.z().orElse(0);
        return new EnvironmentAwareMillLogic(requireEnergy(ctx), env, x, y, z, mode, baseEnergy);
    }

    private static java.util.function.BooleanSupplier eggSupplier(
            SlimefunApi api,
            MachineLocation loc,
            java.util.function.Supplier<WorldEnvironmentView> environment) {
        return () -> {
            int x = loc.x().orElse(0);
            int y = loc.y().orElse(64);
            int z = loc.z().orElse(0);
            if (environment
                    .get()
                    .blockIdAt(x, y + 1, z)
                    .filter(EggMillLogic.DRAGON_EGG_BLOCK::equals)
                    .isPresent()) {
                return true;
            }
            return api.menus()
                    .get(loc)
                    .map(menu -> menu.get(13))
                    .flatMap(LogicalItemStack::vanillaItemId)
                    .filter(EggMillLogic.DRAGON_EGG_BLOCK::equals)
                    .isPresent();
        };
    }

    private MachineLocation nextPrototype() {
        MachineLocation loc = MachineLocation.of("dynatech", nextPrototypeX, 64, 0);
        nextPrototypeX += 2;
        prototypeLocations.put(loc.dimension() + ":" + loc.x().orElse(0), loc);
        return loc;
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}