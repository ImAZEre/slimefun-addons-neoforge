package io.github.imazere.exoticgarden.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Wires full-catalog plant growth logics and Kitchen into the core ticker.
 *
 * <p>Call {@link #register(SlimefunApi)} once during content registration. Returns the live
 * behavior handles for tests; world placement still does not auto-spawn instances.
 */
public final class PlantBehaviors {
    private final Map<SlimefunItemId, BushGrowthLogic> bushesById = new LinkedHashMap<>();
    private final List<BushGrowthLogic> bushes = new ArrayList<>();
    private KitchenLogic kitchen;

    public BushGrowthLogic bush(SlimefunItemId bushId) {
        return bushesById.get(bushId);
    }

    public BushGrowthLogic grapeBush() {
        return bush(Plants.GRAPE_BUSH);
    }

    public List<BushGrowthLogic> bushes() {
        return Collections.unmodifiableList(bushes);
    }

    public KitchenLogic kitchen() {
        return kitchen;
    }

    public static PlantBehaviors register(SlimefunApi api) {
        PlantBehaviors pack = new PlantBehaviors();

        for (SlimefunItemId bushId : Plants.ALL_BUSHES) {
            BushGrowthLogic logic = new BushGrowthLogic(bushId);
            api.ticker().register(logic);
            pack.bushes.add(logic);
            pack.bushesById.put(bushId, logic);
        }

        pack.kitchen = new KitchenLogic();
        api.ticker().register(pack.kitchen);

        return pack;
    }
}
