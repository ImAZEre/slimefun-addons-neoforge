package io.github.imazere.dynatech.machines;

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
 *
 * <p>Wireless energy/item transfer and waterlogging-gated generators need world APIs — those items
 * are registered in the catalog but do not get transfer tickers here.
 */
public final class MachineBehaviors {
    public static final long WATER_MILL_CAPACITY = 5_000L;
    public static final long WIND_MILL_CAPACITY = 5_000L;
    public static final long HYDRO_TURBINE_CAPACITY = 16_000L;
    public static final long WIND_MILL_2_CAPACITY = 16_000L;
    public static final long EGG_MILL_CAPACITY = 5_000L;
    public static final long EGG_MILL_2_CAPACITY = 16_000L;
    public static final long CHIPPING_CAPACITY = 2_560L;
    public static final long CULINARY_CAPACITY = 2_560L;
    public static final long STARDUST_CAPACITY = 32_676L;
    public static final long GROWTH_CHAMBER_CAPACITY = 8_000L;
    public static final long GROWTH_CHAMBER_MK2_CAPACITY = 12_000L;
    public static final long MACHINE_CAPACITY = 8_192L;

    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, GeneratorLogic> generators = new LinkedHashMap<>();
    private final Map<String, ConsumerLogic> consumers = new LinkedHashMap<>();

    private WaterMillLogic waterMill;
    private WindMillLogic windMill;
    private HydroTurbineLogic hydroTurbine;
    private GrowthChamberLogic growthChamber;
    private GrowthChamberLogic growthChamberMk2;

    public WaterMillLogic waterMill() {
        return waterMill;
    }

    public WindMillLogic windMill() {
        return windMill;
    }

    public HydroTurbineLogic hydroTurbine() {
        return hydroTurbine;
    }

    public GrowthChamberLogic growthChamber() {
        return growthChamber;
    }

    public GrowthChamberLogic growthChamberMk2() {
        return growthChamberMk2;
    }

    public GeneratorLogic generator(String key) {
        return generators.get(key);
    }

    public ConsumerLogic consumer(String key) {
        return consumers.get(key);
    }

    public Map<String, GeneratorLogic> generators() {
        return Collections.unmodifiableMap(generators);
    }

    public Map<String, ConsumerLogic> consumers() {
        return Collections.unmodifiableMap(consumers);
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        // Deepen-compatible dedicated generator logics
        EnergyNode water = EnergyNode.create(EnergyNodeType.GENERATOR, WATER_MILL_CAPACITY);
        api.energy().addNode(water);
        pack.waterMill = new WaterMillLogic(water);
        api.ticker().register(pack.waterMill);
        pack.behaviors.add(pack.waterMill);

        EnergyNode wind = EnergyNode.create(EnergyNodeType.GENERATOR, WIND_MILL_CAPACITY);
        api.energy().addNode(wind);
        pack.windMill = new WindMillLogic(wind);
        api.ticker().register(pack.windMill);
        pack.behaviors.add(pack.windMill);

        EnergyNode hydro = EnergyNode.create(EnergyNodeType.GENERATOR, HYDRO_TURBINE_CAPACITY);
        api.energy().addNode(hydro);
        pack.hydroTurbine = new HydroTurbineLogic(hydro);
        api.ticker().register(pack.hydroTurbine);
        pack.behaviors.add(pack.hydroTurbine);

        // Additional generators (shared GeneratorLogic)
        pack.addGenerator(api, "wind_mill_2", WIND_MILL_2_CAPACITY, 64L);
        pack.addGenerator(api, "egg_mill", EGG_MILL_CAPACITY, 16L);
        pack.addGenerator(api, "egg_mill_2", EGG_MILL_2_CAPACITY, 64L);
        pack.addGenerator(api, "chipping_generator", CHIPPING_CAPACITY, 8L);
        pack.addGenerator(api, "culinary_generator", CULINARY_CAPACITY, 16L);
        pack.addGenerator(api, "stardust_reactor", STARDUST_CAPACITY, 1024L);

        // Deepen growth chambers
        EnergyNode growth = EnergyNode.create(EnergyNodeType.CONSUMER, GROWTH_CHAMBER_CAPACITY);
        api.energy().addNode(growth);
        pack.growthChamber = GrowthChamberLogic.mk1(growth);
        api.ticker().register(pack.growthChamber);
        pack.behaviors.add(pack.growthChamber);

        EnergyNode growthMk2 = EnergyNode.create(EnergyNodeType.CONSUMER, GROWTH_CHAMBER_MK2_CAPACITY);
        api.energy().addNode(growthMk2);
        pack.growthChamberMk2 = GrowthChamberLogic.mk2(growthMk2);
        api.ticker().register(pack.growthChamberMk2);
        pack.behaviors.add(pack.growthChamberMk2);

        // Dimensional growth chamber variants
        pack.addConsumer(api, "ocean_growth_chamber", GROWTH_CHAMBER_CAPACITY, 32L, 20);
        pack.addConsumer(api, "nether_growth_chamber", GROWTH_CHAMBER_CAPACITY, 32L, 20);
        pack.addConsumer(api, "end_growth_chamber", GROWTH_CHAMBER_CAPACITY, 32L, 20);
        pack.addConsumer(api, "ocean_growth_chamber_mk2", GROWTH_CHAMBER_MK2_CAPACITY, 48L, 10);
        pack.addConsumer(api, "nether_growth_chamber_mk2", GROWTH_CHAMBER_MK2_CAPACITY, 48L, 10);
        pack.addConsumer(api, "end_growth_chamber_mk2", GROWTH_CHAMBER_MK2_CAPACITY, 48L, 10);

        // Other electric machines (logical energy drain; world effects TODO)
        pack.addConsumer(api, "material_hive", MACHINE_CAPACITY, 64L, 40);
        pack.addConsumer(api, "coal_coke_oven", 1_024L, 16L, 20);
        pack.addConsumer(api, "auto_kitchen", 1_024L, 16L, 20);
        pack.addConsumer(api, "kitchen_auto_crafter", 1_024L, 32L, 20);
        pack.addConsumer(api, "antigravity_bubble", 1_024L, 32L, 10);
        pack.addConsumer(api, "weather_controller", 512L, 32L, 40);
        pack.addConsumer(api, "potion_sprinkler", 512L, 16L, 20);
        pack.addConsumer(api, "barbed_wire", 256L, 8L, 10);
        pack.addConsumer(api, "seed_plucker", 1_024L, 16L, 20);
        pack.addConsumer(api, "bandaid_manager", 1_024L, 16L, 20);
        pack.addConsumer(api, "orechid", 16_384L, 64L, 40);
        pack.addConsumer(api, "external_heater", 2_048L, 32L, 10);
        pack.addConsumer(api, "petal_apothecary", 512L, 8L, 20);
        pack.addConsumer(api, "wireless_charger", 1_024L, 16L, 10);

        return pack;
    }

    private void addGenerator(SlimefunApi api, String key, long capacity, long energyPerTick) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        GeneratorLogic logic = new GeneratorLogic(node, energyPerTick);
        api.ticker().register(logic);
        generators.put(key, logic);
        behaviors.add(logic);
    }

    private void addConsumer(
            SlimefunApi api, String key, long capacity, long energyPerTick, int ticksPerCycle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        ConsumerLogic logic = new ConsumerLogic(node, energyPerTick, ticksPerCycle);
        api.ticker().register(logic);
        consumers.put(key, logic);
        behaviors.add(logic);
    }
}
