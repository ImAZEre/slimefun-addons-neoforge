package io.github.imazere.worldeditslimefun.content;

import io.github.imazere.worldeditslimefun.guide.WorldEditSlimefunGuide;
import io.github.imazere.worldeditslimefun.items.Machines;
import io.github.imazere.worldeditslimefun.items.Materials;
import io.github.imazere.worldeditslimefun.items.UpstreamWand;
import io.github.imazere.worldeditslimefun.items.WesfSystems;
import io.github.imazere.worldeditslimefun.listeners.WorldEditSlimefunListeners;
import io.github.imazere.worldeditslimefun.machines.MachineBehaviors;
import io.github.imazere.worldeditslimefun.menu.WorldEditSlimefunMenus;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-playable WorldEditSlimefun content pack into the core API + Minecraft bridge,
 * and wires logical tick/energy behaviours.
 */
public final class WorldEditSlimefunContent {
    private WorldEditSlimefunContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        UpstreamWand.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        WesfSystems.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        UpstreamWand.registerRecipes(api.recipes(), api.catalog());
        Machines.registerRecipes(api.recipes());
        WesfSystems.registerRecipes(api.recipes());

        WorldEditSlimefunMenus.register(api.menus());
        WorldEditSlimefunGuide.register(api.guide());
        WorldEditSlimefunListeners.register(api.listeners(), api.guide());

        return MachineBehaviors.register(api);
    }
}
