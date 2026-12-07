package io.github.imazere.mechanization.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.mechanization.energy.MechEnergyDistributor;
import io.github.imazere.mechanization.energy.MechEnergyWiring;
import io.github.imazere.mechanization.fluid.MechFluidWiring;
import io.github.imazere.mechanization.items.Assembly;
import io.github.imazere.mechanization.items.Gadgets;
import io.github.imazere.mechanization.items.Machines;
import io.github.imazere.mechanization.items.Nuclear;
import io.github.imazere.mechanization.nuclear.ReactorHeatLogic;
import io.github.imazere.mechanization.recipes.MechRecipeBooks;
import io.github.imazere.mechanization.recipes.RecipeProcessingLogic;
import io.github.imazere.mechanization.storage.MechStorageWiring;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.catalog.gameplay.ProcessingConsumerLogic;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.fluid.FluidPipeProperties;
import io.github.imazere.slimefun.api.fluid.FluidTank;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Wires Mechanization generators, consumers, and batteries into the core ticker + energy network,
 * and registers {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    public static final long CREATIVE_BATTERY_CAPACITY = Long.MAX_VALUE / 4;

    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, GeneratorLogic> generators = new LinkedHashMap<>();
    private final Map<String, SteamGeneratorLogic> steamGenerators = new LinkedHashMap<>();
    private final Map<String, ConsumerLogic> consumers = new LinkedHashMap<>();
    private final Map<String, RecipeProcessingLogic> processors = new LinkedHashMap<>();
    private final Map<String, BatteryLogic> batteries = new LinkedHashMap<>();
    private final Map<String, ReactorHeatLogic> reactors = new LinkedHashMap<>();
    private EnergyRelayLogic energyRelay;
    private MechChargingStationLogic chargingStation;
    private MechEnergyDistributor energyDistributor;

    public Map<String, GeneratorLogic> generators() {
        return Collections.unmodifiableMap(generators);
    }

    public Map<String, SteamGeneratorLogic> steamGenerators() {
        return Collections.unmodifiableMap(steamGenerators);
    }

    public Map<String, ConsumerLogic> consumers() {
        return Collections.unmodifiableMap(consumers);
    }

    public Map<String, RecipeProcessingLogic> processors() {
        return Collections.unmodifiableMap(processors);
    }

    public Map<String, BatteryLogic> batteries() {
        return Collections.unmodifiableMap(batteries);
    }

    public Map<String, ReactorHeatLogic> reactors() {
        return Collections.unmodifiableMap(reactors);
    }

    public GeneratorLogic generator(String key) {
        return generators.get(key);
    }

    public SteamGeneratorLogic steamGenerator(String key) {
        return steamGenerators.get(key);
    }

    public ConsumerLogic consumer(String key) {
        return consumers.get(key);
    }

    public RecipeProcessingLogic processor(String key) {
        return processors.get(key);
    }

    public BatteryLogic battery(String key) {
        return batteries.get(key);
    }

    public ReactorHeatLogic reactor(String key) {
        return reactors.get(key);
    }

    public EnergyRelayLogic energyRelay() {
        return energyRelay;
    }

    public MechChargingStationLogic chargingStation() {
        return chargingStation;
    }

    public MechEnergyDistributor energyDistributor() {
        return energyDistributor;
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api) {
        return register(api, MechRecipeBooks.create(), null);
    }

    public static MachineBehaviors register(SlimefunApi api, MechRecipeBooks recipeBooks) {
        return register(api, recipeBooks, null);
    }

    public static MachineBehaviors register(
            SlimefunApi api, MechRecipeBooks recipeBooks, MechEnergyWiring energyWiring) {
        MachineBehaviors pack = new MachineBehaviors();

        pack.addSolarGenerator(api, Machines.SOLAR_PANEL, "solar_panel", 1_000L, 16L);
        pack.addGenerator(api, Machines.BIO_GENERATOR, "bio_generator", 2_000L, 32L);
        pack.addSteamGenerator(api, Machines.STEAM_GENERATOR, "steam_generator", 4_000L, 64L);
        pack.addGenerator(api, Machines.THERMOELECTRIC_GENERATOR, "thermoelectric_generator", 4_000L, 48L);
        pack.addLightningGenerator(api, Machines.LIGHTNING_GENERATOR, "lightning_generator", 8_000L, 128L);
        pack.addGenerator(api, Machines.DIMENSIONAL_GENERATOR, "dimensional_generator", 16_000L, 256L);
        pack.addReactor(api, Nuclear.REACTOR_CORE, "reactor_core", 100_000L, 512L);

        pack.addBattery(api, Machines.TIER1_BATTERY, "tier1_battery", 50_000L);
        pack.addBattery(api, Machines.TIER2_BATTERY, "tier2_battery", 200_000L);
        // Datapack base #machines.cf.t3_battery.capacity = 500000
        pack.addBattery(api, Machines.TIER3_BATTERY, "tier3_battery", 500_000L);
        pack.addBattery(api, Machines.CREATIVE_BATTERY, "creative_battery", CREATIVE_BATTERY_CAPACITY);

        pack.addRecipeProcessor(
                api, recipeBooks, Machines.ALLOY_FURNACE, "alloy_furnace", "alloy", MechRecipeBooks.ALLOY_FURNACE, 8_000L, 32L);
        pack.addRecipeProcessor(
                api, recipeBooks, Machines.ARC_FURNACE, "arc_furnace", "arc", MechRecipeBooks.ARC_FURNACE, 16_000L, 64L);
        pack.addConsumer(api, Machines.AUTO_FARM, "auto_farm", 4_000L, 16L, 40);
        pack.addConsumer(api, Machines.AUTO_FISHER, "auto_fisher", 2_000L, 8L, 40);
        pack.addConsumer(api, Machines.BLOCK_BREAKER, "block_breaker", 4_000L, 32L, 10);
        pack.addRecipeProcessor(
                api,
                recipeBooks,
                Machines.CASTING_BASIN,
                "casting_basin",
                "casting",
                MechRecipeBooks.CASTING_BASIN,
                4_000L,
                16L);
        pack.addConsumer(api, Machines.ELECTRIC_FURNACE, "electric_furnace", 4_000L, 16L, 20);
        pack.addConsumer(api, Machines.ELECTRIC_LAMP, "electric_lamp", 500L, 1L, 10);
        pack.addConsumer(api, Machines.ENCHANTING_STATION, "enchanting_station", 8_000L, 64L, 40);
        pack.addFluidConsumer(api, Machines.FLUID_ACCUMULATOR, "fluid_accumulator", 2_000L, 8L, 20, 8_000L);
        pack.addRecipeProcessor(
                api, recipeBooks, Machines.GRINDER, "grinder", "grinder", MechRecipeBooks.GRINDER, 4_000L, 16L);
        pack.addConsumer(api, Machines.GROWTH_ACCELERATOR, "growth_accelerator", 4_000L, 32L, 20);
        pack.addConsumer(api, Machines.ITEM_REFORMER, "item_reformer", 8_000L, 32L, 20);
        pack.addConsumer(api, Machines.MACHINE_OBSERVER, "machine_observer", 1_000L, 4L, 20);
        pack.addConsumer(api, Machines.MOB_GRINDER, "mob_grinder", 8_000L, 32L, 10);
        pack.addConsumer(api, Machines.QUARRY, "quarry", 32_000L, 128L, 40);
        pack.addConsumer(api, Machines.SPAWNER_CONTROLLER, "spawner_controller", 16_000L, 64L, 20);
        pack.addConsumer(api, Machines.TELEPORTER, "teleporter", 16_000L, 256L, 40);
        pack.addConsumer(api, Machines.TREE_FELLER, "tree_feller", 8_000L, 32L, 20);
        if (energyWiring != null) {
            pack.addEnergyRelay(api, energyWiring, Machines.ENERGY_RELAY, "energy_relay", 8_000L, 64L);
        } else {
            pack.addConsumer(api, Machines.ENERGY_RELAY, "energy_relay", 8_000L, 8L, 20);
        }

        pack.addConsumer(api, Nuclear.ALCHEMY_CHAMBER, "alchemy_chamber", 16_000L, 64L, 40);
        pack.addRecipeProcessor(
                api,
                recipeBooks,
                Nuclear.CENTRIFUGE,
                "centrifuge",
                "centrifuge",
                MechRecipeBooks.CENTRIFUGE,
                16_000L,
                64L);
        pack.addFluidConsumer(api, Nuclear.HEAT_EXCHANGER, "heat_exchanger", 8_000L, 16L, 10, 16_000L);
        pack.addFluidConsumer(api, Nuclear.STEAM_CONDENSER, "steam_condenser", 8_000L, 16L, 10, 16_000L);

        pack.addConsumer(api, Assembly.COMPRESSOR, "compressor", 4_000L, 16L, 20);
        pack.addConsumer(api, Assembly.DECOMPRESSOR, "decompressor", 4_000L, 16L, 20);
        pack.addConsumer(api, Assembly.ENDER_HOPPER, "ender_hopper", 2_000L, 4L, 10);
        pack.addConsumer(api, Assembly.FAST_HOPPER, "fast_hopper", 1_000L, 2L, 10);
        pack.addConsumer(api, Assembly.ITEM_EXTRACTOR, "item_extractor", 2_000L, 4L, 10);
        pack.addConsumer(api, Assembly.ITEM_INJECTOR, "item_injector", 2_000L, 4L, 10);
        pack.addStorageConsumer(
                api, Assembly.MSS_DRIVE_BAY, "mss_drive_bay", 8_000L, 16L, 20, MechStorageWiring.MSS_CAPACITY);
        pack.addStorageConsumer(
                api, Assembly.MSS_TERMINAL, "mss_terminal", 8_000L, 16L, 20, MechStorageWiring.MSS_CAPACITY);
        pack.addStorageConsumer(
                api,
                Assembly.UNLIMITED_STORAGE_UNIT,
                "unlimited_storage_unit",
                4_000L,
                8L,
                20,
                MechStorageWiring.MSS_CAPACITY);

        pack.addChargingStation(api, Gadgets.CHARGING_STATION, "charging_station", 8_000L, 32L);
        pack.addConsumer(api, Gadgets.TINKER_TABLE, "tinker_table", 4_000L, 16L, 20);

        if (energyWiring != null) {
            pack.wireEnergyDistributor(api, energyWiring);
        }

        return pack;
    }

    private void wireEnergyDistributor(SlimefunApi api, MechEnergyWiring energyWiring) {
        MechEnergyDistributor distributor = new MechEnergyDistributor(energyWiring);
        for (GeneratorLogic generator : generators.values()) {
            distributor.linkGenerator(generator.energy());
        }
        for (SteamGeneratorLogic steam : steamGenerators.values()) {
            distributor.linkGenerator(steam.energy());
        }
        for (ReactorHeatLogic reactor : reactors.values()) {
            distributor.linkGenerator(reactor.energy());
        }
        for (BatteryLogic battery : batteries.values()) {
            distributor.addSink(battery.energy());
        }
        if (chargingStation != null) {
            distributor.addSink(chargingStation.energy());
        }
        api.ticker().register(distributor);
        energyDistributor = distributor;
        behaviors.add(distributor);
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
                                .logic(ctx -> placeGenerator(ctx, energyPerTick))
                                .build());
    }

    private void addSteamGenerator(
            SlimefunApi api, SlimefunItemId id, String key, long capacity, long energyPerTick) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        FluidTank steam =
                api.fluids()
                        .addTank(
                                FluidTank.create(
                                        MechFluidWiring.STEAM_CONDENSER_CAPACITY_MB,
                                        ReactorHeatLogic.STEAM_FLUID_ID));
        SteamGeneratorLogic logic = new SteamGeneratorLogic(node, steam, energyPerTick);
        api.ticker().register(logic);
        steamGenerators.put(key, logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .fluidTank(
                                        MechFluidWiring.STEAM_CONDENSER_CAPACITY_MB,
                                        ReactorHeatLogic.STEAM_FLUID_ID)
                                .logic(ctx -> placeSteamGenerator(ctx, ept))
                                .build());
    }

    private void addEnergyRelay(
            SlimefunApi api,
            MechEnergyWiring energyWiring,
            SlimefunItemId id,
            String key,
            long capacity,
            long energyPerTick) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CAPACITOR, capacity);
        api.energy().addNode(node);
        EnergyRelayLogic logic = new EnergyRelayLogic(node, energyWiring, energyPerTick);
        api.ticker().register(logic);
        energyRelay = logic;
        behaviors.add(logic);

        final long ept = energyPerTick;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CAPACITOR, capacity)
                                .logic(ctx -> new EnergyRelayLogic(requireEnergy(ctx), energyWiring, ept))
                                .build());
    }

    private void addChargingStation(
            SlimefunApi api, SlimefunItemId id, String key, long capacity, long energyPerTick) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        // Pack-level demo uses a fixed location; place→BE uses the live menu at ctx.location().
        MachineLocation demoLoc = MachineLocation.of("mechanization", 0, 64, 0);
        MechChargingStationLogic packLogic =
                new MechChargingStationLogic(key, node, energyPerTick, () -> api.menus().get(demoLoc));
        api.ticker().register(packLogic);
        chargingStation = packLogic;
        behaviors.add(packLogic);

        final long ept = energyPerTick;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx ->
                                                new MechChargingStationLogic(
                                                        key,
                                                        requireEnergy(ctx),
                                                        ept,
                                                        () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addReactor(
            SlimefunApi api, SlimefunItemId id, String key, long capacity, long energyPerTick) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        FluidTank coolant =
                api.fluids()
                        .addTank(
                                FluidTank.create(
                                        MechFluidWiring.HEAT_EXCHANGER_CAPACITY_MB, "minecraft:water"));
        FluidTank steam =
                api.fluids()
                        .addTank(
                                FluidTank.create(
                                        MechFluidWiring.STEAM_CONDENSER_CAPACITY_MB,
                                        ReactorHeatLogic.STEAM_FLUID_ID));
        api.fluids().connect(coolant.id(), steam.id(), FluidPipeProperties.PRESSURIZED);

        ReactorHeatLogic logic = new ReactorHeatLogic(node, energyPerTick, coolant, steam);
        api.ticker().register(logic);
        reactors.put(key, logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .fluidTank(MechFluidWiring.HEAT_EXCHANGER_CAPACITY_MB, "minecraft:water")
                                .logic(ctx -> placeReactor(api, ctx, ept))
                                .build());
    }

    private void addSolarGenerator(
            SlimefunApi api, SlimefunItemId id, String key, long capacity, long energyPerTick) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        GeneratorLogic logic = new GeneratorLogic(node, energyPerTick);
        api.ticker().register(logic);
        generators.put(key, logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> placeSolar(ctx, ept))
                                .build());
    }

    private void addLightningGenerator(
            SlimefunApi api, SlimefunItemId id, String key, long capacity, long energyPerTick) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        GeneratorLogic logic = new GeneratorLogic(node, energyPerTick);
        api.ticker().register(logic);
        generators.put(key, logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> placeLightning(ctx, ept))
                                .build());
    }

    private void addBattery(SlimefunApi api, SlimefunItemId id, String key, long capacity) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CAPACITOR, capacity);
        api.energy().addNode(node);
        BatteryLogic logic = new BatteryLogic(node);
        api.ticker().register(logic);
        batteries.put(key, logic);
        behaviors.add(logic);

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CAPACITOR, capacity)
                                .logic(ctx -> new BatteryLogic(requireEnergy(ctx)))
                                .build());
    }

    private void addRecipeProcessor(
            SlimefunApi api,
            MechRecipeBooks recipeBooks,
            SlimefunItemId id,
            String key,
            String bookKey,
            RecipeType recipeType,
            long capacity,
            long energyPerTick) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        // Pack-level demo processor (offer/input driven) for unit tests without a live menu.
        RecipeProcessingLogic logic =
                new RecipeProcessingLogic(node, energyPerTick, recipeBooks, bookKey);
        api.ticker().register(logic);
        processors.put(key, logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = 20;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx ->
                                                new ProcessingConsumerLogic(
                                                        key,
                                                        requireEnergy(ctx),
                                                        ept,
                                                        tpc,
                                                        api.recipes(),
                                                        recipeType,
                                                        () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addConsumer(
            SlimefunApi api,
            SlimefunItemId id,
            String key,
            long capacity,
            long energyPerTick,
            int ticksPerCycle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        ConsumerLogic logic = new ConsumerLogic(node, energyPerTick, ticksPerCycle);
        api.ticker().register(logic);
        consumers.put(key, logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx -> new ConsumerLogic(requireEnergy(ctx), ept, tpc))
                                .build());
    }

    private void addStorageConsumer(
            SlimefunApi api,
            SlimefunItemId id,
            String key,
            long capacity,
            long energyPerTick,
            int ticksPerCycle,
            long storageCapacity) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        ConsumerLogic logic = new ConsumerLogic(node, energyPerTick, ticksPerCycle);
        api.ticker().register(logic);
        consumers.put(key, logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .storage(storageCapacity)
                                .logic(ctx -> new ConsumerLogic(requireEnergy(ctx), ept, tpc))
                                .build());
    }

    private void addFluidConsumer(
            SlimefunApi api,
            SlimefunItemId id,
            String key,
            long capacity,
            long energyPerTick,
            int ticksPerCycle,
            long fluidCapacityMb) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        ConsumerLogic logic = new ConsumerLogic(node, energyPerTick, ticksPerCycle);
        api.ticker().register(logic);
        consumers.put(key, logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .fluidTank(fluidCapacityMb, "minecraft:water")
                                .logic(ctx -> new ConsumerLogic(requireEnergy(ctx), ept, tpc))
                                .build());
    }

    private static TickingMachine placeGenerator(PlacedMachineContext ctx, long energyPerTick) {
        return new GeneratorLogic(requireEnergy(ctx), energyPerTick);
    }

    private static TickingMachine placeSteamGenerator(PlacedMachineContext ctx, long energyPerTick) {
        FluidTank steam =
                ctx.fluidTank()
                        .orElseThrow(
                                () -> new IllegalStateException("Steam generator placement missing tank"));
        return new SteamGeneratorLogic(requireEnergy(ctx), steam, energyPerTick);
    }

    private static TickingMachine placeReactor(SlimefunApi api, PlacedMachineContext ctx, long energyPerTick) {
        FluidTank coolant =
                ctx.fluidTank()
                        .orElseThrow(() -> new IllegalStateException("Reactor placement missing coolant tank"));
        FluidTank steam =
                api.fluids()
                        .addTank(
                                FluidTank.create(
                                        MechFluidWiring.STEAM_CONDENSER_CAPACITY_MB,
                                        ReactorHeatLogic.STEAM_FLUID_ID));
        api.fluids().connect(coolant.id(), steam.id(), FluidPipeProperties.PRESSURIZED);
        return new ReactorHeatLogic(requireEnergy(ctx), energyPerTick, coolant, steam);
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

    private static TickingMachine placeLightning(PlacedMachineContext ctx, long energyPerTick) {
        WorldEnvironmentView env = ctx.requireEnvironment();
        MachineLocation loc = ctx.location();
        return new LightningGeneratorLogic(
                requireEnergy(ctx),
                env,
                loc.x().orElse(0),
                loc.y().orElse(64),
                loc.z().orElse(0),
                energyPerTick);
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}
