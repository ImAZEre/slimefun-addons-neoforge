package io.github.imazere.infinityexpansion.machines;

import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Configurable producer (farms, gens, processors) with optional input consumption. */
public final class MenuProducerLogic extends IeMenuProcessing {
    public record Spec(
            long energyPerTick,
            int ticksPerCycle,
            Optional<LogicalItemStack> input,
            LogicalItemStack output) {}

    private final Spec spec;

    public MenuProducerLogic(EnergyNode energy, Spec spec, Supplier<Optional<BlockMenu>> menu) {
        super(energy, spec.energyPerTick(), spec.ticksPerCycle(), menu);
        this.spec = spec;
    }

    public int cycles() {
        return operations();
    }

    @Override
    protected boolean runCycle(BlockMenu menu) {
        if (spec.input().isPresent()) {
            LogicalItemStack need = spec.input().get();
            if (need.slimefunId().isPresent()) {
                if (!consumeInput(menu, need.slimefunId().get(), need.count())) {
                    return false;
                }
            } else if (need.vanillaItemId().isPresent()) {
                if (!consumeInput(menu, need.vanillaItemId().get(), need.count())) {
                    return false;
                }
            }
        }
        LogicalItemStack out = spec.output();
        if (out.slimefunId().isPresent()) {
            return emitOutput(menu, out.slimefunId().get(), out.count());
        }
        return emitOutput(menu, out.vanillaItemId().orElse("minecraft:stone"), out.count());
    }

    public static LogicalItemStack slime(SlimefunItemId id, int count) {
        return LogicalItemStack.ofSlimefun(id, count);
    }

    public static LogicalItemStack vanilla(String id, int count) {
        return LogicalItemStack.ofVanilla(id, count);
    }
}