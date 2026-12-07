package io.github.imazere.mechanization.content;

import io.github.imazere.mechanization.energy.MechEnergyWiring;
import io.github.imazere.mechanization.fluid.MechFluidWiring;
import io.github.imazere.mechanization.fluid.MechVialWiring;
import io.github.imazere.mechanization.guide.MechGuide;
import io.github.imazere.mechanization.items.Assembly;
import io.github.imazere.mechanization.items.Gadgets;
import io.github.imazere.mechanization.items.Machines;
import io.github.imazere.mechanization.items.Materials;
import io.github.imazere.mechanization.items.Nuclear;
import io.github.imazere.mechanization.listeners.MechListeners;
import io.github.imazere.mechanization.machines.MachineBehaviors;
import io.github.imazere.mechanization.menu.MechMenus;
import io.github.imazere.mechanization.multiblock.ReactorMultiblock;
import io.github.imazere.mechanization.persistence.MechNamedStorageWiring;
import io.github.imazere.mechanization.recipes.MechRecipeBooks;
import io.github.imazere.mechanization.storage.MechStorageWiring;
import io.github.imazere.mechanization.worldgen.MechChunkOreScan;
import io.github.imazere.mechanization.worldgen.MechWorldgenWiring;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Registers the full Mechanization content pack into the core API + Minecraft bridge. */
public final class MechContent {
    private MechContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        return registerAll(api, bridge).behaviors();
    }

    /** Full registration returning energy / fluid / MSS wiring handles for tests and listeners. */
    public static MechRuntime registerAll(SlimefunApi api, MinecraftItemBridge bridge) {
        Materials.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Gadgets.register(api.items(), bridge);
        Nuclear.register(api.items(), bridge);
        Assembly.register(api.items(), bridge);

        Materials.registerRecipes(api.recipes());
        Machines.registerRecipes(api.recipes());
        Gadgets.registerRecipes(api.recipes());
        Nuclear.registerRecipes(api.recipes());
        Assembly.registerRecipes(api.recipes());

        MechRecipeBooks recipeBooks = MechRecipeBooks.create();
        recipeBooks.registerInto(api.recipes());

        MechMenus.register(api.menus());
        MechGuide.register(api.guide());
        ReactorMultiblock.register(api.multiblocks(), api.guide());
        MechNamedStorageWiring named = MechNamedStorageWiring.register(api);

        MechFluidWiring fluids = MechFluidWiring.register(api);
        MechVialWiring vials = MechVialWiring.create();
        MechEnergyWiring energy = MechEnergyWiring.register(api);
        MechStorageWiring storage = MechStorageWiring.register(api);
        MechWorldgenWiring.register(api);
        MechChunkOreScan oreScan = new MechChunkOreScan(api.worldgen());

        MechListeners.register(api.listeners(), api.guide(), named, api, energy, storage);
        MachineBehaviors behaviors = MachineBehaviors.register(api, recipeBooks, energy);
        return new MechRuntime(behaviors, energy, fluids, storage, vials, recipeBooks, oreScan);
    }

    public static int expectedItemCount() {
        return Materials.catalogSize()
                + Machines.catalogSize()
                + Gadgets.catalogSize()
                + Nuclear.catalogSize()
                + Assembly.catalogSize();
    }

    /** Handles produced by {@link #registerAll}. */
    public record MechRuntime(
            MachineBehaviors behaviors,
            MechEnergyWiring energy,
            MechFluidWiring fluids,
            MechStorageWiring storage,
            MechVialWiring vials,
            MechRecipeBooks recipeBooks,
            MechChunkOreScan oreScan) {}
}
