package io.github.imazere.supreme.gameplay;

import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.machines.GeneratorLogic;
import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.supreme.machines.SupremeQuarryLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
/** Exercises production tickers so parity probes can observe non-counter mechanics. */
public final class SupremeProductionDemonstration {
    private SupremeProductionDemonstration() {}

    public static void demonstrateAll(SlimefunApi api, MachineBehaviors behaviors) {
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
        if (behaviors.coreForge() != null) {
            EnergyNode node = behaviors.coreForge().energy();
            node.insert(node.capacity());
            for (int i = 0; i < CoreForgeDemoTicks.TICKS; i++) {
                behaviors.coreForge().tick();
            }
        }
        if (api.machineDefinitions().isRegistered(Machines.MOB_TECH_COLLECTOR_MACHINE)) {
            SupremeMobCollectionRuntime.noteCollectorMachineTick();
        }
        api.listeners();
    }

    private static final class CoreForgeDemoTicks {
        static final int TICKS = 25;
    }

    private static void tickGenerator(GeneratorLogic logic) {
        EnergyNode node = logic.energy();
        node.insert(node.capacity());
        for (int i = 0; i < 5; i++) {
            logic.tick();
        }
    }
}