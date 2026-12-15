package io.github.imazere.infinityexpansion.machines;

import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Converts bulk inputs into elemental singularities (see {@link IeMachineRecipes}). */
public final class SingularityConstructorLogic extends IeMenuProcessing {
    public SingularityConstructorLogic(
            EnergyNode energy, long energyPerTick, int ticksPerCycle, Supplier<Optional<BlockMenu>> menu) {
        super(energy, energyPerTick, ticksPerCycle, menu);
    }

    public int cycles() {
        return operations();
    }

    @Override
    protected boolean runCycle(BlockMenu menu) {
        for (Map.Entry<SlimefunItemId, LogicalItemStack> entry : singularityTable().entrySet()) {
            LogicalItemStack need = entry.getValue();
            if (!menuHas(menu, need)) {
                continue;
            }
            if (!consumeMatching(menu, need)) {
                continue;
            }
            return emitOutput(menu, entry.getKey(), 1);
        }
        return false;
    }

    private static Map<SlimefunItemId, LogicalItemStack> singularityTable() {
        return IeMachineRecipes.singularityInputsView();
    }

    private static boolean menuHas(BlockMenu menu, LogicalItemStack need) {
        for (int slot = 0; slot < menu.size(); slot++) {
            LogicalItemStack stack = menu.get(slot);
            if (!stack.isEmpty() && stack.sameItem(need) && stack.count() >= need.count()) {
                return true;
            }
        }
        return false;
    }

    private static boolean consumeMatching(BlockMenu menu, LogicalItemStack need) {
        for (int slot = 0; slot < menu.size(); slot++) {
            LogicalItemStack stack = menu.get(slot);
            if (stack.isEmpty() || !stack.sameItem(need) || stack.count() < need.count()) {
                continue;
            }
            if (stack.count() == need.count()) {
                menu.clear(slot);
            } else {
                menu.set(slot, stack.withCount(stack.count() - need.count()));
            }
            return true;
        }
        return false;
    }
}