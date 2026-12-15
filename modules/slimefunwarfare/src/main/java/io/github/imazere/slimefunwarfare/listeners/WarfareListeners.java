package io.github.imazere.slimefunwarfare.listeners;

import java.util.UUID;

import io.github.imazere.slimefunwarfare.combat.WarfareGunFire;
import io.github.imazere.slimefunwarfare.combat.WarfareThrowableFire;
import io.github.imazere.slimefunwarfare.gameplay.PowerSuitEnergy;
import io.github.imazere.slimefunwarfare.gameplay.WarfareMeleeRuntime;
import io.github.imazere.slimefunwarfare.gameplay.WarfareNuclearBomb;
import io.github.imazere.slimefunwarfare.gameplay.WarfarePlayerAmmo;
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
        WarfarePlayerAmmo.markConsumePathRegistered();
        WarfareGunFire.markUnifiedFirePathRegistered();
        WarfareThrowableFire.markThrowableBridgeRegistered();
        WarfareNuclearBomb.markDetonationPathWired();

        for (SlimefunItemId gun : Guns.allFillable()) {
            if (gun.equals(Guns.GUN_ENERGY_RIFLE)) {
                listeners.onItemUse(gun, ctx -> WarfareGunFire.fireFromItemUse(guide, api, ctx, gun));
            } else {
                listeners.onItemUse(gun, ctx -> WarfareGunFire.fireFromItemUse(guide, api, ctx, gun));
            }
        }
        PowerSuitEnergy.markEnergyRifleDrainPathRegistered();
        io.github.imazere.slimefunwarfare.combat.WarfareProjectileLaunch.markEnergyRifleLaunchPathRegistered();

        listeners.onItemUse(Melee.ENERGY_BLADE, ctx -> {
            WarfareMeleeRuntime.markMeleeListenersWired();
            return true;
        });
        listeners.onItemUse(Melee.BATTLE_AXE, ctx -> {
            WarfareMeleeRuntime.markMeleeListenersWired();
            return true;
        });
        listeners.onItemUse(Melee.OSMIUM_SWORD, ctx -> {
            WarfareMeleeRuntime.markMeleeListenersWired();
            return true;
        });

        listeners.onItemUse(Explosives.GRENADE, ctx -> WarfareThrowableFire.launchFromItemUse(guide, api, ctx));
        registerGrenade(listeners, guide, api, ChemicalGrenades.NITROGEN_TRIIODIDE_GRENADE);
        registerGrenade(listeners, guide, api, ChemicalGrenades.AZIDOAZIDE_AZIDE_GRENADE);
        registerGrenade(listeners, guide, api, ChemicalGrenades.ARSENIC_GRENADE);
        registerGrenade(listeners, guide, api, ChemicalGrenades.PYRO_POWDER_GRENADE);
        registerGrenade(listeners, guide, api, ChemicalGrenades.THIOACETONE_GRENADE);
        registerGrenade(listeners, guide, api, ChemicalGrenades.OSMIUM_DUST_GRENADE);
        listeners.onItemUse(
                Explosives.NUCLEAR_BOMB,
                ctx -> WarfareThrowableFire.launchFromItemUse(guide, api, ctx));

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
            AddonListenerRegistry listeners,
            GuideIndex guide,
            SlimefunApi api,
            SlimefunItemId grenadeId) {
        listeners.onItemUse(grenadeId, ctx -> WarfareThrowableFire.launchFromItemUse(guide, api, ctx));
        io.github.imazere.slimefunwarfare.combat.WarfareProjectileLaunch.markGrenadeLaunchListenersRegistered();
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}