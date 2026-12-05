package io.github.imazere.gastronomicon.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;

/**
 * Wires first-slice machine logics into the core ticker + energy network.
 *
 * <p>Call {@link #register(SlimefunApi)} once during content registration. Returns the live
 * behavior handles for tests; world placement still does not auto-spawn instances.
 */
public final class MachineBehaviors {
    public static final long ELECTRIC_STOVE_CAPACITY = 4_000L;
    public static final long FERMENTER_CAPACITY = 5_000L;

    private final List<Object> behaviors = new ArrayList<>();
    private ElectricStoveLogic electricStove;
    private FermenterLogic fermenter;

    public ElectricStoveLogic electricStove() {
        return electricStove;
    }

    public FermenterLogic fermenter() {
        return fermenter;
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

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

        return pack;
    }
}
