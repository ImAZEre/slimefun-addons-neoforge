package io.github.imazere.slimefunwarfare.items;

import java.util.List;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * First-slice SlimefunWarfare machines (placeable blocks).
 *
 * <p>Logical tick/energy is wired via {@link io.github.imazere.slimefunwarfare.machines.MachineBehaviors}.
 */
public final class Machines {
    public static final RecipeType BULLET_PRESS_TYPE =
            new RecipeType(SlimefunWarfare.MOD_ID, "bullet_press");
    public static final RecipeType EXPLOSIVE_SYNTH_TYPE =
            new RecipeType(SlimefunWarfare.MOD_ID, "explosive_synthesizer");

    public static final SlimefunItemId BULLET_PRESS = id("bullet_press");
    public static final SlimefunItemId EXPLOSIVE_SYNTHESIZER = id("explosive_synthesizer");
    public static final SlimefunItemId ARMORY_BENCH = id("armory_bench");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(BULLET_PRESS_TYPE);
        recipes.registerType(EXPLOSIVE_SYNTH_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundBlock(items, item(BULLET_PRESS, "Bullet Press"));
        bridge.registerBoundBlock(items, item(EXPLOSIVE_SYNTHESIZER, "Explosive Synthesizer"));
        bridge.registerBoundBlock(items, item(ARMORY_BENCH, "Armory Bench"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(BULLET_PRESS, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.STEEL_PLATE, Materials.GUN_BARREL)));
        recipes.register(new SlimefunRecipe(EXPLOSIVE_SYNTHESIZER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.STEEL_PLATE, Materials.EXPLOSIVE_DUST)));
        recipes.register(new SlimefunRecipe(ARMORY_BENCH, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.STEEL_PLATE, Materials.REINFORCED_CLOTH)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SlimefunWarfare.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
