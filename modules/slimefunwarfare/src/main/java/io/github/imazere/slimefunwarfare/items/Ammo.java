package io.github.imazere.slimefunwarfare.items;

import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.id;
import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.item;

import java.util.Collections;
import java.util.List;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

public final class Ammo {
    public static final SlimefunItemId IRON_BULLET = id("iron_bullet");
    public static final SlimefunItemId LEAD_BULLET = id("lead_bullet");
    public static final SlimefunItemId DU_BULLET = id("du_bullet");
    public static final SlimefunItemId GOLD_BULLET = id("gold_bullet");
    public static final SlimefunItemId TRINITROBULLETENE_BULLET = id("trinitrobulletene_bullet");

    private Ammo() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(IRON_BULLET, "Iron Bullet"));
        bridge.registerBoundItem(items, item(LEAD_BULLET, "Lead Bullet"));
        bridge.registerBoundItem(items, item(DU_BULLET, "DU Bullet"));
        bridge.registerBoundItem(items, item(GOLD_BULLET, "Gold Bullet"));
        bridge.registerBoundItem(items, item(TRINITROBULLETENE_BULLET, "Trinitrobulletene"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(IRON_BULLET, Machines.BULLET_PRESS_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(LEAD_BULLET, Machines.BULLET_PRESS_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(DU_BULLET, Machines.BULLET_PRESS_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(GOLD_BULLET, Machines.BULLET_PRESS_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TRINITROBULLETENE_BULLET, Machines.BULLET_PRESS_TYPE, List.of(Explosives.PYRO_POWDER)));
    }
}
