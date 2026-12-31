package io.github.imazere.supreme.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.UpstreamSupremeFabricators;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Wires Supreme machine logics into the core ticker + energy network, and registers
 * {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    public static final long CORE_FORGE_CAPACITY = 12_000L;
    public static final long SUPREME_SMELTERY_CAPACITY = 16_000L;
    public static final long TITANIUM_CAPACITOR_CAPACITY = SupremePowerDefaults.CAPACITOR_TITANIUM;
    public static final long ADAMANTIUM_CAPACITOR_CAPACITY = SupremePowerDefaults.CAPACITOR_ADAMANTIUM;
    public static final long AURUM_CAPACITOR_CAPACITY = SupremePowerDefaults.CAPACITOR_AURUM;
    public static final long THORNIUM_CAPACITOR_CAPACITY = SupremePowerDefaults.CAPACITOR_THORNIUM;
    public static final long SUPREME_CAPACITOR_CAPACITY = SupremePowerDefaults.CAPACITOR_SUPREME;

    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, ElectricConsumerLogic> consumers = new LinkedHashMap<>();
    private final Map<String, SupremeQuarryLogic> quarries = new LinkedHashMap<>();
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

    public EnergyNode capacitor(String name) {
        return capacitors.get(name);
    }

    public SupremeQuarryLogic quarry(String name) {
        return quarries.get(name);
    }

    public boolean fabricatorCoreRegistered() {
        return api != null
                && api.machineDefinitions().isRegistered(UpstreamSupremeFabricators.ELECTRIC_CORE_I)
                && api.machineDefinitions().isRegistered(UpstreamSupremeFabricators.ELECTRIC_CORE_II)
                && api.machineDefinitions().isRegistered(UpstreamSupremeFabricators.ELECTRIC_CORE_III);
    }

    public Map<String, SupremeQuarryLogic> quarries() {
        return Collections.unmodifiableMap(quarries);
    }

    private SlimefunApi api;

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public int consumerCount() {
        return consumers.size();
    }

    public int capacitorCount() {
        return capacitors.size();
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();
        pack.api = api;

        EnergyNode coreForgeNode = EnergyNode.create(EnergyNodeType.CONSUMER, CORE_FORGE_CAPACITY);
        api.energy().addNode(coreForgeNode);
        BlockMenu coreMenu = SupremeMachineMenus.ephemeral(api.menus(), Machines.CORE_FORGE);
        pack.coreForge = new CoreForgeLogic(coreForgeNode, api.recipes(), () -> Optional.of(coreMenu));
        api.ticker().register(pack.coreForge);
        pack.behaviors.add(pack.coreForge);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.CORE_FORGE)
                                .energy(EnergyNodeType.CONSUMER, CORE_FORGE_CAPACITY)
                                .logic(
                                        ctx -> {
                                            BlockMenu menu =
                                                    api.menus()
                                                            .create(ctx.location(), Machines.CORE_FORGE);
                                            return new CoreForgeLogic(
                                                    requireEnergy(ctx), api.recipes(), () -> Optional.of(menu));
                                        })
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
        pack.addQuarry(api, Machines.STONE_QUARRY, "stone_quarry");
        pack.addQuarry(api, Machines.COAL_QUARRY, "coal_quarry");
        pack.addQuarry(api, Machines.IRON_QUARRY, "iron_quarry");
        pack.addQuarry(api, Machines.GOLD_QUARRY, "gold_quarry");
        pack.addQuarry(api, Machines.DIAMOND_QUARRY, "diamond_quarry");
        pack.addQuarry(api, Machines.THORNIUM_QUARRY, "thornium_quarry");
        pack.addQuarry(api, Machines.SUPREME_NUGGETS_QUARRY, "supreme_nuggets_quarry");
        pack.addConsumer(api, Machines.VIRTUAL_GARDEN_I, "virtual_garden_i", 7_000L, 56L, 20);
        pack.addConsumer(api, Machines.VIRTUAL_AQUARIUM_I, "virtual_aquarium_i", 7_000L, 56L, 20);
        pack.addConsumer(
                api, Machines.MOB_COLLECTOR_MACHINE_I, "mob_collector_machine_i", 9_000L, 80L, 25);

        pack.addAquaGenerator(
                api,
                Machines.BASIC_AQUA_GENERATOR,
                "basic_aqua_generator",
                SupremePowerDefaults.GEN_BASIC_AQUA_BUFFER,
                SupremePowerDefaults.GEN_BASIC_AQUA_ENERGY);
        pack.addAquaGenerator(
                api,
                Machines.AQUA_GENERATOR,
                "aqua_generator",
                SupremePowerDefaults.GEN_AQUA_BUFFER,
                SupremePowerDefaults.GEN_AQUA_ENERGY);
        pack.addElementalGenerator(
                api,
                Machines.BASIC_IGNIS_GENERATOR,
                "basic_ignis_generator",
                SupremePowerDefaults.GEN_BASIC_IGNIS_BUFFER,
                SupremePowerDefaults.GEN_BASIC_IGNIS_ENERGY,
                SupremeGenerationType.FIRE);
        pack.addElementalGenerator(
                api,
                Machines.IGNIS_GENERATOR,
                "ignis_generator",
                SupremePowerDefaults.GEN_IGNIS_BUFFER,
                SupremePowerDefaults.GEN_IGNIS_ENERGY,
                SupremeGenerationType.FIRE);
        pack.addElementalGenerator(
                api,
                Machines.BASIC_VENTUS_GENERATOR,
                "basic_ventus_generator",
                SupremePowerDefaults.GEN_BASIC_VENTUS_BUFFER,
                SupremePowerDefaults.GEN_BASIC_VENTUS_ENERGY,
                SupremeGenerationType.WIND);
        pack.addElementalGenerator(
                api,
                Machines.VENTUS_GENERATOR,
                "ventus_generator",
                SupremePowerDefaults.GEN_VENTUS_BUFFER,
                SupremePowerDefaults.GEN_VENTUS_ENERGY,
                SupremeGenerationType.WIND);
        pack.addElementalGenerator(
                api,
                Machines.BASIC_LUX_GENERATOR,
                "basic_lux_generator",
                SupremePowerDefaults.GEN_BASIC_LUX_BUFFER,
                SupremePowerDefaults.GEN_BASIC_LUX_ENERGY,
                SupremeGenerationType.SKY);
        pack.addElementalGenerator(
                api,
                Machines.LUX_GENERATOR,
                "lux_generator",
                SupremePowerDefaults.GEN_LUX_BUFFER,
                SupremePowerDefaults.GEN_LUX_ENERGY,
                SupremeGenerationType.SKY);
        pack.addElementalGenerator(
                api,
                Machines.BASIC_LUMIUM_GENERATOR,
                "basic_lumium_generator",
                SupremePowerDefaults.GEN_BASIC_LUMIUM_BUFFER,
                SupremePowerDefaults.GEN_BASIC_LUMIUM_ENERGY,
                SupremeGenerationType.DARK);
        pack.addElementalGenerator(
                api,
                Machines.LUMIUM_GENERATOR,
                "lumium_generator",
                SupremePowerDefaults.GEN_LUMIUM_BUFFER,
                SupremePowerDefaults.GEN_LUMIUM_ENERGY,
                SupremeGenerationType.DARK);
        pack.addElementalGenerator(
                api,
                Machines.THORNIUM_GENERATOR,
                "thornium_generator",
                SupremePowerDefaults.GEN_THORNIUM_BUFFER,
                SupremePowerDefaults.GEN_THORNIUM_ENERGY,
                SupremeGenerationType.EVERY);
        pack.addElementalGenerator(
                api,
                Machines.SUPREME_GENERATOR,
                "supreme_generator",
                SupremePowerDefaults.GEN_SUPREME_BUFFER,
                SupremePowerDefaults.GEN_SUPREME_ENERGY,
                SupremeGenerationType.EVERY);

        pack.addMobTechCollector(api);
        pack.addMobTechProcessors(api);
        pack.addGearFabricator(api);

        pack.addCapacitor(api, Machines.TITANIUM_CAPACITOR, TITANIUM_CAPACITOR_CAPACITY);
        pack.addCapacitor(api, Machines.ADAMANTIUM_CAPACITOR, ADAMANTIUM_CAPACITOR_CAPACITY);
        pack.addCapacitor(api, Machines.AURUM_CAPACITOR, AURUM_CAPACITOR_CAPACITY);
        pack.addCapacitor(api, Machines.THORNIUM_CAPACITOR, THORNIUM_CAPACITOR_CAPACITY);
        pack.addCapacitor(api, Machines.SUPREME_CAPACITOR, SUPREME_CAPACITOR_CAPACITY);

        pack.addFabricatorConsumer(
                api,
                UpstreamSupremeFabricators.ELECTRIC_CORE_I,
                SupremePowerDefaults.FABRICATOR_I_CAPACITY,
                SupremePowerDefaults.FABRICATOR_I_CONSUMPTION,
                SupremePowerDefaults.FABRICATOR_I_SPEED);
        pack.addFabricatorConsumer(
                api,
                UpstreamSupremeFabricators.ELECTRIC_CORE_II,
                SupremePowerDefaults.FABRICATOR_II_CAPACITY,
                SupremePowerDefaults.FABRICATOR_II_CONSUMPTION,
                SupremePowerDefaults.FABRICATOR_II_SPEED);
        pack.addFabricatorConsumer(
                api,
                UpstreamSupremeFabricators.ELECTRIC_CORE_III,
                SupremePowerDefaults.FABRICATOR_III_CAPACITY,
                SupremePowerDefaults.FABRICATOR_III_CONSUMPTION,
                SupremePowerDefaults.FABRICATOR_III_SPEED);

        pack.addTechGenerator(api);

        return pack;
    }

    private void addTechGenerator(SlimefunApi api) {
        long capacity = SupremePowerDefaults.TECH_GENERATOR_CAPACITY;
        long perTick = SupremePowerDefaults.TECH_GENERATOR_CONSUMPTION;
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        BlockMenu bench = SupremeMachineMenus.ephemeral(api.menus(), Machines.TECH_GENERATOR);
        TechGeneratorLogic benchLogic = new TechGeneratorLogic(node, perTick, () -> Optional.of(bench));
        api.ticker().register(benchLogic);
        behaviors.add(benchLogic);
        final long ept = perTick;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.TECH_GENERATOR)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx -> {
                                            BlockMenu live =
                                                    api.menus()
                                                            .create(
                                                                    ctx.location(),
                                                                    Machines.TECH_GENERATOR);
                                            return new TechGeneratorLogic(
                                                    requireEnergy(ctx),
                                                    ept,
                                                    () -> Optional.of(live));
                                        })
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

    private void addFabricatorConsumer(
            SlimefunApi api, SlimefunItemId id, long capacity, long perTick, int speed) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        final long ept = perTick;
        final int spd = speed;
        BlockMenu bench = SupremeMachineMenus.ephemeral(api.menus(), id);
        ElectricCoreFabricatorLogic benchLogic =
                new ElectricCoreFabricatorLogic(node, ept, spd, api.recipes(), () -> Optional.of(bench));
        api.ticker().register(benchLogic);
        behaviors.add(benchLogic);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx -> {
                                            BlockMenu menu = api.menus().create(ctx.location(), id);
                                            return new ElectricCoreFabricatorLogic(
                                                    requireEnergy(ctx), ept, spd, api.recipes(), () -> Optional.of(menu));
                                        })
                                .build());
    }

    private void addQuarry(SlimefunApi api, SlimefunItemId id, String name) {
        long capacity = SupremePowerDefaults.QUARRY_CAPACITY;
        long perTick = SupremePowerDefaults.QUARRY_CONSUMPTION;
        int ticksPerCycle = 20;
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        BlockMenu menu = SupremeMachineMenus.ephemeral(api.menus(), id);
        SupremeQuarryLogic logic =
                new SupremeQuarryLogic(id, node, perTick, ticksPerCycle, () -> Optional.of(menu));
        api.ticker().register(logic);
        quarries.put(name, logic);
        behaviors.add(logic);

        final long ept = perTick;
        final int tpc = ticksPerCycle;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx -> {
                                            BlockMenu live = api.menus().create(ctx.location(), id);
                                            return new SupremeQuarryLogic(
                                                    id,
                                                    requireEnergy(ctx),
                                                    ept,
                                                    tpc,
                                                    () -> Optional.of(live),
                                                    () ->
                                                            api.worldMachines()
                                                                    .get(ctx.location())
                                                                    .map(
                                                                            placed ->
                                                                                    SupremeQuarryMultiblockSync
                                                                                            .isFormed(
                                                                                                    api,
                                                                                                    placed,
                                                                                                    placed
                                                                                                            .environment()))
                                                                    .orElse(false));
                                        })
                                .build());
    }

    private void addMobTechCollector(SlimefunApi api) {
        long capacity = 8_000L;
        long perTick = 40L;
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        BlockMenu menu = SupremeMachineMenus.ephemeral(api.menus(), Machines.MOB_TECH_COLLECTOR_MACHINE);
        SupremeMobTechCollectorLogic logic =
                new SupremeMobTechCollectorLogic(node, perTick, () -> Optional.of(menu));
        api.ticker().register(logic);
        behaviors.add(logic);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.MOB_TECH_COLLECTOR_MACHINE)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx -> {
                                            BlockMenu live =
                                                    api.menus()
                                                            .create(
                                                                    ctx.location(),
                                                                    Machines.MOB_TECH_COLLECTOR_MACHINE);
                                            return new SupremeMobTechCollectorLogic(
                                                    requireEnergy(ctx), perTick, () -> Optional.of(live));
                                        })
                                .build());
    }

    private void addMobTechProcessors(SlimefunApi api) {
        long capacity = 12_000L;
        long perTick = 60L;
        addMobTechProcessor(api, Machines.TECH_ROBOTIC, capacity, perTick, Machines.TECH_ROBOTIC_PROCESS_TYPE);
        addMobTechProcessor(api, Machines.TECH_ROBOTIC_II, capacity, perTick, Machines.TECH_ROBOTIC_PROCESS_TYPE);
        addMobTechProcessor(api, Machines.TECH_ROBOTIC_III, capacity, perTick, Machines.TECH_ROBOTIC_PROCESS_TYPE);
        addMobTechProcessor(api, Machines.TECH_MUTATION_I, capacity, perTick, Machines.TECH_MUTATION_TYPE);
        addMobTechProcessor(api, Machines.TECH_MUTATION_II, capacity, perTick, Machines.TECH_MUTATION_TYPE);
        addMobTechProcessor(api, Machines.TECH_MUTATION_III, capacity, perTick, Machines.TECH_MUTATION_TYPE);
    }

    private void addMobTechProcessor(
            SlimefunApi api, SlimefunItemId id, long capacity, long perTick, io.github.imazere.slimefun.api.recipe.RecipeType recipeType) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        BlockMenu menu = SupremeMachineMenus.ephemeral(api.menus(), id);
        SupremeMobTechMachineLogic logic =
                new SupremeMobTechMachineLogic(node, perTick, api.recipes(), recipeType, () -> Optional.of(menu));
        api.ticker().register(logic);
        behaviors.add(logic);
        final long ept = perTick;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx -> {
                                    BlockMenu live = api.menus().create(ctx.location(), id);
                                    return new SupremeMobTechMachineLogic(
                                            requireEnergy(ctx),
                                            ept,
                                            api.recipes(),
                                            recipeType,
                                            () -> Optional.of(live));
                                })
                                .build());
    }

    private void addGearFabricator(SlimefunApi api) {
        long capacity = 12_000L;
        long perTick = 80L;
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        BlockMenu menu = SupremeMachineMenus.ephemeral(api.menus(), Machines.GEAR_FABRICATOR);
        GearFabricatorLogic logic = new GearFabricatorLogic(node, perTick, api.recipes(), () -> Optional.of(menu));
        api.ticker().register(logic);
        behaviors.add(logic);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.GEAR_FABRICATOR)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(ctx -> {
                                    BlockMenu live = api.menus().create(ctx.location(), Machines.GEAR_FABRICATOR);
                                    return new GearFabricatorLogic(
                                            requireEnergy(ctx), perTick, api.recipes(), () -> Optional.of(live));
                                })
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

    private void addElementalGenerator(
            SlimefunApi api,
            SlimefunItemId id,
            String name,
            long capacity,
            long perTick,
            SupremeGenerationType type) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);

        final long ept = perTick;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> placeElemental(ctx, ept, type))
                                .build());
    }

    private void addAquaGenerator(
            SlimefunApi api, SlimefunItemId id, String name, long capacity, long perTick) {
        addElementalGenerator(api, id, name, capacity, perTick, SupremeGenerationType.WATER);
    }

    private static TickingMachine placeElemental(
            PlacedMachineContext ctx, long energyPerTick, SupremeGenerationType type) {
        WorldEnvironmentView env = ctx.requireEnvironment();
        MachineLocation loc = ctx.location();
        int x = loc.x().orElse(0);
        int y = loc.y().orElse(64);
        int z = loc.z().orElse(0);
        if (type == SupremeGenerationType.WATER) {
            return new AquaGeneratorLogic(requireEnergy(ctx), env, x, y, z, energyPerTick);
        }
        return new ElementalGeneratorLogic(requireEnergy(ctx), energyPerTick, type, env, x, y, z);
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}
