package io.github.imazere.compressioncraft.content;

import io.github.imazere.compressioncraft.guide.CompressionCraftGuide;
import io.github.imazere.compressioncraft.items.Machines;
import io.github.imazere.compressioncraft.items.Materials;
import io.github.imazere.compressioncraft.listeners.CompressionCraftListeners;
import io.github.imazere.compressioncraft.machines.MachineBehaviors;
import io.github.imazere.compressioncraft.menu.CompressionCraftMenus;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-playable CompressionCraft content pack into the core API + Minecraft bridge,
 * and wires logical tick/energy behaviours.
 */
public final class CompressionCraftContent {
    private CompressionCraftContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        Machines.registerRecipes(api.recipes());

        CompressionCraftMenus.register(api.menus());
        CompressionCraftGuide.register(api.guide());
        CompressionCraftListeners.register(api.listeners(), api.guide());

        return MachineBehaviors.register(api);
    }
}
