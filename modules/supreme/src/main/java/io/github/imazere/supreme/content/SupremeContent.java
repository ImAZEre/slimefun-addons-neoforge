package io.github.imazere.supreme.content;

import io.github.imazere.supreme.guide.SupremeGuide;
import io.github.imazere.supreme.items.BasicTools;
import io.github.imazere.supreme.items.Cards;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.Materials;
import io.github.imazere.supreme.items.ResourceCores;
import io.github.imazere.supreme.items.ThorniumEnchantTiers;
import io.github.imazere.supreme.items.ThorniumGear;
import io.github.imazere.supreme.items.SupremeMobTech;
import io.github.imazere.supreme.items.SupremeTechMutationRecipes;
import io.github.imazere.supreme.items.SupremeCapacitorRecipes;
import io.github.imazere.supreme.items.SupremeMachineCraftRecipes;
import io.github.imazere.supreme.items.SupremeMachineTierRecipes;
import io.github.imazere.supreme.items.SupremeUpstreamRecipes;
import io.github.imazere.supreme.items.UpstreamSupremeFabricators;
import io.github.imazere.supreme.items.UpstreamSupremeResidual;
import io.github.imazere.supreme.listeners.SupremeListeners;
import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.supreme.menu.SupremeMenus;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-playable Supreme content pack into the core API + Minecraft bridge,
 * and wires logical tick/energy behaviours plus menus, guide, and listeners.
 */
public final class SupremeContent {
    private SupremeContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        UpstreamSupremeResidual.register(api.items(), bridge);
        UpstreamSupremeFabricators.register(api.items(), bridge);
        ResourceCores.register(api.items(), bridge);
        Cards.register(api.items(), bridge);
        BasicTools.register(api.items(), bridge);
        ThorniumGear.register(api.items(), bridge);
        ThorniumEnchantTiers.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        SupremeMobTech.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        UpstreamSupremeResidual.registerRecipes(api.recipes());
        UpstreamSupremeFabricators.registerRecipes(api.recipes());
        ResourceCores.registerRecipes(api.recipes());
        Cards.registerRecipes(api.recipes(), api.catalog());
        BasicTools.registerRecipes(api.recipes());
        ThorniumGear.registerRecipes(api.recipes());
        ThorniumEnchantTiers.registerRecipes(api.recipes());
        Machines.registerRecipes(api.recipes());
        SupremeMobTech.registerRecipes(api.recipes());
        SupremeTechMutationRecipes.register(api.recipes());
        io.github.imazere.supreme.items.SupremeAlloyGearFabricatorRecipes.register(api.recipes());
        SupremeUpstreamRecipes.registerAll(api.recipes(), api.catalog());
        SupremeCapacitorRecipes.register(api.recipes(), api.catalog());
        SupremeMachineCraftRecipes.register(api.recipes(), api.catalog());
        SupremeMachineTierRecipes.register(api.recipes());
        io.github.imazere.supreme.machines.SupremeElectricCoreFabricatorRecipes.register(api.recipes());

        SupremeMenus.register(api.menus());
        SupremeGuide.register(api.guide());
        SupremeListeners.register(api.listeners(), api.guide());

        return MachineBehaviors.register(api);
    }
}
