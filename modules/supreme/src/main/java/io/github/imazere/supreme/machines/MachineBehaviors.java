package io.github.imazere.supreme.machines;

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
    public static final long CORE_FORGE_CAPACITY = 12_000L;
    public static final long SUPREME_SMELTERY_CAPACITY = 16_000L;

    private final List<Object> behaviors = new ArrayList<>();
    private CoreForgeLogic coreForge;
    private SupremeSmelteryLogic supremeSmeltery;

    public CoreForgeLogic coreForge() {
        return coreForge;
    }

    public SupremeSmelteryLogic supremeSmeltery() {
        return supremeSmeltery;
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        EnergyNode coreForgeNode = EnergyNode.create(EnergyNodeType.CONSUMER, CORE_FORGE_CAPACITY);
        api.energy().addNode(coreForgeNode);
        pack.coreForge = new CoreForgeLogic(coreForgeNode);
        api.ticker().register(pack.coreForge);
        pack.behaviors.add(pack.coreForge);
        EnergyNode supremeSmelteryNode = EnergyNode.create(EnergyNodeType.CONSUMER, SUPREME_SMELTERY_CAPACITY);
        api.energy().addNode(supremeSmelteryNode);
        pack.supremeSmeltery = new SupremeSmelteryLogic(supremeSmelteryNode);
        api.ticker().register(pack.supremeSmeltery);
        pack.behaviors.add(pack.supremeSmeltery);

        return pack;
    }
}
