package io.github.imazere.dynatech.content;

import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.dynatech.items.Materials;
import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.dynatech.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the full DynaTech content pack into the core API + Minecraft bridge, and wires
 * logical tick/energy behaviours for generators and electric machines.
 */
public final class DynaContent {
    private DynaContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Materials.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Tools.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        Machines.registerRecipes(api.recipes());
        Tools.registerRecipes(api.recipes());
        return MachineBehaviors.register(api);
    }

    /** Expected slimefun item count for the full catalog (materials + machines + tools). */
    public static int expectedItemCount() {
        return Materials.catalogSize() + Machines.catalogSize() + Tools.catalogSize();
    }
}
