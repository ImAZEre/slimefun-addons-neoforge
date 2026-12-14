package io.github.imazere.foxymachines.combat;

import java.util.Objects;

import io.github.imazere.foxymachines.items.Gear;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.combat.CombatRegistry;

/** Registers FoxyMachines researched swords onto core {@link CombatRegistry}. */
public final class FoxyCombatWiring {
    private FoxyCombatWiring() {}

    public static void register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        CombatRegistry combat = api.combat();
        combat.onToolDamage(Gear.CURSED_SWORD, (ctx, amount) -> amount * 1.25f);
        combat.onToolDamage(Gear.CELESTIAL_SWORD, (ctx, amount) -> amount * 1.35f);
        combat.onToolDamage(Gear.ELUCIDATOR, (ctx, amount) -> amount * 1.5f);
        combat.onToolDamage(Gear.ACRI_ARCUM, (ctx, amount) -> amount * 1.2f);
        combat.onToolDamage(Gear.HEALING_BOW, (ctx, amount) -> amount * 0.5f);
    }
}
