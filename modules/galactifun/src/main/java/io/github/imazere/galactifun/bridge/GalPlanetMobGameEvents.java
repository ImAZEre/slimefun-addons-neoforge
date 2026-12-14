package io.github.imazere.galactifun.bridge;

import net.minecraft.world.entity.Mob;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.FinalizeSpawnEvent;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.universe.GalUniverse;
import io.github.imazere.galactifun.world.GalAlienCatalog;

/** Blocks vanilla mob spawns on alien Galactifun dimensions (upstream {@code canSpawnVanillaMobs}). */
@EventBusSubscriber(modid = Galactifun.MOD_ID)
public final class GalPlanetMobGameEvents {
    private GalPlanetMobGameEvents() {}

    @SubscribeEvent
    public static void onFinalizeSpawn(FinalizeSpawnEvent event) {
        if (event.getLevel().isClientSide()) {
            return;
        }
        var planet = GalUniverse.byDimension(event.getEntity().level().dimension());
        if (planet.isEmpty() || planet.get().id().equals(GalUniverse.EARTH_ID)) {
            return;
        }
        if ("enceladus".equals(planet.get().id())) {
            return;
        }
        if (!(event.getEntity() instanceof Mob mob)) {
            return;
        }
        if (mob.getPersistentData().contains(GalAlienCatalog.TAG)) {
            return;
        }
        event.setSpawnCancelled(true);
    }
}