package io.github.imazere.fnamplifications.tools.stick;

import java.util.List;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

public final class FnMysteryStickEffects {
    private static final List<MobEffectInstance> RANDOM_DEBUFFS = List.of(
            new MobEffectInstance(MobEffects.POISON, 60, 0),
            new MobEffectInstance(MobEffects.WITHER, 40, 0),
            new MobEffectInstance(MobEffects.BLINDNESS, 40, 0),
            new MobEffectInstance(MobEffects.SLOWNESS, 60, 1));

    private FnMysteryStickEffects() {}

    public static boolean onUse(ServerPlayer player, SlimefunItemId stickId, ItemStack stack) {
        int req = levelRequirement(stickId);
        if (player.experienceLevel < req) {
            player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 40, 0));
            return true;
        }
        player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 20 * 30, Math.min(3, req / 3)));
        player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 20, 0));
        player.giveExperienceLevels(-1);
        return true;
    }

    public static void onHit(LivingEntity attacker, LivingEntity target, SlimefunItemId stickId) {
        if (!(attacker instanceof ServerPlayer player)) {
            return;
        }
        MobEffectInstance effect = RANDOM_DEBUFFS.get(player.getRandom().nextInt(RANDOM_DEBUFFS.size()));
        target.addEffect(effect);
        attacker.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 40, 0));
    }

    private static int levelRequirement(SlimefunItemId id) {
        try {
            String suffix = id.path().replace("fn_mystery_stick_", "");
            return Math.max(1, Integer.parseInt(suffix));
        } catch (NumberFormatException ignored) {
            return 1;
        }
    }
}