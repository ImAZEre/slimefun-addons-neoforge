package io.github.imazere.exoticgarden.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.slimefun.api.SlimefunApi;

/**
 * Wires deepen-slice plant growth logics into the core ticker.
 *
 * <p>Call {@link #register(SlimefunApi)} once during content registration. Returns the live
 * behavior handles for tests; world placement still does not auto-spawn instances.
 */
public final class PlantBehaviors {
    private final List<BushGrowthLogic> bushes = new ArrayList<>();
    private BushGrowthLogic grapeBush;
    private BushGrowthLogic blueberryBush;
    private BushGrowthLogic strawberryBush;

    public BushGrowthLogic grapeBush() {
        return grapeBush;
    }

    public BushGrowthLogic blueberryBush() {
        return blueberryBush;
    }

    public BushGrowthLogic strawberryBush() {
        return strawberryBush;
    }

    public List<BushGrowthLogic> bushes() {
        return Collections.unmodifiableList(bushes);
    }

    public static PlantBehaviors register(SlimefunApi api) {
        PlantBehaviors pack = new PlantBehaviors();

        pack.grapeBush = new BushGrowthLogic(Plants.GRAPE_BUSH);
        api.ticker().register(pack.grapeBush);
        pack.bushes.add(pack.grapeBush);

        pack.blueberryBush = new BushGrowthLogic(Plants.BLUEBERRY_BUSH);
        api.ticker().register(pack.blueberryBush);
        pack.bushes.add(pack.blueberryBush);

        pack.strawberryBush = new BushGrowthLogic(Plants.STRAWBERRY_BUSH);
        api.ticker().register(pack.strawberryBush);
        pack.bushes.add(pack.strawberryBush);

        return pack;
    }
}
