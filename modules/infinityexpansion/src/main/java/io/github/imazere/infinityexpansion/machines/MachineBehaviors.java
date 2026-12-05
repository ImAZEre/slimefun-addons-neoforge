package io.github.imazere.infinityexpansion.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;

/**
 * Wires deepen-slice machine logics into the core ticker + energy network.
 *
 * <p>Call {@link #register(SlimefunApi)} once during content registration. Returns the live
 * behavior handles for tests; world placement still does not auto-spawn instances.
 */
public final class MachineBehaviors {
    public static final long VOID_HARVESTER_CAPACITY = 10_000L;
    public static final long COBBLE_PRESS_CAPACITY = 5_000L;
    public static final long QUARRY_CAPACITY = 25_000L;
    public static final long RESOURCE_SYNTH_CAPACITY = 20_000L;

    private final List<Object> behaviors = new ArrayList<>();
    private VoidHarvesterLogic voidHarvester;
    private CobblePressLogic cobblePress;
    private QuarryLogic quarry;
    private ResourceSynthesizerLogic resourceSynthesizer;

    public VoidHarvesterLogic voidHarvester() {
        return voidHarvester;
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

        return pack;
    }
}
