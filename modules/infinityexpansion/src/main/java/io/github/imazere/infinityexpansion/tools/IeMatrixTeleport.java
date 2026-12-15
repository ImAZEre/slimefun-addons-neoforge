package io.github.imazere.infinityexpansion.tools;

import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/** Infinity matrix player teleport (look-ray destination, not block placers). */
public final class IeMatrixTeleport {
    public record Plan(int fromX, int fromY, int fromZ, int toX, int toY, int toZ) {}

    private static final int RANGE = 48;
    private static volatile BiConsumer<ServerPlayer, Plan> teleportActor = IeMatrixTeleport::defaultTeleport;
    private static final AtomicReference<Plan> LAST_PLAN = new AtomicReference<>();

    private IeMatrixTeleport() {}

    public static void installTeleportActor(BiConsumer<ServerPlayer, Plan> actor) {
        teleportActor = actor == null ? IeMatrixTeleport::defaultTeleport : actor;
    }

    public static Optional<Plan> lastPlan() {
        return Optional.ofNullable(LAST_PLAN.get());
    }

    public static Optional<Plan> planFromLook(ServerPlayer player) {
        Objects.requireNonNull(player, "player");
        BlockPos from = player.blockPosition();
        Vec3 eye = player.getEyePosition();
        Vec3 reach = eye.add(player.getLookAngle().scale(RANGE));
        BlockHitResult hit =
                player.level()
                        .clip(
                                new ClipContext(
                                        eye,
                                        reach,
                                        ClipContext.Block.COLLIDER,
                                        ClipContext.Fluid.NONE,
                                        player));
        if (hit.getType() != HitResult.Type.BLOCK) {
            return Optional.empty();
        }
        BlockPos target = hit.getBlockPos().relative(hit.getDirection());
        Plan plan = new Plan(from.getX(), from.getY(), from.getZ(), target.getX(), target.getY() + 1, target.getZ());
        return Optional.of(plan);
    }

    public static boolean execute(ServerPlayer player) {
        Optional<Plan> plan = planFromLook(player);
        if (plan.isEmpty()) {
            return false;
        }
        LAST_PLAN.set(plan.get());
        teleportActor.accept(player, plan.get());
        return true;
    }

    private static void defaultTeleport(ServerPlayer player, Plan plan) {
        player.teleportTo(plan.toX() + 0.5, plan.toY(), plan.toZ() + 0.5);
    }
}