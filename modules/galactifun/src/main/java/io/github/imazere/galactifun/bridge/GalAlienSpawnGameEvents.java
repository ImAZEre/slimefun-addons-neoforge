package io.github.imazere.galactifun.bridge;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.universe.GalUniverse;

@EventBusSubscriber(modid = Galactifun.MOD_ID)
public final class GalAlienSpawnGameEvents {
    private static int tickCounter;

    private GalAlienSpawnGameEvents() {}

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        if (event.getServer() == null || ++tickCounter % 400 != 0) {
            return;
        }
        for (ServerPlayer player : event.getServer().getPlayerList().getPlayers()) {
            if (player.isCreative() || player.isSpectator()) {
                continue;
            }
            ServerLevel level = (ServerLevel) player.level();
            var planet = GalUniverse.byDimension(level.dimension());
            if (planet.isEmpty() || planet.get().id().equals(GalUniverse.EARTH_ID)) {
                continue;
            }
            String dimension = level.dimension().identifier().toString();
            if (io.github.imazere.galactifun.world.GalAlienNaturalSpawns.usesNaturalChunkSpawns(dimension)) {
                continue;
            }
            if (level.getRandom().nextFloat() > 0.35f) {
                continue;
            }
            io.github.imazere.galactifun.world.GalAlienCatalog.pickForDimension(dimension, level.getRandom())
                    .ifPresent(
                            alien -> {
                                if (alien.mob() == null) {
                                    return;
                                }
                                Mob mob = (Mob) alien.mob().create(level, EntitySpawnReason.NATURAL);
                                if (mob == null) {
                                    return;
                                }
                                var random = level.getRandom();
                                int dx = random.nextInt(48) - 24;
                                int dz = random.nextInt(48) - 24;
                                int x = player.blockPosition().getX() + dx;
                                int z = player.blockPosition().getZ() + dz;
                                int y =
                                        level.getHeight(
                                                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
                                mob.setPos(x + 0.5, y + 1, z + 0.5);
                                mob.setYRot(random.nextFloat() * 360f);
                                GalAlienGameEvents.markAlien(mob, alien.id());
                                if (level.noCollision(mob)) {
                                    level.addFreshEntity(mob);
                                } else {
                                    mob.discard();
                                }
                            });
        }
    }
}