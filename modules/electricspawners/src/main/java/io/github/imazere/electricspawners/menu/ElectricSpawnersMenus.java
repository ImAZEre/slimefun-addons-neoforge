package io.github.imazere.electricspawners.menu;

import io.github.imazere.electricspawners.items.Machines;
import io.github.imazere.electricspawners.items.UpstreamSpawners;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for ElectricSpawners machines. */
public final class ElectricSpawnersMenus {
    private ElectricSpawnersMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ELECTRIC_SPAWNER_ZOMBIE)
                        .title("Electric Zombie Spawner")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ELECTRIC_SPAWNER_SKELETON)
                        .title("Electric Skeleton Spawner")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ELECTRIC_SPAWNER_COW)
                        .title("Electric Cow Spawner")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ESSENCE_EXTRACTOR)
                        .title("Essence Extractor")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
            menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_BLAZE)
                        .title("Electric Spawner (Blaze)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_CAVE_SPIDER)
                        .title("Electric Spawner (Cave Spider)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_CHICKEN)
                        .title("Electric Spawner (Chicken)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_CREEPER)
                        .title("Electric Spawner (Creeper)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_ENDERMAN)
                        .title("Electric Spawner (Enderman)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_ENDERMITE)
                        .title("Electric Spawner (Endermite)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_GHAST)
                        .title("Electric Spawner (Ghast)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_GUARDIAN)
                        .title("Electric Spawner (Guardian)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_HORSE)
                        .title("Electric Spawner (Horse)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_IRON_GOLEM)
                        .title("Electric Spawner (Iron Golem)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_MAGMA_CUBE)
                        .title("Electric Spawner (Magma Cube)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_MUSHROOM_COW)
                        .title("Electric Spawner (Mushroom Cow)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_OCELOT)
                        .title("Electric Spawner (Ocelot)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_PIG)
                        .title("Electric Spawner (Pig)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_RABBIT)
                        .title("Electric Spawner (Rabbit)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_SHEEP)
                        .title("Electric Spawner (Sheep)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_SILVERFISH)
                        .title("Electric Spawner (Silverfish)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_SLIME)
                        .title("Electric Spawner (Slime)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_SPIDER)
                        .title("Electric Spawner (Spider)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_SQUID)
                        .title("Electric Spawner (Squid)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_VILLAGER)
                        .title("Electric Spawner (Villager)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_WITHER_SKELETON)
                        .title("Electric Spawner (Wither Skeleton)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_WITCH)
                        .title("Electric Spawner (Witch)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSpawners.ELECTRIC_SPAWNER_WOLF)
                        .title("Electric Spawner (Wolf)")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
}
}
