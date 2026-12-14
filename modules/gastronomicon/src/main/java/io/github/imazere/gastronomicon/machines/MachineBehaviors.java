package io.github.imazere.gastronomicon.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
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

    public GastroRecipeMachineLogic electricKitchen() {
        return recipeMachines.get(Machines.ELECTRIC_KITCHEN.path());
    }

    public GastroPassiveProducerLogic fishingNet() {
        return passiveMachines.get(Machines.FISHING_NET.path());
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();
        RecipeRegistry recipes = api.recipes();

        pack.addRecipeMachine(
                api, Machines.CULINARY_WORKBENCH, MANUAL_CAPACITY, 0L, 8, recipes, Machines.CULINARY_WORKBENCH_TYPE);
        pack.addRecipeMachine(api, Machines.MULTI_STOVE, MANUAL_CAPACITY, 0L, 10, recipes, Machines.MULTI_STOVE_TYPE);
        pack.addRecipeMachine(api, Machines.GRAIN_MILL, MANUAL_CAPACITY, 0L, 8, recipes, Machines.GRAIN_MILL_TYPE);
        pack.addRecipeMachine(api, Machines.MILL, MANUAL_CAPACITY, 0L, 8, recipes, Machines.GRAIN_MILL_TYPE);
        pack.addRecipeMachine(api, Machines.FERMENTER, MANUAL_CAPACITY, 0L, 24, recipes, Machines.FERMENTER_TYPE);
        pack.addRecipeMachine(
                api, Machines.LARGE_FERMENTER, MANUAL_CAPACITY, 0L, 12, recipes, Machines.FERMENTER_TYPE);
        pack.addRecipeMachine(
                api, Machines.REFRIGERATOR, MANUAL_CAPACITY, 0L, 14, recipes, Machines.REFRIGERATOR_TYPE);

        pack.addRecipeMachine(
                api, Machines.ELECTRIC_STOVE, ELECTRIC_STOVE_CAPACITY, 24L, 12, recipes, Machines.ELECTRIC_STOVE_TYPE);
        pack.addRecipeMachine(
                api, Machines.ELECTRIC_KITCHEN, ELECTRIC_KITCHEN_CAPACITY, 32L, 16, recipes, Machines.ELECTRIC_KITCHEN_TYPE);
        pack.addRecipeMachine(
                api,
                Machines.ELECTRIC_KITCHEN_I,
                ELECTRIC_KITCHEN_CAPACITY,
                32L,
                16,
                recipes,
                Machines.ELECTRIC_KITCHEN_TYPE);
        pack.addRecipeMachine(
                api,
                Machines.ELECTRIC_KITCHEN_II,
                ELECTRIC_KITCHEN_CAPACITY,
                48L,
                12,
                recipes,
                Machines.ELECTRIC_KITCHEN_TYPE);
        pack.addRecipeMachine(
                api,
                Machines.ELECTRIC_KITCHEN_III,
                ELECTRIC_KITCHEN_CAPACITY,
                64L,
                8,
                recipes,
                Machines.ELECTRIC_KITCHEN_TYPE);

        pack.addPassiveProducer(api, Machines.FISHING_NET, FISHING_NET_CAPACITY, 8L, 40, 1, GastroMachineRecipes.fishingLoot());
        pack.addPassiveProducer(api, Machines.FISHING_NET_I, FISHING_NET_CAPACITY, 8L, 32, 1, GastroMachineRecipes.fishingLoot());
        pack.addPassiveProducer(api, Machines.FISHING_NET_II, FISHING_NET_CAPACITY, 12L, 24, 2, GastroMachineRecipes.fishingLoot());
        pack.addPassiveProducer(api, Machines.FISHING_NET_III, FISHING_NET_CAPACITY, 16L, 16, 4, GastroMachineRecipes.fishingLoot());

        pack.addPassiveProducer(api, Machines.HUNTING_TRAP, TRAP_CAPACITY, 0L, 60, 1, GastroMachineRecipes.huntingTrapLoot());

        pack.addRecipeMachine(
                api,
                Machines.CHEF_ANDROID,
                ELECTRIC_KITCHEN_CAPACITY,
                32L,
                16,
                recipes,
                Machines.ELECTRIC_KITCHEN_TYPE);

        return pack;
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
        GastroRecipeMachineLogic logic =
                new GastroRecipeMachineLogic(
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
                                                new GastroRecipeMachineLogic(
                                                        id.path(),
                                                        requireEnergy(ctx),
                                                        ept,
                                                        tpc,
                                                        recipes,
                                                        type,
                                                        () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addPassiveProducer(
            SlimefunApi api,
            SlimefunItemId id,
            long capacity,
            long energyPerTick,
            int ticksPerCycle,
            int batchCount,
            List<io.github.imazere.slimefun.api.inventory.LogicalItemStack> loot) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        GastroPassiveProducerLogic logic =
                new GastroPassiveProducerLogic(
                        id.path(), node, energyPerTick, ticksPerCycle, batchCount, loot, () -> api.menus().get(demo));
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
                                        ctx ->
                                                new GastroPassiveProducerLogic(
                                                        id.path(),
                                                        requireEnergy(ctx),
                                                        ept,
                                                        tpc,
                                                        batch,
                                                        lootCopy,
                                                        () -> api.menus().get(ctx.location())))
                                .build());
    }

    private MachineLocation nextPrototype() {
        return MachineLocation.of("prototype", prototypeX++, 64, 0);
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}