package io.github.imazere.galactifun.machines;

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
    public static final long CIRCUIT_PRESS_CAPACITY = 8_000L;
    public static final long OXYGEN_COLLECTOR_CAPACITY = 6_000L;

    private final List<Object> behaviors = new ArrayList<>();
    private CircuitPressLogic circuitPress;
    private OxygenCollectorLogic oxygenCollector;

    public CircuitPressLogic circuitPress() {
        return circuitPress;
    }

    public OxygenCollectorLogic oxygenCollector() {
        return oxygenCollector;
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        EnergyNode press = EnergyNode.create(EnergyNodeType.CONSUMER, CIRCUIT_PRESS_CAPACITY);
        api.energy().addNode(press);
        pack.circuitPress = new CircuitPressLogic(press);
        api.ticker().register(pack.circuitPress);
        pack.behaviors.add(pack.circuitPress);

        EnergyNode oxygen = EnergyNode.create(EnergyNodeType.CONSUMER, OXYGEN_COLLECTOR_CAPACITY);
        api.energy().addNode(oxygen);
        pack.oxygenCollector = new OxygenCollectorLogic(oxygen);
        api.ticker().register(pack.oxygenCollector);
        pack.behaviors.add(pack.oxygenCollector);

        return pack;
    }
}
