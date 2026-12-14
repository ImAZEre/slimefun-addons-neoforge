package io.github.imazere.fnamplifications.tools.stick;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Upstream mystery sticks 6–11: materials, enchant tables, swing FX. */
public final class FnMysteryStickHighTier {
    public enum SwingKind {
        ARROW,
        MELEE
    }

    public record Definition(
            net.minecraft.world.item.Item baseItem,
            List<EnchantSpec> enchants,
            SwingKind swingKind,
            String weaponLore,
            int swingDamageThreshold,
            int swingRollDenominator) {}

    public record EnchantSpec(ResourceKey<Enchantment> key, int level) {}

    private static final Map<String, Definition> BY_PATH = Map.ofEntries(
            Map.entry("fn_mystery_stick_6", def(Items.BOW, SwingKind.ARROW, "Make them take an arrow to the knee", 24, 2,
                    e(Enchantments.POWER, 4), e(Enchantments.INFINITY, 1), e(Enchantments.PUNCH, 1))),
            Map.entry("fn_mystery_stick_7", def(Items.DIAMOND_SWORD, SwingKind.MELEE, "Blood will spit across the land", 26, 3,
                    e(Enchantments.SWEEPING_EDGE, 7), e(Enchantments.SHARPNESS, 6), e(Enchantments.FIRE_ASPECT, 6),
                    e(Enchantments.BANE_OF_ARTHROPODS, 5), e(Enchantments.SMITE, 6))),
            Map.entry("fn_mystery_stick_8", def(Items.DIAMOND_AXE, SwingKind.MELEE, "I'm out of words using this", 26, 3,
                    e(Enchantments.BANE_OF_ARTHROPODS, 7), e(Enchantments.SHARPNESS, 5), e(Enchantments.SMITE, 6),
                    e(Enchantments.KNOCKBACK, 2))),
            Map.entry("fn_mystery_stick_9", def(Items.BOW, SwingKind.ARROW, "I wonder if Elves possess this relic", 28, 3,
                    e(Enchantments.POWER, 5), e(Enchantments.INFINITY, 1), e(Enchantments.FLAME, 5), e(Enchantments.PUNCH, 4))),
            Map.entry("fn_mystery_stick_10", def(Items.DIAMOND_SWORD, SwingKind.MELEE, "Why is this stick too good", 30, 3,
                    e(Enchantments.SWEEPING_EDGE, 10), e(Enchantments.SHARPNESS, 8), e(Enchantments.FIRE_ASPECT, 7),
                    e(Enchantments.BANE_OF_ARTHROPODS, 7), e(Enchantments.SMITE, 8))),
            Map.entry("fn_mystery_stick_11", def(Items.DIAMOND_AXE, SwingKind.MELEE, "Behind your enemies awaits danger", 32, 3,
                    e(Enchantments.BANE_OF_ARTHROPODS, 10), e(Enchantments.SHARPNESS, 7), e(Enchantments.SMITE, 8),
                    e(Enchantments.KNOCKBACK, 2))));

    private FnMysteryStickHighTier() {}

    public static boolean defines(SlimefunItemId id) {
        return id != null && BY_PATH.containsKey(id.path());
    }

    public static Optional<Definition> get(String path) {
        return Optional.ofNullable(BY_PATH.get(path));
    }

    public static ItemStack createWeapon(net.minecraft.core.RegistryAccess access, Definition def) {
        ItemStack stack = new ItemStack(def.baseItem());
        for (EnchantSpec spec : def.enchants()) {
            var holder = access.lookupOrThrow(net.minecraft.core.registries.Registries.ENCHANTMENT).getOrThrow(spec.key());
            stack.enchant(holder, spec.level());
        }
        stack.set(net.minecraft.core.component.DataComponents.CUSTOM_NAME,
                net.minecraft.network.chat.Component.literal(def.weaponLore()));
        return stack;
    }

    public static void trySwingProc(
            Player player, LivingEntity victim, String originPath, float damage, boolean projectile) {
        Definition def = BY_PATH.get(originPath);
        if (def == null) {
            return;
        }
        if (def.swingKind() == SwingKind.ARROW && !projectile) {
            return;
        }
        if (def.swingKind() == SwingKind.MELEE && projectile) {
            return;
        }
        if (damage < def.swingDamageThreshold()) {
            return;
        }
        if (player.getRandom().nextInt(def.swingRollDenominator()) != 0) {
            return;
        }
        victim.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 1, false, true));
        victim.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 80, 0, false, true));
        if (player instanceof ServerPlayer sp) {
            sp.sendSystemMessage(net.minecraft.network.chat.Component.literal("Mystery effects was applied to your enemy"));
        }
    }

    public static boolean isArrowProjectile(net.minecraft.world.damagesource.DamageSource source) {
        return source.getDirectEntity() instanceof Projectile;
    }

    private static EnchantSpec e(ResourceKey<Enchantment> key, int level) {
        return new EnchantSpec(key, level);
    }

    private static Definition def(
            net.minecraft.world.item.Item base,
            SwingKind kind,
            String lore,
            int threshold,
            int rollDenom,
            EnchantSpec... enchants) {
        return new Definition(base, List.of(enchants), kind, lore, threshold, rollDenom);
    }
}