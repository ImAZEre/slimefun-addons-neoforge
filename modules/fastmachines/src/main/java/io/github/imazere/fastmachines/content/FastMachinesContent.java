package io.github.imazere.fastmachines.content;

import io.github.imazere.fastmachines.catalog.FastMachinesCatalogSeeds;
import io.github.imazere.fastmachines.guide.FastMachinesGuide;
import io.github.imazere.fastmachines.items.Machines;
import io.github.imazere.fastmachines.items.Materials;
import io.github.imazere.fastmachines.items.UpstreamFastMachines;
import io.github.imazere.fastmachines.listeners.FastMachinesListeners;
import io.github.imazere.fastmachines.machines.FastMachineRecipeTypes;
import io.github.imazere.fastmachines.machines.MachineBehaviors;
import io.github.imazere.fastmachines.menu.FastMachinesMenus;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-playable FastMachines content pack into the core API + Minecraft bridge,
 * and wires logical tick/energy behaviours.
 */
public final class FastMachinesContent {
    private FastMachinesContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        FastMachinesCatalogSeeds.register(api);
        Machines.registerTypes(api.recipes());
        FastMachineRecipeTypes.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        UpstreamFastMachines.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes(), api.catalog());
        UpstreamFastMachines.registerRecipes(api.recipes(), api.catalog());
        FastMachineRecipeTypes.registerDisplaySamples(api.recipes(), api.catalog());
        Machines.registerRecipes(api.recipes());

        FastMachinesMenus.register(api.menus());
        FastMachinesGuide.register(api.guide());
        FastMachinesListeners.register(api.listeners(), api.guide());

        return MachineBehaviors.register(api);
    }
}
