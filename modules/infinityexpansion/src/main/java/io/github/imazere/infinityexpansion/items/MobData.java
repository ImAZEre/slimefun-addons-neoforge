package io.github.imazere.infinityexpansion.items;

import java.util.List;

import io.github.imazere.infinityexpansion.InfinityExpansion;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Full InfinityExpansion mob-data catalog (infuser, chamber, empty + typed cards).
 *
 * <p>Simulation drops / card infusion UI need world inventory bridges (gap).
 */
public final class MobData {
    public static final SlimefunItemId EMPTY_DATA_CARD = id("empty_data_card");
    public static final SlimefunItemId DATA_INFUSER = id("data_infuser");
    public static final SlimefunItemId MOB_SIMULATION_CHAMBER = id("mob_simulation_chamber");
    public static final SlimefunItemId COW_DATA_CARD = id("cow_data_card");
    public static final SlimefunItemId SHEEP_DATA_CARD = id("sheep_data_card");
    public static final SlimefunItemId CHICKEN_DATA_CARD = id("chicken_data_card");
    public static final SlimefunItemId VILLAGER_DATA_CARD = id("villager_data_card");
    public static final SlimefunItemId BEE_DATA_CARD = id("bee_data_card");
    public static final SlimefunItemId SLIME_DATA_CARD = id("slime_data_card");
    public static final SlimefunItemId MAGMA_CUBE_DATA_CARD = id("magma_cube_data_card");
    public static final SlimefunItemId WITCH_DATA_CARD = id("witch_data_card");
    public static final SlimefunItemId ZOMBIE_DATA_CARD = id("zombie_data_card");
    public static final SlimefunItemId SPIDER_DATA_CARD = id("spider_data_card");
    public static final SlimefunItemId SKELETON_DATA_CARD = id("skeleton_data_card");
    public static final SlimefunItemId CREEPER_DATA_CARD = id("creeper_data_card");
    public static final SlimefunItemId WITHER_SKELETON_DATA_CARD = id("wither_skeleton_data_card");
    public static final SlimefunItemId ENDERMEN_DATA_CARD = id("endermen_data_card");
    public static final SlimefunItemId GUARDIAN_DATA_CARD = id("guardian_data_card");
    public static final SlimefunItemId IRON_GOLEM_DATA_CARD = id("iron_golem_data_card");
    public static final SlimefunItemId BLAZE_DATA_CARD = id("blaze_data_card");
    public static final SlimefunItemId WITHER_DATA_CARD = id("wither_data_card");
    public static final SlimefunItemId ENDER_DRAGON_DATA_CARD = id("ender_dragon_data_card");

    private MobData() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(EMPTY_DATA_CARD, "Empty Data Card"));
        bridge.registerBoundMachine(items, item(DATA_INFUSER, "Mob Data Infuser"));
        bridge.registerBoundMachine(items, item(MOB_SIMULATION_CHAMBER, "Mob Simulation Chamber"));
        bridge.registerBoundItem(items, item(COW_DATA_CARD, "Cow Data Card"));
        bridge.registerBoundItem(items, item(SHEEP_DATA_CARD, "Sheep Data Card"));
        bridge.registerBoundItem(items, item(CHICKEN_DATA_CARD, "Chicken Data Card"));
        bridge.registerBoundItem(items, item(VILLAGER_DATA_CARD, "Villager Data Card"));
        bridge.registerBoundItem(items, item(BEE_DATA_CARD, "Bee Data Card"));
        bridge.registerBoundItem(items, item(SLIME_DATA_CARD, "Slime Data Card"));
        bridge.registerBoundItem(items, item(MAGMA_CUBE_DATA_CARD, "Magma Cube Data Card"));
        bridge.registerBoundItem(items, item(WITCH_DATA_CARD, "Witch Data Card"));
        bridge.registerBoundItem(items, item(ZOMBIE_DATA_CARD, "Zombie Data Card"));
        bridge.registerBoundItem(items, item(SPIDER_DATA_CARD, "Spider Data Card"));
        bridge.registerBoundItem(items, item(SKELETON_DATA_CARD, "Skeleton Data Card"));
        bridge.registerBoundItem(items, item(CREEPER_DATA_CARD, "Creeper Data Card"));
        bridge.registerBoundItem(items, item(WITHER_SKELETON_DATA_CARD, "Wither Skeleton Data Card"));
        bridge.registerBoundItem(items, item(ENDERMEN_DATA_CARD, "Endermen Data Card"));
        bridge.registerBoundItem(items, item(GUARDIAN_DATA_CARD, "Guardian Data Card"));
        bridge.registerBoundItem(items, item(IRON_GOLEM_DATA_CARD, "Iron Golem Data Card"));
        bridge.registerBoundItem(items, item(BLAZE_DATA_CARD, "Blaze Data Card"));
        bridge.registerBoundItem(items, item(WITHER_DATA_CARD, "Wither Data Card"));
        bridge.registerBoundItem(items, item(ENDER_DRAGON_DATA_CARD, "Ender Dragon Data Card"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(
                EMPTY_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_CIRCUIT, Materials.VOID_INGOT, Materials.MACHINE_CIRCUIT)));
        recipes.register(new SlimefunRecipe(
                DATA_INFUSER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.MACHINE_CIRCUIT, Materials.ENDER_ESSENCE, Materials.MACHINE_CIRCUIT,
                        Materials.VOID_INGOT, Materials.MACHINE_CORE, Materials.VOID_INGOT)));
        recipes.register(new SlimefunRecipe(
                MOB_SIMULATION_CHAMBER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.MACHINE_PLATE, Materials.MACHINE_CIRCUIT, Materials.MACHINE_PLATE,
                        Materials.VOID_INGOT, Materials.MACHINE_CORE, Materials.VOID_INGOT)));
        recipes.register(new SlimefunRecipe(
                COW_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(EMPTY_DATA_CARD, Materials.VOID_BIT)));
        recipes.register(new SlimefunRecipe(
                SHEEP_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(EMPTY_DATA_CARD, Materials.VOID_BIT)));
        recipes.register(new SlimefunRecipe(
                CHICKEN_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(EMPTY_DATA_CARD, Materials.VOID_BIT)));
        recipes.register(new SlimefunRecipe(
                VILLAGER_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(EMPTY_DATA_CARD, Materials.VOID_BIT)));
        recipes.register(new SlimefunRecipe(
                BEE_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(EMPTY_DATA_CARD, Materials.VOID_BIT)));
        recipes.register(new SlimefunRecipe(
                SLIME_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(EMPTY_DATA_CARD, Materials.VOID_BIT)));
        recipes.register(new SlimefunRecipe(
                MAGMA_CUBE_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(EMPTY_DATA_CARD, Materials.VOID_BIT)));
        recipes.register(new SlimefunRecipe(
                WITCH_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(EMPTY_DATA_CARD, Materials.VOID_BIT)));
        recipes.register(new SlimefunRecipe(
                ZOMBIE_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(EMPTY_DATA_CARD, Materials.VOID_BIT)));
        recipes.register(new SlimefunRecipe(
                SPIDER_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(EMPTY_DATA_CARD, Materials.VOID_BIT)));
        recipes.register(new SlimefunRecipe(
                SKELETON_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(EMPTY_DATA_CARD, Materials.VOID_BIT)));
        recipes.register(new SlimefunRecipe(
                CREEPER_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(EMPTY_DATA_CARD, Materials.VOID_BIT)));
        recipes.register(new SlimefunRecipe(
                WITHER_SKELETON_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(EMPTY_DATA_CARD, Materials.VOID_BIT)));
        recipes.register(new SlimefunRecipe(
                ENDERMEN_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(EMPTY_DATA_CARD, Materials.VOID_BIT)));
        recipes.register(new SlimefunRecipe(
                GUARDIAN_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(EMPTY_DATA_CARD, Materials.VOID_BIT)));
        recipes.register(new SlimefunRecipe(
                IRON_GOLEM_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(EMPTY_DATA_CARD, Materials.VOID_BIT)));
        recipes.register(new SlimefunRecipe(
                BLAZE_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(EMPTY_DATA_CARD, Materials.VOID_BIT)));
        recipes.register(new SlimefunRecipe(
                WITHER_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(EMPTY_DATA_CARD, Materials.VOID_BIT)));
        recipes.register(new SlimefunRecipe(
                ENDER_DRAGON_DATA_CARD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(EMPTY_DATA_CARD, Materials.VOID_BIT)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(InfinityExpansion.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }

    private static List<SlimefunItemId> nineOf(SlimefunItemId id) {
        return List.of(id, id, id, id, id, id, id, id, id);
    }
}
