package io.github.imazere.ultimategenerators2.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.ultimategenerators2.items.Machines;
import io.github.imazere.ultimategenerators2.items.UpstreamUg2;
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
 * Wires UltimateGenerators2 machine logics into the core ticker + energy network,
 * and registers {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, ElectricConsumerLogic> consumers = new LinkedHashMap<>();
    private final Map<String, GeneratorLogic> generators = new LinkedHashMap<>();

    public ElectricConsumerLogic consumer(String name) { return consumers.get(name); }
    public GeneratorLogic generator(String name) { return generators.get(name); }
    public List<Object> behaviors() { return Collections.unmodifiableList(behaviors); }
    public int consumerCount() { return consumers.size(); }
    public int generatorCount() { return generators.size(); }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();
        pack.addGenerator(api, Machines.BIO_GENERATOR, "bio_generator", 4000L, 32L);
        pack.addSolarGenerator(
                api, Machines.ADVANCED_SOLAR_GENERATOR, "advanced_solar_generator", 8000L, 64L);
        pack.addGenerator(api, Machines.ENDER_GENERATOR, "ender_generator", 16000L, 128L);
        pack.addGenerator(api, Machines.MAGMA_GENERATOR, "magma_generator", 32000L, 256L);


        pack.addConsumer(api, UpstreamUg2.DIESEL_REFINERY, "diesel_refinery", 10000L, 64L, 15);
        pack.addConsumer(api, UpstreamUg2.BIOMASS_EXTRACTION_MACHINE, "biomass_extraction_machine", 10000L, 64L, 15);
        pack.addConsumer(api, UpstreamUg2.BIOFUEL_REFINERY, "biofuel_refinery", 12000L, 80L, 15);
        pack.addGenerator(api, UpstreamUg2.ENDLESS_GENERATOR, "endless_generator", 64000L, 512L);
        pack.addGenerator(api, UpstreamUg2.DIESEL_GENERATOR, "diesel_generator", 16000L, 128L);
        pack.addGenerator(api, UpstreamUg2.BIOFUEL_GENERATOR, "biofuel_generator", 16000L, 128L);
        pack.addGenerator(api, UpstreamUg2.DRAGON_BREATH_GENERATOR, "dragon_breath_generator", 32000L, 256L);
        pack.addGenerator(api, UpstreamUg2.REACTION_GENERATOR, "reaction_generator", 32000L, 256L);
        pack.addGenerator(api, UpstreamUg2.ENDER_CRYSTAL_GENERATOR, "ender_crystal_generator", 48000L, 384L);
        pack.addConsumer(api, UpstreamUg2.HEAVY_WATER_REFINING_MACHINE, "heavy_water_refining_machine", 12000L, 72L, 15);
        pack.addSolarGenerator(api, UpstreamUg2.QUANTUM_SOLAR_GENERATOR, "quantum_solar_generator", 64000L, 512L);

        return pack;
    }

    private void addConsumer(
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

    private void addSolarGenerator(
            SlimefunApi api, SlimefunItemId id, String key, long capacity, long perTick) {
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
                                .logic(ctx -> placeSolar(ctx, ept))
                                .build());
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

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}
