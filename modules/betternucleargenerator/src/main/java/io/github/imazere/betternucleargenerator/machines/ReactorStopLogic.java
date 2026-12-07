package io.github.imazere.betternucleargenerator.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

import io.github.imazere.betternucleargenerator.items.UpstreamReactor;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Upstream Reactor Stop: when powered ({@code lit}) and both graphite slots filled, consume them and
 * set status OFF (stops linked reactor). Unpowered → status ON (reactor may run).
 *
 * <p>Upstream consumes 2 stacks of graphite (slots 12 + 14) once lit — "128 Graphite" lore.
 */
public final class ReactorStopLogic implements TickingMachine {
    public static final String STATUS_ON = "ON";
    public static final String STATUS_OFF = "OFF";
    public static final int GRAPHITE_SLOT_A = 12;
    public static final int GRAPHITE_SLOT_B = 14;

    /** Test / bridge counter when a stop fires. */
    public static final AtomicInteger STOPS = new AtomicInteger();

    private final String name;
    private final Supplier<Optional<BlockMenu>> menu;
    private boolean powered;
    private String status = STATUS_ON;
    private int ticks;
    private int uniquePhase;

    public ReactorStopLogic(String name, Supplier<Optional<BlockMenu>> menu) {
        this.name = Objects.requireNonNull(name, "name");
        this.menu = Objects.requireNonNull(menu, "menu");
    }

    public String name() {
        return name;
    }

    public String status() {
        return status;
    }

    public boolean powered() {
        return powered;
    }

    /** Mirrors redstone-lamp {@code Lightable#isLit}. */
    public void setPowered(boolean powered) {
        this.powered = powered;
    }

    public boolean isStopping() {
        return !STATUS_ON.equals(status);
    }

    public int ticks() {
        return ticks;
    }

    @Override
    public int tick() {
        // Upstream uniqueTick gate: only act when uniqueTick == 1 (every 3rd SF tick).
        uniquePhase++;
        if (uniquePhase != 1) {
            if (uniquePhase >= 3) {
                uniquePhase = 0;
            }
            ticks++;
            return 0;
        }
        uniquePhase = 0;
        ticks++;

        if (!powered) {
            status = STATUS_ON;
            return 1;
        }

        Optional<BlockMenu> open = menu.get();
        if (open.isEmpty()) {
            return 0;
        }
        BlockMenu blockMenu = open.get();
        if (blockMenu.size() <= GRAPHITE_SLOT_B) {
            return 0;
        }
        LogicalItemStack a = blockMenu.get(GRAPHITE_SLOT_A);
        LogicalItemStack b = blockMenu.get(GRAPHITE_SLOT_B);
        if (!isGraphite(a) || !isGraphite(b)) {
            return 0;
        }
        // Upstream clears both slots entirely (full stacks).
        blockMenu.clear(GRAPHITE_SLOT_A);
        blockMenu.clear(GRAPHITE_SLOT_B);
        status = STATUS_OFF;
        STOPS.incrementAndGet();
        return 1;
    }

    private static boolean isGraphite(LogicalItemStack stack) {
        return !stack.isEmpty()
                && stack.slimefunId().filter(UpstreamReactor.GRAPHITE::equals).isPresent();
    }
}
