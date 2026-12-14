package io.github.imazere.galactifun.tools;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.galactifun.GalactifunRuntime;
import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.galactifun.atmosphere.GalSpaceSuitUpgrades;
import io.github.imazere.galactifun.machines.GalForcefieldGeneratorLogic;
import io.github.imazere.galactifun.travel.GalLandingHatchFx;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/**
 * Rockets, suits, oxygen canisters, and planet selection (world launch/atmosphere bridged on NeoForge).
 */
public final class GalToolBehaviors {
    public static final AtomicInteger OXYGEN_CANISTER_USES = new AtomicInteger();
    public static final AtomicInteger SUIT_OXYGEN_TICKS = new AtomicInteger();
    public static final AtomicInteger ROCKET_LAUNCHES = new AtomicInteger();
    public static final AtomicInteger PLANET_SCANS = new AtomicInteger();

    private GalToolBehaviors() {}

    public static void register(SlimefunApi api, AddonListenerRegistry listeners, GuideIndex guide) {
        Objects.requireNonNull(api, "api");
        Objects.requireNonNull(listeners, "listeners");
        Objects.requireNonNull(guide, "guide");

        listeners.onItemUse(Materials.OXYGEN_CANISTER, ctx -> {
            if (!ctx.mainHand()) {
                return false;
            }
            OXYGEN_CANISTER_USES.incrementAndGet();
            GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
            if (runtime != null) {
                runtime.suits().addOxygen(ctx.playerId(), 200);
            }
            return true;
        });

        listeners.onItemUse(RocketsAndSuits.SPACE_SUIT_HELMET, GalToolBehaviors::onSuitPiece);
        listeners.onItemUse(RocketsAndSuits.SPACE_SUIT_CHEST, ctx -> {
            if (!guide.progress().of(ctx.playerId()).canAccessItem(guide.researches(), RocketsAndSuits.SPACE_SUIT_CHEST)) {
                return false;
            }
            return onSuitPiece(ctx);
        });
        listeners.onItemUse(RocketsAndSuits.SPACE_SUIT_PANTS, GalToolBehaviors::onSuitPiece);
        listeners.onItemUse(RocketsAndSuits.SPACE_SUIT_BOOTS, GalToolBehaviors::onSuitPiece);

        listeners.onItemUse(RocketsAndSuits.ROCKET_TIER_ONE, ctx -> onRocket(guide, ctx));
        listeners.onItemUse(RocketsAndSuits.ROCKET_TIER_TWO, ctx -> onRocket(guide, ctx));
        listeners.onItemUse(RocketsAndSuits.ROCKET_TIER_THREE, ctx -> onRocket(guide, ctx));
        listeners.onItemUse(RocketsAndSuits.ION_ROCKET, ctx -> onRocket(guide, ctx));

        listeners.onItemUse(RocketsAndSuits.HEAT_RESISTANCE_UPGRADE, ctx -> applyUpgrade(ctx, RocketsAndSuits.HEAT_RESISTANCE_UPGRADE));
        listeners.onItemUse(RocketsAndSuits.COLD_RESISTANCE_UPGRADE, ctx -> applyUpgrade(ctx, RocketsAndSuits.COLD_RESISTANCE_UPGRADE));
        listeners.onItemUse(
                RocketsAndSuits.RADIATION_RESISTANCE_UPGRADE,
                ctx -> applyUpgrade(ctx, RocketsAndSuits.RADIATION_RESISTANCE_UPGRADE));

        listeners.onItemUse(Materials.ION_ENGINE, ctx -> true);
        listeners.onItemUse(Materials.ROCKET_ENGINE, ctx -> true);
        listeners.onItemUse(Materials.LIFE_SUPPORT_MODULE, ctx -> true);

        listeners.onBlockInteract(Machines.PLANETARY_ANALYZER, ctx -> {
            PLANET_SCANS.incrementAndGet();
            return true;
        });
        listeners.onBlockInteract(Machines.OBSERVATORY, ctx -> {
            PLANET_SCANS.incrementAndGet();
            GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
            if (runtime != null) {
                io.github.imazere.galactifun.universe.GalKnowledgeService.cycleKnownDestination(
                        runtime, ctx.playerId());
            }
            return true;
        });
        listeners.onBlockInteract(
                Machines.LANDING_HATCH,
                ctx -> {
                    var server = net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer();
                    if (server == null) {
                        return false;
                    }
                    var player = server.getPlayerList().getPlayer(ctx.playerId());
                    if (!(player instanceof net.minecraft.server.level.ServerPlayer sp)) {
                        return false;
                    }
                    if (!(player.level() instanceof net.minecraft.server.level.ServerLevel level)) {
                        return false;
                    }
                    sp.sendSystemMessage(
                            net.minecraft.network.chat.Component.literal("Landing hatch standby — ready for rocket arrival."));
                    GalLandingHatchFx.pulseOpen(level, new net.minecraft.core.BlockPos(ctx.x(), ctx.y(), ctx.z()));
                    return true;
                });
        listeners.onBlockInteract(Machines.AUTOMATIC_DOOR, ctx -> true);
        listeners.onBlockInteract(
                Machines.ENVIRONMENTAL_FORCEFIELD_GENERATOR,
                ctx -> {
                    var server = net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer();
                    if (server == null) {
                        return false;
                    }
                    var player = server.getPlayerList().getPlayer(ctx.playerId());
                    if (player == null) {
                        return false;
                    }
                    String dimension = ((net.minecraft.server.level.ServerLevel) player.level())
                            .dimension()
                            .identifier()
                            .toString();
                    MachineLocation location =
                            MachineLocation.of(dimension, ctx.x(), ctx.y(), ctx.z());
                    return Slimefun.api()
                            .worldMachines()
                            .get(location)
                            .flatMap(placed -> placed.logic())
                            .filter(GalForcefieldGeneratorLogic.class::isInstance)
                            .map(GalForcefieldGeneratorLogic.class::cast)
                            .map(logic -> {
                                boolean active =
                                        logic.toggle((net.minecraft.server.level.ServerLevel) player.level());
                                player.sendSystemMessage(
                                        net.minecraft.network.chat.Component.literal(
                                                active ? "Activated" : "Deactivated"));
                                return true;
                            })
                            .orElse(false);
                });
    }

    private static boolean applyUpgrade(ItemUseContext ctx, SlimefunItemId upgradeId) {
        if (!ctx.mainHand()) {
            return false;
        }
        var server = net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            return false;
        }
        var player = server.getPlayerList().getPlayer(ctx.playerId());
        if (player instanceof net.minecraft.server.level.ServerPlayer sp) {
            return GalSpaceSuitUpgrades.tryApplyHeldUpgrade(sp, upgradeId);
        }
        return false;
    }

    private static boolean onSuitPiece(ItemUseContext ctx) {
        if (!ctx.mainHand()) {
            return false;
        }
        SUIT_OXYGEN_TICKS.incrementAndGet();
        return true;
    }

    private static boolean onRocket(GuideIndex guide, ItemUseContext ctx) {
        if (!ctx.mainHand()) {
            return false;
        }
        if (ctx.itemId().equals(RocketsAndSuits.ROCKET_TIER_ONE)
                && !guide.progress()
                        .of(ctx.playerId())
                        .canAccessItem(guide.researches(), RocketsAndSuits.ROCKET_TIER_ONE)) {
            return false;
        }
        if (ctx.hasTargetBlock()) {
            ROCKET_LAUNCHES.incrementAndGet();
        }
        return true;
    }
}