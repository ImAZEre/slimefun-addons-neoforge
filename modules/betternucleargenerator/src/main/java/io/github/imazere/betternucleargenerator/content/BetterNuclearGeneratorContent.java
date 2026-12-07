package io.github.imazere.betternucleargenerator.content;

import io.github.imazere.betternucleargenerator.guide.BetterNuclearGeneratorGuide;
import io.github.imazere.betternucleargenerator.items.Machines;
import io.github.imazere.betternucleargenerator.items.Materials;
import io.github.imazere.betternucleargenerator.items.UpstreamReactor;
import io.github.imazere.betternucleargenerator.listeners.BetterNuclearGeneratorListeners;
import io.github.imazere.betternucleargenerator.machines.MachineBehaviors;
import io.github.imazere.betternucleargenerator.menu.BetterNuclearGeneratorMenus;
import io.github.imazere.betternucleargenerator.multiblock.NuclearReactorMultiblock;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers BetterNuclearGenerator content into the core API + Minecraft bridge, and wires logical
 * tick/energy behaviours for upstream parity.
 */
public final class BetterNuclearGeneratorContent {
    private BetterNuclearGeneratorContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        UpstreamReactor.registerTypes(api.recipes());

        Materials.register(api.items(), bridge);
        UpstreamReactor.register(api.items(), bridge);
        Machines.register(api.items(), bridge);

        Materials.registerRecipes(api.recipes());
        UpstreamReactor.registerRecipes(api.recipes(), api.catalog());
        Machines.registerRecipes(api.recipes());

        UpstreamReactor.registerGeo(api.geo());

        BetterNuclearGeneratorMenus.register(api.menus());
        BetterNuclearGeneratorGuide.register(api.guide());
        NuclearReactorMultiblock.register(api.multiblocks(), api.guide());
        BetterNuclearGeneratorListeners.register(api.listeners(), api.guide());

        return MachineBehaviors.register(api);
    }
}
