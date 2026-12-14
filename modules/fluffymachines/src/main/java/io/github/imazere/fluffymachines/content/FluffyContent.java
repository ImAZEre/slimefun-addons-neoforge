package io.github.imazere.fluffymachines.content;

import io.github.imazere.fluffymachines.altar.FluffyAltarWiring;
import io.github.imazere.fluffymachines.guide.FluffyGuide;
import io.github.imazere.fluffymachines.items.FluffyUpstreamRecipes;
import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.fluffymachines.items.ToolsAndMisc;
import io.github.imazere.fluffymachines.listeners.FluffyListeners;
import io.github.imazere.fluffymachines.machines.FluffyMachineRecipes;
import io.github.imazere.fluffymachines.machines.MachineBehaviors;
import io.github.imazere.fluffymachines.tools.FluffyToolBehaviors;
import io.github.imazere.fluffymachines.menu.FluffyMenus;
import io.github.imazere.fluffymachines.multiblock.CrankGeneratorMultiblock;
import io.github.imazere.fluffymachines.multiblock.FluffyMultiblocks;
import io.github.imazere.fluffymachines.persistence.FluffyNamedStorageWiring;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the full FluffyMachines catalog into the core API + Minecraft bridge, and wires
 * menus, guide, listeners, multiblocks, named barrel/warp storage, altar rituals, and machine
 * definitions.
 */
public final class FluffyContent {
    private FluffyContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        FluffyMachineRecipes.registerTypes(api.recipes());
        ToolsAndMisc.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        FluffyUpstreamRecipes.registerAll(api.recipes(), api.catalog());
        FluffyMachineRecipes.registerSampleRecipes(api.recipes(), api.catalog());
        FluffyAltarWiring.register(api);

        FluffyMenus.register(api.menus());
        FluffyGuide.register(api.guide());
        FluffyNamedStorageWiring named = FluffyNamedStorageWiring.register(api);
        CrankGeneratorMultiblock.register(api.multiblocks());
        FluffyMultiblocks.register(api.multiblocks(), named);
        FluffyListeners.register(api.listeners(), api.guide(), named);
        FluffyToolBehaviors.register(api.listeners(), api.guide(), api.catalog(), named);

        return MachineBehaviors.register(api);
    }
}
