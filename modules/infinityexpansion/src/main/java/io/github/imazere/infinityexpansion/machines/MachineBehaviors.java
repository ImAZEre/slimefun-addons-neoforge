package io.github.imazere.infinityexpansion.machines;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.infinityexpansion.items.Generators;
import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.infinityexpansion.items.Machines;
import io.github.imazere.infinityexpansion.items.MobData;
import io.github.imazere.infinityexpansion.items.Quarries;
import io.github.imazere.infinityexpansion.items.SlimefunExtension;
import io.github.imazere.infinityexpansion.items.Storage;
import io.github.imazere.infinityexpansion.storage.InfinityStorageWiring;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Wires InfinityExpansion generators, consumers, and capacitors into the core ticker + energy
 * network, and registers {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    public static final long VOID_HARVESTER_CAPACITY = 10_000L;
    public static final long INFINITE_VOID_HARVESTER_CAPACITY = 100_000L;
    public static final long COBBLE_PRESS_CAPACITY = 5_000L;
    public static final long QUARRY_CAPACITY = 25_000L;
    public static final long RESOURCE_SYNTH_CAPACITY = 20_000L;
    public static final long SINGULARITY_CONSTRUCTOR_CAPACITY = 15_000L;
    public static final long VIRTUAL_FARM_CAPACITY = 8_000L;
    public static final long GEO_QUARRY_CAPACITY = 30_000L;
    public static final long MOB_SIM_CAPACITY = 40_000L;

    public static final long HYDRO_CAPACITY = 500L;
    public static final long REINFORCED_HYDRO_CAPACITY = 4_500L;
    public static final long GEO_CAPACITY = 3_500L;
    public static final long REINFORCED_GEO_CAPACITY = 21_000L;
    public static final long BASIC_PANEL_CAPACITY = 900L;
    public static final long ADVANCED_PANEL_CAPACITY = 15_000L;
    public static final long CELESTIAL_PANEL_CAPACITY = 75_000L;
    public static final long VOID_PANEL_CAPACITY = 300_000L;
    public static final long INFINITE_PANEL_CAPACITY = 6_000_000L;
    public static final long INFINITY_REACTOR_CAPACITY = 120_000_000L;
    public static final long VOID_CAPACITOR_CAPACITY = 16_000_000L;
    public static final long INFINITY_CAPACITOR_CAPACITY = Long.MAX_VALUE / 4;

    public static final long HYDRO_RATE = 5L;
    public static final long REINFORCED_HYDRO_RATE = 45L;
    public static final long GEO_RATE = 35L;
    public static final long REINFORCED_GEO_RATE = 210L;
    public static final long BASIC_PANEL_RATE = 9L;
    public static final long ADVANCED_PANEL_RATE = 150L;
    public static final long CELESTIAL_PANEL_RATE = 750L;
    public static final long VOID_PANEL_RATE = 3_000L;
    public static final long INFINITE_PANEL_RATE = 60_000L;
    public static final long INFINITY_REACTOR_RATE = 120_000L;

    public static final long SINGULARITY_ENERGY = 120L;
    public static final int SINGULARITY_TICKS = 20;
    public static final long VIRTUAL_FARM_ENERGY = 18L;
    public static final int VIRTUAL_FARM_TICKS = 40;
    public static final long GEO_QUARRY_ENERGY = 450L;
    public static final int GEO_QUARRY_TICKS = 40;
    public static final long MOB_SIM_ENERGY = 300L;
    public static final int MOB_SIM_TICKS = 20;

    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, EnergyGeneratorLogic> generators = new LinkedHashMap<>();
    private final Map<String, EnergyNode> capacitors = new LinkedHashMap<>();

    private VoidHarvesterLogic voidHarvester;
    private VoidHarvesterLogic infiniteVoidHarvester;
    private CobblePressLogic cobblePress;
    private QuarryLogic quarry;
    private ResourceSynthesizerLogic resourceSynthesizer;
    private SingularityConstructorLogic singularityConstructor;
    private MenuProducerLogic virtualFarm;
    private GeoQuarryLogic geoQuarry;
    private MobSimulationLogic mobSimulation;

    public VoidHarvesterLogic voidHarvester() {
        return voidHarvester;
    }

    public VoidHarvesterLogic infiniteVoidHarvester() {
        return infiniteVoidHarvester;
    }

    public CobblePressLogic cobblePress() {
        return cobblePress;
    }

    public QuarryLogic quarry() {
        return quarry;
    }

    public ResourceSynthesizerLogic resourceSynthesizer() {
        return resourceSynthesizer;
    }

    public SingularityConstructorLogic singularityConstructor() {
        return singularityConstructor;
    }

    public MenuProducerLogic virtualFarm() {
        return virtualFarm;
    }

    public GeoQuarryLogic geoQuarry() {
        return geoQuarry;
    }

    public MobSimulationLogic mobSimulation() {
        return mobSimulation;
    }

    public Map<String, EnergyGeneratorLogic> generators() {
        return Collections.unmodifiableMap(generators);
    }

    public Map<String, EnergyNode> capacitors() {
        return Collections.unmodifiableMap(capacitors);
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public void trackBehavior(Object behavior) {
        behaviors.add(Objects.requireNonNull(behavior, "behavior"));
    }

    public static MachineBehaviors register(SlimefunApi api, InfinityStorageWiring storage) {
        MachineBehaviors pack = new MachineBehaviors();

        MachineLocation voidDemo = MachineLocation.of("infinityexpansion", 0, 64, 0);
        EnergyNode vh = EnergyNode.create(EnergyNodeType.CONSUMER, VOID_HARVESTER_CAPACITY);
        api.energy().addNode(vh);
        pack.voidHarvester =
                new VoidHarvesterLogic(vh, () -> api.menus().get(voidDemo));
        api.ticker().register(pack.voidHarvester);
        pack.behaviors.add(pack.voidHarvester);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.VOID_HARVESTER)
                                .energy(EnergyNodeType.CONSUMER, VOID_HARVESTER_CAPACITY)
                                .logic(
                                        ctx ->
                                                new VoidHarvesterLogic(
                                                        requireEnergy(ctx),
                                                        () -> api.menus().get(ctx.location())))
                                .build());

        MachineLocation infiniteVoidDemo = MachineLocation.of("infinityexpansion", 0, 65, 0);
        EnergyNode ivh = EnergyNode.create(EnergyNodeType.CONSUMER, INFINITE_VOID_HARVESTER_CAPACITY);
        api.energy().addNode(ivh);
        pack.infiniteVoidHarvester =
                new VoidHarvesterLogic(ivh, () -> api.menus().get(infiniteVoidDemo));
        api.ticker().register(pack.infiniteVoidHarvester);
        pack.behaviors.add(pack.infiniteVoidHarvester);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.INFINITE_VOID_HARVESTER)
                                .energy(EnergyNodeType.CONSUMER, INFINITE_VOID_HARVESTER_CAPACITY)
                                .logic(
                                        ctx ->
                                                new VoidHarvesterLogic(
                                                        requireEnergy(ctx),
                                                        () -> api.menus().get(ctx.location())))
                                .build());

        EnergyNode cp = EnergyNode.create(EnergyNodeType.CONSUMER, COBBLE_PRESS_CAPACITY);
        api.energy().addNode(cp);
        MachineLocation cobbleDemo = MachineLocation.of("infinityexpansion", 7, 64, 0);
        pack.cobblePress = new CobblePressLogic(cp, () -> api.menus().get(cobbleDemo));
        api.ticker().register(pack.cobblePress);
        pack.behaviors.add(pack.cobblePress);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.COBBLE_PRESS)
                                .energy(EnergyNodeType.CONSUMER, COBBLE_PRESS_CAPACITY)
                                .logic(
                                        ctx ->
                                                new CobblePressLogic(
                                                        requireEnergy(ctx),
                                                        () -> api.menus().get(ctx.location())))
                                .build());

        MachineLocation quarryDemo = MachineLocation.of("infinityexpansion", 1, 64, 0);
        EnergyNode q = EnergyNode.create(EnergyNodeType.CONSUMER, QUARRY_CAPACITY);
        api.energy().addNode(q);
        pack.quarry = new QuarryLogic(q, Quarries.BASIC_QUARRY, () -> api.menus().get(quarryDemo));
        api.ticker().register(pack.quarry);
        pack.behaviors.add(pack.quarry);
        pack.registerQuarry(
                api,
                Quarries.BASIC_QUARRY,
                QUARRY_CAPACITY,
                pack.quarry);
        pack.registerQuarry(api, Quarries.ADVANCED_QUARRY, QUARRY_CAPACITY * 2, null);
        pack.registerQuarry(api, Quarries.VOID_QUARRY, QUARRY_CAPACITY * 4, null);
        pack.registerQuarry(api, Quarries.INFINITY_QUARRY, QUARRY_CAPACITY * 8, null);

        MachineLocation synthDemo = MachineLocation.of("infinityexpansion", 2, 64, 0);
        EnergyNode rs = EnergyNode.create(EnergyNodeType.CONSUMER, RESOURCE_SYNTH_CAPACITY);
        api.energy().addNode(rs);
        pack.resourceSynthesizer =
                new ResourceSynthesizerLogic(rs, () -> api.menus().get(synthDemo));
        api.ticker().register(pack.resourceSynthesizer);
        pack.behaviors.add(pack.resourceSynthesizer);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.RESOURCE_SYNTHESIZER)
                                .energy(EnergyNodeType.CONSUMER, RESOURCE_SYNTH_CAPACITY)
                                .logic(
                                        ctx ->
                                                new ResourceSynthesizerLogic(
                                                        requireEnergy(ctx),
                                                        () -> api.menus().get(ctx.location())))
                                .build());

        MachineLocation singularityDemo = MachineLocation.of("infinityexpansion", 3, 64, 0);
        EnergyNode sc = EnergyNode.create(EnergyNodeType.CONSUMER, SINGULARITY_CONSTRUCTOR_CAPACITY);
        api.energy().addNode(sc);
        pack.singularityConstructor =
                new SingularityConstructorLogic(
                        sc, SINGULARITY_ENERGY, SINGULARITY_TICKS, () -> api.menus().get(singularityDemo));
        api.ticker().register(pack.singularityConstructor);
        pack.behaviors.add(pack.singularityConstructor);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.SINGULARITY_CONSTRUCTOR)
                                .energy(EnergyNodeType.CONSUMER, SINGULARITY_CONSTRUCTOR_CAPACITY)
                                .logic(
                                        ctx ->
                                                new SingularityConstructorLogic(
                                                        requireEnergy(ctx),
                                                        SINGULARITY_ENERGY,
                                                        SINGULARITY_TICKS,
                                                        () -> api.menus().get(ctx.location())))
                                .build());

        MachineLocation farmDemo = MachineLocation.of("infinityexpansion", 4, 64, 0);
        MenuProducerLogic.Spec farmSpec =
                new MenuProducerLogic.Spec(
                        VIRTUAL_FARM_ENERGY,
                        VIRTUAL_FARM_TICKS,
                        java.util.Optional.of(MenuProducerLogic.vanilla("minecraft:wheat_seeds", 1)),
                        MenuProducerLogic.vanilla("minecraft:wheat", 4));
        EnergyNode vf = EnergyNode.create(EnergyNodeType.CONSUMER, VIRTUAL_FARM_CAPACITY);
        api.energy().addNode(vf);
        pack.virtualFarm = new MenuProducerLogic(vf, farmSpec, () -> api.menus().get(farmDemo));
        api.ticker().register(pack.virtualFarm);
        pack.behaviors.add(pack.virtualFarm);
        pack.registerProducerMachine(
                api,
                Machines.BASIC_VIRTUAL_FARM,
                VIRTUAL_FARM_CAPACITY,
                farmSpec,
                pack.virtualFarm);
        MenuProducerLogic.Spec advancedFarm =
                new MenuProducerLogic.Spec(
                        VIRTUAL_FARM_ENERGY,
                        VIRTUAL_FARM_TICKS / 2,
                        java.util.Optional.of(MenuProducerLogic.vanilla("minecraft:wheat_seeds", 1)),
                        MenuProducerLogic.vanilla("minecraft:wheat", 8));
        pack.registerProducerMachine(
                api, Machines.ADVANCED_VIRTUAL_FARM, VIRTUAL_FARM_CAPACITY * 2, advancedFarm, null);
        pack.registerProducerMachine(
                api,
                Machines.INFINITY_VIRTUAL_FARM,
                VIRTUAL_FARM_CAPACITY * 4,
                new MenuProducerLogic.Spec(
                        VIRTUAL_FARM_ENERGY,
                        VIRTUAL_FARM_TICKS / 2,
                        java.util.Optional.empty(),
                        MenuProducerLogic.vanilla("minecraft:wheat", 16)),
                null);

        MachineLocation geoDemo = MachineLocation.of("infinityexpansion", 5, 64, 0);
        EnergyNode gq = EnergyNode.create(EnergyNodeType.CONSUMER, GEO_QUARRY_CAPACITY);
        api.energy().addNode(gq);
        pack.geoQuarry =
                new GeoQuarryLogic(gq, GEO_QUARRY_ENERGY, GEO_QUARRY_TICKS, () -> api.menus().get(geoDemo));
        api.ticker().register(pack.geoQuarry);
        pack.behaviors.add(pack.geoQuarry);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.GEO_QUARRY)
                                .energy(EnergyNodeType.CONSUMER, GEO_QUARRY_CAPACITY)
                                .logic(
                                        ctx ->
                                                new GeoQuarryLogic(
                                                        requireEnergy(ctx),
                                                        GEO_QUARRY_ENERGY,
                                                        GEO_QUARRY_TICKS,
                                                        () -> api.menus().get(ctx.location())))
                                .build());

        MachineLocation mobDemo = MachineLocation.of("infinityexpansion", 6, 64, 0);
        EnergyNode mob = EnergyNode.create(EnergyNodeType.CONSUMER, MOB_SIM_CAPACITY);
        api.energy().addNode(mob);
        pack.mobSimulation =
                new MobSimulationLogic(mob, MOB_SIM_ENERGY, MOB_SIM_TICKS, () -> api.menus().get(mobDemo));
        api.ticker().register(pack.mobSimulation);
        pack.behaviors.add(pack.mobSimulation);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(MobData.MOB_SIMULATION_CHAMBER)
                                .energy(EnergyNodeType.CONSUMER, MOB_SIM_CAPACITY)
                                .logic(
                                        ctx ->
                                                new MobSimulationLogic(
                                                        requireEnergy(ctx),
                                                        MOB_SIM_ENERGY,
                                                        MOB_SIM_TICKS,
                                                        () -> api.menus().get(ctx.location())))
                                .build());

        pack.registerCobbleGenerators(api);
        pack.registerStorageUnits(api, storage);

        pack.addHydroGenerator(api, Generators.HYDRO_GENERATOR, HYDRO_CAPACITY, HYDRO_RATE);
        pack.addHydroGenerator(
                api, Generators.REINFORCED_HYDRO_GENERATOR, REINFORCED_HYDRO_CAPACITY, REINFORCED_HYDRO_RATE);
        pack.addGeothermalGenerator(api, Generators.GEOTHERMAL_GENERATOR, GEO_CAPACITY, GEO_RATE);
        pack.addGeothermalGenerator(
                api,
                Generators.REINFORCED_GEOTHERMAL_GENERATOR,
                REINFORCED_GEO_CAPACITY,
                REINFORCED_GEO_RATE);
        pack.addSolarGenerator(api, Generators.BASIC_PANEL, BASIC_PANEL_CAPACITY, BASIC_PANEL_RATE);
        pack.addSolarGenerator(api, Generators.ADVANCED_PANEL, ADVANCED_PANEL_CAPACITY, ADVANCED_PANEL_RATE);
        pack.addSolarGenerator(
                api, Generators.CELESTIAL_PANEL, CELESTIAL_PANEL_CAPACITY, CELESTIAL_PANEL_RATE);
        pack.addVoidPanel(api, Generators.VOID_PANEL, VOID_PANEL_CAPACITY, VOID_PANEL_RATE);
        pack.addInfinitePanel(api, Generators.INFINITE_PANEL, INFINITE_PANEL_CAPACITY, INFINITE_PANEL_RATE);
        pack.addGenerator(api, Generators.INFINITY_REACTOR, INFINITY_REACTOR_CAPACITY, INFINITY_REACTOR_RATE);

        pack.addCapacitor(api, SlimefunExtension.VOID_CAPACITOR, VOID_CAPACITOR_CAPACITY);
        pack.addCapacitor(api, SlimefunExtension.INFINITY_CAPACITOR, INFINITY_CAPACITOR_CAPACITY);

        return pack;
    }

    private void registerQuarry(
            SlimefunApi api, SlimefunItemId id, long capacity, QuarryLogic demo) {
        if (demo != null) {
            api.machineDefinitions()
                    .register(
                            MachineDefinition.builder(id)
                                    .energy(EnergyNodeType.CONSUMER, capacity)
                                    .logic(
                                            ctx ->
                                                    new QuarryLogic(
                                                            requireEnergy(ctx),
                                                            id,
                                                            () -> api.menus().get(ctx.location())))
                                    .build());
            return;
        }
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        QuarryLogic logic = new QuarryLogic(node, id, java.util.Optional::empty);
        api.ticker().register(logic);
        behaviors.add(logic);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx ->
                                                new QuarryLogic(
                                                        requireEnergy(ctx),
                                                        id,
                                                        () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void registerProducerMachine(
            SlimefunApi api,
            SlimefunItemId id,
            long capacity,
            MenuProducerLogic.Spec spec,
            MenuProducerLogic demo) {
        if (demo != null) {
            api.machineDefinitions()
                    .register(
                            MachineDefinition.builder(id)
                                    .energy(EnergyNodeType.CONSUMER, capacity)
                                    .logic(
                                            ctx ->
                                                    new MenuProducerLogic(
                                                            requireEnergy(ctx),
                                                            spec,
                                                            () -> api.menus().get(ctx.location())))
                                    .build());
            return;
        }
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MenuProducerLogic logic =
                new MenuProducerLogic(
                        node, spec, () -> java.util.Optional.empty());
        api.ticker().register(logic);
        behaviors.add(logic);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx ->
                                                new MenuProducerLogic(
                                                        requireEnergy(ctx),
                                                        spec,
                                                        () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void registerCobbleGenerators(SlimefunApi api) {
        MenuProducerLogic.Spec cobble =
                new MenuProducerLogic.Spec(
                        12L,
                        20,
                        java.util.Optional.empty(),
                        MenuProducerLogic.vanilla("minecraft:cobblestone", 8));
        registerProducerMachine(api, Machines.BASIC_COBBLE_GEN, 4_000L, cobble, null);
        registerProducerMachine(
                api,
                Machines.ADVANCED_COBBLE_GEN,
                8_000L,
                new MenuProducerLogic.Spec(12L, 10, java.util.Optional.empty(), MenuProducerLogic.vanilla("minecraft:cobblestone", 16)),
                null);
        registerProducerMachine(
                api,
                Machines.INFINITY_COBBLE_GEN,
                16_000L,
                new MenuProducerLogic.Spec(12L, 5, java.util.Optional.empty(), MenuProducerLogic.vanilla("minecraft:cobblestone", 64)),
                null);
        registerProducerMachine(
                api,
                Machines.BASIC_OBSIDIAN_GEN,
                6_000L,
                new MenuProducerLogic.Spec(
                        20L,
                        30,
                        java.util.Optional.of(MenuProducerLogic.vanilla("minecraft:water_bucket", 1)),
                        MenuProducerLogic.vanilla("minecraft:obsidian", 1)),
                null);
        registerProducerMachine(
                api,
                Machines.STONEWORKS_FACTORY,
                10_000L,
                new MenuProducerLogic.Spec(
                        30L,
                        15,
                        java.util.Optional.of(MenuProducerLogic.vanilla("minecraft:cobblestone", 1)),
                        MenuProducerLogic.vanilla("minecraft:stone", 1)),
                null);
        registerProducerMachine(
                api,
                Machines.EXTREME_FREEZER,
                6_000L,
                new MenuProducerLogic.Spec(
                        16L,
                        12,
                        java.util.Optional.of(MenuProducerLogic.vanilla("minecraft:water_bucket", 1)),
                        MenuProducerLogic.vanilla("minecraft:ice", 8)),
                null);
        registerProducerMachine(
                api,
                Machines.DUST_EXTRACTOR,
                6_000L,
                new MenuProducerLogic.Spec(
                        16L,
                        12,
                        java.util.Optional.of(MenuProducerLogic.slime(Materials.COBBLE_2, 1)),
                        MenuProducerLogic.vanilla("minecraft:gravel", 4)),
                null);
        registerProducerMachine(
                api,
                Machines.INFINITY_DUST_EXTRACTOR,
                12_000L,
                new MenuProducerLogic.Spec(
                        32L,
                        6,
                        java.util.Optional.of(MenuProducerLogic.slime(Materials.COBBLE_3, 1)),
                        MenuProducerLogic.vanilla("minecraft:gravel", 16)),
                null);
        registerProducerMachine(
                api,
                Machines.INGOT_FORMER,
                6_000L,
                new MenuProducerLogic.Spec(
                        18L,
                        16,
                        java.util.Optional.of(MenuProducerLogic.slime(Materials.VOID_DUST, 8)),
                        MenuProducerLogic.slime(Materials.VOID_INGOT, 1)),
                null);
        registerProducerMachine(
                api,
                Machines.INFINITY_INGOT_FORMER,
                12_000L,
                new MenuProducerLogic.Spec(
                        36L,
                        8,
                        java.util.Optional.of(MenuProducerLogic.slime(Materials.VOID_DUST, 4)),
                        MenuProducerLogic.slime(Materials.INFINITY_INGOT, 1)),
                null);
        registerProducerMachine(
                api,
                Machines.URANIUM_EXTRACTOR,
                8_000L,
                new MenuProducerLogic.Spec(
                        24L,
                        20,
                        java.util.Optional.of(MenuProducerLogic.vanilla("minecraft:cobblestone", 16)),
                        MenuProducerLogic.vanilla("minecraft:raw_iron", 4)),
                null);
        registerProducerMachine(
                api,
                Machines.DECOMPRESSOR,
                6_000L,
                new MenuProducerLogic.Spec(
                        16L,
                        10,
                        java.util.Optional.of(MenuProducerLogic.slime(Materials.COBBLE_3, 1)),
                        MenuProducerLogic.slime(Materials.COBBLE_2, 9)),
                null);
    }

    private void registerStorageUnits(SlimefunApi api, InfinityStorageWiring storage) {
        registerStorageUnit(api, storage, Storage.BASIC_STORAGE, InfinityStorageWiring.BASIC_CAPACITY);
        registerStorageUnit(api, storage, Storage.ADVANCED_STORAGE, InfinityStorageWiring.ADVANCED_CAPACITY);
        registerStorageUnit(api, storage, Storage.REINFORCED_STORAGE, InfinityStorageWiring.REINFORCED_CAPACITY);
        registerStorageUnit(api, storage, Storage.VOID_STORAGE, InfinityStorageWiring.VOID_CAPACITY);
        registerStorageUnit(api, storage, Storage.INFINITY_STORAGE, InfinityStorageWiring.INFINITY_CAPACITY);
    }

    private void registerStorageUnit(
            SlimefunApi api, InfinityStorageWiring wiring, SlimefunItemId id, long capacity) {
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .storage(capacity)
                                .logic(
                                        ctx ->
                                                new StorageUnitLogic(
                                                        wiring.network(id),
                                                        () -> api.menus().get(ctx.location())))
                                .build());
    }

    private EnergyConsumerLogic addConsumer(
            SlimefunApi api, SlimefunItemId id, long capacity, long energyPerTick, int ticksPerCycle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        EnergyConsumerLogic logic = new EnergyConsumerLogic(node, energyPerTick, ticksPerCycle);
        api.ticker().register(logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx -> new EnergyConsumerLogic(requireEnergy(ctx), ept, tpc))
                                .build());
        return logic;
    }

    private void addGenerator(SlimefunApi api, SlimefunItemId id, long capacity, long rate) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        EnergyGeneratorLogic logic = new EnergyGeneratorLogic(node, rate);
        api.ticker().register(logic);
        generators.put(id.path(), logic);
        behaviors.add(logic);

        final long energyPerTick = rate;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> placeGenerator(ctx, energyPerTick))
                                .build());
    }

    private void addHydroGenerator(SlimefunApi api, SlimefunItemId id, long capacity, long rate) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        EnergyGeneratorLogic logic = new EnergyGeneratorLogic(node, rate);
        api.ticker().register(logic);
        generators.put(id.path(), logic);
        behaviors.add(logic);

        final long energyPerTick = rate;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> placeHydro(ctx, energyPerTick))
                                .build());
    }

    private void addGeothermalGenerator(SlimefunApi api, SlimefunItemId id, long capacity, long rate) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        EnergyGeneratorLogic logic = new EnergyGeneratorLogic(node, rate);
        api.ticker().register(logic);
        generators.put(id.path(), logic);
        behaviors.add(logic);

        final long energyPerTick = rate;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> placeGeothermal(ctx, energyPerTick))
                                .build());
    }

    private void addSolarGenerator(SlimefunApi api, SlimefunItemId id, long capacity, long rate) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        EnergyGeneratorLogic logic = new EnergyGeneratorLogic(node, rate);
        api.ticker().register(logic);
        generators.put(id.path(), logic);
        behaviors.add(logic);

        final long energyPerTick = rate;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> placeSolar(ctx, energyPerTick))
                                .build());
    }

    private void addVoidPanel(SlimefunApi api, SlimefunItemId id, long capacity, long rate) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        EnergyGeneratorLogic logic = new EnergyGeneratorLogic(node, rate);
        api.ticker().register(logic);
        generators.put(id.path(), logic);
        behaviors.add(logic);

        final long energyPerTick = rate;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> placeVoid(ctx, energyPerTick))
                                .build());
    }

    private void addInfinitePanel(SlimefunApi api, SlimefunItemId id, long capacity, long rate) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        EnergyGeneratorLogic logic = new EnergyGeneratorLogic(node, rate);
        api.ticker().register(logic);
        generators.put(id.path(), logic);
        behaviors.add(logic);

        final long energyPerTick = rate;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> placeInfinite(ctx, energyPerTick))
                                .build());
    }

    private void addCapacitor(SlimefunApi api, SlimefunItemId id, long capacity) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CAPACITOR, capacity);
        api.energy().addNode(node);
        capacitors.put(id.path(), node);

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CAPACITOR, capacity)
                                .build());
    }

    private static TickingMachine placeGenerator(PlacedMachineContext ctx, long energyPerTick) {
        return new EnergyGeneratorLogic(requireEnergy(ctx), energyPerTick);
    }

    private static TickingMachine placeHydro(PlacedMachineContext ctx, long energyPerTick) {
        WorldEnvironmentView env = ctx.requireEnvironment();
        MachineLocation loc = ctx.location();
        return new HydroGeneratorLogic(
                requireEnergy(ctx),
                env,
                loc.x().orElse(0),
                loc.y().orElse(64),
                loc.z().orElse(0),
                energyPerTick);
    }

    private static TickingMachine placeGeothermal(PlacedMachineContext ctx, long energyPerTick) {
        WorldEnvironmentView env = ctx.requireEnvironment();
        MachineLocation loc = ctx.location();
        return new GeothermalGeneratorLogic(
                requireEnergy(ctx),
                env,
                loc.x().orElse(0),
                loc.y().orElse(64),
                loc.z().orElse(0),
                energyPerTick);
    }

    private static TickingMachine placeSolar(PlacedMachineContext ctx, long energyPerTick) {
        WorldEnvironmentView env = ctx.requireEnvironment();
        MachineLocation loc = ctx.location();
        return new SolarPanelLogic(
                requireEnergy(ctx),
                env,
                loc.x().orElse(0),
                loc.y().orElse(64),
                loc.z().orElse(0),
                energyPerTick);
    }

    private static TickingMachine placeVoid(PlacedMachineContext ctx, long energyPerTick) {
        WorldEnvironmentView env = ctx.requireEnvironment();
        MachineLocation loc = ctx.location();
        return new VoidPanelLogic(
                requireEnergy(ctx),
                env,
                loc.x().orElse(0),
                loc.y().orElse(64),
                loc.z().orElse(0),
                energyPerTick);
    }

    private static TickingMachine placeInfinite(PlacedMachineContext ctx, long energyPerTick) {
        return new InfinitePanelLogic(requireEnergy(ctx), ctx.requireEnvironment(), energyPerTick);
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}
