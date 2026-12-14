package io.github.imazere.fnamplifications.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import io.github.imazere.fnamplifications.items.Machines;
import io.github.imazere.fnamplifications.items.UpstreamFnDeepen;
import io.github.imazere.fnamplifications.items.UpstreamFnMaterials;
import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.catalog.gameplay.ProcessingConsumerLogic;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Wires FNAmplifications machine logics into the core ticker + energy network, and registers
 * {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    public static final long DEFAULT_CAPACITY = 10_000L;
    public static final long DEFAULT_ENERGY = 64L;
    public static final int DEFAULT_TICKS = 15;

    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, FnMenuMachineLogic> menuMachines = new LinkedHashMap<>();
    private final Map<String, ProcessingConsumerLogic> processors = new LinkedHashMap<>();
    private final Map<String, FnBlockWorkerLogic> workers = new LinkedHashMap<>();
    private final Map<String, TickingMachine> generators = new LinkedHashMap<>();
    private final Map<String, FnMaterialGeneratorLogic> materialGenerators = new LinkedHashMap<>();
    private int nextPrototypeX;

    public FnMenuMachineLogic menuMachine(String key) {
        return menuMachines.get(key);
    }

    public ProcessingConsumerLogic processor(String key) {
        return processors.get(key);
    }

    public FnBlockWorkerLogic worker(String key) {
        return workers.get(key);
    }

    public TickingMachine generator(String key) {
        return generators.get(key);
    }

    public FnMaterialGeneratorLogic materialGenerator(String key) {
        return materialGenerators.get(key);
    }

    public Map<String, FnMaterialGeneratorLogic> materialGenerators() {
        return Collections.unmodifiableMap(materialGenerators);
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public int menuMachineCount() {
        return menuMachines.size();
    }

    public int processorCount() {
        return processors.size();
    }

    public int workerCount() {
        return workers.size();
    }

    public int generatorCount() {
        return generators.size();
    }

    public int materialGeneratorCount() {
        return materialGenerators.size();
    }

    /** @deprecated use {@link #processor(String)} or {@link #worker(String)} */
    @Deprecated
    public ElectricConsumerLogic consumer(String name) {
        ProcessingConsumerLogic proc = processors.get(name);
        if (proc != null) {
            return null;
        }
        return null;
    }

    /** @deprecated use {@link #generator(String)} */
    @Deprecated
    public int consumerCount() {
        return processorCount() + workerCount() + menuMachineCount() + materialGeneratorCount();
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        pack.addProcessor(
                api,
                Machines.SCRAP_RECYCLER,
                DEFAULT_CAPACITY,
                48L,
                15,
                Machines.SCRAP_RECYCLE_TYPE);
        pack.addProcessor(
                api,
                Machines.AMPLIFIER_STATION,
                DEFAULT_CAPACITY,
                64L,
                20,
                Machines.AMPLIFIER_TYPE);
        pack.addProcessor(
                api,
                UpstreamFnMaterials.FN_SCRAP_RECYCLER,
                DEFAULT_CAPACITY,
                48L,
                15,
                FnMachineRecipes.FN_SCRAP_RECYCLE);
        pack.addProcessor(
                api,
                UpstreamFnMaterials.FN_ASSEMBLY_STATION,
                DEFAULT_CAPACITY,
                64L,
                15,
                FnMachineRecipes.FN_ASSEMBLY);

        pack.addGenerator(api, Machines.FAL_GENERATOR, "fal_generator", 4_000L, 32L);
        pack.addFnGenerator(api, UpstreamFnMaterials.FN_FAL_GENERATOR_TIER1);
        pack.addFnGenerator(api, UpstreamFnMaterials.FN_FAL_GENERATOR_TIER2);
        pack.addFnGenerator(api, UpstreamFnDeepen.FN_FAL_GENERATOR_TIER3);
        pack.addFnGenerator(api, UpstreamFnDeepen.FN_FAL_GENERATOR_TIER4);
        pack.addFnGenerator(api, UpstreamFnDeepen.FN_FAL_GENERATOR_TIER5);
        pack.addFnGenerator(api, UpstreamFnDeepen.FN_FAL_GENERATOR_TIER6);
        pack.addFnGenerator(api, UpstreamFnDeepen.FN_FAL_GENERATOR_TIER7);
        pack.addFnGenerator(api, UpstreamFnDeepen.FN_FAL_GENERATOR_TIER8);
        for (SlimefunItemId tier : UpstreamFnResidual.allPowerExpansionIds()) {
            pack.addFnGenerator(api, tier);
        }

        for (SlimefunItemId machine : List.of(
                UpstreamFnDeepen.FN_FAL_TRANSFORMER_1,
                UpstreamFnDeepen.FN_FAL_TRANSFORMER_2,
                UpstreamFnDeepen.FN_FAL_TRANSFORMER_3)) {
            pack.addMenuMachine(
                    api,
                    machine,
                    DEFAULT_CAPACITY,
                    DEFAULT_ENERGY,
                    DEFAULT_TICKS,
                    FnMachineRecipes.transformerRecipes(api.catalog()));
        }
        for (SlimefunItemId machine : List.of(
                UpstreamFnDeepen.FN_FAL_COMPRESSOR_1,
                UpstreamFnDeepen.FN_FAL_COMPRESSOR_2,
                UpstreamFnDeepen.FN_FAL_COMPRESSOR_3)) {
            pack.addMenuMachine(
                    api,
                    machine,
                    DEFAULT_CAPACITY,
                    DEFAULT_ENERGY,
                    DEFAULT_TICKS,
                    FnMachineRecipes.compressorRecipes(api.catalog()));
        }
        for (SlimefunItemId machine : List.of(
                UpstreamFnDeepen.FN_FAL_CONDENSER_1,
                UpstreamFnDeepen.FN_FAL_CONDENSER_2,
                UpstreamFnDeepen.FN_FAL_CONDENSER_3)) {
            pack.addMenuMachine(
                    api,
                    machine,
                    DEFAULT_CAPACITY,
                    DEFAULT_ENERGY,
                    DEFAULT_TICKS,
                    FnMachineRecipes.condenserRecipes(api.catalog()));
        }
        for (SlimefunItemId machine : List.of(
                UpstreamFnDeepen.FN_FAL_RECYCLER_1,
                UpstreamFnDeepen.FN_FAL_RECYCLER_2,
                UpstreamFnDeepen.FN_FAL_RECYCLER_3)) {
            pack.addMenuMachine(
                    api,
                    machine,
                    DEFAULT_CAPACITY,
                    DEFAULT_ENERGY,
                    DEFAULT_TICKS,
                    FnMachineRecipes.recyclerRecipes(api.catalog()));
        }
        pack.addMenuMachine(
                api,
                UpstreamFnDeepen.FN_FAL_DOWNGRADER,
                DEFAULT_CAPACITY,
                DEFAULT_ENERGY,
                DEFAULT_TICKS,
                FnMachineRecipes.downgraderRecipes(api.catalog()));
        pack.addMenuMachine(
                api,
                UpstreamFnDeepen.FN_GEM_ALTAR,
                DEFAULT_CAPACITY,
                DEFAULT_ENERGY,
                DEFAULT_TICKS,
                FnMachineRecipes.gemAltarRecipes(api.recipes()));
        pack.addMenuMachine(
                api,
                UpstreamFnDeepen.FN_GEM_UPGRADER,
                DEFAULT_CAPACITY,
                DEFAULT_ENERGY,
                DEFAULT_TICKS,
                FnMachineRecipes.gemUpgraderRecipes());
        pack.addMenuMachine(
                api,
                UpstreamFnDeepen.FN_GEM_DOWNGRADER,
                DEFAULT_CAPACITY,
                DEFAULT_ENERGY,
                DEFAULT_TICKS,
                FnMachineRecipes.gemDowngraderRecipes());
        pack.addMenuMachine(
                api,
                UpstreamFnResidual.FN_MAGIC_ALTAR,
                DEFAULT_CAPACITY,
                DEFAULT_ENERGY,
                20,
                FnMachineRecipes.magicAltarRecipes(api.recipes()));
        pack.addMenuMachine(
                api,
                UpstreamFnResidual.FN_STICK_ALTAR,
                DEFAULT_CAPACITY,
                DEFAULT_ENERGY,
                20,
                FnMachineRecipes.stickAltarRecipes(api.recipes()));
        for (SlimefunItemId jukebox : List.of(
                UpstreamFnResidual.FN_JUKEBOX_I,
                UpstreamFnResidual.FN_JUKEBOX_II,
                UpstreamFnResidual.FN_JUKEBOX_III)) {
            pack.addMenuMachine(
                    api, jukebox, DEFAULT_CAPACITY, DEFAULT_ENERGY, 10, FnMachineRecipes.jukeboxRecipes());
        }

        pack.addWorker(
                api,
                UpstreamFnDeepen.FN_BLOCK_BREAKER_I,
                UpstreamFnDeepen.FN_BLOCK_BREAKER_I.path(),
                DEFAULT_CAPACITY,
                DEFAULT_ENERGY,
                12);
        pack.addWorker(
                api,
                UpstreamFnDeepen.FN_BLOCK_BREAKER_II,
                UpstreamFnDeepen.FN_BLOCK_BREAKER_II.path(),
                DEFAULT_CAPACITY,
                DEFAULT_ENERGY,
                6);
        pack.addWorker(
                api,
                UpstreamFnDeepen.FN_BLOCK_BREAKER_III,
                UpstreamFnDeepen.FN_BLOCK_BREAKER_III.path(),
                DEFAULT_CAPACITY,
                DEFAULT_ENERGY,
                2);
        for (SlimefunItemId machine : List.of(UpstreamFnDeepen.FN_BLOCK_ROTATOR, UpstreamFnDeepen.FN_AUTO_LADDER)) {
            pack.addWorker(api, machine, machine.path(), DEFAULT_CAPACITY, DEFAULT_ENERGY, DEFAULT_TICKS);
        }

        for (SlimefunItemId generatorId : UpstreamFnResidual.allMaterialGeneratorIds()) {
            if (generatorId.equals(UpstreamFnResidual.FMG_GENERATOR_MULTIBLOCK)) {
                continue;
            }
            boolean broken = generatorId.path().endsWith("_broken");
            pack.addMaterialGenerator(
                    api,
                    generatorId,
                    DEFAULT_CAPACITY,
                    0L,
                    FnUpstreamMaterialGeneratorTicks.ticksFor(generatorId),
                    FnMachineRecipes.materialGeneratorOutput(generatorId),
                    broken,
                    true);
        }

        return pack;
    }

    private void addProcessor(
            SlimefunApi api,
            SlimefunItemId id,
            long capacity,
            long energyPerTick,
            int ticksPerCycle,
            io.github.imazere.slimefun.api.recipe.RecipeType recipeType) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        ProcessingConsumerLogic logic = new ProcessingConsumerLogic(
                id.path(),
                node,
                energyPerTick,
                ticksPerCycle,
                api.recipes(),
                recipeType,
                () -> api.menus().get(demo));
        api.ticker().register(logic);
        processors.put(id.path(), logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        final io.github.imazere.slimefun.api.recipe.RecipeType type = recipeType;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx ->
                                        new ProcessingConsumerLogic(
                                                id.path(),
                                                requireEnergy(ctx),
                                                ept,
                                                tpc,
                                                api.recipes(),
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
            List<FnMachineRecipe> recipes) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        FnMenuMachineLogic logic = new FnMenuMachineLogic(
                id.path(), node, energyPerTick, ticksPerCycle, recipes, () -> api.menus().get(demo));
        api.ticker().register(logic);
        menuMachines.put(id.path(), logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        final List<FnMachineRecipe> recipeList = recipes;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx ->
                                        new FnMenuMachineLogic(
                                                id.path(),
                                                requireEnergy(ctx),
                                                ept,
                                                tpc,
                                                recipeList,
                                                () -> api.menus().get(ctx.location()),
                                                () -> Optional.of(ctx.location())))
                                .build());
    }

    private void addWorker(
            SlimefunApi api,
            SlimefunItemId id,
            String key,
            long capacity,
            long energyPerTick,
            int ticksPerCycle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        FnBlockWorkerLogic logic = new FnBlockWorkerLogic(key, node, energyPerTick, ticksPerCycle, id);
        api.ticker().register(logic);
        workers.put(key, logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx -> {
                                    FnBlockWorkerLogic placed =
                                            new FnBlockWorkerLogic(key, requireEnergy(ctx), ept, tpc, id);
                                    placed.bind(ctx.location());
                                    return placed;
                                })
                                .build());
    }

    private void addMaterialGenerator(
            SlimefunApi api,
            SlimefunItemId id,
            long capacity,
            long energyPerTick,
            int ticksPerCycle,
            io.github.imazere.slimefun.api.inventory.LogicalItemStack output,
            boolean broken,
            boolean upstreamStyle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        FnMaterialGeneratorLogic logic = new FnMaterialGeneratorLogic(
                id.path(),
                node,
                energyPerTick,
                ticksPerCycle,
                output,
                broken,
                () -> api.menus().get(demo),
                upstreamStyle);
        api.ticker().register(logic);
        materialGenerators.put(id.path(), logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        final io.github.imazere.slimefun.api.inventory.LogicalItemStack out = output;
        final boolean isBroken = broken;
        final boolean upstream = upstreamStyle;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx -> {
                                    FnMaterialGeneratorLogic placed = new FnMaterialGeneratorLogic(
                                            id.path(),
                                            requireEnergy(ctx),
                                            ept,
                                            tpc,
                                            out,
                                            isBroken,
                                            () -> api.menus().get(ctx.location()),
                                            upstream);
                                    placed.bind(ctx.location());
                                    return placed;
                                })
                                .build());
    }

    private void addGenerator(SlimefunApi api, SlimefunItemId id, String key, long capacity, long perTick) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        GeneratorLogic logic = new GeneratorLogic(key, node, perTick);
        api.ticker().register(logic);
        generators.put(key, logic);
        behaviors.add(logic);

        final long ept = perTick;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> new GeneratorLogic(key, requireEnergy(ctx), ept))
                                .build());
    }

    private void addFnGenerator(SlimefunApi api, SlimefunItemId id) {
        String key = id.path();
        FnUpstreamGeneratorRates.Profile profile = FnUpstreamGeneratorRates.forId(id);
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, profile.capacity());
        api.energy().addNode(node);
        StaticWorldEnvironmentView prototypeEnv =
                new StaticWorldEnvironmentView("minecraft:overworld").dayTime(6_000L);
        MachineLocation loc = nextPrototype();
        FnDayNightGeneratorLogic logic = new FnDayNightGeneratorLogic(
                key,
                node,
                prototypeEnv,
                loc.x().orElse(0),
                loc.y().orElse(64),
                loc.z().orElse(0),
                profile);
        api.ticker().register(logic);
        generators.put(key, logic);
        behaviors.add(logic);

        final FnUpstreamGeneratorRates.Profile rates = profile;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, profile.capacity())
                                .logic(ctx -> placeFnGenerator(ctx, key, rates))
                                .build());
    }

    private static FnDayNightGeneratorLogic placeFnGenerator(
            PlacedMachineContext ctx, String key, FnUpstreamGeneratorRates.Profile profile) {
        WorldEnvironmentView env = ctx.environment().orElseGet(() -> new StaticWorldEnvironmentView("minecraft:overworld")
                .dayTime(6_000L));
        MachineLocation loc = ctx.location();
        return new FnDayNightGeneratorLogic(
                key,
                requireEnergy(ctx),
                env,
                loc.x().orElse(0),
                loc.y().orElse(64),
                loc.z().orElse(0),
                profile);
    }

    private MachineLocation nextPrototype() {
        return MachineLocation.of("fnamplifications:prototype", nextPrototypeX++, 64, 0);
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}