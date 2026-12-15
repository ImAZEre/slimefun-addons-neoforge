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
 * Upstream ToolsBasic axes/shovels (pickaxes already live on Materials).
 */
public final class BasicTools {
    public static final int ITEM_COUNT = 6;

    public static final SlimefunItemId ADAMANTIUM_AXE = id("adamantium_axe");
    public static final SlimefunItemId ADAMANTIUM_SHOVEL = id("adamantium_shovel");
    public static final SlimefunItemId AURUM_AXE = id("aurum_axe");
    public static final SlimefunItemId AURUM_SHOVEL = id("aurum_shovel");
    public static final SlimefunItemId TITANIUM_AXE = id("titanium_axe");
    public static final SlimefunItemId TITANIUM_SHOVEL = id("titanium_shovel");

    private BasicTools() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        registerItem(bridge, items, ADAMANTIUM_AXE, "Adamantium Axe");
        registerItem(bridge, items, ADAMANTIUM_SHOVEL, "Adamantium Shovel");
        registerItem(bridge, items, AURUM_AXE, "Aurum Axe");
        registerItem(bridge, items, AURUM_SHOVEL, "Aurum Shovel");
        registerItem(bridge, items, TITANIUM_AXE, "Titanium Axe");
        registerItem(bridge, items, TITANIUM_SHOVEL, "Titanium Shovel");
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        // {@link SupremeUpstreamRecipes}
    }

    private static void registerItem(MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId id, String name) {
        bridge.registerBoundItem(items, new SlimefunItem(id, name));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Supreme.MOD_ID, path);
    }
}
