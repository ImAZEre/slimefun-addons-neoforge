package io.github.imazere.gastronomicon.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;

import java.util.Set;

import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;

/** Wires Gastronomicon workstations into menu-backed recipe consumers and passive producers. */
public final class MachineBehaviors {
    public static final long MANUAL_CAPACITY = 1L;
    public static final long ELECTRIC_STOVE_CAPACITY = 4_000L;
    public static final long FERMENTER_CAPACITY = 5_000L;
    public static final long GRAIN_MILL_CAPACITY = 4_096L;
    public static final long ELECTRIC_KITCHEN_CAPACITY = 8_192L;
    public static final long FISHING_NET_CAPACITY = 4_096L;
    public static final long TRAP_CAPACITY = 1L;

    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, GastroRecipeMachineLogic> recipeMachines = new LinkedHashMap<>();
    private final Map<String, GastroPassiveProducerLogic> passiveMachines = new LinkedHashMap<>();
    private final Map<String, MultiStoveMachineLogic> multiStoves = new LinkedHashMap<>();
    private final Map<String, ElectricKitchenChefLogic> chefKitchens = new LinkedHashMap<>();
    private ChefAndroidTrainerLogic chefTrainer;
    private int prototypeX;

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public GastroRecipeMachineLogic recipeMachine(String key) {
        return recipeMachines.get(key);
    }

    public GastroPassiveProducerLogic passiveMachine(String key) {
        return passiveMachines.get(key);
    }

    public GastroRecipeMachineLogic grainMill() {
        return recipeMachines.get(Machines.GRAIN_MILL.path());
    }

    public ElectricKitchenChefLogic electricKitchen() {
        return chefKitchens.get(Machines.ELECTRIC_KITCHEN.path());
    }

    public GastroPassiveProducerLogic fishingNet() {
        return passiveMachines.get(Machines.FISHING_NET.path());
    }

    public MultiStoveMachineLogic multiStove() {
        return multiStoves.get(Machines.MULTI_STOVE.path());
    }

    public ChefAndroidTrainerLogic chefTrainer() {
        return chefTrainer;
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();
        RecipeRegistry recipes = api.recipes();

        pack.addRecipeMachine(
                api, Machines.CULINARY_WORKBENCH, MANUAL_CAPACITY, 0L, 8, recipes, Machines.CULINARY_WORKBENCH_TYPE);
        pack.addMultiStove(api, recipes);
        pack.addRecipeMachine(api, Machines.GRAIN_MILL, MANUAL_CAPACITY, 0L, 8, recipes, Machines.GRAIN_MILL_TYPE);
        pack.addRecipeMachine(api, Machines.MILL, MANUAL_CAPACITY, 0L, 8, recipes, Machines.GRAIN_MILL_TYPE);
        pack.addRecipeMachine(api, Machines.FERMENTER, MANUAL_CAPACITY, 0L, 24, recipes, Machines.FERMENTER_TYPE);
        pack.addRecipeMachine(
                api, Machines.LARGE_FERMENTER, MANUAL_CAPACITY, 0L, 12, recipes, Machines.FERMENTER_TYPE);
        pack.addRecipeMachine(
                api, Machines.REFRIGERATOR, MANUAL_CAPACITY, 0L, 14, recipes, Machines.REFRIGERATOR_TYPE);

        pack.addRecipeMachine(
                api, Machines.ELECTRIC_STOVE, ELECTRIC_STOVE_CAPACITY, 24L, 12, recipes, Machines.ELECTRIC_STOVE_TYPE);
        pack.addChefKitchen(
                api, Machines.ELECTRIC_KITCHEN, ELECTRIC_KITCHEN_CAPACITY, 32L, 16, recipes, Machines.ELECTRIC_KITCHEN_TYPE);
        pack.addChefKitchen(
                api,
                Machines.ELECTRIC_KITCHEN_I,
                ELECTRIC_KITCHEN_CAPACITY,
                32L,
                16,
                recipes,
                Machines.ELECTRIC_KITCHEN_TYPE);
        pack.addChefKitchen(
                api,
                Machines.ELECTRIC_KITCHEN_II,
                ELECTRIC_KITCHEN_CAPACITY,
                48L,
                12,
                recipes,
                Machines.ELECTRIC_KITCHEN_TYPE);
        pack.addChefKitchen(
                api,
                Machines.ELECTRIC_KITCHEN_III,
                ELECTRIC_KITCHEN_CAPACITY,
                64L,
                8,
                recipes,
                Machines.ELECTRIC_KITCHEN_TYPE);

        pack.addFishingNet(api, Machines.FISHING_NET, FISHING_NET_CAPACITY, 8L, 40, 1);
        pack.addFishingNet(api, Machines.FISHING_NET_I, FISHING_NET_CAPACITY, 8L, 32, 1);
        pack.addFishingNet(api, Machines.FISHING_NET_II, FISHING_NET_CAPACITY, 12L, 24, 2);
        pack.addFishingNet(api, Machines.FISHING_NET_III, FISHING_NET_CAPACITY, 16L, 16, 4);

        pack.addBiomeTrap(
                api,
                Machines.HUNTING_TRAP,
                TRAP_CAPACITY,
                0L,
                60,
                1,
                GastroTrapLoot::rollHunting,
                loc -> true,
                ctx -> loc -> true);
        pack.addBiomeTrap(
                api,
                Tools.CRAB_TRAP,
                TRAP_CAPACITY,
                0L,
                48,
                1,
                GastroTrapLoot::rollCrab,
                loc -> FishingNetPlacement.canProduce(loc, Optional.empty()),
                ctx -> loc -> FishingNetPlacement.canProduce(loc, ctx.environment()));

        pack.addChefKitchen(
                api,
                Machines.CHEF_ANDROID,
                ELECTRIC_KITCHEN_CAPACITY,
                32L,
                16,
                recipes,
                Machines.ELECTRIC_KITCHEN_TYPE);

        pack.addChefTrainer(api);

        return pack;
    }

    private void addChefTrainer(SlimefunApi api) {
        MachineLocation demo = nextPrototype();
        chefTrainer =
                new ChefAndroidTrainerLogic(
                        () -> api.menus().get(demo), () -> attributedPlayer(demo));
        api.ticker().register(chefTrainer);
        behaviors.add(chefTrainer);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.CHEF_ANDROID_TRAINER)
                                .logic(
                                        ctx ->
                                                new ChefAndroidTrainerLogic(
                                                        () -> api.menus().get(ctx.location()),
                                                        () -> attributedPlayer(ctx.location())))
                                .build());
    }

    private void addChefKitchen(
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
        ElectricKitchenChefLogic logic =
                new ElectricKitchenChefLogic(
                        node,
                        energyPerTick,
                        ticksPerCycle,
                        recipes,
                        recipeType,
                        () -> api.menus().get(demo),
                        () -> attributedPlayer(demo));
        api.ticker().register(logic);
        chefKitchens.put(id.path(), logic);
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
                                                new ElectricKitchenChefLogic(
                                                        requireEnergy(ctx),
                                                        ept,
                                                        tpc,
                                                        recipes,
                                                        type,
                                                        () -> api.menus().get(ctx.location()),
                                                        () -> attributedPlayer(ctx.location())))
                                .build());
    }

    private void addMultiStove(SlimefunApi api, RecipeRegistry recipes) {
        SlimefunItemId id = Machines.MULTI_STOVE;
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, MANUAL_CAPACITY);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        MultiStoveMachineLogic logic =
                new MultiStoveMachineLogic(
                        id.path(),
                        node,
                        0L,
                        10,
                        recipes,
                        Machines.MULTI_STOVE_TYPE,
                        () -> api.menus().get(demo),
                        () -> demo,
                        () -> attributedPlayer(demo));
        api.ticker().register(logic);
        multiStoves.put(id.path(), logic);
        behaviors.add(logic);

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, MANUAL_CAPACITY)
                                .logic(
                                        ctx ->
                                                new MultiStoveMachineLogic(
                                                        id.path(),
                                                        requireEnergy(ctx),
                                                        0L,
                                                        10,
                                                        recipes,
                                                        Machines.MULTI_STOVE_TYPE,
                                                        () -> api.menus().get(ctx.location()),
                                                        ctx::location,
                                                        () -> attributedPlayer(ctx.location())))
                                .build());
    }

    private void addFishingNet(
            SlimefunApi api,
            SlimefunItemId id,
            long capacity,
            long energyPerTick,
            int ticksPerCycle,
            int batchCount) {
        addPassiveProducer(
                api,
                id,
                capacity,
                energyPerTick,
                ticksPerCycle,
                batchCount,
                GastroMachineRecipes.fishingLoot(),
                loc -> FishingNetPlacement.canProduce(loc, Optional.empty()),
                ctx -> loc -> FishingNetPlacement.canProduce(loc, ctx.environment()));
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
        Set<Integer> recipeInputSlots = GastroStationInputSlots.forMachine(id);
        Set<Integer> containerSlots = containerSlotsFor(id);
        Set<Integer> toolSlots = toolSlotsFor(id);
        Set<Integer> waterSlots = waterCatalystSlotsFor(id, recipeType);
        GastroRecipeMachineLogic logic =
                new GastroRecipeMachineLogic(
                        id.path(),
                        node,
                        energyPerTick,
                        ticksPerCycle,
                        recipes,
                        recipeType,
                        recipeInputSlots,
                        containerSlots,
                        toolSlots,
                        waterSlots,
                        () -> api.menus().get(demo),
                        () -> attributedPlayer(demo));
        api.ticker().register(logic);
        recipeMachines.put(id.path(), logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        final RecipeType type = recipeType;
        final Set<Integer> inputSlots = recipeInputSlots;
        final Set<Integer> containers = containerSlots;
        final Set<Integer> tools = toolSlots;
        final Set<Integer> waterSlotsFinal = waterSlots;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx ->
                                                new GastroRecipeMachineLogic(
                                                        id.path(),
                                                        requireEnergy(ctx),
                                                        ept,
                                                        tpc,
                                                        recipes,
                                                        type,
                                                        inputSlots,
                                                        containers,
                                                        tools,
                                                        waterSlotsFinal,
                                                        () -> api.menus().get(ctx.location()),
                                                        () -> attributedPlayer(ctx.location())))
                                .build());
    }

    private static Set<Integer> containerSlotsFor(SlimefunItemId id) {
        if (Machines.CULINARY_WORKBENCH.equals(id)
                || Machines.REFRIGERATOR.equals(id)
                || Machines.ELECTRIC_KITCHEN.equals(id)
                || Machines.ELECTRIC_KITCHEN_I.equals(id)
                || Machines.ELECTRIC_KITCHEN_II.equals(id)
                || Machines.ELECTRIC_KITCHEN_III.equals(id)) {
            return GastroStationContainerSlots.WORKBENCH;
        }
        return GastroStationContainerSlots.COMPACT;
    }

    private static Set<Integer> waterCatalystSlotsFor(SlimefunItemId id, RecipeType recipeType) {
        if (GastroFermenterWater.requiresCatalyst(recipeType)
                && (Machines.FERMENTER.equals(id) || Machines.LARGE_FERMENTER.equals(id))) {
            return GastroFermenterWater.CATALYST_SLOTS;
        }
        return Set.of();
    }

    private static Set<Integer> toolSlotsFor(SlimefunItemId id) {
        if (Machines.FERMENTER.equals(id) || Machines.LARGE_FERMENTER.equals(id)) {
            return GastroStationToolSlots.FERMENTER;
        }
        if (Machines.CULINARY_WORKBENCH.equals(id)
                || Machines.ELECTRIC_KITCHEN.equals(id)
                || Machines.ELECTRIC_KITCHEN_I.equals(id)
                || Machines.ELECTRIC_KITCHEN_II.equals(id)
                || Machines.ELECTRIC_KITCHEN_III.equals(id)) {
            return GastroStationToolSlots.WORKBENCH;
        }
        return Set.of();
    }

    private void addBiomeTrap(
            SlimefunApi api,
            SlimefunItemId id,
            long capacity,
            long energyPerTick,
            int ticksPerCycle,
            int batchCount,
            java.util.function.BiFunction<
                            MachineLocation, java.util.Optional<WorldEnvironmentView>, LogicalItemStack>
                    roll,
            java.util.function.Predicate<MachineLocation> prototypeGate,
            java.util.function.Function<PlacedMachineContext, java.util.function.Predicate<MachineLocation>>
                    placedGateFactory) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        GastroBiomePassiveProducerLogic logic =
                new GastroBiomePassiveProducerLogic(
                        node,
                        energyPerTick,
                        ticksPerCycle,
                        batchCount,
                        roll,
                        java.util.Optional.empty(),
                        () -> api.menus().get(demo),
                        () -> demo,
                        prototypeGate);
        api.ticker().register(logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        final int batch = batchCount;
        final var roller = roll;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx -> {
                                            java.util.function.Predicate<MachineLocation> gate =
                                                    placedGateFactory.apply(ctx);
                                            return new GastroBiomePassiveProducerLogic(
                                                    requireEnergy(ctx),
                                                    ept,
                                                    tpc,
                                                    batch,
                                                    roller,
                                                    ctx.environment(),
                                                    () -> api.menus().get(ctx.location()),
                                                    ctx::location,
                                                    gate);
                                        })
                                .build());
    }

    private void addPassiveProducer(
            SlimefunApi api,
            SlimefunItemId id,
            long capacity,
            long energyPerTick,
            int ticksPerCycle,
            int batchCount,
            List<io.github.imazere.slimefun.api.inventory.LogicalItemStack> loot,
            Predicate<MachineLocation> prototypeGate,
            Function<PlacedMachineContext, Predicate<MachineLocation>> placedGateFactory) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        GastroPassiveProducerLogic logic =
                new GastroPassiveProducerLogic(
                        id.path(),
                        node,
                        energyPerTick,
                        ticksPerCycle,
                        batchCount,
                        loot,
                        () -> api.menus().get(demo),
                        () -> demo,
                        prototypeGate);
        api.ticker().register(logic);
        passiveMachines.put(id.path(), logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        final int batch = batchCount;
        final List<io.github.imazere.slimefun.api.inventory.LogicalItemStack> lootCopy = loot;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx -> {
                                            Predicate<MachineLocation> gate = placedGateFactory.apply(ctx);
                                            return new GastroPassiveProducerLogic(
                                                    id.path(),
                                                    requireEnergy(ctx),
                                                    ept,
                                                    tpc,
                                                    batch,
                                                    lootCopy,
                                                    () -> api.menus().get(ctx.location()),
                                                    ctx::location,
                                                    gate);
                                        })
                                .build());
    }

    private MachineLocation nextPrototype() {
        return MachineLocation.of("prototype", prototypeX++, 64, 0);
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }

    private static java.util.UUID attributedPlayer(MachineLocation location) {
        return GastroStationCrafterStore.playerAt(location).orElse(null);
    }
}