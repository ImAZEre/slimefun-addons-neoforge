package io.github.imazere.supreme.bridge;

import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Applies upstream-shaped enchant components to fabricated Thornium gear (FNAmplifications analogue). */
public final class SupremeGearEnchantApplicator {
    private SupremeGearEnchantApplicator() {}

    public static boolean tierRequiresEnchant(SlimefunItemId id) {
        String path = id.path();
        return path.endsWith("_magic")
                || path.endsWith("_rare")
                || path.endsWith("_epic")
                || path.endsWith("_legendary")
                || path.endsWith("_supreme");
    }

    public static void applyFabricatorEnchant(SlimefunItemId id, ItemStack stack) {
        if (!tierRequiresEnchant(id)) {
            return;
        }
        try {
            RegistryAccess access = RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY);
            int level = enchantLevelFor(id.path());
            var registry = access.lookupOrThrow(Registries.ENCHANTMENT);
            ResourceKey<Enchantment> key =
                    ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("minecraft:unbreaking"));
            var holder = registry.getOrThrow(key);
            ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
            mutable.set(holder, level);
            stack.set(DataComponents.ENCHANTMENTS, mutable.toImmutable());
        } catch (RuntimeException ignored) {
            // Unit-test runtimes may lack frozen enchantment registries; survival applies via GameEvents.
        }
    }

    public static boolean stackHasEnchantComponents(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return false;
        }
        ItemEnchantments ench = stack.get(DataComponents.ENCHANTMENTS);
        return ench != null && !ench.isEmpty();
    }

    private static int enchantLevelFor(String path) {
        if (path.endsWith("_magic")) {
            return 1;
        }
        if (path.endsWith("_rare")) {
            return 2;
        }
        if (path.endsWith("_epic")) {
            return 3;
        }
        if (path.endsWith("_legendary")) {
            return 4;
        }
        if (path.endsWith("_supreme")) {
            return 5;
        }
        return 1;
    }
}