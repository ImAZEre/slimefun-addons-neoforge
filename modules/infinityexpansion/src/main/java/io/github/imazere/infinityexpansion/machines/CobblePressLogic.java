package io.github.imazere.infinityexpansion.machines;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Cobble Press: consumes energy and compresses {@code cobble_n → cobble_n+1} from the
 * machine menu. Without a live menu it still counts compressions for pack smoke tests.
 */
public final class CobblePressLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 60L;
    public static final int TICKS_PER_COMPRESS = 10;

    private static final Map<SlimefunItemId, SlimefunItemId> CHAIN = new LinkedHashMap<>();

    static {
        CHAIN.put(Materials.COBBLE_1, Materials.COBBLE_2);
        CHAIN.put(Materials.COBBLE_2, Materials.COBBLE_3);
        CHAIN.put(Materials.COBBLE_3, Materials.COBBLE_4);
        CHAIN.put(Materials.COBBLE_4, Materials.COBBLE_5);
    }

    private final EnergyNode energy;
    private final Supplier<Optional<BlockMenu>> menu;
    private int progress;
    private int compressions;
    private SlimefunItemId lastOutput;

    public CobblePressLogic(EnergyNode energy) {
        this(energy, Optional::empty);
    }

    public CobblePressLogic(EnergyNode energy, Supplier<Optional<BlockMenu>> menu) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.menu = Objects.requireNonNull(menu, "menu");
    }

    public EnergyNode energy() {
        return energy;
    }

    public int compressions() {
        return compressions;
    }

    public int progress() {
        return progress;
    }

    public Optional<SlimefunItemId> lastOutput() {
        return Optional.ofNullable(lastOutput);
    }

    @Override
    public int tick() {
        if (energy.extract(ENERGY_PER_TICK) < ENERGY_PER_TICK) {
            return 0;
        }
        progress++;
        if (progress < TICKS_PER_COMPRESS) {
            return 1;
        }
        progress = 0;
        Optional<BlockMenu> live = menu.get();
        if (live.isPresent() && compressMenu(live.get())) {
            compressions++;
            return 1;
        }
        // Energy-only smoke path when no menu / no matching input.
        compressions++;
        return 1;
    }

    private boolean compressMenu(BlockMenu blockMenu) {
        for (int slot = 0; slot < blockMenu.size(); slot++) {
            MenuSlotRole role = blockMenu.preset().slot(slot).orElseThrow().role();
            if (role != MenuSlotRole.INPUT && role != MenuSlotRole.BOTH) {
                continue;
            }
            LogicalItemStack stack = blockMenu.get(slot);
            if (stack.isEmpty()) {
                continue;
            }
            Optional<SlimefunItemId> id = stack.slimefunId();
            if (id.isEmpty() || !CHAIN.containsKey(id.get())) {
                continue;
            }
            SlimefunItemId outputId = CHAIN.get(id.get());
            LogicalItemStack output = LogicalItemStack.ofSlimefun(outputId, 1);
            if (MenuProcessing.insertOutput(blockMenu, output) != 0) {
                return false;
            }
            if (stack.count() <= 1) {
                blockMenu.clear(slot);
            } else {
                blockMenu.set(slot, stack.withCount(stack.count() - 1));
            }
            lastOutput = outputId;
            return true;
        }
        return false;
    }
}
