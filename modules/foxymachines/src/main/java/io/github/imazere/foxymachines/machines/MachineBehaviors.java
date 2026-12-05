package io.github.imazere.foxymachines.machines;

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
    public static final long ELECTRIC_FURNACE_CAPACITY = 5_000L;
    public static final long IMPROVEMENT_CHAMBER_CAPACITY = 10_000L;

    private final List<Object> behaviors = new ArrayList<>();
    private ElectricFurnaceLogic electricFurnace;
    private ImprovementChamberLogic improvementChamber;

    public ElectricFurnaceLogic electricFurnace() {
        return electricFurnace;
    }

    public ImprovementChamberLogic improvementChamber() {
        return improvementChamber;
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        EnergyNode electricFurnaceNode = EnergyNode.create(EnergyNodeType.CONSUMER, ELECTRIC_FURNACE_CAPACITY);
        api.energy().addNode(electricFurnaceNode);
        pack.electricFurnace = new ElectricFurnaceLogic(electricFurnaceNode);
        api.ticker().register(pack.electricFurnace);
        pack.behaviors.add(pack.electricFurnace);
        EnergyNode improvementChamberNode = EnergyNode.create(EnergyNodeType.CONSUMER, IMPROVEMENT_CHAMBER_CAPACITY);
        api.energy().addNode(improvementChamberNode);
        pack.improvementChamber = new ImprovementChamberLogic(improvementChamberNode);
        api.ticker().register(pack.improvementChamber);
        pack.behaviors.add(pack.improvementChamber);

        return pack;
    }
}
