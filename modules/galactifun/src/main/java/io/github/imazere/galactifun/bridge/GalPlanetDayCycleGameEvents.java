package io.github.imazere.galactifun.bridge;

import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.universe.GalPlanetDayCycle;
import net.minecraft.world.clock.ServerClockManager;
import net.minecraft.world.clock.WorldClock;

/** Runtime upstream {@code DayCycle} via server {@link ServerClockManager}. */
@EventBusSubscriber(modid = Galactifun.MOD_ID)
public final class GalPlanetDayCycleGameEvents {
    private GalPlanetDayCycleGameEvents() {}

    @SubscribeEvent
    public static void onLevelTick(LevelTickEvent.Post event) {
        if (event.getLevel().isClientSide() || !(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        if (level.getServer().getTickCount() % 100 != 0) {
            return;
        }
        GalPlanetDayCycle cycle =
                GalPlanetDayCycle.forDimension(level.dimension().identifier().toString())
                        .orElse(null);
        if (cycle == null) {
            return;
        }
        var clock =
                level.dimensionType()
                        .defaultClock()
                        .or(() -> level.getServer().overworld().dimensionType().defaultClock());
        if (clock.isEmpty()) {
            return;
        }
        Holder<WorldClock> worldClock = clock.get();
        ServerClockManager clocks = level.getServer().clockManager();
        if (cycle.eternal()) {
            clocks.setPaused(worldClock, true);
            clocks.setTotalTicks(worldClock, cycle.fixedTime());
            return;
        }
        clocks.setPaused(worldClock, false);
        clocks.addTicks(worldClock, (int) cycle.tickAdvancePerFiveSeconds());
    }
}