package io.github.imazere.gastronomicon.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;

public final class MachineBehaviors {
    public static final long ELECTRIC_STOVE_CAPACITY = 4_000L;
    public static final long FERMENTER_CAPACITY = 5_000L;
    public static final long GRAIN_MILL_CAPACITY = 4_096L;
    public static final long ELECTRIC_KITCHEN_CAPACITY = 8_192L;

    private final List<Object> behaviors = new ArrayList<>();
    private ElectricStoveLogic electricStove;
    private FermenterLogic fermenter;
    private GrainMillLogic grainMill;
    private ElectricKitchenLogic electricKitchen;

    public ElectricStoveLogic electricStove() { return electricStove; }
    public FermenterLogic fermenter() { return fermenter; }
    public GrainMillLogic grainMill() { return grainMill; }
    public ElectricKitchenLogic electricKitchen() { return electricKitchen; }
    public List<Object> behaviors() { return Collections.unmodifiableList(behaviors); }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        EnergyNode electricStoveNode = EnergyNode.create(EnergyNodeType.CONSUMER, ELECTRIC_STOVE_CAPACITY);
        api.energy().addNode(electricStoveNode);
        pack.electricStove = new ElectricStoveLogic(electricStoveNode);
        api.ticker().register(pack.electricStove);
        pack.behaviors.add(pack.electricStove);

        EnergyNode fermenterNode = EnergyNode.create(EnergyNodeType.CONSUMER, FERMENTER_CAPACITY);
        api.energy().addNode(fermenterNode);
        pack.fermenter = new FermenterLogic(fermenterNode);
        api.ticker().register(pack.fermenter);
        pack.behaviors.add(pack.fermenter);

        EnergyNode grainMillNode = EnergyNode.create(EnergyNodeType.CONSUMER, GRAIN_MILL_CAPACITY);
        api.energy().addNode(grainMillNode);
        pack.grainMill = new GrainMillLogic(grainMillNode);
        api.ticker().register(pack.grainMill);
        pack.behaviors.add(pack.grainMill);

        EnergyNode electricKitchenNode = EnergyNode.create(EnergyNodeType.CONSUMER, ELECTRIC_KITCHEN_CAPACITY);
        api.energy().addNode(electricKitchenNode);
        pack.electricKitchen = new ElectricKitchenLogic(electricKitchenNode);
        api.ticker().register(pack.electricKitchen);
        pack.behaviors.add(pack.electricKitchen);

        return pack;
    }
}
