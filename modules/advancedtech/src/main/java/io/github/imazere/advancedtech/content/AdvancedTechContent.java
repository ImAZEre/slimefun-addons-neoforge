package io.github.imazere.advancedtech.content;

import io.github.imazere.advancedtech.guide.AdvancedTechGuide;
import io.github.imazere.advancedtech.items.Machines;
import io.github.imazere.advancedtech.items.Materials;
import io.github.imazere.advancedtech.items.UpstreamBaseItems;
import io.github.imazere.advancedtech.listeners.AdvancedTechListeners;
import io.github.imazere.advancedtech.machines.MachineBehaviors;
import io.github.imazere.advancedtech.menu.AdvancedTechMenus;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers AdvancedTech content into the core API + Minecraft bridge, and wires logical
 * tick/energy behaviours for upstream + demo machines.
 */
public final class AdvancedTechContent {
    private AdvancedTechContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        UpstreamBaseItems.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        UpstreamBaseItems.registerRecipes(api.recipes(), api.catalog());
        Machines.registerRecipes(api.recipes());

        AdvancedTechMenus.register(api.menus());
        AdvancedTechGuide.register(api.guide());
        AdvancedTechListeners.register(api.listeners(), api.guide(), api);

        return MachineBehaviors.register(api);
    }
}
