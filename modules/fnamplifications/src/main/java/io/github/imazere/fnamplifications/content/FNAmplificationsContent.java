package io.github.imazere.fnamplifications.content;

import io.github.imazere.fnamplifications.guide.FNAmplificationsGuide;
import io.github.imazere.fnamplifications.items.Machines;
import io.github.imazere.fnamplifications.items.Materials;
import io.github.imazere.fnamplifications.machines.FnMachineRecipes;
import io.github.imazere.fnamplifications.items.FnUpstreamRecipeExtras;
import io.github.imazere.fnamplifications.items.FnUpstreamRecipes;
import io.github.imazere.fnamplifications.items.UpstreamFnDeepen;
import io.github.imazere.fnamplifications.items.UpstreamFnMaterials;
import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.fnamplifications.listeners.FNAmplificationsListeners;
import io.github.imazere.fnamplifications.machines.MachineBehaviors;
import io.github.imazere.fnamplifications.multiblock.FnAltarMultiblocks;
import io.github.imazere.fnamplifications.multiblock.FmgGeneratorMultiblock;
import io.github.imazere.fnamplifications.menu.FNAmplificationsMenus;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-playable FNAmplifications content pack into the core API + Minecraft bridge,
 * and wires logical tick/energy behaviours.
 */
public final class FNAmplificationsContent {
    private FNAmplificationsContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        FnMachineRecipes.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        UpstreamFnMaterials.register(api.items(), bridge);
        UpstreamFnDeepen.register(api.items(), bridge);
        UpstreamFnResidual.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        FnUpstreamRecipes.registerAll(api.recipes(), api.catalog());
        FnUpstreamRecipeExtras.register(api.recipes(), api.catalog());
        Machines.registerRecipes(api.recipes());
        FnMachineRecipes.registerProcessingRecipes(api.recipes(), api.catalog());

        FNAmplificationsMenus.register(api.menus());
        FNAmplificationsGuide.register(api.guide());
        FNAmplificationsListeners.register(api.listeners(), api.guide());
        FmgGeneratorMultiblock.register(api.multiblocks());
        FnAltarMultiblocks.register(api.multiblocks());

        return MachineBehaviors.register(api);
    }
}
