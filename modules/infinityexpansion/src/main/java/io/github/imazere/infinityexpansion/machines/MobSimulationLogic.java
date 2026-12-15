package io.github.imazere.infinityexpansion.machines;

import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.infinityexpansion.items.MobData;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Mob simulation chamber: consumes a typed data card and outputs vanilla mob drops.
 */
public final class MobSimulationLogic extends IeMenuProcessing {
    public MobSimulationLogic(
            EnergyNode energy, long energyPerTick, int ticksPerCycle, Supplier<Optional<BlockMenu>> menu) {
        super(energy, energyPerTick, ticksPerCycle, menu);
    }

    public int cycles() {
        return operations();
    }

    @Override
    protected boolean runCycle(BlockMenu menu) {
        Optional<SlimefunItemId> card = firstInputSlimefun(menu);
        if (card.isEmpty()) {
            return false;
        }
        SlimefunItemId id = card.get();
        if (!consumeInput(menu, id, 1)) {
            return false;
        }
        String drop = dropFor(id);
        if (drop == null) {
            return false;
        }
        return emitOutput(menu, drop, 4);
    }

    private static String dropFor(SlimefunItemId card) {
        if (card.equals(MobData.ZOMBIE_DATA_CARD)) {
            return "minecraft:rotten_flesh";
        }
        if (card.equals(MobData.SKELETON_DATA_CARD)) {
            return "minecraft:bone";
        }
        if (card.equals(MobData.COW_DATA_CARD)) {
            return "minecraft:beef";
        }
        if (card.equals(MobData.ENDER_DRAGON_DATA_CARD)) {
            return "minecraft:dragon_breath";
        }
        return "minecraft:gunpowder";
    }
}