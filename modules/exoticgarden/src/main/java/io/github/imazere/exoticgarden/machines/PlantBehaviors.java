package io.github.imazere.exoticgarden.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.exoticgarden.items.Tools;
import io.github.imazere.exoticgarden.items.Trees;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;

/**
 * Wires ExoticGarden bush growth, sapling→tree growth, and Kitchen into the core ticker, and
 * registers {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class PlantBehaviors {
    private final Map<SlimefunItemId, BushGrowthLogic> bushesById = new LinkedHashMap<>();
    private final List<BushGrowthLogic> bushes = new ArrayList<>();
    private final Map<SlimefunItemId, SaplingGrowthLogic> saplingsById = new LinkedHashMap<>();
    private final List<SaplingGrowthLogic> saplings = new ArrayList<>();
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

    public SaplingGrowthLogic sapling(SlimefunItemId saplingId) {
        return saplingsById.get(saplingId);
    }

    public List<SaplingGrowthLogic> saplings() {
        return Collections.unmodifiableList(saplings);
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

            final SlimefunItemId id = bushId;
            api.machineDefinitions()
                    .register(
                            MachineDefinition.builder(id)
                                    .logic(ctx -> new BushGrowthLogic(id))
                                    .build());
        }

        for (SlimefunItemId saplingId : Trees.ALL_SAPLINGS) {
            String schematicId = Trees.schematicId(saplingId);
            SaplingGrowthLogic logic = new SaplingGrowthLogic(saplingId, schematicId);
            api.ticker().register(logic);
            pack.saplings.add(logic);
            pack.saplingsById.put(saplingId, logic);

            final SlimefunItemId id = saplingId;
            final String schematic = schematicId;
            api.machineDefinitions()
                    .register(
                            MachineDefinition.builder(id)
                                    .logic(ctx -> new SaplingGrowthLogic(id, schematic, ctx.location()))
                                    .build());
        }

        pack.kitchen = new KitchenLogic();
        api.ticker().register(pack.kitchen);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Tools.KITCHEN)
                                .logic(ctx -> new KitchenLogic())
                                .build());

        return pack;
    }
}
