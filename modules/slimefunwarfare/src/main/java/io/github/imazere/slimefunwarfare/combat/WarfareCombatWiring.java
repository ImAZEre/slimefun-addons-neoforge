package io.github.imazere.slimefunwarfare.combat;

import java.util.Objects;
import java.util.UUID;

import io.github.imazere.slimefunwarfare.items.Ammo;
import io.github.imazere.slimefunwarfare.items.ChemicalGrenades;
import io.github.imazere.slimefunwarfare.items.Explosives;
import io.github.imazere.slimefunwarfare.items.Guns;
import io.github.imazere.slimefunwarfare.items.Melee;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.combat.CombatRegistry;
import io.github.imazere.slimefun.api.combat.DamageType;
import io.github.imazere.slimefun.api.combat.ProjectileDefinition;

/** Registers Warfare guns / ammo / melee onto core {@link CombatRegistry}. */
public final class WarfareCombatWiring {
    private WarfareCombatWiring() {}

    public static void register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        CombatRegistry combat = api.combat();

        registerBullet(combat, Ammo.IRON_BULLET, Guns.GUN_PISTOL, 4.0f, 1.6f);
        registerBullet(combat, Ammo.LEAD_BULLET, Guns.GUN_REVOLVER, 5.0f, 1.5f);
        registerBullet(combat, Ammo.DU_BULLET, Guns.GUN_RIFLE, 8.0f, 2.2f);
        registerBullet(combat, Ammo.GOLD_BULLET, Guns.GUN_SHOTGUN, 3.5f, 1.2f);
        registerBullet(combat, Ammo.TRINITROBULLETENE_BULLET, Guns.GUN_SNIPER, 12.0f, 3.0f);
        // Machine gun reuses lead ammo profile with a dedicated projectile id.
        combat.registerProjectile(
                ProjectileDefinition.builder(Guns.GUN_MACHINE_GUN)
                        .sourceItem(Guns.GUN_MACHINE_GUN)
                        .baseDamage(6.0f)
                        .speed(1.8f)
                        .damageType(DamageType.PROJECTILE)
                        .build());

        combat.registerProjectile(
                ProjectileDefinition.builder(Explosives.GRENADE)
                        .sourceItem(Explosives.GRENADE)
                        .baseDamage(10.0f)
                        .speed(0.8f)
                        .damageType(DamageType.EXPLOSION)
                        .build());
        registerChemicalGrenade(combat, ChemicalGrenades.NITROGEN_TRIIODIDE_GRENADE, 12.0f);
        registerChemicalGrenade(combat, ChemicalGrenades.AZIDOAZIDE_AZIDE_GRENADE, 14.0f);
        registerChemicalGrenade(combat, ChemicalGrenades.ARSENIC_GRENADE, 10.0f);
        registerChemicalGrenade(combat, ChemicalGrenades.PYRO_POWDER_GRENADE, 9.0f);
        registerChemicalGrenade(combat, ChemicalGrenades.THIOACETONE_GRENADE, 11.0f);
        registerChemicalGrenade(combat, ChemicalGrenades.OSMIUM_DUST_GRENADE, 13.0f);

        combat.registerProjectile(
                ProjectileDefinition.builder(Guns.GUN_ENERGY_RIFLE)
                        .sourceItem(Guns.GUN_ENERGY_RIFLE)
                        .baseDamage(9.0f)
                        .speed(2.5f)
                        .damageType(DamageType.MAGIC)
                        .build());
        combat.registerProjectile(
                ProjectileDefinition.builder(Explosives.NUCLEAR_BOMB)
                        .sourceItem(Explosives.NUCLEAR_BOMB)
                        .baseDamage(40.0f)
                        .speed(0.4f)
                        .damageType(DamageType.EXPLOSION)
                        .build());

        combat.onWeaponDamage(Guns.GUN_ASSAULT_RIFLE, ctx -> {
            ctx.setAmount(ctx.amount() * 1.15f);
            return false;
        });
        combat.onWeaponDamage(Guns.GUN_MACHINE_GUN, ctx -> {
            ctx.setAmount(ctx.amount() * 0.95f);
            return false;
        });
        combat.onWeaponDamage(Guns.GUN_MINIGUN, ctx -> {
            ctx.setAmount(ctx.amount() * 0.85f);
            return false;
        });
        combat.onWeaponDamage(Guns.GUN_ENERGY_RIFLE, ctx -> {
            ctx.setAmount(ctx.amount() + 2.0f);
            return false;
        });

        combat.onToolDamage(Melee.ENERGY_BLADE, (ctx, amount) -> {
            UUID attacker = ctx.attackerId().orElse(null);
            if (attacker == null
                    || !io.github.imazere.slimefunwarfare.gameplay.WarfareMeleeRuntime.tryConsumeEnergyBladeHit(
                            attacker)) {
                return 0f;
            }
            return amount * 1.5f;
        });
        combat.onToolDamage(Melee.OSMIUM_SWORD, (ctx, amount) -> {
            io.github.imazere.slimefunwarfare.gameplay.WarfareMeleeRuntime.markMeleeListenersWired();
            return amount + 3.0f;
        });
        combat.onToolDamage(Melee.BATTLE_AXE, (ctx, amount) -> {
            io.github.imazere.slimefunwarfare.gameplay.WarfareMeleeRuntime.markMeleeListenersWired();
            return amount * 1.25f;
        });
        io.github.imazere.slimefunwarfare.gameplay.WarfareMeleeRuntime.markMeleeListenersWired();
    }

    private static void registerChemicalGrenade(CombatRegistry combat, SlimefunItemId id, float damage) {
        combat.registerProjectile(
                ProjectileDefinition.builder(id)
                        .sourceItem(id)
                        .baseDamage(damage)
                        .speed(0.9f)
                        .damageType(DamageType.EXPLOSION)
                        .build());
    }

    private static void registerBullet(
            CombatRegistry combat,
            io.github.imazere.slimefun.api.item.SlimefunItemId ammoId,
            io.github.imazere.slimefun.api.item.SlimefunItemId gunId,
            float damage,
            float speed) {
        combat.registerProjectile(
                ProjectileDefinition.builder(ammoId)
                        .sourceItem(gunId)
                        .baseDamage(damage)
                        .speed(speed)
                        .damageType(DamageType.PROJECTILE)
                        .build());
    }
}
