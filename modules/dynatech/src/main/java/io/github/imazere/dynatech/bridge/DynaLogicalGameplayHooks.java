package io.github.imazere.dynatech.bridge;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import io.github.imazere.dynatech.machines.AreaEffectLogic;
import io.github.imazere.dynatech.machines.DynaAreaEffectHooks;
import io.github.imazere.dynatech.machines.DynaPlayerChargeHooks;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.RechargeableItems;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * In-memory actors mirroring {@link DynaGameplayHooks} for strict probes (no constant-return stubs).
 */
public final class DynaLogicalGameplayHooks {
    private static final ThreadLocal<LogicalAreaContext> AREA = new ThreadLocal<>();
    private static final ThreadLocal<LogicalChargeContext> CHARGE = new ThreadLocal<>();

    private DynaLogicalGameplayHooks() {}

    public static void installLogicalActors() {
        DynaAreaEffectHooks.install(DynaLogicalGameplayHooks::applyLogicalArea);
        DynaPlayerChargeHooks.install(DynaLogicalGameplayHooks::chargeLogicalPlayers);
    }

    public static void bindLogicalArea(LogicalAreaContext context) {
        AREA.set(Objects.requireNonNull(context, "context"));
    }

    public static void bindLogicalCharge(LogicalChargeContext context) {
        CHARGE.set(Objects.requireNonNull(context, "context"));
    }

    public static void clearBindings() {
        AREA.remove();
        CHARGE.remove();
    }

    public static int applyLogicalArea(
            AreaEffectLogic.Kind kind, MachineLocation origin, int radius, BlockMenu menu) {
        LogicalAreaContext ctx = AREA.get();
        if (ctx == null) {
            return 0;
        }
        int ox = origin.x().orElse(0);
        int oy = origin.y().orElse(64);
        int oz = origin.z().orElse(0);
        return switch (kind) {
            case WEATHER -> 0;
            case ANTIGRAVITY -> ctx.grantFlightNear(ox, oy, oz, radius);
            case POTION_SPRINKLER -> sprinkle(menu, ctx, ox, oy, oz, radius);
            case BARBED_WIRE -> ctx.pushHostilesNear(ox, oy, oz, radius);
            case EXTERNAL_HEATER -> meltSnow(ctx.world(), ox, oy, oz, radius);
        };
    }

    public static long chargeLogicalPlayers(MachineLocation origin, int radius, long joulesPerTarget) {
        LogicalChargeContext ctx = CHARGE.get();
        if (ctx == null) {
            return 0L;
        }
        int ox = origin.x().orElse(0);
        int oy = origin.y().orElse(64);
        int oz = origin.z().orElse(0);
        long applied = 0L;
        for (LogicalChargeContext.PlayerEntry player : ctx.players()) {
            if (distance(ox, oy, oz, player.x(), player.y(), player.z()) > radius) {
                continue;
            }
            for (int i = 0; i < player.inventory().size(); i++) {
                LogicalItemStack stack = player.inventory().get(i);
                SlimefunItemId id = stack.slimefunId().orElse(null);
                if (id == null || !RechargeableItems.isRechargeable(id)) {
                    continue;
                }
                double capacity = RechargeableItems.capacity(id).orElse(0D);
                double current = stack.itemCharge().orElse(0D);
                if (current >= capacity) {
                    continue;
                }
                double next = Math.min(capacity, current + joulesPerTarget);
                player.inventory().set(i, stack.withCharge((float) next));
                applied += (long) (next - current);
                break;
            }
        }
        return applied;
    }

    private static int sprinkle(
            BlockMenu menu, LogicalAreaContext ctx, int ox, int oy, int oz, int radius) {
        if (menu == null) {
            return 0;
        }
        LogicalItemStack catalyst = menu.get(13);
        if (catalyst.isEmpty()) {
            return 0;
        }
        boolean potion =
                catalyst
                        .vanillaItemId()
                        .map(
                                id ->
                                        id.equals("minecraft:potion")
                                                || id.equals("minecraft:splash_potion")
                                                || id.equals("minecraft:lingering_potion"))
                        .orElse(false);
        if (!potion) {
            return 0;
        }
        return ctx.applyRegenNear(ox, oy, oz, radius);
    }

    private static int meltSnow(WorldEnvironmentView world, int ox, int oy, int oz, int radius) {
        if (!(world instanceof StaticWorldEnvironmentView staticWorld)) {
            return 0;
        }
        int melted = 0;
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -radius; dy <= radius; dy++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    int x = ox + dx;
                    int y = oy + dy;
                    int z = oz + dz;
                    String block =
                            staticWorld.blockIdAt(x, y, z).orElse("");
                    if (block.equals("minecraft:snow")
                            || block.equals("minecraft:snow_block")
                            || block.equals("minecraft:ice")) {
                        staticWorld.setBlockIdAt(x, y, z, "minecraft:air");
                        melted++;
                    }
                }
            }
        }
        return melted;
    }

    private static double distance(int ax, int ay, int az, int bx, int by, int bz) {
        double dx = ax - bx;
        double dy = ay - by;
        double dz = az - bz;
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    public static final class LogicalAreaContext {
        private final WorldEnvironmentView world;
        private final List<int[]> players;
        private final List<int[]> hostiles;

        public LogicalAreaContext(
                WorldEnvironmentView world, List<int[]> players, List<int[]> hostiles) {
            this.world = Objects.requireNonNull(world, "world");
            this.players = List.copyOf(players);
            this.hostiles = List.copyOf(hostiles);
        }

        public WorldEnvironmentView world() {
            return world;
        }

        int grantFlightNear(int ox, int oy, int oz, int radius) {
            int count = 0;
            for (int[] p : players) {
                if (distance(ox, oy, oz, p[0], p[1], p[2]) <= radius) {
                    count++;
                }
            }
            return count;
        }

        int applyRegenNear(int ox, int oy, int oz, int radius) {
            int count = 0;
            for (int[] p : players) {
                if (distance(ox, oy, oz, p[0], p[1], p[2]) <= radius) {
                    count++;
                }
            }
            return count;
        }

        int pushHostilesNear(int ox, int oy, int oz, int radius) {
            int count = 0;
            for (int[] h : hostiles) {
                if (distance(ox, oy, oz, h[0], h[1], h[2]) <= radius) {
                    count++;
                }
            }
            return count;
        }
    }

    public static final class LogicalChargeContext {
        public static final class PlayerEntry {
            private final int x;
            private final int y;
            private final int z;
            private final List<LogicalItemStack> inventory;

            public PlayerEntry(int x, int y, int z, List<LogicalItemStack> inventory) {
                this.x = x;
                this.y = y;
                this.z = z;
                this.inventory = new ArrayList<>(inventory);
            }

            int x() {
                return x;
            }

            int y() {
                return y;
            }

            int z() {
                return z;
            }

            List<LogicalItemStack> inventory() {
                return inventory;
            }
        }

        private final List<PlayerEntry> players;

        public LogicalChargeContext(List<PlayerEntry> players) {
            this.players = new ArrayList<>(players);
        }

        List<PlayerEntry> players() {
            return players;
        }
    }
}