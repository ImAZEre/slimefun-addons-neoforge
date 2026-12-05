package io.github.imazere.infinityexpansion.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;

/**
 * Wires full-catalog machine logics into the core ticker + energy network.
 *
 * <p>Call {@link #register(SlimefunApi)} once during content registration. Returns the live
 * behavior handles for tests; world placement still does not auto-spawn instances.
 */
public final class MachineBehaviors {
    public static final long VOID_HARVESTER_CAPACITY = 10_000L;
    public static final long INFINITE_VOID_HARVESTER_CAPACITY = 100_000L;
    public static final long COBBLE_PRESS_CAPACITY = 5_000L;
    public static final long QUARRY_CAPACITY = 25_000L;
    public static final long RESOURCE_SYNTH_CAPACITY = 20_000L;
    public static final long SINGULARITY_CONSTRUCTOR_CAPACITY = 15_000L;
    public static final long VIRTUAL_FARM_CAPACITY = 8_000L;
    public static final long GEO_QUARRY_CAPACITY = 30_000L;
    public static final long MOB_SIM_CAPACITY = 40_000L;

    public static final long HYDRO_CAPACITY = 500L;
    public static final long REINFORCED_HYDRO_CAPACITY = 4_500L;
    public static final long GEO_CAPACITY = 3_500L;
    public static final long REINFORCED_GEO_CAPACITY = 21_000L;
    public static final long BASIC_PANEL_CAPACITY = 900L;
    public static final long ADVANCED_PANEL_CAPACITY = 15_000L;
    public static final long CELESTIAL_PANEL_CAPACITY = 75_000L;
    public static final long VOID_PANEL_CAPACITY = 300_000L;
    public static final long INFINITE_PANEL_CAPACITY = 6_000_000L;
    public static final long INFINITY_REACTOR_CAPACITY = 120_000_000L;
    public static final long VOID_CAPACITOR_CAPACITY = 16_000_000L;
    public static final long INFINITY_CAPACITOR_CAPACITY = Long.MAX_VALUE / 4;

    public static final long HYDRO_RATE = 5L;
    public static final long REINFORCED_HYDRO_RATE = 45L;
    public static final long GEO_RATE = 35L;
    public static final long REINFORCED_GEO_RATE = 210L;
    public static final long BASIC_PANEL_RATE = 9L;
    public static final long ADVANCED_PANEL_RATE = 150L;
    public static final long CELESTIAL_PANEL_RATE = 750L;
    public static final long VOID_PANEL_RATE = 3_000L;
    public static final long INFINITE_PANEL_RATE = 60_000L;
    public static final long INFINITY_REACTOR_RATE = 120_000L;

    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, EnergyGeneratorLogic> generators = new LinkedHashMap<>();
    private final Map<String, EnergyNode> capacitors = new LinkedHashMap<>();

    private VoidHarvesterLogic voidHarvester;
    private VoidHarvesterLogic infiniteVoidHarvester;
    private CobblePressLogic cobblePress;
    private QuarryLogic quarry;
    private ResourceSynthesizerLogic resourceSynthesizer;
    private EnergyConsumerLogic singularityConstructor;
    private EnergyConsumerLogic virtualFarm;
    private EnergyConsumerLogic geoQuarry;
    private EnergyConsumerLogic mobSimulation;

    public VoidHarvesterLogic voidHarvester() {
        return voidHarvester;
    }

    public VoidHarvesterLogic infiniteVoidHarvester() {
        return infiniteVoidHarvester;
    }

    public CobblePressLogic cobblePress() {
        return cobblePress;
    }

    public QuarryLogic quarry() {
        return quarry;
    }

    public ResourceSynthesizerLogic resourceSynthesizer() {
        return resourceSynthesizer;
    }

    public EnergyConsumerLogic singularityConstructor() {
        return singularityConstructor;
    }

    public EnergyConsumerLogic virtualFarm() {
        return virtualFarm;
    }

    public EnergyConsumerLogic geoQuarry() {
        return geoQuarry;
    }

    public EnergyConsumerLogic mobSimulation() {
        return mobSimulation;
    }

    public Map<String, EnergyGeneratorLogic> generators() {
        return Collections.unmodifiableMap(generators);
    }

    public Map<String, EnergyNode> capacitors() {
        return Collections.unmodifiableMap(capacitors);
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        EnergyNode vh = EnergyNode.create(EnergyNodeType.CONSUMER, VOID_HARVESTER_CAPACITY);
        api.energy().addNode(vh);
        pack.voidHarvester = new VoidHarvesterLogic(vh);
        api.ticker().register(pack.voidHarvester);
        pack.behaviors.add(pack.voidHarvester);

        EnergyNode ivh = EnergyNode.create(EnergyNodeType.CONSUMER, INFINITE_VOID_HARVESTER_CAPACITY);
        api.energy().addNode(ivh);
        pack.infiniteVoidHarvester = new VoidHarvesterLogic(ivh);
        api.ticker().register(pack.infiniteVoidHarvester);
        pack.behaviors.add(pack.infiniteVoidHarvester);

        EnergyNode cp = EnergyNode.create(EnergyNodeType.CONSUMER, COBBLE_PRESS_CAPACITY);
        api.energy().addNode(cp);
        pack.cobblePress = new CobblePressLogic(cp);
        api.ticker().register(pack.cobblePress);
        pack.behaviors.add(pack.cobblePress);

        EnergyNode q = EnergyNode.create(EnergyNodeType.CONSUMER, QUARRY_CAPACITY);
        api.energy().addNode(q);
        pack.quarry = new QuarryLogic(q);
        api.ticker().register(pack.quarry);
        pack.behaviors.add(pack.quarry);

        EnergyNode rs = EnergyNode.create(EnergyNodeType.CONSUMER, RESOURCE_SYNTH_CAPACITY);
        api.energy().addNode(rs);
        pack.resourceSynthesizer = new ResourceSynthesizerLogic(rs);
        api.ticker().register(pack.resourceSynthesizer);
        pack.behaviors.add(pack.resourceSynthesizer);

        pack.singularityConstructor = pack.addConsumer(api, SINGULARITY_CONSTRUCTOR_CAPACITY, 120L, 20);
        pack.virtualFarm = pack.addConsumer(api, VIRTUAL_FARM_CAPACITY, 18L, 40);
        pack.geoQuarry = pack.addConsumer(api, GEO_QUARRY_CAPACITY, 450L, 40);
        pack.mobSimulation = pack.addConsumer(api, MOB_SIM_CAPACITY, 300L, 20);

        pack.addGenerator(api, "hydro_generator", HYDRO_CAPACITY, HYDRO_RATE);
        pack.addGenerator(api, "reinforced_hydro_generator", REINFORCED_HYDRO_CAPACITY, REINFORCED_HYDRO_RATE);
        pack.addGenerator(api, "geothermal_generator", GEO_CAPACITY, GEO_RATE);
        pack.addGenerator(
                api, "reinforced_geothermal_generator", REINFORCED_GEO_CAPACITY, REINFORCED_GEO_RATE);
        pack.addGenerator(api, "basic_panel", BASIC_PANEL_CAPACITY, BASIC_PANEL_RATE);
        pack.addGenerator(api, "advanced_panel", ADVANCED_PANEL_CAPACITY, ADVANCED_PANEL_RATE);
        pack.addGenerator(api, "celestial_panel", CELESTIAL_PANEL_CAPACITY, CELESTIAL_PANEL_RATE);
        pack.addGenerator(api, "void_panel", VOID_PANEL_CAPACITY, VOID_PANEL_RATE);
        pack.addGenerator(api, "infinite_panel", INFINITE_PANEL_CAPACITY, INFINITE_PANEL_RATE);
        pack.addGenerator(api, "infinity_reactor", INFINITY_REACTOR_CAPACITY, INFINITY_REACTOR_RATE);

        pack.addCapacitor(api, "void_capacitor", VOID_CAPACITOR_CAPACITY);
        pack.addCapacitor(api, "infinity_capacitor", INFINITY_CAPACITOR_CAPACITY);

        return pack;
    }

    private EnergyConsumerLogic addConsumer(
            SlimefunApi api, long capacity, long energyPerTick, int ticksPerCycle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        EnergyConsumerLogic logic = new EnergyConsumerLogic(node, energyPerTick, ticksPerCycle);
        api.ticker().register(logic);
        behaviors.add(logic);
        return logic;
    }

    private void addGenerator(SlimefunApi api, String key, long capacity, long rate) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        EnergyGeneratorLogic logic = new EnergyGeneratorLogic(node, rate);
        api.ticker().register(logic);
        generators.put(key, logic);
        behaviors.add(logic);
    }

    private void addCapacitor(SlimefunApi api, String key, long capacity) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CAPACITOR, capacity);
        api.energy().addNode(node);
        capacitors.put(key, node);
    }
}
