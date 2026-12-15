package io.github.imazere.geneticchickengineering.content;

import io.github.imazere.geneticchickengineering.guide.GeneticChickengineeringGuide;
import io.github.imazere.geneticchickengineering.items.Machines;
import io.github.imazere.geneticchickengineering.items.Materials;
import io.github.imazere.geneticchickengineering.items.UpstreamGce;
import io.github.imazere.geneticchickengineering.listeners.GeneticChickengineeringListeners;
import io.github.imazere.geneticchickengineering.tools.GceItemBehaviors;
import io.github.imazere.geneticchickengineering.machines.MachineBehaviors;
import io.github.imazere.geneticchickengineering.menu.GeneticChickengineeringMenus;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-playable GeneticChickengineering content pack into the core API + Minecraft bridge,
 * and wires logical tick/energy behaviours.
 */
public final class GeneticChickengineeringContent {
    private GeneticChickengineeringContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        UpstreamGce.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        UpstreamGce.registerRecipes(api.recipes(), api.catalog());
        Machines.registerRecipes(api.recipes());

        GeneticChickengineeringMenus.register(api.menus());
        GeneticChickengineeringGuide.register(api.guide());
        GeneticChickengineeringListeners.register(api.listeners(), api.guide());
        GceItemBehaviors.register(api.listeners());

        return MachineBehaviors.register(api);
    }
}
