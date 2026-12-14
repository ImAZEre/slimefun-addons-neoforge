package io.github.imazere.foxymachines.content;

import io.github.imazere.foxymachines.combat.FoxyCombatWiring;
import io.github.imazere.foxymachines.guide.FoxyGuide;
import io.github.imazere.foxymachines.items.FoxyUpstreamRecipeExtras;
import io.github.imazere.foxymachines.items.FoxyUpstreamRecipes;
import io.github.imazere.foxymachines.items.Gear;
import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.foxymachines.items.Materials;
import io.github.imazere.foxymachines.items.Tools;
import io.github.imazere.foxymachines.listeners.FoxyListeners;
import io.github.imazere.foxymachines.machines.MachineBehaviors;
import io.github.imazere.foxymachines.menu.FoxyMenus;
import io.github.imazere.foxymachines.multiblock.SacrificialAltarMultiblock;
import io.github.imazere.foxymachines.network.FoxyWirelessWiring;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the FoxyMachines content pack into the core API + Minecraft bridge,
 * and wires logical tick/energy behaviours plus menus, guide, listeners, and multiblock.
 */
public final class FoxyContent {
    private FoxyContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        Gear.register(api.items(), bridge);
        Tools.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        Gear.registerRecipes(api.recipes());
        Tools.registerRecipes(api.recipes());
        Machines.registerRecipes(api.recipes(), api.catalog());
        FoxyUpstreamRecipes.registerAll(api.recipes(), api.catalog());
        FoxyUpstreamRecipeExtras.register(api.recipes(), api.catalog());

        FoxyMenus.register(api.menus());
        FoxyGuide.register(api.guide());
        SacrificialAltarMultiblock.register(api.multiblocks(), api.recipes(), api.menus());
        FoxyWirelessWiring wireless = FoxyWirelessWiring.register(api);
        FoxyListeners.register(api.listeners(), api.guide(), api.menus(), wireless);
        FoxyCombatWiring.register(api);

        return MachineBehaviors.register(api);
    }
}
