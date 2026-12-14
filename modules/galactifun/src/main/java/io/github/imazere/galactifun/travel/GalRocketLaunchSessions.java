package io.github.imazere.galactifun.travel;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Countdown ticks between pad rocket spawn and interplanetary teleport. */
@EventBusSubscriber(modid = Galactifun.MOD_ID)
public final class GalRocketLaunchSessions {
    private static final int LAUNCH_DELAY_TICKS = 48;
    private static final List<Pending> PENDING = new ArrayList<>();

    private GalRocketLaunchSessions() {}

    record Pending(
            UUID playerId,
            UUID mountId,
            UUID displayId,
            GalRocketLaunch launch,
            SlimefunItemId rocketId,
            boolean consumeHeldRocket,
            int ticksRemaining) {}

    public static void schedule(
            ServerPlayer player,
            GalRocketLaunch launch,
            SlimefunItemId rocketId,
            Entity mount,
            Entity display,
            boolean consumeHeldRocket) {
        PENDING.add(
                new Pending(
                        player.getUUID(),
                        mount.getUUID(),
                        display.getUUID(),
                        launch,
                        rocketId,
                        consumeHeldRocket,
                        LAUNCH_DELAY_TICKS));
    }

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        if (PENDING.isEmpty()) {
            return;
        }
        var server = event.getServer();
        for (int i = PENDING.size() - 1; i >= 0; i--) {
            Pending pending = PENDING.get(i);
            ServerPlayer player = server.getPlayerList().getPlayer(pending.playerId());
            if (player == null || !player.isAlive()) {
                discardEntities(player != null ? player.level() : null, pending);
                PENDING.remove(i);
                continue;
            }
            int left = pending.ticksRemaining() - 1;
            if (left > 0) {
                PENDING.set(
                        i,
                        new Pending(
                                pending.playerId(),
                                pending.mountId(),
                                pending.displayId(),
                                pending.launch(),
                                pending.rocketId(),
                                pending.consumeHeldRocket(),
                                left));
                continue;
            }
            discardEntities(player.level(), pending);
            GalRocketLaunchExecutor.completeLaunch(
                    player, pending.launch(), pending.rocketId(), pending.consumeHeldRocket());
            PENDING.remove(i);
        }
    }

    private static void discardEntities(ServerLevel level, Pending pending) {
        if (level == null) {
            return;
        }
        if (pending.mountId().equals(pending.displayId())) {
            Entity entity = level.getEntity(pending.mountId());
            if (entity != null) {
                entity.discard();
            }
            return;
        }
        Entity mount = level.getEntity(pending.mountId());
        if (mount != null) {
            mount.discard();
        }
        Entity display = level.getEntity(pending.displayId());
        if (display != null) {
            display.discard();
        }
    }
}