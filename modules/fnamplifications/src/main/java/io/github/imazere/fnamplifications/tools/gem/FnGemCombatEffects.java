package io.github.imazere.fnamplifications.tools.gem;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;

/** Combat gem hooks — delegates upstream mechanics to {@link FnGemUpstreamHandlers}. */
public final class FnGemCombatEffects {
    private FnGemCombatEffects() {}

    public static void onAttackerHit(
            LivingEntity attacker, LivingEntity target, String gemPath, int tier, float baseDamage) {
        if ("fn_gem_loot".equals(gemPath)) {
            // Documented residual: upstream Vault transfer; core has no economy API.
            return;
        }
        FnGemUpstreamHandlers.onAttackerHit(attacker, target, gemPath, tier, baseDamage);
    }

    public static float damageMultiplier(String gemPath, int tier) {
        return FnGemUpstreamHandlers.damageMultiplier(gemPath, tier);
    }

    public static void onDefenderHit(
            LivingEntity defender, LivingEntity attacker, String gemPath, int tier) {
        FnGemUpstreamHandlers.onDefenderHit(defender, attacker, gemPath, tier, 0, false, false);
    }

    public static void applyRunePassive(LivingEntity wearer, String runePath) {
        // Runes are crafting materials upstream (parity G6).
    }
}