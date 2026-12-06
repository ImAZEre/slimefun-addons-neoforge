package io.github.imazere.galactifun.listeners;

import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/**
 * Registers block-interact / item-use listeners for Galactifun machines and gear stubs.
 *
 * <p>World effects (oxygen, rockets, stargates) remain TODO; listeners claim events for wiring.
 */
public final class GalListeners {
    private GalListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        java.util.Objects.requireNonNull(guide, "guide");
        listeners.onBlockInteract(
                Machines.CIRCUIT_PRESS,
                ctx ->
                        guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.CIRCUIT_PRESS));
        listeners.onBlockInteract(
                Machines.OXYGEN_COLLECTOR,
                ctx ->
                        guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.OXYGEN_COLLECTOR));
        listeners.onBlockInteract(Machines.DIAMOND_ANVIL, ctx -> true);
        listeners.onBlockInteract(Machines.ATMOSPHERIC_HARVESTER, ctx -> true);
        listeners.onBlockInteract(Machines.CHEMICAL_REACTOR, ctx -> true);
        listeners.onBlockInteract(Machines.ELECTROLYZER, ctx -> true);
        listeners.onBlockInteract(
                Machines.FUSION_REACTOR,
                ctx ->
                        guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.FUSION_REACTOR));
        listeners.onBlockInteract(Machines.ASSEMBLY_TABLE, ctx -> true);
        listeners.onBlockInteract(Machines.OXYGEN_FILLER, ctx -> true);
        listeners.onBlockInteract(Machines.STARGATE_CONTROLLER, ctx -> true);
        listeners.onBlockInteract(Machines.LAUNCH_PAD_CORE, ctx -> true);

        listeners.onItemUse(Materials.OXYGEN_CANISTER, ctx -> true);
        listeners.onItemUse(Materials.ION_ENGINE, ctx -> true);
        listeners.onItemUse(Materials.ROCKET_ENGINE, ctx -> true);
        listeners.onItemUse(Materials.LIFE_SUPPORT_MODULE, ctx -> true);
        listeners.onItemUse(RocketsAndSuits.ROCKET_TIER_ONE, ctx ->
                guide.progress().of(ctx.playerId()).canAccessItem(guide.researches(), RocketsAndSuits.ROCKET_TIER_ONE));
        listeners.onItemUse(RocketsAndSuits.ION_ROCKET, ctx -> true);
        listeners.onItemUse(RocketsAndSuits.SPACE_SUIT_HELMET, ctx -> true);
        listeners.onItemUse(RocketsAndSuits.SPACE_SUIT_CHEST, ctx ->
                guide.progress().of(ctx.playerId()).canAccessItem(guide.researches(), RocketsAndSuits.SPACE_SUIT_CHEST));
        listeners.onBlockInteract(Machines.SPACE_SUIT_UPGRADER, ctx ->
                guide.progress().of(ctx.playerId()).canAccessItem(guide.researches(), Machines.SPACE_SUIT_UPGRADER));
    }
}
