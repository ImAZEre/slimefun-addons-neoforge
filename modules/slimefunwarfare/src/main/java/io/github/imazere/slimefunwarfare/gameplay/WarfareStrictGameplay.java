package io.github.imazere.slimefunwarfare.gameplay;

import io.github.imazere.slimefunwarfare.combat.WarfareGunFire;
import io.github.imazere.slimefunwarfare.combat.WarfareThrowableFire;
import io.github.imazere.slimefunwarfare.items.Ammo;
import io.github.imazere.slimefunwarfare.items.ChemicalGrenades;
import io.github.imazere.slimefunwarfare.items.Components;
import io.github.imazere.slimefunwarfare.items.Explosives;
import io.github.imazere.slimefunwarfare.items.Guns;
import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefunwarfare.items.Melee;
import io.github.imazere.slimefunwarfare.items.PowerSuitModules;
import io.github.imazere.slimefunwarfare.items.PowerSuits;
import io.github.imazere.slimefunwarfare.items.RareEarths;
import io.github.imazere.slimefunwarfare.machines.MachineBehaviors;
import io.github.imazere.slimefunwarfare.machines.ModuleManipulatorLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Production-path checks beyond recipe + obtainability (Bound* / counters ≠ FULL). */
public final class WarfareStrictGameplay {
    private WarfareStrictGameplay() {}

    public static boolean satisfies(SlimefunItemId id, SlimefunApi api, MachineBehaviors behaviors) {
        if (id.equals(Components.BORAX)) {
            return WarfareStoneDrop.isRegistered(api.listeners());
        }
        if (id.equals(Explosives.ARSENIC) || id.equals(RareEarths.MONAZITE)) {
            return api.geo().all().stream().anyMatch(g -> g.itemId().equals(id) && g.obtainableFromGeoMiner());
        }
        if (Guns.allFillable().contains(id)) {
            return WarfareGunFire.gunWired(api, id);
        }
        if (Ammo.IRON_BULLET.equals(id) || Ammo.LEAD_BULLET.equals(id)) {
            return behaviors.bulletPress() != null
                    && behaviors.bulletPress().menuHookRegistered()
                    && api.menus().hook(Machines.BULLET_PRESS).isPresent();
        }
        if (Explosives.GRENADE.equals(id)) {
            return WarfareThrowableFire.emptyGrenadeWired(api);
        }
        if (Explosives.LIQUID_AIR.equals(id)) {
            return behaviors.airLiquefier() != null
                    && behaviors.airLiquefier().menuHookRegistered()
                    && api.menus().hook(Machines.AIR_LIQUEFIER).isPresent();
        }
        if (isFilledGrenade(id)) {
            return WarfareThrowableFire.grenadeWired(api, id);
        }
        if (Explosives.NUCLEAR_BOMB.equals(id)) {
            return WarfareNuclearBomb.wired(api);
        }
        if (PowerSuitModules.isModule(id)) {
            return PowerSuitRuntime.moduleInstallWired(api) && PowerSuitEffects.moduleEffectWired(id);
        }
        if (Components.RADIO.equals(id)) {
            return RadioRuntime.isWired(api.listeners());
        }
        if (Melee.DUMMY.equals(id)) {
            return DummyRuntime.productionEntityWired();
        }
        if (Melee.ENERGY_BLADE.equals(id)) {
            return WarfareMeleeRuntime.energyBladeWired();
        }
        if (Melee.BATTLE_AXE.equals(id)) {
            return WarfareMeleeRuntime.battleAxeWired();
        }
        if (Melee.OSMIUM_SWORD.equals(id)) {
            return WarfareMeleeRuntime.osmiumSwordWired();
        }
        if (PowerSuits.POWER_SUIT_GENERATOR.equals(id)) {
            return PowerSuitGeneratorRuntime.rechargeDemonstrated()
                    && PowerSuitRuntime.armorEquipProductionWired();
        }
        if (Machines.BULLET_PRESS.equals(id)
                || Machines.EXPLOSIVE_SYNTHESIZER.equals(id)
                || Machines.AIR_LIQUEFIER.equals(id)) {
            return api.machineDefinitions().isRegistered(id)
                    && api.ticker().size() >= 3
                    && api.menus().hook(id).isPresent();
        }
        if (Machines.ION_EXCHANGE_SEPARATOR.equals(id)
                || Machines.BOOMINATOR_9000.equals(id)
                || Machines.METEOR_ATTRACTOR.equals(id)
                || Machines.ELEMENT_FORGE.equals(id)) {
            return api.machineDefinitions().isRegistered(id) && api.menus().hook(id).isPresent();
        }
        if (Machines.ELEMENTAL_REACTOR.equals(id)) {
            return api.machineDefinitions().isRegistered(id)
                    && api.menus().hook(id).isPresent()
                    && behaviors.elementalReactor() != null
                    && behaviors.elementalReactor().productionWiredInstance();
        }
        if (Machines.MODULE_MANIPULATOR.equals(id)) {
            return api.machineDefinitions().isRegistered(id)
                    && api.menus().hook(id).isPresent()
                    && ModuleManipulatorLogic.menuProductionWired();
        }
        if (PowerSuits.MODULE_CASE.equals(id)) {
            return PowerSuitRuntime.moduleInstallWired(api);
        }
        if (PowerSuits.POWER_SUIT_HELMET.equals(id)) {
            return PowerSuitRuntime.armorEquipProductionWired() && PowerSuitGeneratorRuntime.rechargeDemonstrated();
        }
        if (PowerSuits.POWER_SUIT_CHESTPLATE.equals(id)
                || PowerSuits.POWER_SUIT_LEGGINGS.equals(id)
                || PowerSuits.POWER_SUIT_BOOTS.equals(id)) {
            return PowerSuitRuntime.moduleInstallWired(api)
                    && PowerSuitEffects.equipModuleEffectsDemonstrated()
                    && PowerSuitRuntime.armorEquipProductionWired()
                    && PowerSuitGeneratorRuntime.rechargeDemonstrated();
        }
        return true;
    }

    private static boolean isFilledGrenade(SlimefunItemId id) {
        return ChemicalGrenades.NITROGEN_TRIIODIDE_GRENADE.equals(id)
                || ChemicalGrenades.AZIDOAZIDE_AZIDE_GRENADE.equals(id)
                || ChemicalGrenades.ARSENIC_GRENADE.equals(id)
                || ChemicalGrenades.PYRO_POWDER_GRENADE.equals(id)
                || ChemicalGrenades.THIOACETONE_GRENADE.equals(id)
                || ChemicalGrenades.OSMIUM_DUST_GRENADE.equals(id);
    }
}