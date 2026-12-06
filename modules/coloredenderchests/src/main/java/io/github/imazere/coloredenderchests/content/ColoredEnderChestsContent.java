package io.github.imazere.coloredenderchests.content;

import io.github.imazere.coloredenderchests.guide.ColoredEnderChestsGuide;
import io.github.imazere.coloredenderchests.items.Machines;
import io.github.imazere.coloredenderchests.items.Materials;
import io.github.imazere.coloredenderchests.items.UpstreamColoredChests;
import io.github.imazere.coloredenderchests.listeners.ColoredEnderChestsListeners;
import io.github.imazere.coloredenderchests.machines.MachineBehaviors;
import io.github.imazere.coloredenderchests.menu.ColoredEnderChestsMenus;
import io.github.imazere.coloredenderchests.persistence.ColoredEnderNamedStorageWiring;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-playable ColoredEnderChests content pack into the core API + Minecraft bridge,
 * and wires logical tick/energy behaviours plus named color-keyed inventories.
 */
public final class ColoredEnderChestsContent {
    private ColoredEnderChestsContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        UpstreamColoredChests.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        UpstreamColoredChests.registerRecipes(api.recipes());
        Machines.registerRecipes(api.recipes());

        ColoredEnderChestsMenus.register(api.menus());
        ColoredEnderChestsGuide.register(api.guide());
        ColoredEnderChestsListeners.register(api.listeners(), api.guide());
        ColoredEnderNamedStorageWiring.register(api);

        return MachineBehaviors.register(api);
    }
}
