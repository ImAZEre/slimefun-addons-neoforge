package io.github.imazere.slimefunwarfare.gameplay;

import java.util.UUID;

import io.github.imazere.slimefunwarfare.items.Explosives;
import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefunwarfare.items.Melee;
import io.github.imazere.slimefunwarfare.items.PowerSuitModules;
import io.github.imazere.slimefunwarfare.items.PowerSuits;
import io.github.imazere.slimefunwarfare.machines.ModuleManipulatorLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;

/** Exercises production paths (same entry points NeoForge events call) for strict parity. */
public final class WarfareProductionDemonstration {
    private WarfareProductionDemonstration() {}

    public static void demonstrateAll(SlimefunApi api, GuideIndex guide) {
        demonstrateSuitAndGenerator(api);
        demonstrateDummy(api);
        demonstrateNuclearBomb(guide, api);
    }

    private static void demonstrateSuitAndGenerator(SlimefunApi api) {
        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000101");
        BlockMenu menu =
                api.menus()
                        .create(MachineLocation.of("overworld", 8, 64, 0), Machines.MODULE_MANIPULATOR);
        LogicalItemStack chest = LogicalItemStack.ofSlimefun(PowerSuits.POWER_SUIT_CHESTPLATE, 1);
        menu.set(ModuleManipulatorLogic.SUIT_SLOT, chest);
        menu.set(ModuleManipulatorLogic.MODULE_SLOT, LogicalItemStack.ofSlimefun(PowerSuitModules.HEAT_SINKS, 1));
        ModuleManipulatorLogic.install(menu);

        PowerSuitRuntime.SuitBinding binding = PowerSuitRuntime.bindingForEquippedPiece(chest);
        PowerSuitRuntime.onEquipBridgeSync(player, PowerSuits.POWER_SUIT_CHESTPLATE, binding);
        PowerSuitRuntime.onEquipBridgeSync(player, PowerSuits.POWER_SUIT_HELMET, binding);

        WarfarePlayerAmmo.grant(player, PowerSuits.POWER_SUIT_GENERATOR, 1);
        PowerSuitGeneratorRuntime.tickPlayer(player, true, PowerSuitRuntime.isSuitPieceWorn(player));
    }

    private static void demonstrateDummy(SlimefunApi api) {
        DummyRuntime.clearForTests();
        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000202");
        UUID entity = DummyRuntime.spawnTrainingDummy(null, player, net.minecraft.core.BlockPos.ZERO);
        DummyRuntime.onTrainingDummyHit(entity, player, 7f);
    }

    private static void demonstrateNuclearBomb(GuideIndex guide, SlimefunApi api) {
        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000303");
        WarfarePlayerAmmo.grant(player, Explosives.NUCLEAR_BOMB, 2);
        ItemUseContext place =
                new ItemUseContext(
                        Explosives.NUCLEAR_BOMB, player, "demo", true, 2, 64, 2, "minecraft:stone");
        if (!WarfareNuclearBomb.tryPlaceFromItemUse(guide, api, place)) {
            throw new IllegalStateException("nuclear place failed");
        }
        WarfareNuclearBomb.detonateAt(null, 2.5, 65.0, 2.5);
    }
}