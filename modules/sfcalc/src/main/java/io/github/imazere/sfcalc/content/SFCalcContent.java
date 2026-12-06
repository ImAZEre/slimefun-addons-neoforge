package io.github.imazere.sfcalc.content;

import io.github.imazere.sfcalc.guide.SFCalcGuide;
import io.github.imazere.sfcalc.items.Machines;
import io.github.imazere.sfcalc.items.Materials;
import io.github.imazere.sfcalc.items.SFCalcSystems;
import io.github.imazere.sfcalc.listeners.SFCalcListeners;
import io.github.imazere.sfcalc.machines.MachineBehaviors;
import io.github.imazere.sfcalc.menu.SFCalcMenus;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-playable SFCalc content pack into the core API + Minecraft bridge,
 * and wires logical tick/energy behaviours plus command/calc system markers.
 */
public final class SFCalcContent {
    private SFCalcContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        SFCalcSystems.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        Machines.registerRecipes(api.recipes());
        SFCalcSystems.registerRecipes(api.recipes());

        SFCalcMenus.register(api.menus());
        SFCalcGuide.register(api.guide());
        SFCalcListeners.register(api.listeners(), api.guide());

        return MachineBehaviors.register(api);
    }
}
