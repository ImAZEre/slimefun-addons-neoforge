package io.github.imazere.galactifun.listeners;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

import io.github.imazere.galactifun.GalactifunRuntime;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.machines.GalForcefieldGeneratorLogic;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/**
 * Block-interact listeners for Galactifun machines (research gates + multiblock triggers).
 */
public final class GalListeners {
    private GalListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        java.util.Objects.requireNonNull(guide, "guide");
        listeners.onBlockInteract(
                Machines.CIRCUIT_PRESS,
                ctx ->
                        !guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.CIRCUIT_PRESS));
        listeners.onBlockInteract(
                Machines.OXYGEN_COLLECTOR,
                ctx ->
                        !guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.OXYGEN_COLLECTOR));
        listeners.onBlockInteract(Machines.FUSION_REACTOR,
                ctx ->
                        !guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.FUSION_REACTOR));
        listeners.onBlockInteract(
                Machines.SPACE_SUIT_UPGRADER,
                ctx ->
                        !guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.SPACE_SUIT_UPGRADER));
        listeners.onBlockInteract(Machines.LAUNCH_PAD_CORE, ctx -> true);
        listeners.onBlockInteract(Machines.STARGATE_CONTROLLER, ctx -> true);
        listeners.onSlimefunBlockBreak(
                Machines.ENVIRONMENTAL_FORCEFIELD_GENERATOR,
                ctx -> {
                    var server =
                            net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer();
                    if (server == null) {
                        return false;
                    }
                    ServerPlayer player = server.getPlayerList().getPlayer(ctx.playerId());
                    if (!(player != null && player.level() instanceof ServerLevel level)) {
                        return false;
                    }
                    BlockPos pos = new BlockPos(ctx.x(), ctx.y(), ctx.z());
                    GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
                    if (runtime != null && runtime.forcefields().isActive(pos)) {
                        GalForcefieldGeneratorLogic.deactivate(level, runtime, pos);
                        runtime.forcefields().clear(pos);
                    }
                    return false;
                });
    }
}