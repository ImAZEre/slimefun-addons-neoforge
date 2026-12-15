package io.github.imazere.supreme.items;

import java.util.List;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Thornium enchant rarity tiers from public {@code ArmorThornium} / {@code ToolsThornium} /
 * {@code WeaponsThornium} stacks registered in {@code AbstractArmor}/{@code AbstractTools}/
 * {@code AbstractWeapons}.
 *
 * <p>Paths strip the {@code SUPREME_} prefix ({@code helmet_magic}, {@code axe_supreme}, …) so
 * inventory soft-match aligns with upstream stack IDs. Base {@code *_THORNIUM} paths for armor /
 * tools / sword are also registered here (bow/shield base already live as
 * {@link Materials#BOW_THORNIUM} / {@link Materials#SHIELD_THORNIUM}).
 *
 * <p>Skipped (no public registered stacks): {@code MAIN_ITEM}/{@code ELECTRIC_ITEM} guide icons,
 * {@code ELECTRIC_CORE_*}/{@code ELECTRIC_GEAR_*}/{@code ELECTRIC_MAGICAL_*}/{@code MULTIBLOCK_*}.
 */
public final class ThorniumEnchantTiers {
    public static final int ITEM_COUNT = 58;

    private static final String[] SLOTS = {
        "helmet",
        "chestplate",
        "leggings",
        "boots",
        "sword",
        "axe",
        "pickaxe",
        "shovel",
        "bow",
        "shield"
    };
    private static final String[] TIERS = {"thornium", "magic", "rare", "epic", "legendary", "supreme"};

    /** Paths already registered elsewhere (bow/shield base). */
    private static final java.util.Set<String> SKIP_PATHS = java.util.Set.of("bow_thornium", "shield_thornium");

    private ThorniumEnchantTiers() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        for (String slot : SLOTS) {
            for (String tier : TIERS) {
                String path = slot + "_" + tier;
                if (SKIP_PATHS.contains(path)) {
                    continue;
                }
                bridge.registerBoundItem(items, new SlimefunItem(id(path), displayName(slot, tier)));
            }
        }
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        for (String slot : SLOTS) {
            SlimefunItemId base = baseId(slot);
            SlimefunItemId magic = id(slot + "_magic");
            SlimefunItemId rare = id(slot + "_rare");
            SlimefunItemId epic = id(slot + "_epic");
            SlimefunItemId legendary = id(slot + "_legendary");
            SlimefunItemId supreme = id(slot + "_supreme");

            if (!SKIP_PATHS.contains(slot + "_thornium")) {
                recipes.register(thorniumBaseRecipe(base));
            }
            recipes.register(magicRecipe(magic, base));
            recipes.register(rareRecipe(rare, magic));
            recipes.register(epicRecipe(epic, rare));
            recipes.register(legendaryRecipe(legendary, epic));
            recipes.register(supremeRecipe(supreme, legendary));
        }
    }

    private static SlimefunRecipe thorniumBaseRecipe(SlimefunItemId result) {
        return new SlimefunRecipe(
                result,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.THORNIUM_INGOT,
                        Materials.THORNIUM_INGOT,
                        Materials.THORNIUM_INGOT,
                        Materials.THORNIUM_INGOT,
                        Materials.THORNIUM_INGOT,
                        Materials.THORNIUM_INGOT,
                        Materials.THORNIUM_INGOT,
                        Materials.THORNIUM_INGOT,
                        Materials.THORNIUM_INGOT));
    }

    private static SlimefunRecipe magicRecipe(SlimefunItemId result, SlimefunItemId prev) {
        return new SlimefunRecipe(
                result,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.THORNIUM_BIT_SYNTHETIC,
                        prev,
                        Materials.THORNIUM_BIT_SYNTHETIC,
                        Materials.THORNIUM_BIT_SYNTHETIC,
                        Materials.CETRUS_IGNIS,
                        Materials.THORNIUM_BIT_SYNTHETIC,
                        Materials.THORNIUM_BIT_SYNTHETIC,
                        prev,
                        Materials.THORNIUM_BIT_SYNTHETIC));
    }

    private static SlimefunRecipe rareRecipe(SlimefunItemId result, SlimefunItemId prev) {
        return new SlimefunRecipe(
                result,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.THORNIUM_DUST_SYNTHETIC,
                        prev,
                        Materials.THORNIUM_DUST_SYNTHETIC,
                        Materials.THORNIUM_DUST_SYNTHETIC,
                        Materials.CETRUS_VENTUS,
                        Materials.THORNIUM_DUST_SYNTHETIC,
                        Materials.THORNIUM_DUST_SYNTHETIC,
                        prev,
                        Materials.THORNIUM_DUST_SYNTHETIC));
    }

    private static SlimefunRecipe epicRecipe(SlimefunItemId result, SlimefunItemId prev) {
        return new SlimefunRecipe(
                result,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.THORNIUM_INGOT_SYNTHETIC,
                        prev,
                        Materials.THORNIUM_INGOT_SYNTHETIC,
                        Materials.THORNIUM_INGOT_SYNTHETIC,
                        Materials.CETRUS_LUX,
                        Materials.THORNIUM_INGOT_SYNTHETIC,
                        Materials.THORNIUM_INGOT_SYNTHETIC,
                        prev,
                        Materials.THORNIUM_INGOT_SYNTHETIC));
    }

    private static SlimefunRecipe legendaryRecipe(SlimefunItemId result, SlimefunItemId prev) {
        return new SlimefunRecipe(
                result,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.THORNIUM_CARBONADO,
                        prev,
                        Materials.THORNIUM_CARBONADO,
                        Materials.THORNIUM_CARBONADO,
                        Materials.CETRUS_LUMIUM,
                        Materials.THORNIUM_CARBONADO,
                        Materials.THORNIUM_CARBONADO,
                        prev,
                        Materials.THORNIUM_CARBONADO));
    }

    private static SlimefunRecipe supremeRecipe(SlimefunItemId result, SlimefunItemId prev) {
        return new SlimefunRecipe(
                result,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.THORNIUM_ENERGIZED,
                        prev,
                        Materials.THORNIUM_ENERGIZED,
                        Materials.THORNIUM_ENERGIZED,
                        UpstreamSupremeResidual.SUPREME,
                        Materials.THORNIUM_ENERGIZED,
                        Materials.THORNIUM_ENERGIZED,
                        prev,
                        Materials.THORNIUM_ENERGIZED));
    }

    private static SlimefunItemId baseId(String slot) {
        return id(slot + "_thornium");
    }

    private static String displayName(String slot, String tier) {
        String slotName = Character.toUpperCase(slot.charAt(0)) + slot.substring(1);
        String tierName = Character.toUpperCase(tier.charAt(0)) + tier.substring(1);
        if ("thornium".equals(tier)) {
            return "Thornium " + slotName;
        }
        return "Thornium " + slotName + " (" + tierName + ")";
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Supreme.MOD_ID, path);
    }
}
