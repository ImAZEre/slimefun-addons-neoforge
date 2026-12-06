package io.github.imazere.supreme.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.supreme.items.Machines;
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
 * Wires Supreme machine logics into the core ticker + energy network, and registers
 * {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    public static final long CORE_FORGE_CAPACITY = 12_000L;
    public static final long SUPREME_SMELTERY_CAPACITY = 16_000L;
    public static final long TITANIUM_CAPACITOR_CAPACITY = 1_000_000L;
    public static final long ADAMANTIUM_CAPACITOR_CAPACITY = 4_000_000L;
    public static final long AURUM_CAPACITOR_CAPACITY = 8_000_000L;
    public static final long THORNIUM_CAPACITOR_CAPACITY = 16_000_000L;
    public static final long SUPREME_CAPACITOR_CAPACITY = 64_000_000L;

    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, ElectricConsumerLogic> consumers = new LinkedHashMap<>();
    private final Map<String, GeneratorLogic> generators = new LinkedHashMap<>();
    private final Map<String, EnergyNode> capacitors = new LinkedHashMap<>();
    private CoreForgeLogic coreForge;
    private SupremeSmelteryLogic supremeSmeltery;

    public CoreForgeLogic coreForge() {
        return coreForge;
    }

    public SupremeSmelteryLogic supremeSmeltery() {
        return supremeSmeltery;
    }

    public ElectricConsumerLogic consumer(String name) {
        return consumers.get(name);
    }

    public GeneratorLogic generator(String name) {
        return generators.get(name);
    }

    public EnergyNode capacitor(String name) {
        return capacitors.get(name);
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public int consumerCount() {
        return consumers.size();
    }

    public int generatorCount() {
        return generators.size();
    }

    public int capacitorCount() {
        return capacitors.size();
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        EnergyNode coreForgeNode = EnergyNode.create(EnergyNodeType.CONSUMER, CORE_FORGE_CAPACITY);
        api.energy().addNode(coreForgeNode);
        pack.coreForge = new CoreForgeLogic(coreForgeNode);
        api.ticker().register(pack.coreForge);
        pack.behaviors.add(pack.coreForge);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.CORE_FORGE)
                                .energy(EnergyNodeType.CONSUMER, CORE_FORGE_CAPACITY)
                                .logic(ctx -> new CoreForgeLogic(requireEnergy(ctx)))
                                .build());

        EnergyNode smelteryNode =
                EnergyNode.create(EnergyNodeType.CONSUMER, SUPREME_SMELTERY_CAPACITY);
        api.energy().addNode(smelteryNode);
        pack.supremeSmeltery = new SupremeSmelteryLogic(smelteryNode);
        api.ticker().register(pack.supremeSmeltery);
        pack.behaviors.add(pack.supremeSmeltery);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.SUPREME_SMELTERY)
                                .energy(EnergyNodeType.CONSUMER, SUPREME_SMELTERY_CAPACITY)
                                .logic(ctx -> new SupremeSmelteryLogic(requireEnergy(ctx)))
                                .build());

        pack.addConsumer(api, Machines.FORGE_INGOT_I, "forge_ingot_i", 8_000L, 64L, 20);
        pack.addConsumer(api, Machines.FOUNDRY_I, "foundry_i", 10_000L, 96L, 25);
        pack.addConsumer(api, Machines.MAGIC_ALTAR_I, "magic_altar_i", 12_000L, 128L, 30);
        pack.addConsumer(api, Machines.ELECTRIC_CRAFTER_I, "electric_crafter_i", 6_000L, 48L, 15);
        pack.addConsumer(api, Machines.COAL_QUARRY, "coal_quarry", 14_000L, 160L, 40);
        pack.addConsumer(api, Machines.VIRTUAL_GARDEN_I, "virtual_garden_i", 7_000L, 56L, 20);
        pack.addConsumer(api, Machines.VIRTUAL_AQUARIUM_I, "virtual_aquarium_i", 7_000L, 56L, 20);
        pack.addConsumer(
                api, Machines.MOB_COLLECTOR_MACHINE_I, "mob_collector_machine_i", 9_000L, 80L, 25);

        pack.addAquaGenerator(api, Machines.BASIC_AQUA_GENERATOR, "basic_aqua_generator", 4_000L, 32L);
        pack.addAquaGenerator(api, Machines.AQUA_GENERATOR, "aqua_generator", 8_000L, 128L);
        pack.addGenerator(api, Machines.THORNIUM_GENERATOR, "thornium_generator", 32_000L, 512L);
        pack.addGenerator(api, Machines.SUPREME_GENERATOR, "supreme_generator", 64_000L, 1024L);

        pack.addCapacitor(api, Machines.TITANIUM_CAPACITOR, TITANIUM_CAPACITOR_CAPACITY);
        pack.addCapacitor(api, Machines.ADAMANTIUM_CAPACITOR, ADAMANTIUM_CAPACITOR_CAPACITY);
        pack.addCapacitor(api, Machines.AURUM_CAPACITOR, AURUM_CAPACITOR_CAPACITY);
        pack.addCapacitor(api, Machines.THORNIUM_CAPACITOR, THORNIUM_CAPACITOR_CAPACITY);
        pack.addCapacitor(api, Machines.SUPREME_CAPACITOR, SUPREME_CAPACITOR_CAPACITY);

        return pack;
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

    private void addConsumer(
            SlimefunApi api,
            SlimefunItemId id,
            String name,
            long capacity,
            long perTick,
            int ticksPerCycle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        ElectricConsumerLogic logic = new ElectricConsumerLogic(name, node, perTick, ticksPerCycle);
        api.ticker().register(logic);
        consumers.put(name, logic);
        behaviors.add(logic);

        final long ept = perTick;
        final int tpc = ticksPerCycle;
        final String logicName = name;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx ->
                                                new ElectricConsumerLogic(
                                                        logicName, requireEnergy(ctx), ept, tpc))
                                .build());
    }

    private void addGenerator(
            SlimefunApi api, SlimefunItemId id, String name, long capacity, long perTick) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        GeneratorLogic logic = new GeneratorLogic(name, node, perTick);
        api.ticker().register(logic);
        generators.put(name, logic);
        behaviors.add(logic);

        final String logicName = name;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> placeGenerator(ctx, logicName, perTick))
                                .build());
    }

    private void addAquaGenerator(
            SlimefunApi api, SlimefunItemId id, String name, long capacity, long perTick) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        GeneratorLogic logic = new GeneratorLogic(name, node, perTick);
        api.ticker().register(logic);
        generators.put(name, logic);
        behaviors.add(logic);

        final long ept = perTick;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> placeAqua(ctx, ept))
                                .build());
    }

    private static TickingMachine placeGenerator(
            PlacedMachineContext ctx, String name, long energyPerTick) {
        return new GeneratorLogic(name, requireEnergy(ctx), energyPerTick);
    }

    private static TickingMachine placeAqua(PlacedMachineContext ctx, long energyPerTick) {
        WorldEnvironmentView env = ctx.requireEnvironment();
        MachineLocation loc = ctx.location();
        return new AquaGeneratorLogic(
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
