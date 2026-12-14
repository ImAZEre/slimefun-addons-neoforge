package io.github.imazere.foxymachines.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.foxymachines.items.UpstreamFoxyMachines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;

/** Wires FoxyMachines logics + {@link MachineDefinition}s (dual prototype + place→BE). */
public final class MachineBehaviors {
    public static final long ELECTRIC_FURNACE_CAPACITY = 5_000L;
    public static final long IMPROVEMENT_CHAMBER_CAPACITY = 10_000L;
    public static final long IMPROVEMENT_FORGE_CAPACITY = 15_000L;
    public static final long ELECTRIC_GOLD_REFINERY_CAPACITY = 12_000L;
    public static final long POTION_MIXER_CAPACITY = 6_000L;

    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, FoxyMenuMachineLogic> menuMachines = new LinkedHashMap<>();
    private ElectricFurnaceLogic electricFurnace;
    private ImprovementChamberLogic improvementChamber;
    private int nextPrototypeX;

    public ElectricFurnaceLogic electricFurnace() {
        return electricFurnace;
    }

    public ImprovementChamberLogic improvementChamber() {
        return improvementChamber;
    }

    public FoxyMenuMachineLogic improvementForge() {
        return menuMachines.get(Machines.IMPROVEMENT_FORGE.path());
    }

    public FoxyMenuMachineLogic electricGoldRefinery() {
        return menuMachines.get(Machines.ELECTRIC_GOLD_REFINERY.path());
    }

    public FoxyMenuMachineLogic potionMixer() {
        return menuMachines.get(Machines.POTION_MIXER.path());
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        pack.registerPortSliceConsumers(api);
        pack.addMenuMachine(
                api,
                UpstreamFoxyMachines.IMPROVEMENT_FORGE,
                IMPROVEMENT_FORGE_CAPACITY,
                ImprovementForgeLogic.ENERGY_PER_TICK,
                ImprovementForgeLogic.TICKS_PER_FORGE,
                FoxyMachineRecipes.improvementForgeRecipes());
        pack.addMenuMachine(
                api,
                UpstreamFoxyMachines.ELECTRIC_GOLD_REFINERY,
                ELECTRIC_GOLD_REFINERY_CAPACITY,
                ElectricGoldRefineryLogic.ENERGY_PER_TICK,
                ElectricGoldRefineryLogic.TICKS_PER_REFINE,
                FoxyMachineRecipes.electricGoldRefineryRecipes(api.catalog()));
        pack.addMenuMachine(
                api,
                UpstreamFoxyMachines.POTION_MIXER,
                POTION_MIXER_CAPACITY,
                PotionMixerLogic.ENERGY_PER_TICK,
                PotionMixerLogic.TICKS_PER_MIX,
                FoxyMachineRecipes.potionMixerRecipes());

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.CHUNK_LOADER)
                                .logic(ctx -> () -> 0)
                                .build());

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE)
                                .logic(ctx -> () -> 0)
                                .build());
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS)
                                .logic(ctx -> () -> 0)
                                .build());

        return pack;
    }

    private void registerPortSliceConsumers(SlimefunApi api) {
        EnergyNode electricFurnaceNode =
                EnergyNode.create(EnergyNodeType.CONSUMER, ELECTRIC_FURNACE_CAPACITY);
        api.energy().addNode(electricFurnaceNode);
        electricFurnace = new ElectricFurnaceLogic(electricFurnaceNode);
        api.ticker().register(electricFurnace);
        behaviors.add(electricFurnace);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.ELECTRIC_FURNACE)
                                .energy(EnergyNodeType.CONSUMER, ELECTRIC_FURNACE_CAPACITY)
                                .logic(ctx -> new ElectricFurnaceLogic(requireEnergy(ctx)))
                                .build());

        EnergyNode improvementChamberNode =
                EnergyNode.create(EnergyNodeType.CONSUMER, IMPROVEMENT_CHAMBER_CAPACITY);
        api.energy().addNode(improvementChamberNode);
        improvementChamber = new ImprovementChamberLogic(improvementChamberNode);
        api.ticker().register(improvementChamber);
        behaviors.add(improvementChamber);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.IMPROVEMENT_CHAMBER)
                                .energy(EnergyNodeType.CONSUMER, IMPROVEMENT_CHAMBER_CAPACITY)
                                .logic(ctx -> new ImprovementChamberLogic(requireEnergy(ctx)))
                                .build());
    }

    private void addMenuMachine(
            SlimefunApi api,
            SlimefunItemId id,
            long capacity,
            long energyPerTick,
            int ticksPerCycle,
            List<FoxyMachineRecipe> recipes) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        FoxyMenuMachineLogic logic =
                new FoxyMenuMachineLogic(
                        id.path(),
                        node,
                        energyPerTick,
                        ticksPerCycle,
                        recipes,
                        () -> api.menus().get(demo));
        api.ticker().register(logic);
        menuMachines.put(id.path(), logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        final List<FoxyMachineRecipe> recipeList = recipes;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx ->
                                        new FoxyMenuMachineLogic(
                                                id.path(),
                                                requireEnergy(ctx),
                                                ept,
                                                tpc,
                                                recipeList,
                                                () -> api.menus().get(ctx.location())))
                                .build());
    }

    private MachineLocation nextPrototype() {
        return MachineLocation.of("foxymachines:prototype", nextPrototypeX++, 64, 0);
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}