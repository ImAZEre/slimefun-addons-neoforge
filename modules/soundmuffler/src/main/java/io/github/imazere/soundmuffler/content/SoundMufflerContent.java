package io.github.imazere.soundmuffler.content;

import io.github.imazere.soundmuffler.guide.SoundMufflerGuide;
import io.github.imazere.soundmuffler.items.Machines;
import io.github.imazere.soundmuffler.items.Materials;
import io.github.imazere.soundmuffler.items.SoundMufflerSystems;
import io.github.imazere.soundmuffler.items.UpstreamSoundMuffler;
import io.github.imazere.soundmuffler.listeners.SoundMufflerListeners;
import io.github.imazere.soundmuffler.machines.MachineBehaviors;
import io.github.imazere.soundmuffler.menu.SoundMufflerMenus;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-playable SoundMuffler content pack into the core API + Minecraft bridge,
 * and wires logical tick/energy behaviours.
 */
public final class SoundMufflerContent {
    private SoundMufflerContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        UpstreamSoundMuffler.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        SoundMufflerSystems.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        UpstreamSoundMuffler.registerRecipes(api.recipes(), api.catalog());
        Machines.registerRecipes(api.recipes());
        SoundMufflerSystems.registerRecipes(api.recipes());

        SoundMufflerMenus.register(api.menus());
        SoundMufflerGuide.register(api.guide());
        SoundMufflerListeners.register(api.listeners(), api.guide());

        return MachineBehaviors.register(api);
    }
}
