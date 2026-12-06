package io.github.imazere.electricspawners.content;

import io.github.imazere.electricspawners.guide.ElectricSpawnersGuide;
import io.github.imazere.electricspawners.items.Machines;
import io.github.imazere.electricspawners.items.Materials;
import io.github.imazere.electricspawners.items.UpstreamSpawners;
import io.github.imazere.electricspawners.listeners.ElectricSpawnersListeners;
import io.github.imazere.electricspawners.machines.MachineBehaviors;
import io.github.imazere.electricspawners.menu.ElectricSpawnersMenus;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-playable ElectricSpawners content pack into the core API + Minecraft bridge,
 * and wires logical tick/energy behaviours.
 */
public final class ElectricSpawnersContent {
    private ElectricSpawnersContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        UpstreamSpawners.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        UpstreamSpawners.registerRecipes(api.recipes(), api.catalog());
        Machines.registerRecipes(api.recipes());

        ElectricSpawnersMenus.register(api.menus());
        ElectricSpawnersGuide.register(api.guide());
        ElectricSpawnersListeners.register(api.listeners(), api.guide());

        return MachineBehaviors.register(api);
    }
}
