package io.github.imazere.slimefunwarfare.content;

import io.github.imazere.slimefunwarfare.guide.WarfareGuide;
import io.github.imazere.slimefunwarfare.items.Ammo;
import io.github.imazere.slimefunwarfare.items.Components;
import io.github.imazere.slimefunwarfare.items.Explosives;
import io.github.imazere.slimefunwarfare.items.Guns;
import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefunwarfare.items.Materials;
import io.github.imazere.slimefunwarfare.items.Melee;
import io.github.imazere.slimefunwarfare.items.PowerSuits;
import io.github.imazere.slimefunwarfare.items.RareEarths;
import io.github.imazere.slimefunwarfare.items.SpaceResources;
import io.github.imazere.slimefunwarfare.combat.WarfareCombatWiring;
import io.github.imazere.slimefunwarfare.listeners.WarfareListeners;
import io.github.imazere.slimefunwarfare.machines.MachineBehaviors;
import io.github.imazere.slimefunwarfare.menu.WarfareMenus;
import io.github.imazere.slimefunwarfare.worldgen.WarfareWorldgenWiring;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

public final class WarfareContent {
    public static final int CATALOG_ITEM_COUNT = 90;

    private WarfareContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        Explosives.register(api.items(), bridge);
        Components.register(api.items(), bridge);
        Ammo.register(api.items(), bridge);
        Guns.register(api.items(), bridge);
        Melee.register(api.items(), bridge);
        RareEarths.register(api.items(), bridge);
        SpaceResources.register(api.items(), bridge);
        PowerSuits.register(api.items(), bridge);
        Machines.register(api.items(), bridge);

        Materials.registerRecipes(api.recipes());
        Explosives.registerRecipes(api.recipes());
        Components.registerRecipes(api.recipes());
        Ammo.registerRecipes(api.recipes());
        Guns.registerRecipes(api.recipes());
        Melee.registerRecipes(api.recipes());
        RareEarths.registerRecipes(api.recipes());
        SpaceResources.registerRecipes(api.recipes());
        PowerSuits.registerRecipes(api.recipes());
        Machines.registerRecipes(api.recipes());

        WarfareMenus.register(api.menus());
        WarfareGuide.register(api.guide());
        WarfareListeners.register(api.listeners(), api.guide());
        WarfareCombatWiring.register(api);
        WarfareWorldgenWiring.register(api);

        return MachineBehaviors.register(api);
    }
}
