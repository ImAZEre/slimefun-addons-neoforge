package io.github.imazere.infinityexpansion.machines;

import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.infinityexpansion.items.MobData;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Infuses empty data cards using void bits + mob sample items. */
public final class DataInfuserLogic extends IeMenuProcessing {
    private static final Map<String, SlimefunItemId> MOB_TO_CARD =
            Map.ofEntries(
                    Map.entry("minecraft:rotten_flesh", MobData.ZOMBIE_DATA_CARD),
                    Map.entry("minecraft:bone", MobData.SKELETON_DATA_CARD),
                    Map.entry("minecraft:beef", MobData.COW_DATA_CARD),
                    Map.entry("minecraft:ender_pearl", MobData.ENDERMEN_DATA_CARD),
                    Map.entry("minecraft:dragon_breath", MobData.ENDER_DRAGON_DATA_CARD));

    public DataInfuserLogic(EnergyNode energy, Supplier<Optional<BlockMenu>> menu) {
        super(energy, 90L, 24, menu);
    }

    public int cycles() {
        return operations();
    }

    @Override
    protected boolean runCycle(BlockMenu menu) {
        if (!consumeInput(menu, MobData.EMPTY_DATA_CARD, 1)) {
            return false;
        }
        if (!consumeInput(menu, Materials.VOID_BIT, 1)) {
            return false;
        }
        Optional<SlimefunItemId> card = resolveCard(menu);
        if (card.isEmpty()) {
            return false;
        }
        return emitOutput(menu, card.get(), 1);
    }

    private static Optional<SlimefunItemId> resolveCard(BlockMenu menu) {
        for (int slot = 0; slot < menu.size(); slot++) {
            LogicalItemStack stack = menu.get(slot);
            if (stack.isEmpty()) {
                continue;
            }
            Optional<String> vanilla = stack.vanillaItemId();
            if (vanilla.isPresent() && MOB_TO_CARD.containsKey(vanilla.get())) {
                if (stack.count() > 1) {
                    menu.set(slot, stack.withCount(stack.count() - 1));
                } else {
                    menu.clear(slot);
                }
                return Optional.of(MOB_TO_CARD.get(vanilla.get()));
            }
        }
        return Optional.empty();
    }
}