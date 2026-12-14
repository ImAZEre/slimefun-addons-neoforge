package io.github.imazere.galactifun.content;

import io.github.imazere.galactifun.GalactifunRuntime;
import io.github.imazere.galactifun.catalog.GalCatalogSeeds;
import io.github.imazere.galactifun.guide.GalGuide;
import io.github.imazere.galactifun.items.Gases;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.galactifun.items.Relics;
import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.galactifun.listeners.GalListeners;
import io.github.imazere.galactifun.machines.MachineBehaviors;
import io.github.imazere.galactifun.menu.GalMenus;
import io.github.imazere.galactifun.multiblock.GalMultiblocks;
import io.github.imazere.galactifun.tools.GalToolBehaviors;
import io.github.imazere.galactifun.worldgen.GalWorldgenWiring;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the Galactifun deepen catalog into the core API + Minecraft bridge, and wires logical
 * tick/energy behaviours plus menus, guide, and listeners.
 */
public final class GalactifunContent {
    private GalactifunContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        GalCatalogSeeds.register(api);
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        Gases.register(api.items(), bridge);
        Relics.register(api.items(), bridge);
        RocketsAndSuits.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes(), api.catalog());
        io.github.imazere.galactifun.world.GalWorldMaterialMappings.bootstrap();
        Gases.registerRecipes(api.recipes(), api.catalog());
        Relics.registerRecipes(api.recipes(), api.catalog());
        RocketsAndSuits.registerRecipes(api.recipes(), api.catalog());
        Machines.registerRecipes(api.recipes(), api.catalog());

        GalactifunRuntime.bind(new GalactifunRuntime());
        GalWorldgenWiring.register(api);

        GalMenus.register(api.menus());
        GalGuide.register(api.guide());
        GalMultiblocks.register(api.multiblocks());
        GalListeners.register(api.listeners(), api.guide());
        GalToolBehaviors.register(api, api.listeners(), api.guide());

        return MachineBehaviors.register(api);
    }
}
