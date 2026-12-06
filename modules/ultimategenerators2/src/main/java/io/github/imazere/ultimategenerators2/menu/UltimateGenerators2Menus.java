package io.github.imazere.ultimategenerators2.menu;

import io.github.imazere.ultimategenerators2.items.Machines;
import io.github.imazere.ultimategenerators2.items.UpstreamUg2;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for UltimateGenerators2 machines. */
public final class UltimateGenerators2Menus {
    private UltimateGenerators2Menus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.BIO_GENERATOR)
                        .title("Bio Generator")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ADVANCED_SOLAR_GENERATOR)
                        .title("Advanced Solar Generator")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ENDER_GENERATOR)
                        .title("Ender Generator")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.MAGMA_GENERATOR)
                        .title("Magma Generator")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
            menus.registerPreset(
                BlockMenuPreset.builder(UpstreamUg2.DIESEL_REFINERY)
                        .title("Diesel Refinery")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamUg2.BIOMASS_EXTRACTION_MACHINE)
                        .title("Biomass Extraction Machine")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamUg2.BIOFUEL_REFINERY)
                        .title("Biofuel Refinery")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamUg2.ENDLESS_GENERATOR)
                        .title("Endless Generator")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamUg2.DIESEL_GENERATOR)
                        .title("Diesel Generator")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamUg2.BIOFUEL_GENERATOR)
                        .title("Biofuel Generator")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamUg2.DRAGON_BREATH_GENERATOR)
                        .title("Dragon Breath Generator")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamUg2.REACTION_GENERATOR)
                        .title("Reaction Generator")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamUg2.ENDER_CRYSTAL_GENERATOR)
                        .title("Ender Crystal Generator")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
}
}
