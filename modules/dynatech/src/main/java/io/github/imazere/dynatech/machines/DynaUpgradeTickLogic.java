package io.github.imazere.dynatech.machines;

import java.util.Objects;
import java.util.Optional;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.inventory.MenuSlotSpec;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Pulls/pushes items for machines with auto input/output upgrades. */
public final class DynaUpgradeTickLogic implements TickingMachine {
    private final SlimefunApi api;
    private final DynaMachineUpgradeStore upgrades;
    private final DynaAdjacentChestStore chests;
    private int transfers;

    public DynaUpgradeTickLogic(
            SlimefunApi api, DynaMachineUpgradeStore upgrades, DynaAdjacentChestStore chests) {
        this.api = Objects.requireNonNull(api, "api");
        this.upgrades = Objects.requireNonNull(upgrades, "upgrades");
        this.chests = Objects.requireNonNull(chests, "chests");
    }

    public int transfers() {
        return transfers;
    }

    @Override
    public int tick() {
        int work = 0;
        for (var entry : upgrades.upgradesByLocationSnapshot().entrySet()) {
            MachineLocation machineLoc = MachineLocation.of(entry.getKey());
            Optional<BlockMenu> machineMenu = api.menus().get(machineLoc);
            if (machineMenu.isEmpty()) {
                continue;
            }
            BlockMenu menu = machineMenu.get();
            String raw = entry.getValue();
            if (raw.contains("auto_input")) {
                work += pullInput(machineLoc, menu);
            }
            if (raw.contains("auto_output")) {
                work += pushOutput(machineLoc, menu);
            }
        }
        return work > 0 ? 1 : 0;
    }

    private int pullInput(MachineLocation machineLoc, BlockMenu menu) {
        Optional<String> face = upgrades.faceFor(machineLoc, "auto_input");
        if (face.isEmpty()) {
            return 0;
        }
        MachineLocation chestLoc = upgrades.adjacent(machineLoc, face.get());
        Optional<BlockMenu> chest = chests.get(chestLoc);
        if (chest.isEmpty()) {
            return 0;
        }
        int moved = 0;
        BlockMenu chestMenu = chest.get();
        for (int i = 0; i < chestMenu.size(); i++) {
            LogicalItemStack stack = chestMenu.get(i);
            if (stack.isEmpty()) {
                continue;
            }
            int left = menu.insert(stack);
            int consumed = stack.count() - left;
            if (consumed > 0) {
                chestMenu.set(i, stack.withCount(left));
                moved += consumed;
                transfers++;
            }
        }
        return moved;
    }

    private int pushOutput(MachineLocation machineLoc, BlockMenu menu) {
        Optional<String> face = upgrades.faceFor(machineLoc, "auto_output");
        if (face.isEmpty()) {
            return 0;
        }
        MachineLocation chestLoc = upgrades.adjacent(machineLoc, face.get());
        Optional<BlockMenu> chest = chests.get(chestLoc);
        if (chest.isEmpty()) {
            return 0;
        }
        int moved = 0;
        BlockMenu chestMenu = chest.get();
        for (MenuSlotSpec spec : menu.preset().slots()) {
            if (spec.role() != MenuSlotRole.OUTPUT && spec.role() != MenuSlotRole.BOTH) {
                continue;
            }
            int slot = spec.index();
            LogicalItemStack stack = menu.get(slot);
            if (stack.isEmpty()) {
                continue;
            }
            int left = chestMenu.insert(stack);
            int consumed = stack.count() - left;
            if (consumed > 0) {
                menu.set(slot, stack.withCount(left));
                moved += consumed;
                transfers++;
            }
        }
        return moved;
    }
}