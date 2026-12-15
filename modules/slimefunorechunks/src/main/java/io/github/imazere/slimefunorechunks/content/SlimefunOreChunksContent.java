package io.github.imazere.slimefunorechunks.content;

import io.github.imazere.slimefunorechunks.guide.SlimefunOreChunksGuide;
import io.github.imazere.slimefunorechunks.items.Machines;
import io.github.imazere.slimefunorechunks.items.Materials;
import io.github.imazere.slimefunorechunks.items.UpstreamOreChunks;
import io.github.imazere.slimefunorechunks.listeners.SlimefunOreChunksListeners;
import io.github.imazere.slimefunorechunks.machines.MachineBehaviors;
import io.github.imazere.slimefunorechunks.menu.SlimefunOreChunksMenus;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-playable SlimefunOreChunks content pack into the core API + Minecraft bridge,
 * and wires logical tick/energy behaviours.
 */
public final class SlimefunOreChunksContent {
    private SlimefunOreChunksContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        UpstreamOreChunks.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        UpstreamOreChunks.registerRecipes(api.recipes(), api.catalog());
        UpstreamOreChunks.registerGeo(api.geo());
        Machines.registerRecipes(api.recipes());

        SlimefunOreChunksMenus.register(api.menus());
        SlimefunOreChunksGuide.register(api.guide());
        SlimefunOreChunksListeners.register(api.listeners(), api.guide());

        return MachineBehaviors.register(api);
    }
}
