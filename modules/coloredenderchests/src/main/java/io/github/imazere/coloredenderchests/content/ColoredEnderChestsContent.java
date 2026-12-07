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
 * Registers ColoredEnderChests content into the core API + Minecraft bridge, and wires shared
 * color-channel chest mechanics for the full upstream 16³ matrix.
 */
public final class ColoredEnderChestsContent {
    private ColoredEnderChestsContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        UpstreamColoredChests.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        UpstreamColoredChests.registerRecipes(api.recipes(), api.catalog());
        Machines.registerRecipes(api.recipes());

        ColoredEnderChestsMenus.register(api.menus());
        ColoredEnderChestsGuide.register(api.guide());
        ColoredEnderChestsListeners.register(api.listeners(), api.guide());
        ColoredEnderNamedStorageWiring wiring = ColoredEnderNamedStorageWiring.register(api);

        return MachineBehaviors.register(api, wiring);
    }
}
