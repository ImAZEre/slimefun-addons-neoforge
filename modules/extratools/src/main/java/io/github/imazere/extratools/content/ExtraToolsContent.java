package io.github.imazere.extratools.content;

import io.github.imazere.extratools.guide.ExtraToolsGuide;
import io.github.imazere.extratools.items.Machines;
import io.github.imazere.extratools.items.Materials;
import io.github.imazere.extratools.items.UpstreamMachines;
import io.github.imazere.extratools.listeners.ExtraToolsListeners;
import io.github.imazere.extratools.machines.ExtraToolsMachineRecipes;
import io.github.imazere.extratools.machines.MachineBehaviors;
import io.github.imazere.extratools.tools.ExtraToolsToolBehaviors;
import io.github.imazere.extratools.menu.ExtraToolsMenus;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-playable ExtraTools content pack into the core API + Minecraft bridge,
 * and wires logical tick/energy behaviours.
 */
public final class ExtraToolsContent {
    private ExtraToolsContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        ExtraToolsMachineRecipes.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        UpstreamMachines.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        UpstreamMachines.registerRecipes(api.recipes(), api.catalog());
        Machines.registerRecipes(api.recipes());

        ExtraToolsMenus.register(api.menus());
        ExtraToolsGuide.register(api.guide());
        ExtraToolsListeners.register(api.listeners(), api.guide());
        ExtraToolsToolBehaviors.register(api.listeners(), api.guide(), api.catalog());

        return MachineBehaviors.register(api);
    }
}
