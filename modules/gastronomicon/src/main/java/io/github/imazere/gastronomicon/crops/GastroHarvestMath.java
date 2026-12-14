package io.github.imazere.gastronomicon.crops;

import net.minecraft.world.item.ItemStack;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.enchantment.ItemEnchantments;

import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Sickle tier + fortune harvest amounts (upstream {@code NumberUtil.getFortuneAmount}). */
public final class GastroHarvestMath {
    private GastroHarvestMath() {}

    public static int cropDropCount(ItemStack tool, int matureBase, boolean mature) {
        if (!mature) {
            return 1;
        }
        int sickleTier = sickleTier(tool);
        int fortune = fortuneLevel(tool);
        int base = Math.max(1, matureBase + sickleTier);
        if (fortune > 0 && Math.random() < 0.15 * fortune) {
            base++;
        }
        return base;
    }

    private static int sickleTier(ItemStack tool) {
        return LogicalItemStackBridge.fromItemStack(tool)
                .slimefunId()
                .map(GastroHarvestMath::tierFor)
                .orElse(0);
    }

    private static int tierFor(SlimefunItemId id) {
        if (id.equals(Tools.STEEL_SICKLE)) {
            return 1;
        }
        if (id.equals(Tools.REINFORCED_SICKLE)) {
            return 2;
        }
        return 0;
    }

    private static int fortuneLevel(ItemStack tool) {
        ItemEnchantments enchants = tool.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
        int max = 0;
        for (var entry : enchants.entrySet()) {
            if (entry.getKey().is(net.minecraft.world.item.enchantment.Enchantments.FORTUNE)) {
                max = Math.max(max, entry.getIntValue());
            }
        }
        return max;
    }
}