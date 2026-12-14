package io.github.imazere.galactifun.universe;

import java.util.List;
import java.util.UUID;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import io.github.imazere.galactifun.GalactifunRuntime;

/** Observatory / planetary analyzer knowledge flow. */
public final class GalKnowledgeService {
    private GalKnowledgeService() {}

    public static void beginPlanetAnalysis(GalactifunRuntime runtime, ServerPlayer player) {
        GalPlanet here =
                GalUniverse.byDimension(player.level().dimension()).orElse(null);
        if (here == null || here.id().equals(GalUniverse.EARTH.id())) {
            player.sendSystemMessage(Component.literal("You must be on an alien world to analyze it."));
            return;
        }
        var knowledge = runtime.knowledge();
        if (knowledge.isObserving(player.getUUID())) {
            player.sendSystemMessage(Component.literal("Already observing."));
            return;
        }
        if (knowledge.level(player.getUUID(), here.id()) == GalKnowledgeLevel.ADVANCED) {
            return;
        }
        knowledge.startObserve(player.getUUID(), here.id(), GalKnowledgeState.OBSERVE_TICKS);
        player.sendSystemMessage(Component.literal("Analyzing " + here.displayName() + "..."));
    }

    public static void beginObservatorySelection(
            GalactifunRuntime runtime, ServerPlayer player, GalPlanet observedFrom) {
        var knowledge = runtime.knowledge();
        if (knowledge.isObserving(player.getUUID())) {
            player.sendSystemMessage(Component.literal("Already observing."));
            return;
        }
        List<GalPlanet> nearby = GalUniverse.travelDestinations().stream()
                .filter(p -> !p.id().equals(observedFrom.id()))
                .filter(p -> GalUniverse.distanceLightYears(observedFrom, p) <= 0.25)
                .filter(p -> knowledge.level(player.getUUID(), p.id()) != GalKnowledgeLevel.ADVANCED)
                .toList();
        if (nearby.isEmpty()) {
            player.sendSystemMessage(Component.literal("No nearby worlds to observe."));
            return;
        }
        GalPlanet target = nearby.getFirst();
        knowledge.startObserve(player.getUUID(), target.id(), GalKnowledgeState.OBSERVE_TICKS);
        player.sendSystemMessage(Component.literal("Observing " + target.displayName() + "..."));
    }

    public static void cycleKnownDestination(GalactifunRuntime runtime, UUID playerId) {
        runtime.travel().cycleKnownDestination(playerId, runtime.knowledge());
    }
}