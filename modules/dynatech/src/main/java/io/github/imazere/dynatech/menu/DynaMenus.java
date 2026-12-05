package io.github.imazere.dynatech.menu;

import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for key DynaTech machines. */
public final class DynaMenus {
    private DynaMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.GROWTH_CHAMBER)
                        .title("Growth Chamber")
                        .rows(3)
                        .inputSlots(10, 11)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.GROWTH_CHAMBER_MK2)
                        .title("Growth Chamber MK2")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.MATERIAL_HIVE)
                        .title("Material Hive")
                        .rows(4)
                        .inputSlots(10, 11)
                        .outputSlots(14, 15, 16, 22, 23, 24)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.AUTO_KITCHEN)
                        .title("Auto Kitchen")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.KITCHEN_AUTO_CRAFTER)
                        .title("Kitchen Auto Crafter")
                        .rows(4)
                        .inputSlots(10, 11, 12, 19, 20, 21)
                        .outputSlots(24)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ORECHID)
                        .title("Orechid")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.COAL_COKE_OVEN)
                        .title("Coal Coke Oven")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.PETAL_APOTHECARY)
                        .title("Petal Apothecary")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.WIRELESS_CHARGER)
                        .title("Wireless Charger")
                        .rows(3)
                        .inputSlots(13)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.CULINARY_GENERATOR)
                        .title("Culinary Generator")
                        .rows(3)
                        .inputSlots(13)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.WATER_MILL)
                        .title("Water Mill")
                        .rows(3)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.HYDRO_TURBINE)
                        .title("Hydro Turbine")
                        .rows(3)
                        .build());
    }
}
