package io.github.imazere.infinityexpansion.content;

import io.github.imazere.infinityexpansion.guide.InfinityGuide;
import io.github.imazere.infinityexpansion.items.Blocks;
import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.infinityexpansion.items.Generators;
import io.github.imazere.infinityexpansion.items.Machines;
import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.infinityexpansion.items.MobData;
import io.github.imazere.infinityexpansion.items.Quarries;
import io.github.imazere.infinityexpansion.items.SlimefunExtension;
import io.github.imazere.infinityexpansion.items.Storage;
import io.github.imazere.infinityexpansion.combat.IeGearCombatWiring;
import io.github.imazere.infinityexpansion.listeners.InfinityListeners;
import io.github.imazere.infinityexpansion.tools.IeGearBehaviors;
import io.github.imazere.infinityexpansion.machines.IeResidualBehaviors;
import io.github.imazere.infinityexpansion.machines.MachineBehaviors;
import io.github.imazere.infinityexpansion.mechanics.IeMechanicsBootstrap;
import io.github.imazere.infinityexpansion.menu.InfinityMenus;
import io.github.imazere.infinityexpansion.storage.InfinityStorageWiring;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the full InfinityExpansion catalog into the core API + Minecraft bridge, and wires
 * menus, guide, listeners, and machine definitions.
 */
public final class InfinityContent {
    private InfinityContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Blocks.registerTypes(api.recipes());

        Materials.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Generators.register(api.items(), bridge);
        Gear.register(api.items(), bridge);
        Storage.register(api.items(), bridge);
        Blocks.register(api.items(), bridge);
        Quarries.register(api.items(), bridge);
        MobData.register(api.items(), bridge);
        SlimefunExtension.register(api.items(), bridge);

        Materials.registerRecipes(api.recipes());
        Machines.registerRecipes(api.recipes());
        Generators.registerRecipes(api.recipes());
        Gear.registerRecipes(api.recipes());
        Storage.registerRecipes(api.recipes());
        Blocks.registerRecipes(api.recipes());
        io.github.imazere.infinityexpansion.recipe.InfinityForgeRecipes.register(api.recipes());
        Quarries.registerRecipes(api.recipes());
        MobData.registerRecipes(api.recipes());
        SlimefunExtension.registerRecipes(api.recipes());

        InfinityMenus.register(api.menus());
        InfinityGuide.register(api.guide());
        InfinityListeners.register(api.listeners(), api.guide());
        IeGearCombatWiring.register(api);
        IeGearBehaviors.markGearWhenWired();
        InfinityStorageWiring storage = InfinityStorageWiring.register(api);

        IeMechanicsBootstrap.markPost169Baseline();
        MachineBehaviors pack = MachineBehaviors.register(api, storage);
        IeResidualBehaviors.register(api, pack);
        return pack;
    }
}
