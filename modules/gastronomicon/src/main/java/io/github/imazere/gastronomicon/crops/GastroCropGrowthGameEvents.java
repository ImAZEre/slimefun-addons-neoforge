package io.github.imazere.gastronomicon.crops;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import io.github.imazere.gastronomicon.Gastronomicon;

/** World tick + SavedData for gastro crop growth. */
@EventBusSubscriber(modid = Gastronomicon.MOD_ID)
public final class GastroCropGrowthGameEvents {
    private static GastroCropGrowthSavedData boundData;

    private GastroCropGrowthGameEvents() {}

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        MinecraftServer server = event.getServer();
        if (server == null) {
            return;
        }
        CropGrowthTracker.tickGrowth(server);
    }

    @SubscribeEvent
    public static void onServerStarted(ServerStartedEvent event) {
        ServerLevel overworld = event.getServer().overworld();
        GastroCropGrowthSavedData data = overworld.getDataStorage().computeIfAbsent(GastroCropGrowthSavedData.TYPE);
        data.pushToTracker();
        boundData = data;
        CropGrowthTracker.setPersistHook(() -> {
            if (boundData != null) {
                boundData.pullFromTracker();
            }
        });
    }

    @SubscribeEvent
    public static void onServerStopping(ServerStoppingEvent event) {
        if (boundData != null) {
            boundData.pullFromTracker();
        }
        CropGrowthTracker.setPersistHook(() -> {});
        boundData = null;
    }
}
