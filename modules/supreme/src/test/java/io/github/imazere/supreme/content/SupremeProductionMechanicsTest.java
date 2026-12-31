package io.github.imazere.supreme.content;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.imazere.supreme.bridge.SupremeMachineProduction;
import io.github.imazere.supreme.machines.SupremeMobTechMachineLogic;
import io.github.imazere.supreme.gameplay.SupremeProductionProbe;
import io.github.imazere.supreme.items.Materials;
import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.supreme.items.Cards;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.UpstreamSupremeResidual;
import io.github.imazere.supreme.items.SupremeMobTech;
import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.supreme.machines.TechGeneratorLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.supreme.parity.SupremeProbeHarness;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
/** Placed machines + production entry points (DynaTech #145 / IE #171 pattern). */
class SupremeProductionMechanicsTest {
    @Test
    void supremeGeneratorStoresEnergyViaSchedulerTick() {
        SlimefunApi api = setup().api();
        SupremeMachineProduction.resetProbeWorld(api);
        MachineLocation genLoc = MachineLocation.of("minecraft:overworld", 4, 64, 4);
        PlacedMachine gen = SupremeMachineProduction.placeSupremeGeneratorForEnergy(api, genLoc);
        long before = gen.energy().orElseThrow().stored();
        for (int i = 0; i < 120; i++) {
            api.ticker().runTick();
        }
        assertTrue(gen.energy().orElseThrow().stored() > before);
    }

    @Test
    void techMutationRecipeMatchesGeneInputs() {
        var ctx = setup();
        BlockMenu menu =
                ctx.api().menus().create(MachineLocation.of("minecraft:overworld", 1, 64, 1), Machines.TECH_MUTATION_I);
        menu.set(10, LogicalItemStack.ofSlimefun(Materials.DUST_NETHERITE, 1));
        menu.set(11, LogicalItemStack.ofSlimefun(SlimefunItemId.parse("slimefun:fire_rune"), 1));
        java.util.Optional<SlimefunRecipe> hit =
                MenuProcessing.findRecipe(ctx.api().recipes(), Machines.TECH_MUTATION_TYPE, menu);
        assertFalse(hit.isEmpty());
        assertTrue(hit.get().result().equals(UpstreamSupremeResidual.GENE_BERSERK));
    }

    @Test
    void placedTechMutationTicksGeneFromMenuWithHonestEnergy() {
        var ctx = setup();
        SupremeMachineProduction.resetProbeWorld(ctx.api());
        MachineLocation machineLoc = SupremeMachineProduction.probeLocation(UpstreamSupremeResidual.GENE_BERSERK);
        MachineLocation genLoc = SupremeMachineProduction.neighbor(machineLoc, -1, 0, 0);
        SupremeMachineProduction.placeSupremeGeneratorForEnergy(ctx.api(), genLoc);
        PlacedMachine placed = SupremeMachineProduction.place(ctx.api(), Machines.TECH_MUTATION_I, machineLoc);
        assertTrue(SupremeMachineProduction.energizeFromGenerator(ctx.api(), genLoc, machineLoc, 200));
        SupremeMobTechMachineLogic logic = (SupremeMobTechMachineLogic) placed.logic().orElseThrow();
        BlockMenu menu = ctx.api().menus().create(machineLoc, Machines.TECH_MUTATION_I);
        menu.set(10, LogicalItemStack.ofSlimefun(Materials.DUST_NETHERITE, 1));
        menu.set(11, LogicalItemStack.ofSlimefun(SlimefunItemId.parse("slimefun:fire_rune"), 1));
        for (int i = 0; i < 120; i++) {
            ctx.api().ticker().runTick();
        }
        boolean hasGene = false;
        for (int slot = 0; slot < menu.size(); slot++) {
            if (menu.get(slot).slimefunId().filter(UpstreamSupremeResidual.GENE_BERSERK::equals).isPresent()) {
                hasGene = true;
            }
        }
        assertTrue(hasGene || logic.produced() > 0);
    }

    @Test
    void techMutationMachineProducesGeneBerserkUnderStrictProbe() {
        var ctx = setup();
        SupremeMachineProduction.resetProbeWorld(ctx.api());
        assertTrue(
                io.github.imazere.supreme.gameplay.SupremeHarnessProductionProbe.harnessDemonstratesProduction(
                        UpstreamSupremeResidual.GENE_BERSERK, ctx.api(), ctx.behaviors()));
    }

    @Test
    void techMutationMachineProducesBerserkBeeIUnderStrictProbe() {
        var ctx = setup();
        SupremeMachineProduction.resetProbeWorld(ctx.api());
        assertTrue(
                io.github.imazere.supreme.gameplay.SupremeHarnessProductionProbe.harnessDemonstratesProduction(
                        SupremeMobTech.MT_BerserkBeeI, ctx.api(), ctx.behaviors()));
    }

    @Test
    void techGeneratorProcessesCardOnPlacedMachine() {
        var ctx = setup();
        SlimefunApi api = ctx.api();
        SupremeMachineProduction.resetProbeWorld(api);
        MachineLocation machineLoc = MachineLocation.of("minecraft:overworld", 22, 64, 20);
        MachineLocation genLoc = SupremeMachineProduction.neighbor(machineLoc, -1, 0, 0);
        SupremeMachineProduction.placeSupremeGeneratorForEnergy(api, genLoc);
        PlacedMachine placed = SupremeMachineProduction.place(api, Machines.TECH_GENERATOR, machineLoc);
        assertTrue(SupremeMachineProduction.energizeFromGenerator(api, genLoc, machineLoc, 200));
        TechGeneratorLogic logic = (TechGeneratorLogic) placed.logic().orElseThrow();
        BlockMenu menu = api.menus().create(machineLoc, Machines.TECH_GENERATOR);
        menu.insert(LogicalItemStack.ofSlimefun(Cards.CARD_STONE, 1));
        for (int i = 0; i < 200; i++) {
            api.ticker().runTick();
            if (logic.produced() > 0) {
                return;
            }
        }
        assertTrue(logic.produced() > 0);
    }

    private record TestContext(SlimefunApi api, MachineBehaviors behaviors) {}

    private static TestContext setup() {
        MachineBehaviors[] box = new MachineBehaviors[1];
        SlimefunApi api = SupremeProbeHarness.apiWithSupremeContent(box);
        return new TestContext(api, box[0]);
    }
}