package io.github.imazere.transcendence.content;

import io.github.imazere.transcendence.guide.TranscEndenceGuide;
import io.github.imazere.transcendence.items.Machines;
import io.github.imazere.transcendence.items.Materials;
import io.github.imazere.transcendence.items.UpstreamEndence;
import io.github.imazere.transcendence.listeners.TranscEndenceListeners;
import io.github.imazere.transcendence.machines.MachineBehaviors;
import io.github.imazere.transcendence.menu.TranscEndenceMenus;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-playable TranscEndence content pack into the core API + Minecraft bridge,
 * and wires logical tick/energy behaviours.
 */
public final class TranscEndenceContent {
    private TranscEndenceContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        UpstreamEndence.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        UpstreamEndence.registerRecipes(api.recipes(), api.catalog());
        Machines.registerRecipes(api.recipes());

        TranscEndenceMenus.register(api.menus());
        TranscEndenceGuide.register(api.guide());
        TranscEndenceListeners.register(api.listeners(), api.guide());

        return MachineBehaviors.register(api);
    }
}
