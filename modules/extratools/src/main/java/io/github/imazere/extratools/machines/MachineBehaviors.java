package io.github.imazere.extratools.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import io.github.imazere.extratools.items.Machines;
import io.github.imazere.extratools.items.UpstreamMachines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.catalog.gameplay.ProcessingConsumerLogic;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;

/**
 * Wires ExtraTools machine logics into the core ticker + energy network,
 * and registers {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    public static final long MACHINE_BUFFER = 256L;

    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, ExtraToolsMenuMachineLogic> menuMachines = new LinkedHashMap<>();
    private final Map<String, ProcessingConsumerLogic> processors = new LinkedHashMap<>();
    private final Map<String, CobblestoneGeneratorLogic> cobbleGens = new LinkedHashMap<>();
    private int nextPrototypeX;

    public ExtraToolsMenuMachineLogic menuMachine(String key) {
        return menuMachines.get(key);
    }

    public ProcessingConsumerLogic processor(String key) {
        return processors.get(key);
    }

    public CobblestoneGeneratorLogic cobbleGen(String key) {
        return cobbleGens.get(key);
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

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();
        api.ticker().register(CobblestoneGeneratorClock.instance());
        pack.behaviors.add(CobblestoneGeneratorClock.instance());

        pack.addToolForge(api);
        pack.addMenuMachine(
                api,
                UpstreamMachines.GOLD_TRANSMUTER,
                MACHINE_BUFFER,
                9L,
                14,
                ExtraToolsMachineRecipes.goldTransmuterRecipes(api.catalog()));
        pack.addMenuMachine(
                api,
                UpstreamMachines.ELECTRIC_COMPOSTER,
                MACHINE_BUFFER,
                9L,
                16,
                ExtraToolsMachineRecipes.electricComposterRecipes());
        pack.addMenuMachine(
                api,
                UpstreamMachines.ELECTRIC_COMPOSTER_2,
                MACHINE_BUFFER,
                25L,
                4,
                ExtraToolsMachineRecipes.electricComposterRecipes());
        pack.addMenuMachine(
                api,
                UpstreamMachines.VAPORIZER,
                MACHINE_BUFFER,
                16L,
                16,
                ExtraToolsMachineRecipes.vaporizerRecipes(api.catalog()));
        pack.addMenuMachine(
                api,
                UpstreamMachines.CONCRETE_FACTORY,
                MACHINE_BUFFER,
                8L,
                8,
                ExtraToolsMachineRecipes.concreteFactoryRecipes());
        pack.addMenuMachine(
                api,
                UpstreamMachines.PULVERIZER,
                MACHINE_BUFFER,
                25L,
                4,
                ExtraToolsMachineRecipes.pulverizerRecipes());
        pack.addCobblestoneGenerator(api, UpstreamMachines.COBBLESTONE_GENERATOR);

        return pack;
    }

    private void addToolForge(SlimefunApi api) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, 8_000L);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        ProcessingConsumerLogic logic =
                new ProcessingConsumerLogic(
                        Machines.TOOL_FORGE.path(),
                        node,
                        48L,
                        15,
                        api.recipes(),
                        Machines.TOOL_FORGE_TYPE,
                        () -> api.menus().get(demo));
        api.ticker().register(logic);
        processors.put(Machines.TOOL_FORGE.path(), logic);
        behaviors.add(logic);

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.TOOL_FORGE)
                                .energy(EnergyNodeType.CONSUMER, 8_000L)
                                .logic(ctx ->
                                        new ProcessingConsumerLogic(
                                                Machines.TOOL_FORGE.path(),
                                                requireEnergy(ctx),
                                                48L,
                                                15,
                                                api.recipes(),
                                                Machines.TOOL_FORGE_TYPE,
                                                () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addMenuMachine(
            SlimefunApi api,
            SlimefunItemId id,
            long capacity,
            long energyPerTick,
            int ticksPerCycle,
            List<ExtraToolsMachineRecipe> recipes) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        ExtraToolsMenuMachineLogic logic =
                new ExtraToolsMenuMachineLogic(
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
        final List<ExtraToolsMachineRecipe> recipeList = recipes;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx ->
                                        new ExtraToolsMenuMachineLogic(
                                                id.path(),
                                                requireEnergy(ctx),
                                                ept,
                                                tpc,
                                                recipeList,
                                                () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addCobblestoneGenerator(SlimefunApi api, SlimefunItemId id) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, CobblestoneGeneratorLogic.ENERGY_CAPACITY);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        CobblestoneGeneratorLogic logic = new CobblestoneGeneratorLogic(node, () -> api.menus().get(demo));
        api.ticker().register(logic);
        cobbleGens.put(id.path(), logic);
        behaviors.add(logic);

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, CobblestoneGeneratorLogic.ENERGY_CAPACITY)
                                .logic(ctx ->
                                        new CobblestoneGeneratorLogic(
                                                requireEnergy(ctx), () -> api.menus().get(ctx.location())))
                                .build());
    }

    private MachineLocation nextPrototype() {
        return MachineLocation.of("extratools:prototype", nextPrototypeX++, 64, 0);
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }

}