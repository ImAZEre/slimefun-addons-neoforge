package io.github.imazere.galactifun.bridge;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.universe.GalPlanet;
import io.github.imazere.galactifun.universe.GalUniverse;

/** Applies jump boost / slow falling from {@link GalPlanet#gravityRelativeEarth()}. */
@EventBusSubscriber(modid = Galactifun.MOD_ID)
public final class GalGravityGameEvents {
    private static int tickCounter;

    private GalGravityGameEvents() {}

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        if (event.getServer() == null || ++tickCounter % 20 != 0) {
            return;
        }
        for (ServerPlayer player : event.getServer().getPlayerList().getPlayers()) {
            GalPlanet planet =
                    GalUniverse.byDimension(player.level().dimension()).orElse(GalUniverse.EARTH);
            double gravity = planet.gravityRelativeEarth();
            if (Math.abs(gravity - 1.0) < 1e-3) {
                continue;
            }
            if (gravity < 1.0) {
                int amplifier = gravity < 0.2 ? 3 : gravity < 0.4 ? 2 : 1;
                player.addEffect(
                        new MobEffectInstance(MobEffects.JUMP_BOOST, 40, amplifier, true, false, false));
            } else {
                player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 40, 0, true, false, false));
            }
        }
    }
}