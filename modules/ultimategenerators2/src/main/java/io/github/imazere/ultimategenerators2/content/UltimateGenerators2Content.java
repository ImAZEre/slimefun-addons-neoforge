package io.github.imazere.ultimategenerators2.content;

import io.github.imazere.ultimategenerators2.guide.UltimateGenerators2Guide;
import io.github.imazere.ultimategenerators2.items.Machines;
import io.github.imazere.ultimategenerators2.items.Materials;
import io.github.imazere.ultimategenerators2.items.UpstreamUg2;
import io.github.imazere.ultimategenerators2.listeners.UltimateGenerators2Listeners;
import io.github.imazere.ultimategenerators2.machines.MachineBehaviors;
import io.github.imazere.ultimategenerators2.menu.UltimateGenerators2Menus;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-playable UltimateGenerators2 content pack into the core API + Minecraft bridge,
 * and wires logical tick/energy behaviours.
 */
public final class UltimateGenerators2Content {
    private UltimateGenerators2Content() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        UpstreamUg2.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        UpstreamUg2.registerRecipes(api.recipes(), api.catalog());
        Machines.registerRecipes(api.recipes());

        UltimateGenerators2Menus.register(api.menus());
        UltimateGenerators2Guide.register(api.guide());
        UltimateGenerators2Listeners.register(api.listeners(), api.guide());

        return MachineBehaviors.register(api);
    }
}
