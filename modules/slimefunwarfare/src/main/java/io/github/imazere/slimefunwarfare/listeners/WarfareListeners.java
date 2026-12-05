package io.github.imazere.slimefunwarfare.listeners;

import io.github.imazere.slimefunwarfare.items.Explosives;
import io.github.imazere.slimefunwarfare.items.Guns;
import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefunwarfare.items.Melee;
import io.github.imazere.slimefunwarfare.items.PowerSuits;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/**
 * Registers item-use / block-interact listeners for warfare guns, gear, and machines.
 *
 * <p>Combat projectiles and suit FX remain TODO; listeners claim events for wiring tests.
 */
public final class WarfareListeners {
    private WarfareListeners() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onItemUse(Guns.GUN_PISTOL, ctx -> true);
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
        listeners.onItemUse(PowerSuits.POWER_SUIT_CHESTPLATE, ctx -> true);
        listeners.onItemUse(PowerSuits.MODULE_CASE, ctx -> true);

        listeners.onBlockInteract(Machines.BULLET_PRESS, ctx -> true);
        listeners.onBlockInteract(Machines.EXPLOSIVE_SYNTHESIZER, ctx -> true);
        listeners.onBlockInteract(Machines.AIR_LIQUEFIER, ctx -> true);
        listeners.onBlockInteract(Machines.ARMORY_BENCH, ctx -> true);
        listeners.onBlockInteract(Machines.MODULE_MANIPULATOR, ctx -> true);
        listeners.onBlockInteract(Machines.METEOR_ATTRACTOR, ctx -> true);
    }
}
