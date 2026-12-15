package io.github.imazere.simpleutils.content;

import io.github.imazere.simpleutils.guide.SimpleUtilsGuide;
import io.github.imazere.simpleutils.items.Machines;
import io.github.imazere.simpleutils.items.Materials;
import io.github.imazere.simpleutils.items.UpstreamUtils;
import io.github.imazere.simpleutils.listeners.SimpleUtilsListeners;
import io.github.imazere.simpleutils.listeners.SimpleUtilsUpstreamListeners;
import io.github.imazere.simpleutils.machines.MachineBehaviors;
import io.github.imazere.simpleutils.machines.SimpleWorkbenchMenuHook;
import io.github.imazere.simpleutils.menu.SimpleUtilsMenus;
import io.github.imazere.simpleutils.multiblock.SimpleSieveMultiblock;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-playable SimpleUtils content pack into the core API + Minecraft bridge,
 * and wires logical tick/energy behaviours.
 */
public final class SimpleUtilsContent {
    private SimpleUtilsContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        UpstreamUtils.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        UpstreamUtils.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        UpstreamUtils.registerRecipes(api.recipes(), api.catalog());
        Machines.registerRecipes(api.recipes());

        SimpleUtilsMenus.register(api.menus());
        api.menus().registerHook(UpstreamUtils.SIMPLE_WORKBENCH, SimpleWorkbenchMenuHook.INSTANCE);
        SimpleUtilsGuide.register(api.guide());
        SimpleUtilsListeners.register(api.listeners(), api.guide());
        SimpleUtilsUpstreamListeners.register(api.listeners(), api.guide(), api);
        SimpleSieveMultiblock.register(api.multiblocks());

        return MachineBehaviors.register(api);
    }
}