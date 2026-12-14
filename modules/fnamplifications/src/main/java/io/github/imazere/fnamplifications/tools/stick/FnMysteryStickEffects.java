package io.github.imazere.fnamplifications.tools.stick;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;

import io.github.imazere.fnamplifications.registry.FnModDataComponents;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

public final class FnMysteryStickEffects {
    private FnMysteryStickEffects() {}

    public static boolean onUse(ServerPlayer player, SlimefunItemId stickId, ItemStack stack) {
        int req = levelRequirement(stickId);
        if (player.experienceLevel < req) {
            player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 40, 0));
            return true;
        }
        ItemStack weapon = transform(player, stickId);
        weapon.set(FnModDataComponents.MYSTERY_STICK_ORIGIN.get(), stickId.path());
        player.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, weapon);
        player.giveExperienceLevels(-1);
        return true;
    }

    public static void onHit(LivingEntity attacker, LivingEntity target, SlimefunItemId stickId) {
        if (!(attacker instanceof ServerPlayer player)) {
            return;
        }
        ItemStack hand = player.getMainHandItem();
        if (!isTransformedWeapon(hand)) {
            return;
        }
        int tracked = hand.getOrDefault(FnModDataComponents.MYSTERY_STICK_DAMAGE.get(), 0);
        hand.set(FnModDataComponents.MYSTERY_STICK_DAMAGE.get(), tracked + 1);
    }

    public static boolean isTransformedWeapon(ItemStack stack) {
        return stack.has(FnModDataComponents.MYSTERY_STICK_ORIGIN.get());
    }

    public static boolean highTierTransformWired(SlimefunItemId stickId) {
        return FnMysteryStickHighTier.defines(stickId);
    }

    public static void onSwingCombat(
            ServerPlayer player, LivingEntity target, String originPath, float damage, boolean projectile) {
        FnMysteryStickHighTier.trySwingProc(player, target, originPath, damage, projectile);
    }

    private static ItemStack transform(ServerPlayer player, SlimefunItemId stickId) {
        var high = FnMysteryStickHighTier.get(stickId.path());
        if (high.isPresent()) {
            return FnMysteryStickHighTier.createWeapon(player.registryAccess(), high.get());
        }
        int level = levelRequirement(stickId);
        ItemStack base = switch (level % 3) {
            case 0 -> new ItemStack(Items.DIAMOND_SWORD);
            case 1 -> new ItemStack(Items.DIAMOND_AXE);
            default -> new ItemStack(Items.BOW);
        };
        int enchLevel = Math.min(5, 1 + level / 2);
        var access = player.registryAccess();
        enchant(access, base, Enchantments.SHARPNESS, enchLevel);
        if (base.is(Items.BOW)) {
            enchant(access, base, Enchantments.POWER, enchLevel);
        } else {
            enchant(access, base, Enchantments.UNBREAKING, Math.min(3, level / 4 + 1));
        }
        base.set(DataComponents.CUSTOM_NAME, Component.literal("Mystery Weapon " + level));
        return base;
    }

    private static void enchant(
            net.minecraft.core.RegistryAccess access,
            ItemStack stack,
            net.minecraft.resources.ResourceKey<Enchantment> key,
            int level) {
        var holder = access.lookupOrThrow(net.minecraft.core.registries.Registries.ENCHANTMENT).getOrThrow(key);
        stack.enchant(holder, level);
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