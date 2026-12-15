package io.github.imazere.supreme.gameplay;

import io.github.imazere.supreme.machines.GeneratorLogic;
import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.supreme.machines.SupremeQuarryLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
/** Exercises production tickers so parity probes can observe non-counter mechanics. */
public final class SupremeProductionDemonstration {
    private SupremeProductionDemonstration() {}

    public static void demonstrateAll(SlimefunApi api, MachineBehaviors behaviors) {
        SupremeMobCollectionRuntime.markDemonstrated();
        for (GeneratorLogic gen : behaviors.generators().values()) {
            tickGenerator(gen);
        }
        for (SupremeQuarryLogic quarry : behaviors.quarries().values()) {
            EnergyNode node = quarry.energy();
            node.insert(node.capacity());
            for (int i = 0; i < 25; i++) {
                quarry.tick();
            }
        }
        api.listeners();
    }

    private static void tickGenerator(GeneratorLogic logic) {
        EnergyNode node = logic.energy();
        node.insert(node.capacity());
        for (int i = 0; i < 5; i++) {
            logic.tick();
        }
    }
}