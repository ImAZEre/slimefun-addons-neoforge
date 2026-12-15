package io.github.imazere.slimefunwarfare.gameplay;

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
        if (id.equals(Guns.GUN_PISTOL) || id.equals(Guns.GUN_ENERGY_RIFLE)) {
            return WarfareGunRuntime.isWired(api);
        }
        if (Ammo.IRON_BULLET.equals(id) || Ammo.LEAD_BULLET.equals(id)) {
            return behaviors.bulletPress() != null && behaviors.bulletPress().menuHookRegistered();
        }
        if (Explosives.LIQUID_AIR.equals(id)) {
            return behaviors.airLiquefier() != null && behaviors.airLiquefier().menuHookRegistered();
        }
        if (ChemicalGrenades.NITROGEN_TRIIODIDE_GRENADE.equals(id)) {
            return api.combat().getProjectile(ChemicalGrenades.NITROGEN_TRIIODIDE_GRENADE).isPresent();
        }
        if (PowerSuitModules.NANOFIBER_CUSHION.equals(id)) {
            return PowerSuitRuntime.manipulatorRegistered(api);
        }
        if (Components.RADIO.equals(id)) {
            return RadioRuntime.isWired(api.listeners());
        }
        if (Melee.DUMMY.equals(id)) {
            return DummyRuntime.isWired(api.listeners());
        }
        if (Machines.BULLET_PRESS.equals(id)
                || Machines.EXPLOSIVE_SYNTHESIZER.equals(id)
                || Machines.AIR_LIQUEFIER.equals(id)) {
            return api.machineDefinitions().isRegistered(id) && api.ticker().size() >= 3;
        }
        if (PowerSuits.POWER_SUIT_HELMET.equals(id)) {
            return PowerSuitRuntime.suitEnergyRegistered(api);
        }
        return true;
    }
}