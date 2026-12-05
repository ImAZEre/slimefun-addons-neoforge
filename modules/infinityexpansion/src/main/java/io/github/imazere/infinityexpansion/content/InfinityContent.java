package io.github.imazere.infinityexpansion.content;

import io.github.imazere.infinityexpansion.items.Blocks;
import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.infinityexpansion.items.Generators;
import io.github.imazere.infinityexpansion.items.Machines;
import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.infinityexpansion.items.MobData;
import io.github.imazere.infinityexpansion.items.Quarries;
import io.github.imazere.infinityexpansion.items.SlimefunExtension;
import io.github.imazere.infinityexpansion.items.Storage;
import io.github.imazere.infinityexpansion.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the full InfinityExpansion catalog into the core API + Minecraft bridge, and wires
 * logical machine tick/energy behaviours.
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
        Quarries.registerRecipes(api.recipes());
        MobData.registerRecipes(api.recipes());
        SlimefunExtension.registerRecipes(api.recipes());

        return MachineBehaviors.register(api);
    }
}
