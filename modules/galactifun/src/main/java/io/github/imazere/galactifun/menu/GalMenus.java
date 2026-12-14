package io.github.imazere.galactifun.menu;

import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for key Galactifun workshop machines. */
public final class GalMenus {
    private GalMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.CIRCUIT_PRESS)
                        .title("Circuit Press")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.OXYGEN_COLLECTOR)
                        .title("Oxygen Collector")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.DIAMOND_ANVIL)
                        .title("Diamond Anvil")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ATMOSPHERIC_HARVESTER)
                        .title("Atmospheric Harvester")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.CHEMICAL_REACTOR)
                        .title("Chemical Reactor")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.FUSION_REACTOR)
                        .title("Fusion Reactor")
                        .rows(4)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ASSEMBLY_TABLE)
                        .title("Assembly Table")
                        .rows(6)
                        .inputSlots(10, 11, 12, 19, 20, 21, 28, 29, 30)
                        .outputSlots(24, 25, 33, 34)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.OXYGEN_FILLER)
                        .title("Oxygen Filler")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ELECTROLYZER)
                        .title("Electrolyzer")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.TECHNOLOGICAL_SALVAGER)
                        .title("Technological Salvager")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(14, 15, 16)
                        .build());
        registerAreaPreset(menus, Machines.COOLING_UNIT_1, "Cooling Unit I");
        registerAreaPreset(menus, Machines.COOLING_UNIT_2, "Cooling Unit II");
        registerAreaPreset(menus, Machines.COOLING_UNIT_3, "Cooling Unit III");
        registerAreaPreset(menus, Machines.SPACE_HEATER_1, "Space Heater I");
        registerAreaPreset(menus, Machines.SPACE_HEATER_2, "Space Heater II");
        registerAreaPreset(menus, Machines.SPACE_HEATER_3, "Space Heater III");
        registerAreaPreset(menus, Machines.ION_DISPERSER_1, "Ion Disperser I");
        registerAreaPreset(menus, Machines.ION_DISPERSER_2, "Ion Disperser II");
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.OXYGEN_SEALER)
                        .title("Oxygen Sealer")
                        .rows(3)
                        .inputSlots(4)
                        .build());
        registerAreaPreset(menus, Machines.SUPER_FAN, "Super Fan");
        registerAreaPreset(menus, Machines.ENVIRONMENTAL_FORCEFIELD_GENERATOR, "Environmental Forcefield");
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.SPACE_SUIT_UPGRADER)
                        .title("Space Suit Upgrader")
                        .rows(3)
                        .inputSlots(10, 11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.AUTOMATIC_DOOR)
                        .title("Automatic Door")
                        .rows(3)
                        .inputSlots(4)
                        .build());
    }

    private static void registerAreaPreset(
            BlockMenuRegistry menus, io.github.imazere.slimefun.api.item.SlimefunItemId id, String title) {
        menus.registerPreset(
                BlockMenuPreset.builder(id).title(title).rows(3).inputSlots(11).outputSlots(15).build());
    }
}
