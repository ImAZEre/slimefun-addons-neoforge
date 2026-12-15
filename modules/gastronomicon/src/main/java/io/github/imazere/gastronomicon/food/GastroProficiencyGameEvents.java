package io.github.imazere.gastronomicon.food;

import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;

import io.github.imazere.gastronomicon.Gastronomicon;

/** Loads and saves {@link GastroProficiency} via overworld SavedData. */
@EventBusSubscriber(modid = Gastronomicon.MOD_ID)
public final class GastroProficiencyGameEvents {
    private static GastroProficiencySavedData boundData;

    private GastroProficiencyGameEvents() {}

    @SubscribeEvent
    public static void onServerStarted(ServerStartedEvent event) {
        ServerLevel overworld = event.getServer().overworld();
        GastroProficiencySavedData data = overworld.getDataStorage().computeIfAbsent(GastroProficiencySavedData.TYPE);
        data.pushToRuntime();
        boundData = data;
        GastroProficiency.setPersistHook(() -> {
            if (boundData != null) {
                boundData.pullFromRuntime();
            }
        });
    }

    @SubscribeEvent
    public static void onServerStopping(ServerStoppingEvent event) {
        if (boundData != null) {
            boundData.pullFromRuntime();
        }
        GastroProficiency.setPersistHook(() -> {});
        boundData = null;
    }
}