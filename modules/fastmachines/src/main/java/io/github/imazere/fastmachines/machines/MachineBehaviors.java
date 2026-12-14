package io.github.imazere.fastmachines.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.fastmachines.items.Machines;
import io.github.imazere.fastmachines.items.UpstreamFastMachines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Wires FastMachines machine logics into the core ticker + energy network,
 * and registers {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    public static final long BASIC_CAPACITY = 1_024L;
    public static final long BASIC_ENERGY_PER_TICK = 8L;
    public static final int BASIC_TICKS_PER_CYCLE = 1;
    public static final long INFINITY_CAPACITY = 100_000_000L;
    public static final long INFINITY_ENERGY_PER_TICK = 10_000_000L;

    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, FastMachineLogic> fastMachines = new LinkedHashMap<>();
    private final Map<String, ElectricConsumerLogic> consumers = new LinkedHashMap<>();

    private int nextPrototypeX;

    public FastMachineLogic fastMachine(String name) {
        return fastMachines.get(name);
    }

    public ElectricConsumerLogic consumer(String name) {
        return consumers.get(name);
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public int fastMachineCount() {
        return fastMachines.size();
    }

    public int consumerCount() {
        return consumers.size();
    }

    public int generatorCount() {
        return 0;
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        pack.addPortConsumer(api, Machines.FAST_CRUSHER, "fast_crusher", 10_000L, 64L, 20);
        pack.addPortConsumer(api, Machines.FAST_PRESS, "fast_press", 14_000L, 96L, 30);

        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_CRAFTING_TABLE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                BASIC_CAPACITY,
                BASIC_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_FURNACE,
                RecipeType.SMELTERY,
                BASIC_CAPACITY,
                BASIC_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_ENHANCED_CRAFTING_TABLE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                BASIC_CAPACITY,
                BASIC_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_GRIND_STONE,
                RecipeType.GRIND_STONE,
                BASIC_CAPACITY,
                BASIC_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_JUICER,
                new RecipeType("slimefun", "juicer"),
                BASIC_CAPACITY,
                BASIC_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_ORE_CRUSHER,
                RecipeType.ORE_CRUSHER,
                BASIC_CAPACITY,
                BASIC_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_ORE_WASHER,
                new RecipeType("slimefun", "ore_washer"),
                BASIC_CAPACITY,
                BASIC_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_COMPRESSOR,
                new RecipeType("slimefun", "compressor"),
                BASIC_CAPACITY,
                BASIC_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_PRESSURE_CHAMBER,
                new RecipeType("slimefun", "pressure_chamber"),
                BASIC_CAPACITY,
                BASIC_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_ANCIENT_ALTAR,
                RecipeType.ANCIENT_ALTAR,
                BASIC_CAPACITY,
                BASIC_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_ARMOR_FORGE,
                RecipeType.ARMOR_FORGE,
                BASIC_CAPACITY,
                BASIC_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_MAGIC_WORKBENCH,
                RecipeType.MAGIC_WORKBENCH,
                BASIC_CAPACITY,
                BASIC_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_TABLE_SAW,
                FastMachineRecipeTypes.TABLE_SAW,
                BASIC_CAPACITY,
                BASIC_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_COMPOSTER,
                FastMachineRecipeTypes.COMPOSTER,
                BASIC_CAPACITY,
                BASIC_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_PANNING_MACHINE,
                new RecipeType("slimefun", "gold_pan"),
                BASIC_CAPACITY,
                BASIC_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_SMELTERY,
                RecipeType.SMELTERY,
                BASIC_CAPACITY,
                BASIC_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_INFINITY_WORKBENCH,
                FastMachineRecipeTypes.INFINITY_FORGE,
                INFINITY_CAPACITY,
                INFINITY_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_MOB_DATA_INFUSER,
                FastMachineRecipeTypes.MOB_DATA_INFUSER,
                INFINITY_CAPACITY,
                INFINITY_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_SLIMEFRAME_FOUNDRY,
                FastMachineRecipeTypes.SLIMEFRAME_FOUNDRY,
                BASIC_CAPACITY,
                BASIC_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_INFINITY_WORKBENCH_2,
                FastMachineRecipeTypes.IE_INFINITY_FORGE,
                INFINITY_CAPACITY,
                INFINITY_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);
        pack.addFastMachine(
                api,
                UpstreamFastMachines.FAST_MOB_DATA_INFUSER_2,
                FastMachineRecipeTypes.IE_MOB_DATA_INFUSER,
                INFINITY_CAPACITY,
                INFINITY_ENERGY_PER_TICK,
                BASIC_TICKS_PER_CYCLE);

        return pack;
    }

    private void addFastMachine(
            SlimefunApi api,
            SlimefunItemId id,
            RecipeType recipeType,
            long capacity,
            long energyPerTick,
            int ticksPerCycle) {
        String key = id.path();
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        FastMachineLogic logic =
                new FastMachineLogic(
                        key,
                        node,
                        energyPerTick,
                        ticksPerCycle,
                        api.recipes(),
                        recipeType,
                        () -> api.menus().get(demo));
        api.ticker().register(logic);
        fastMachines.put(key, logic);
        behaviors.add(logic);

        final long ept = energyPerTick;
        final int tpc = ticksPerCycle;
        final RecipeType type = recipeType;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx ->
                                        new FastMachineLogic(
                                                key,
                                                requireEnergy(ctx),
                                                ept,
                                                tpc,
                                                api.recipes(),
                                                type,
                                                () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addPortConsumer(
            SlimefunApi api,
            SlimefunItemId id,
            String key,
            long capacity,
            long perTick,
            int ticksPerCycle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        ElectricConsumerLogic logic = new ElectricConsumerLogic(key, node, perTick, ticksPerCycle);
        api.ticker().register(logic);
        consumers.put(key, logic);
        behaviors.add(logic);

        final long ept = perTick;
        final int tpc = ticksPerCycle;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx -> new ElectricConsumerLogic(key, requireEnergy(ctx), ept, tpc))
                                .build());
    }

    private MachineLocation nextPrototype() {
        return MachineLocation.of("minecraft:overworld", nextPrototypeX++, 64, 0);
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}