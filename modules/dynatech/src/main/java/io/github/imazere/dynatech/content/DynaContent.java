package io.github.imazere.dynatech.content;

import io.github.imazere.dynatech.DynaTechRuntime;
import io.github.imazere.dynatech.fluid.DynaFluidWiring;
import io.github.imazere.dynatech.guide.DynaGuide;
import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.dynatech.items.Materials;
import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.dynatech.items.UpstreamDynaResidual;
import io.github.imazere.dynatech.listeners.DynaListeners;
import io.github.imazere.dynatech.machines.GrowthChamberLogic;
import io.github.imazere.dynatech.machines.MachineBehaviors;
import io.github.imazere.dynatech.machines.RecipeMachineLogic;
import io.github.imazere.dynatech.menu.DynaMenus;
import io.github.imazere.dynatech.multiblock.WitherGolemMultiblock;
import io.github.imazere.dynatech.network.DynaWirelessWiring;
import io.github.imazere.dynatech.world.DynaEnvironmentWiring;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the full DynaTech content pack into the core API + Minecraft bridge, and wires menus,
 * guide, listeners, machine definitions, world-env generators, and wireless networks.
 */
public final class DynaContent {
    private DynaContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        DynaTechRuntime runtime = new DynaTechRuntime();
        DynaTechRuntime.bind(runtime);

        Materials.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Tools.register(api.items(), bridge);
        UpstreamDynaResidual.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        Machines.registerRecipes(api.recipes());
        Tools.registerRecipes(api.recipes());
        UpstreamDynaResidual.registerRecipes(api.recipes());

        GrowthChamberLogic.registerDefaultRecipes(api.recipes());
        RecipeMachineLogic.registerDefaultRecipes(api.recipes());
        Materials.registerGeo(api.geo());

        DynaMenus.register(api.menus());
        DynaGuide.register(api.guide());
        DynaFluidWiring.register(api);
        DynaListeners.register(api, runtime, api.guide());
        runtime.registerUpgradeTick(api);
        runtime.registerTesseractTransfer(api);
        DynaEnvironmentWiring.register(api);
        DynaWirelessWiring wiring = DynaWirelessWiring.register(api);
        WitherGolemMultiblock.register(api.multiblocks());

        return MachineBehaviors.register(api, wiring);
    }

    /** Expected slimefun item count for the full catalog (materials + machines + tools). */
    public static int expectedItemCount() {
        return Materials.catalogSize()
                + Machines.catalogSize()
                + Tools.catalogSize()
                + UpstreamDynaResidual.ITEM_COUNT;
    }
}