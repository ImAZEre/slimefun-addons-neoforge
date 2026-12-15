package io.github.imazere.infinityexpansion.combat;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.infinityexpansion.tools.IeInfinityShield;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.combat.DamageType;
import io.github.imazere.slimefun.api.combat.ProjectileDefinition;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Registers infinity bow projectiles and shield / blade combat hooks. */
public final class IeGearCombatWiring {
    public static final SlimefunItemId INFINITY_ARROW = new SlimefunItemId("infinityexpansion", "infinity_arrow");

    private static final Set<SlimefunApi> WIRED =
            Collections.newSetFromMap(new IdentityHashMap<>());

    private IeGearCombatWiring() {}

    public static void register(SlimefunApi api) {
        if (!WIRED.add(api)) {
            return;
        }
        try {
            api.combat()
                    .registerProjectile(
                            ProjectileDefinition.builder(INFINITY_ARROW)
                                    .sourceItem(Gear.INFINITY_BOW)
                                    .baseDamage(12.0f)
                                    .speed(3.0f)
                                    .damageType(DamageType.PROJECTILE)
                                    .build());
        } catch (IllegalStateException ignored) {
            // duplicate projectile id on shared global registry edge case
        }
        api.combat().onAnyDamage(IeInfinityShield::tryBlock);
        api.combat()
                .onWeaponDamage(
                        Gear.INFINITY_BLADE,
                        ctx -> {
                            ctx.setAmount(ctx.amount() + 4.0f);
                            return false;
                        });
    }

    public static int bowVolleySize() {
        return 5;
    }
}