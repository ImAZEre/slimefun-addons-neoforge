package io.github.imazere.slimefunwarfare.listeners;

import java.util.UUID;

import io.github.imazere.slimefunwarfare.combat.WarfareProjectileLaunch;
import io.github.imazere.slimefunwarfare.gameplay.PowerSuitEnergy;
import io.github.imazere.slimefunwarfare.gameplay.WarfareGunState;
import io.github.imazere.slimefunwarfare.items.ChemicalGrenades;
import io.github.imazere.slimefunwarfare.items.Explosives;
import io.github.imazere.slimefunwarfare.items.Guns;
import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefunwarfare.items.Melee;
import io.github.imazere.slimefunwarfare.items.PowerSuits;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Registers item-use / block-interact listeners for warfare guns, gear, and machines.
 *
 * <p>Researched firearms / power-suit items are gated through {@code guide().progress()}.
 */
public final class WarfareListeners {
    private WarfareListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide, SlimefunApi api) {
        listeners.onItemUse(Guns.GUN_PISTOL, ctx -> gunUse(guide, api, ctx, Guns.GUN_PISTOL));
        listeners.onItemUse(Guns.GUN_REVOLVER, ctx -> gunUse(guide, api, ctx, Guns.GUN_REVOLVER));
        listeners.onItemUse(Guns.GUN_MACHINE_GUN, ctx -> gunUse(guide, api, ctx, Guns.GUN_MACHINE_GUN));
        listeners.onItemUse(Guns.GUN_MINIGUN, ctx -> gunUse(guide, api, ctx, Guns.GUN_MINIGUN));
        listeners.onItemUse(Guns.GUN_RIFLE, ctx -> gunUse(guide, api, ctx, Guns.GUN_RIFLE));
        listeners.onItemUse(Guns.GUN_SHOTGUN, ctx -> gunUse(guide, api, ctx, Guns.GUN_SHOTGUN));
        listeners.onItemUse(Guns.GUN_ASSAULT_RIFLE, ctx -> gunUse(guide, api, ctx, Guns.GUN_ASSAULT_RIFLE));
        listeners.onItemUse(Guns.GUN_SNIPER, ctx -> gunUse(guide, api, ctx, Guns.GUN_SNIPER));
        listeners.onItemUse(Guns.GUN_ENERGY_RIFLE, ctx -> energyRifleUse(guide, api, ctx));
        PowerSuitEnergy.markEnergyRifleDrainPathRegistered();
        WarfareProjectileLaunch.markEnergyRifleLaunchPathRegistered();

        listeners.onItemUse(Melee.ENERGY_BLADE, ctx -> true);
        listeners.onItemUse(Melee.BATTLE_AXE, ctx -> true);
        listeners.onItemUse(Melee.OSMIUM_SWORD, ctx -> true);
        listeners.onItemUse(Explosives.GRENADE, ctx -> WarfareProjectileLaunch.launchFromItemUse(api, ctx));
        registerGrenade(listeners, api, ChemicalGrenades.NITROGEN_TRIIODIDE_GRENADE);
        registerGrenade(listeners, api, ChemicalGrenades.AZIDOAZIDE_AZIDE_GRENADE);
        registerGrenade(listeners, api, ChemicalGrenades.ARSENIC_GRENADE);
        registerGrenade(listeners, api, ChemicalGrenades.PYRO_POWDER_GRENADE);
        registerGrenade(listeners, api, ChemicalGrenades.THIOACETONE_GRENADE);
        registerGrenade(listeners, api, ChemicalGrenades.OSMIUM_DUST_GRENADE);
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

    private static void registerGrenade(
            AddonListenerRegistry listeners, SlimefunApi api, SlimefunItemId grenadeId) {
        listeners.onItemUse(grenadeId, ctx -> WarfareProjectileLaunch.launchGrenade(api, ctx));
        WarfareProjectileLaunch.markGrenadeLaunchListenersRegistered();
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }

    private static boolean gunUse(
            GuideIndex guide, SlimefunApi api, ItemUseContext ctx, SlimefunItemId gun) {
        if (!canUse(guide, ctx.playerId(), gun)) {
            return false;
        }
        if (!WarfareGunState.tryFire(ctx.playerId(), gun)) {
            return false;
        }
        return true;
    }

    private static boolean energyRifleUse(GuideIndex guide, SlimefunApi api, ItemUseContext ctx) {
        if (!canUse(guide, ctx.playerId(), Guns.GUN_ENERGY_RIFLE)) {
            return false;
        }
        if (!PowerSuitEnergy.tryConsumeEnergyRifleShot(ctx.playerId())) {
            return false;
        }
        if (!WarfareGunState.tryFire(ctx.playerId(), Guns.GUN_ENERGY_RIFLE)) {
            return false;
        }
        return WarfareProjectileLaunch.launchEnergyRifle(api, ctx);
    }
}