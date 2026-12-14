package io.github.imazere.galactifun.tools;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.galactifun.GalactifunRuntime;
import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.slimefun.api.SlimefunApi;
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

        listeners.onItemUse(RocketsAndSuits.HEAT_RESISTANCE_UPGRADE, ctx -> true);
        listeners.onItemUse(RocketsAndSuits.COLD_RESISTANCE_UPGRADE, ctx -> true);
        listeners.onItemUse(RocketsAndSuits.RADIATION_RESISTANCE_UPGRADE, ctx -> true);

        listeners.onItemUse(Materials.ION_ENGINE, ctx -> true);
        listeners.onItemUse(Materials.ROCKET_ENGINE, ctx -> true);
        listeners.onItemUse(Materials.LIFE_SUPPORT_MODULE, ctx -> true);

        listeners.onBlockInteract(Machines.PLANETARY_ANALYZER, ctx -> {
            PLANET_SCANS.incrementAndGet();
            GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
            if (runtime != null) {
                runtime.travel().cycleDestination(ctx.playerId());
            }
            return true;
        });
        listeners.onBlockInteract(Machines.OBSERVATORY, ctx -> {
            PLANET_SCANS.incrementAndGet();
            GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
            if (runtime != null) {
                runtime.travel().cycleDestination(ctx.playerId());
            }
            return true;
        });
        listeners.onBlockInteract(Machines.LANDING_HATCH, ctx -> true);
        listeners.onBlockInteract(Machines.AUTOMATIC_DOOR, ctx -> true);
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