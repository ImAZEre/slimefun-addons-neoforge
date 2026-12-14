package io.github.imazere.galactifun.multiblock;

import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.galactifun.GalactifunRuntime;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.galactifun.tools.GalToolBehaviors;
import io.github.imazere.galactifun.travel.GalRocketLaunch;
import io.github.imazere.galactifun.travel.GalRocketProfile;
import io.github.imazere.galactifun.universe.GalPlanet;
import io.github.imazere.galactifun.universe.GalUniverse;
import io.github.imazere.slimefun.api.multiblock.MultiblockDefinition;
import io.github.imazere.slimefun.api.multiblock.MultiblockInteraction;
import io.github.imazere.slimefun.api.multiblock.MultiblockPattern;
import io.github.imazere.slimefun.api.multiblock.MultiblockRegistry;
import io.github.imazere.slimefun.api.multiblock.StructureBlockMatcher;

/** Launch pad rocket travel + stargate activation (world teleport bridged in {@code GalTravelGameEvents}). */
public final class GalMultiblocks {
    public static final AtomicInteger LAUNCH_PAD_ACTIVATIONS = new AtomicInteger();
    public static final AtomicInteger STARGATE_TRAVELS = new AtomicInteger();

    private GalMultiblocks() {}

    public static void register(MultiblockRegistry multiblocks) {
        registerLaunchPad(multiblocks);
        registerStargate(multiblocks);
    }

    private static void registerLaunchPad(MultiblockRegistry multiblocks) {
        MultiblockPattern pattern =
                MultiblockPattern.builder()
                        .origin(StructureBlockMatcher.slimefun(Machines.LAUNCH_PAD_CORE))
                        .at(-1, 0, 0, StructureBlockMatcher.slimefun(Machines.LAUNCH_PAD_FLOOR))
                        .at(1, 0, 0, StructureBlockMatcher.slimefun(Machines.LAUNCH_PAD_FLOOR))
                        .at(0, 0, -1, StructureBlockMatcher.slimefun(Machines.LAUNCH_PAD_FLOOR))
                        .at(0, 0, 1, StructureBlockMatcher.slimefun(Machines.LAUNCH_PAD_FLOOR))
                        .rotatable(true)
                        .build();
        multiblocks.register(
                MultiblockDefinition.builder(Machines.LAUNCH_PAD_CORE)
                        .displayName("Launch Pad")
                        .pattern(pattern)
                        .handler(GalMultiblocks::onLaunchPad)
                        .build());
    }

    private static boolean onLaunchPad(MultiblockInteraction interaction) {
        LAUNCH_PAD_ACTIVATIONS.incrementAndGet();
        GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
        if (runtime == null) {
            return true;
        }
        return interaction
                .heldItemId()
                .flatMap(
                        rocket ->
                                GalRocketProfile.forRocket(rocket).map(
                                        profile -> {
                                            GalPlanet origin = GalUniverse.EARTH;
                                            GalRocketLaunch launch =
                                                    runtime.rocketLaunch()
                                                            .planLaunch(
                                                                    interaction.playerId(),
                                                                    origin,
                                                                    rocket,
                                                                    java.util.Optional.empty());
                                            if (launch.success()) {
                                                GalToolBehaviors.ROCKET_LAUNCHES.incrementAndGet();
                                            }
                                            return launch.success();
                                        }))
                .orElse(true);
    }

    private static void registerStargate(MultiblockRegistry multiblocks) {
        MultiblockPattern pattern =
                MultiblockPattern.builder()
                        .origin(StructureBlockMatcher.slimefun(Machines.STARGATE_CONTROLLER))
                        .at(0, 0, -1, StructureBlockMatcher.slimefun(Machines.STARGATE_RING))
                        .at(0, 0, 1, StructureBlockMatcher.slimefun(Machines.STARGATE_RING))
                        .at(-1, 0, 0, StructureBlockMatcher.slimefun(Machines.STARGATE_RING))
                        .at(1, 0, 0, StructureBlockMatcher.slimefun(Machines.STARGATE_RING))
                        .rotatable(true)
                        .build();
        multiblocks.register(
                MultiblockDefinition.builder(Machines.STARGATE_CONTROLLER)
                        .displayName("Stargate")
                        .pattern(pattern)
                        .handler(GalMultiblocks::onStargate)
                        .build());
    }

    private static boolean onStargate(MultiblockInteraction interaction) {
        STARGATE_TRAVELS.incrementAndGet();
        return true;
    }
}