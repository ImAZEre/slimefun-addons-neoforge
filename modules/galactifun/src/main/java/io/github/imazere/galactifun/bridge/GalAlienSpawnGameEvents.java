package io.github.imazere.galactifun.bridge;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Mob;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import io.github.imazere.galactifun.Galactifun;

@EventBusSubscriber(modid = Galactifun.MOD_ID)
public final class GalAlienSpawnGameEvents {
    private static int tickCounter;

    private GalAlienSpawnGameEvents() {}

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        if (event.getServer() == null || ++tickCounter % 200 != 0) {
            return;
        }
        for (ServerPlayer player : event.getServer().getPlayerList().getPlayers()) {
            if (player.isCreative() || player.isSpectator()) {
                continue;
            }
            ServerLevel level = (ServerLevel) player.level();
            String dimension = level.dimension().identifier().toString();
            io.github.imazere.galactifun.world.GalAlienCatalog.pickForDimension(dimension)
                    .ifPresent(
                            alien -> {
                                if (alien.mob() == null) {
                                    return;
                                }
                                Mob mob = (Mob) alien.mob().create(level, EntitySpawnReason.SPAWNER);
                                if (mob == null) {
                                    return;
                                }
                                var random = level.getRandom();
                                mob.setPos(
                                        player.getX() + random.nextInt(12) - 6,
                                        player.getY(),
                                        player.getZ() + random.nextInt(12) - 6);
                                mob.setYRot(random.nextFloat() * 360f);
                                GalAlienGameEvents.markAlien(mob, alien.id());
                                level.addFreshEntity(mob);
                            });
        }
    }
}