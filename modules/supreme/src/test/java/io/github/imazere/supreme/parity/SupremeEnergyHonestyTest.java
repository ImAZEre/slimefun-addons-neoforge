package io.github.imazere.supreme.parity;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.supreme.bridge.SupremeMachineProduction;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.machine.MachineLocation;

/** Independent-bar energize: regulator + scheduler, not {@code energy.transfer}. */
class SupremeEnergyHonestyTest {
    @Test
    void regulatorAndSchedulerEnergizeConsumer() {
        SlimefunApi api = apiWithCore();
        SupremeMachineProduction.resetProbeWorld(api);
        MachineLocation consumer = MachineLocation.of("minecraft:overworld", 10, 64, 10);
        MachineLocation gen = SupremeMachineProduction.neighbor(consumer, -1, 0, 0);
        SupremeMachineProduction.placeSupremeGeneratorForEnergy(api, gen);
        SupremeMachineProduction.place(api, Machines.TECH_MUTATION_I, consumer);
        assertTrue(SupremeMachineProduction.energizeFromGenerator(api, gen, consumer, 200));
    }

    @Test
    void adjacentGeneratorWithoutRegulatorDoesNotFillConsumer() {
        SlimefunApi api = apiWithCore();
        SupremeMachineProduction.resetProbeWorld(api);
        MachineLocation consumer = MachineLocation.of("minecraft:overworld", 20, 64, 20);
        MachineLocation gen = SupremeMachineProduction.neighbor(consumer, -1, 0, 0);
        SupremeMachineProduction.placeSupremeGeneratorForEnergy(api, gen);
        SupremeMachineProduction.place(api, Machines.TECH_MUTATION_I, consumer);
        long before = api.worldMachines().get(consumer).orElseThrow().energy().orElseThrow().stored();
        for (int i = 0; i < 120; i++) {
            api.ticker().runTick();
        }
        long after = api.worldMachines().get(consumer).orElseThrow().energy().orElseThrow().stored();
        assertFalse(after > before);
    }

    private static SlimefunApi apiWithCore() {
        return SupremeProbeHarness.apiWithSupremeContent(null);
    }
}