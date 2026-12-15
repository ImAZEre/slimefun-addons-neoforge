package io.github.imazere.simpleutils.machines;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Upstream sieve: gravel in hand, weighted dusts / flint / clay after delay, output chest or drop.
 */
public final class SimpleSieveLogic {
    public static final int DELAY_TICKS = 40;
    public static final AtomicInteger SIFTS = new AtomicInteger();

    private static final List<Weighted> LOOT =
            List.of(
                    weighted(SlimefunItemId.parse("slimefun:aluminum_dust"), 2),
                    weighted(SlimefunItemId.parse("slimefun:copper_dust"), 3),
                    weighted(SlimefunItemId.parse("slimefun:iron_dust"), 2),
                    weighted(SlimefunItemId.parse("slimefun:lead_dust"), 1),
                    weighted(SlimefunItemId.parse("slimefun:gold_dust"), 2),
                    weighted(SlimefunItemId.parse("slimefun:zinc_dust"), 2),
                    weighted(SlimefunItemId.parse("slimefun:magnesium_dust"), 1),
                    weighted(SlimefunItemId.parse("slimefun:silver_dust"), 1),
                    weighted(SlimefunItemId.parse("slimefun:tin_dust"), 1),
                    weighted(LogicalItemStack.ofVanilla("minecraft:clay_ball", 1), 4),
                    weighted(LogicalItemStack.ofVanilla("minecraft:flint", 1), 3),
                    weighted(LogicalItemStack.ofVanilla("minecraft:iron_nugget", 1), 3),
                    weighted(LogicalItemStack.EMPTY, 25));

    private SimpleSieveLogic() {}

    public static boolean canSift(String heldVanillaId, SlimefunItemId heldSlimefun) {
        return heldSlimefun == null && "minecraft:gravel".equals(heldVanillaId);
    }

    public static Optional<LogicalItemStack> rollOutput(long seed) {
        int pick = (int) Math.floorMod(seed * 31 + SIFTS.get(), totalWeight());
        int cursor = 0;
        for (Weighted entry : LOOT) {
            cursor += entry.weight();
            if (pick < cursor) {
                if (entry.stack().isEmpty()) {
                    return Optional.empty();
                }
                SIFTS.incrementAndGet();
                return Optional.of(entry.stack());
            }
        }
        return Optional.empty();
    }

    public static PendingSift beginSift(int x, int y, int z, long tick) {
        return new PendingSift(x, y, z, tick + DELAY_TICKS, rollOutput(tick).orElse(LogicalItemStack.EMPTY));
    }

    public record PendingSift(int x, int y, int z, long deliverTick, LogicalItemStack output) {
        public PendingSift {
            Objects.requireNonNull(output, "output");
        }

        public boolean ready(long now) {
            return now >= deliverTick;
        }
    }

    private static int totalWeight() {
        int sum = 0;
        for (Weighted w : LOOT) {
            sum += w.weight();
        }
        return sum;
    }

    private static Weighted weighted(SlimefunItemId id, int weight) {
        return new Weighted(LogicalItemStack.ofSlimefun(id, 1), weight);
    }

    private static Weighted weighted(LogicalItemStack stack, int weight) {
        return new Weighted(stack, weight);
    }

    private record Weighted(LogicalItemStack stack, int weight) {}
}