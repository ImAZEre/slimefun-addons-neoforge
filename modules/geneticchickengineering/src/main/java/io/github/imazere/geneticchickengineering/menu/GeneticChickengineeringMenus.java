package io.github.imazere.geneticchickengineering.menu;

import io.github.imazere.geneticchickengineering.items.Machines;
import io.github.imazere.geneticchickengineering.items.UpstreamGce;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for GeneticChickengineering machines. */
public final class GeneticChickengineeringMenus {
    private GeneticChickengineeringMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.GENE_SEQUENCER)
                        .title("Gene Sequencer")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.CHICK_INCUBATOR)
                        .title("Chick Incubator")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.MUTATION_CHAMBER)
                        .title("Mutation Chamber")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
            menus.registerPreset(
                BlockMenuPreset.builder(UpstreamGce.GENETIC_SEQUENCER)
                        .title("Genetic Sequencer")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamGce.EXCITATION_CHAMBER)
                        .title("Excitation Chamber")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamGce.EXCITATION_CHAMBER_2)
                        .title("Excitation Chamber II")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamGce.EXCITATION_CHAMBER_3)
                        .title("Excitation Chamber III")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamGce.PRIVATE_COOP)
                        .title("Private Coop")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamGce.RESTORATION_CHAMBER)
                        .title("Restoration Chamber")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamGce.GROWTH_CHAMBER)
                        .title("Growth Chamber")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
    }
}
