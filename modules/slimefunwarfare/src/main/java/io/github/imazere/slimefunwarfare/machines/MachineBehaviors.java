package io.github.imazere.slimefunwarfare.machines;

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
    public static final long BULLET_PRESS_CAPACITY = 6_000L;
    public static final long EXPLOSIVE_SYNTH_CAPACITY = 8_000L;

    private final List<Object> behaviors = new ArrayList<>();
    private BulletPressLogic bulletPress;
    private ExplosiveSynthesizerLogic explosiveSynthesizer;

    public BulletPressLogic bulletPress() {
        return bulletPress;
    }

    public ExplosiveSynthesizerLogic explosiveSynthesizer() {
        return explosiveSynthesizer;
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        EnergyNode bulletPressNode = EnergyNode.create(EnergyNodeType.CONSUMER, BULLET_PRESS_CAPACITY);
        api.energy().addNode(bulletPressNode);
        pack.bulletPress = new BulletPressLogic(bulletPressNode);
        api.ticker().register(pack.bulletPress);
        pack.behaviors.add(pack.bulletPress);
        EnergyNode explosiveSynthesizerNode = EnergyNode.create(EnergyNodeType.CONSUMER, EXPLOSIVE_SYNTH_CAPACITY);
        api.energy().addNode(explosiveSynthesizerNode);
        pack.explosiveSynthesizer = new ExplosiveSynthesizerLogic(explosiveSynthesizerNode);
        api.ticker().register(pack.explosiveSynthesizer);
        pack.behaviors.add(pack.explosiveSynthesizer);

        return pack;
    }
}
