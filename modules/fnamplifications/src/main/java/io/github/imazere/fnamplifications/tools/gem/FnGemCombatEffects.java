package io.github.imazere.fnamplifications.tools.gem;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
/** Combat gem procs for socketed gear (upstream gem handlers, NeoForge port). */
public final class FnGemCombatEffects {
    private FnGemCombatEffects() {}

    public static void onAttackerHit(
            LivingEntity attacker, LivingEntity target, String gemPath, int tier, float baseDamage) {
        float scale = 1f + tier * 0.1f;
        switch (gemPath) {
            case "fn_gem_lifesteal" -> {
                if (attacker instanceof ServerPlayer player) {
                    player.heal(Math.max(1f, baseDamage * 0.15f * scale));
                }
            }
            case "fn_gem_thunder" -> {
                if (attacker.level() instanceof ServerLevel level && level.getRandom().nextFloat() < 0.25f * scale) {
                    spawnEntity(level, Identifier.parse("minecraft:lightning_bolt"), target.getX(), target.getY(), target.getZ());
                }
            }
            case "fn_gem_inferno" -> target.setRemainingFireTicks((int) (40 * scale));
            case "fn_gem_berserk" ->
                    attacker.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 60, (int) tier, false, true));
            case "fn_gem_deception" ->
                    target.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40, 0, false, true));
            case "fn_gem_disarm" ->
                    target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 1, false, true));
            case "fn_gem_atrophy" ->
                    target.addEffect(new MobEffectInstance(MobEffects.WITHER, 40, (int) tier, false, true));
            case "fn_gem_bane" -> {
                /* extra damage via hurt in caller */
            }
            case "fn_gem_celerity" ->
                    attacker.addEffect(new MobEffectInstance(MobEffects.SPEED, 80, 0, false, true));
            case "fn_gem_sedate" ->
                    target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60, 1, false, true));
            case "fn_gem_shockwave" -> {
                if (attacker.level() instanceof ServerLevel level) {
                    level.explode(attacker, target.getX(), target.getY(), target.getZ(), 0.5f, Level.ExplosionInteraction.NONE);
                }
            }
            case "fn_gem_stout" ->
                    attacker.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 40, 0, false, true));
            case "fn_gem_guardian" ->
                    attacker.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 100, (int) tier, false, true));
            case "fn_gem_hasty" ->
                    attacker.addEffect(new MobEffectInstance(MobEffects.HASTE, 80, (int) tier, false, true));
            case "fn_gem_armor_impair", "fn_gem_disarmor" ->
                    target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 80, 2, false, true));
            case "fn_gem_avenge" -> target.igniteForSeconds(3);
            case "fn_gem_deberserk" ->
                    target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 80, 2, false, true));
            case "fn_gem_blindbind" ->
                    target.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 0, false, true));
            case "fn_gem_decrepit" ->
                    target.addEffect(new MobEffectInstance(MobEffects.MINING_FATIGUE, 80, 2, false, true));
            case "fn_gem_disrupted" ->
                    target.addEffect(new MobEffectInstance(MobEffects.NAUSEA, 60, 0, false, true));
            case "fn_gem_impostor" -> attacker.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 40, 0, false, false));
            case "fn_gem_loot" -> attacker.addEffect(new MobEffectInstance(MobEffects.LUCK, 200, 1, false, true));
            case "fn_gem_psychokinesis" ->
                    target.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 30, 0, false, true));
            case "fn_gem_smoke_criminal" -> target.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 40, 0, false, true));
            case "fn_gem_tri_sword" ->
                    attacker.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 40, 2, false, true));
            default -> {}
        }
    }

    public static float damageMultiplier(String gemPath, int tier) {
        float scale = 1f + tier * 0.05f;
        return switch (gemPath) {
            case "fn_gem_bane", "fn_gem_damnation", "fn_gem_awaken", "fn_gem_axethrowie" -> 1.15f * scale;
            case "fn_gem_achilles_heel" -> 1.2f * scale;
            default -> 1f;
        };
    }

    public static void onDefenderHit(
            LivingEntity defender, LivingEntity attacker, String gemPath, int tier) {
        switch (gemPath) {
            case "fn_gem_parry" -> defender.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 40, 1, false, true));
            case "fn_gem_retaliate" -> attacker.hurt(defender.damageSources().thorns(defender), 2f + tier);
            case "fn_gem_thorn_away" -> attacker.setRemainingFireTicks(20);
            case "fn_gem_arrow_avert" ->
                    defender.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 30, 0, false, true));
            case "fn_gem_stout", "fn_gem_adamantine" ->
                    defender.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 60, (int) tier, false, true));
            default -> {}
        }
    }

    public static void applyRunePassive(LivingEntity wearer, String runePath) {
        MobEffectInstance effect = switch (runePath) {
            case "fn_magical_items_agility_rune" -> new MobEffectInstance(MobEffects.SPEED, 220, 0, false, true);
            case "fn_magical_items_heart_rune" -> new MobEffectInstance(MobEffects.REGENERATION, 220, 0, false, true);
            case "fn_magical_items_power_rune" -> new MobEffectInstance(MobEffects.STRENGTH, 220, 0, false, true);
            case "fn_magical_items_intellect_rune" -> new MobEffectInstance(MobEffects.HASTE, 220, 0, false, true);
            case "fn_magical_items_ice_rune" -> new MobEffectInstance(MobEffects.RESISTANCE, 220, 0, false, true);
            case "fn_magical_items_spirit_rune" -> new MobEffectInstance(MobEffects.NIGHT_VISION, 320, 0, false, true);
            case "fn_magical_items_pestilence_rune" -> new MobEffectInstance(MobEffects.POISON, 0, 0, false, false);
            case "fn_magical_items_sparkling_rune" -> new MobEffectInstance(MobEffects.LUCK, 220, 0, false, true);
            case "fn_magical_items_linger_rune" -> new MobEffectInstance(MobEffects.SLOW_FALLING, 220, 0, false, true);
            case "fn_magical_items_cloud_rune" -> new MobEffectInstance(MobEffects.JUMP_BOOST, 220, 1, false, true);
            case "fn_magical_items_spiral_fire_rune" -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 220, 0, false, true);
            default -> null;
        };
        if (effect != null) {
            wearer.addEffect(effect);
        }
    }

    private static Entity spawnEntity(ServerLevel level, Identifier id, double x, double y, double z) {
        EntityType<?> type = BuiltInRegistries.ENTITY_TYPE.getValue(id);
        if (type == null) {
            return null;
        }
        Entity entity = type.create(level, EntitySpawnReason.TRIGGERED);
        if (entity == null) {
            return null;
        }
        entity.setPos(x, y, z);
        level.addFreshEntity(entity);
        return entity;
    }
}