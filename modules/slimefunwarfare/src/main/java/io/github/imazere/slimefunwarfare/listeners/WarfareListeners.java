package io.github.imazere.slimefunwarfare.listeners;

import java.util.UUID;

import io.github.imazere.slimefunwarfare.items.Explosives;
import io.github.imazere.slimefunwarfare.items.Guns;
import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefunwarfare.items.Melee;
import io.github.imazere.slimefunwarfare.items.PowerSuits;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Registers item-use / block-interact listeners for warfare guns, gear, and machines.
 *
 * <p>Researched firearms / power-suit items are gated through {@code guide().progress()}.
 */
public final class WarfareListeners {
    private WarfareListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onItemUse(Guns.GUN_PISTOL, ctx -> canUse(guide, ctx.playerId(), Guns.GUN_PISTOL));
        listeners.onItemUse(Guns.GUN_REVOLVER, ctx -> true);
        listeners.onItemUse(Guns.GUN_MACHINE_GUN, ctx -> true);
        listeners.onItemUse(Guns.GUN_MINIGUN, ctx -> true);
        listeners.onItemUse(Guns.GUN_RIFLE, ctx -> true);
        listeners.onItemUse(Guns.GUN_SHOTGUN, ctx -> true);
        listeners.onItemUse(Guns.GUN_ASSAULT_RIFLE, ctx -> true);
        listeners.onItemUse(Guns.GUN_SNIPER, ctx -> true);
        listeners.onItemUse(Guns.GUN_ENERGY_RIFLE, ctx -> true);

        listeners.onItemUse(Melee.ENERGY_BLADE, ctx -> true);
        listeners.onItemUse(Melee.BATTLE_AXE, ctx -> true);
        listeners.onItemUse(Melee.OSMIUM_SWORD, ctx -> true);
        listeners.onItemUse(Explosives.GRENADE, ctx -> true);
        listeners.onItemUse(Explosives.NUCLEAR_BOMB, ctx -> true);

        listeners.onItemUse(PowerSuits.POWER_SUIT_HELMET, ctx -> true);
        listeners.onItemUse(
                PowerSuits.POWER_SUIT_CHESTPLATE,
                ctx -> canUse(guide, ctx.playerId(), PowerSuits.POWER_SUIT_CHESTPLATE));
        listeners.onItemUse(
                PowerSuits.MODULE_CASE,
                ctx -> canUse(guide, ctx.playerId(), PowerSuits.MODULE_CASE));

        listeners.onBlockInteract(
                Machines.BULLET_PRESS, ctx -> !canUse(guide, ctx.playerId(), Machines.BULLET_PRESS));
        listeners.onBlockInteract(Machines.EXPLOSIVE_SYNTHESIZER, ctx -> false);
        listeners.onBlockInteract(Machines.AIR_LIQUEFIER, ctx -> false);
        listeners.onBlockInteract(Machines.ARMORY_BENCH, ctx -> false);
        listeners.onBlockInteract(Machines.MODULE_MANIPULATOR, ctx -> false);
        listeners.onBlockInteract(Machines.METEOR_ATTRACTOR, ctx -> true);
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
